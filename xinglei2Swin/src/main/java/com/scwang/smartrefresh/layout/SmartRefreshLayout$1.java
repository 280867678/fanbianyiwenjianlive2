package com.scwang.smartrefresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

class SmartRefreshLayout$1 extends AnimatorListenerAdapter {
    final /* synthetic */ SmartRefreshLayout this$0;
    final /* synthetic */ boolean val$notify;

    SmartRefreshLayout$1(SmartRefreshLayout smartRefreshLayout, boolean z) {
        this.this$0 = smartRefreshLayout;
        this.val$notify = z;
    }

    public void onAnimationEnd(Animator animator) {
        this.this$0.setStateDirectLoading(this.val$notify);
    }
}
