package com.google.android.material.tabs;

import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import java.lang.ref.WeakReference;

class TabLayoutMediator$TabLayoutOnPageChangeCallback extends OnPageChangeCallback {
    private int previousScrollState;
    private int scrollState;
    @NonNull
    private final WeakReference<TabLayout> tabLayoutRef;

    TabLayoutMediator$TabLayoutOnPageChangeCallback(TabLayout tabLayout) {
        this.tabLayoutRef = new WeakReference(tabLayout);
        reset();
    }

    public void onPageScrollStateChanged(int i) {
        this.previousScrollState = this.scrollState;
        this.scrollState = i;
    }

    public void onPageScrolled(int i, float f, int i2) {
        TabLayout tabLayout = (TabLayout) this.tabLayoutRef.get();
        if (tabLayout != null) {
            boolean z;
            boolean z2 = false;
            if (this.scrollState == 2) {
                if (this.previousScrollState != 1) {
                    z = false;
                    if (!(this.scrollState == 2 && this.previousScrollState == 0)) {
                        z2 = true;
                    }
                    tabLayout.setScrollPosition(i, f, z, z2);
                }
            }
            z = true;
            z2 = true;
            tabLayout.setScrollPosition(i, f, z, z2);
        }
    }

    public void onPageSelected(int i) {
        TabLayout tabLayout = (TabLayout) this.tabLayoutRef.get();
        if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
            boolean z;
            int i2 = this.scrollState;
            if (i2 != 0) {
                if (i2 != 2 || this.previousScrollState != 0) {
                    z = false;
                    tabLayout.selectTab(tabLayout.getTabAt(i), z);
                }
            }
            z = true;
            tabLayout.selectTab(tabLayout.getTabAt(i), z);
        }
    }

    void reset() {
        this.scrollState = 0;
        this.previousScrollState = 0;
    }
}
