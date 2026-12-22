package com.example.smd_scheduler_app;

public class NewProductsFragment extends ProductListFragment {
    @Override
    String getStatus() {
        return "new";
    }

    @Override
    String getTargetStatus() {
        return "scheduled";
    }

    @Override
    String getTargetLabel() {
        return "Mark as Scheduled";
    }
}
