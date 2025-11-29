package com.google.android.material.tabs;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView.AdapterDataObserver;

class TabLayoutMediator$PagerAdapterObserver extends AdapterDataObserver {
    final /* synthetic */ TabLayoutMediator this$0;

    TabLayoutMediator$PagerAdapterObserver(TabLayoutMediator tabLayoutMediator) {
        this.this$0 = tabLayoutMediator;
    }

    public void onChanged() {
        this.this$0.populateTabsFromPagerAdapter();
    }

    public void onItemRangeChanged(int i, int i2) {
        this.this$0.populateTabsFromPagerAdapter();
    }

    public void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
        this.this$0.populateTabsFromPagerAdapter();
    }

    public void onItemRangeInserted(int i, int i2) {
        this.this$0.populateTabsFromPagerAdapter();
    }

    public void onItemRangeRemoved(int i, int i2) {
        this.this$0.populateTabsFromPagerAdapter();
    }

    public void onItemRangeMoved(int i, int i2, int i3) {
        this.this$0.populateTabsFromPagerAdapter();
    }
}
