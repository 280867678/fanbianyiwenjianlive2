package com.scwang.smartrefresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.scwang.smartrefresh.layout.constant.RefreshState;

class SmartRefreshLayout$3 extends AnimatorListenerAdapter {
    final /* synthetic */ SmartRefreshLayout this$0;

    SmartRefreshLayout$3(SmartRefreshLayout smartRefreshLayout) {
        this.this$0 = smartRefreshLayout;
    }

    public void onAnimationEnd(Animator animator) {
        RefreshState refreshState;
        animator = this.this$0;
        animator.reboundAnimator = null;
        if (animator.mSpinner == 0) {
            refreshState = animator.mState;
            RefreshState refreshState2 = RefreshState.None;
            if (!(refreshState == refreshState2 || refreshState.isOpening || refreshState.isDragging)) {
                animator.notifyStateChanged(refreshState2);
                return;
            }
        }
        animator = this.this$0;
        refreshState = animator.mState;
        if (refreshState != animator.mViceState) {
            animator.setViceState(refreshState);
        }
    }
}
