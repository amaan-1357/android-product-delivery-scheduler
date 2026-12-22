package com.example.smd_scheduler_app;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import java.math.BigDecimal;
import java.util.List;

// Shared list, edit, delete and status actions for the three product tabs
public abstract class ProductListFragment extends Fragment {

    private RecyclerView recyclerView;
    private ProductAdapter productAdapter;
    private List<Product> productList;
    private DatabaseHelper dbHelper;

    // Status of the products shown on this tab
    abstract String getStatus();

    // Status a product can be moved to from this tab
    abstract String getTargetStatus();

    // Checkbox text for moving a product to the target status
    abstract String getTargetLabel();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_new_products, container, false);
        recyclerView = rootView.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        dbHelper = new DatabaseHelper(getContext());

        // Initialize product list
        productList = dbHelper.getProductsByStatus(getStatus());
        productAdapter = new ProductAdapter(getContext(), productList, new ProductAdapter.OnProductClickListener() {

            @Override
            public void onEditClick(int position) {
                Product product = productList.get(position);
                showEditProductDialog(product);  // Show the edit dialog for this product
            }

            @Override
            public void onDeleteClick(int position) {
                Product product = productList.get(position);
                showDeleteProductDialog(product);  // Show delete confirmation dialog
            }

            @Override
            public void onProductClick(int position) {
                Product product = productList.get(position);
                showChangeStatusDialog(product);  // Show status change dialog
            }
        });

        recyclerView.setAdapter(productAdapter);
        return rootView;
    }

    // Reload when the tab is shown, so products moved from another tab appear
    @Override
    public void onResume() {
        super.onResume();
        refresh();
    }

    void refresh() {
        productList.clear();
        productList.addAll(dbHelper.getProductsByStatus(getStatus()));
        productAdapter.notifyDataSetChanged();
    }

    // Method to show the Edit Product dialog
    private void showEditProductDialog(Product product) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_edit_product, null);
        builder.setView(dialogView);

        EditText titleInput = dialogView.findViewById(R.id.edit_text_title);
        EditText dateInput = dialogView.findViewById(R.id.edit_text_date);
        EditText priceInput = dialogView.findViewById(R.id.edit_text_price);

        titleInput.setText(product.getTitle());
        dateInput.setText(product.getDate());
        // Plain digits: the number field would turn 1.0E7 into 1.07
        priceInput.setText(BigDecimal.valueOf(product.getPrice()).toPlainString());
        dateInput.setOnClickListener(v -> ((MainActivity) requireActivity()).showDatePickerDialog(dateInput));

        builder.setPositiveButton("Save", null);
        builder.setNegativeButton("Cancel", null);
        AlertDialog dialog = builder.create();
        dialog.show();

        // Set after show() so the dialog stays open when the input is invalid
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String titleText = titleInput.getText().toString();
            String dateText = dateInput.getText().toString();
            String priceText = priceInput.getText().toString();

            if (titleText.isEmpty() || dateText.isEmpty() || priceText.isEmpty()) {
                Toast.makeText(getContext(), "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            double price;
            try {
                price = Double.parseDouble(priceText);
            } catch (NumberFormatException e) {
                priceInput.setError("Enter a valid positive number");
                return;
            }

            product.setTitle(titleText);
            product.setDate(dateText);
            product.setPrice(price);
            dbHelper.updateProduct(product);
            productAdapter.notifyDataSetChanged();
            dialog.dismiss();
        });
    }

    // Method to show the Delete Product confirmation dialog
    private void showDeleteProductDialog(Product product) {
        new AlertDialog.Builder(getActivity())
                .setMessage("Are you sure you want to delete this product?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    dbHelper.deleteProduct(product.getId());
                    productList.remove(product);
                    productAdapter.notifyDataSetChanged();  // Refresh the list
                    ((MainActivity) requireActivity()).updateTabBadges();
                })
                .setNegativeButton("No", null)
                .show();
    }

    // Method to show the Change Status dialog
    private void showChangeStatusDialog(Product product) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle("Change Status");

        final CheckBox checkBox = new CheckBox(getActivity());
        checkBox.setText(getTargetLabel());
        builder.setView(checkBox);

        builder.setPositiveButton("OK", (dialog, which) -> {
            if (checkBox.isChecked()) {
                product.setStatus(getTargetStatus());
                dbHelper.updateProductStatus(product);
                productList.remove(product);
                productAdapter.notifyDataSetChanged();  // Refresh the list
                ((MainActivity) requireActivity()).updateTabBadges();
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
