package com.example.smd_scheduler_app;

public class ScheduledProductsFragment extends ProductListFragment {
    @Override
    String getStatus() {
        return "scheduled";
    }

    @Override
    String getTargetStatus() {
        return "delivered";
    }

    @Override
    String getTargetLabel() {
        return "Mark as Delivered";
    }
}
