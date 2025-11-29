package com.scwang.smartrefresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout.RefreshKernelImpl;
import com.scwang.smartrefresh.layout.constant.RefreshState;

class SmartRefreshLayout$RefreshKernelImpl$1 extends AnimatorListenerAdapter {
    final /* synthetic */ RefreshKernelImpl this$1;

    SmartRefreshLayout$RefreshKernelImpl$1(RefreshKernelImpl refreshKernelImpl) {
        this.this$1 = refreshKernelImpl;
    }

    public void onAnimationEnd(Animator animator) {
        this.this$1.this$0.mKernel.setState(RefreshState.TwoLevel);
    }
}
