package com.scwang.smartrefresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshInternal;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.listener.OnMultiPurposeListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;

class SmartRefreshLayout$2 extends AnimatorListenerAdapter {
    final /* synthetic */ SmartRefreshLayout this$0;
    final /* synthetic */ boolean val$notify;

    SmartRefreshLayout$2(SmartRefreshLayout smartRefreshLayout, boolean z) {
        this.this$0 = smartRefreshLayout;
        this.val$notify = z;
    }

    public void onAnimationEnd(Animator animator) {
        this.this$0.mLastOpenTime = System.currentTimeMillis();
        this.this$0.notifyStateChanged(RefreshState.Refreshing);
        animator = this.this$0;
        OnRefreshListener onRefreshListener = animator.mRefreshListener;
        if (onRefreshListener != null) {
            if (this.val$notify) {
                onRefreshListener.onRefresh(animator);
            }
        } else if (animator.mOnMultiPurposeListener == null) {
            animator.finishRefresh(3000);
        }
        animator = this.this$0;
        RefreshInternal refreshInternal = animator.mRefreshHeader;
        if (refreshInternal != null) {
            int i = animator.mHeaderHeight;
            refreshInternal.onStartAnimator(animator, i, (int) (animator.mHeaderMaxDragRate * ((float) i)));
        }
        animator = this.this$0;
        onRefreshListener = animator.mOnMultiPurposeListener;
        if (onRefreshListener != null && (animator.mRefreshHeader instanceof RefreshHeader)) {
            if (this.val$notify) {
                onRefreshListener.onRefresh(animator);
            }
            animator = this.this$0;
            OnMultiPurposeListener onMultiPurposeListener = animator.mOnMultiPurposeListener;
            RefreshHeader refreshHeader = (RefreshHeader) animator.mRefreshHeader;
            int i2 = animator.mHeaderHeight;
            onMultiPurposeListener.onHeaderStartAnimator(refreshHeader, i2, (int) (animator.mHeaderMaxDragRate * ((float) i2)));
        }
    }
}
