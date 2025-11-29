package com.scwang.smartrefresh.layout;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;

class SmartRefreshLayout$4 implements AnimatorUpdateListener {
    final /* synthetic */ SmartRefreshLayout this$0;

    SmartRefreshLayout$4(SmartRefreshLayout smartRefreshLayout) {
        this.this$0 = smartRefreshLayout;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.mKernel.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
    }
}
