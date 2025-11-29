package com.google.android.material.tabs;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnAdapterChangeListener;

class TabLayout$AdapterChangeListener implements OnAdapterChangeListener {
    private boolean autoRefresh;
    final /* synthetic */ TabLayout this$0;

    TabLayout$AdapterChangeListener(TabLayout tabLayout) {
        this.this$0 = tabLayout;
    }

    public void onAdapterChanged(@NonNull ViewPager viewPager, @Nullable PagerAdapter pagerAdapter, @Nullable PagerAdapter pagerAdapter2) {
        pagerAdapter = this.this$0;
        if (pagerAdapter.viewPager == viewPager) {
            pagerAdapter.setPagerAdapter(pagerAdapter2, this.autoRefresh);
        }
    }

    void setAutoRefresh(boolean z) {
        this.autoRefresh = z;
    }
}
