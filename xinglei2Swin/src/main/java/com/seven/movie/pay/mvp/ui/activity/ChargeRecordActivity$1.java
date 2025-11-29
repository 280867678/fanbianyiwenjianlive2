package com.seven.movie.pay.mvp.ui.activity;

import androidx.viewpager.widget.ViewPager.OnPageChangeListener;

class ChargeRecordActivity$1 implements OnPageChangeListener {
    final /* synthetic */ ChargeRecordActivity this$0;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    ChargeRecordActivity$1(ChargeRecordActivity chargeRecordActivity) {
        this.this$0 = chargeRecordActivity;
    }

    public void onPageSelected(int i) {
        this.this$0.refreshData();
    }
}
