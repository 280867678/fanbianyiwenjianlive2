package com.google.android.material.tabs;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout.Tab;

public class TabLayout$ViewPagerOnTabSelectedListener implements TabLayout$OnTabSelectedListener {
    private final ViewPager viewPager;

    public void onTabReselected(Tab tab) {
    }

    public void onTabUnselected(Tab tab) {
    }

    public TabLayout$ViewPagerOnTabSelectedListener(ViewPager viewPager) {
        this.viewPager = viewPager;
    }

    public void onTabSelected(@NonNull Tab tab) {
        this.viewPager.setCurrentItem(tab.getPosition());
    }
}
