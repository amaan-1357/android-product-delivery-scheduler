package com.example.smd_scheduler_app;

public class DeliveredProductsFragment extends ProductListFragment {
    @Override
    String getStatus() {
        return "delivered";
    }

    @Override
    String getTargetStatus() {
        return "scheduled";
    }

    @Override
    String getTargetLabel() {
        return "Move back to Scheduled";
    }
}
