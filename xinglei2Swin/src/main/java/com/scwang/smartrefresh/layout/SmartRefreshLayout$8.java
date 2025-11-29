package com.scwang.smartrefresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.scwang.smartrefresh.layout.constant.RefreshState;

class SmartRefreshLayout$8 implements Runnable {
    final /* synthetic */ SmartRefreshLayout this$0;
    final /* synthetic */ boolean val$animationOnly;
    final /* synthetic */ float val$dragRate;
    final /* synthetic */ int val$duration;

    SmartRefreshLayout$8(SmartRefreshLayout smartRefreshLayout, float f, int i, boolean z) {
        this.this$0 = smartRefreshLayout;
        this.val$dragRate = f;
        this.val$duration = i;
        this.val$animationOnly = z;
    }

    public void run() {
        SmartRefreshLayout smartRefreshLayout = this.this$0;
        if (smartRefreshLayout.mViceState == RefreshState.Refreshing) {
            ValueAnimator valueAnimator = smartRefreshLayout.reboundAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            View view = this.this$0;
            view.mLastTouchX = ((float) view.getMeasuredWidth()) / 2.0f;
            this.this$0.mKernel.setState(RefreshState.PullDownToRefresh);
            this.this$0.reboundAnimator = ValueAnimator.ofInt(new int[]{smartRefreshLayout.mSpinner, (int) (((float) this.this$0.mHeaderHeight) * this.val$dragRate)});
            this.this$0.reboundAnimator.setDuration((long) this.val$duration);
            this.this$0.reboundAnimator.setInterpolator(new DecelerateInterpolator());
            this.this$0.reboundAnimator.addUpdateListener(new AnimatorUpdateListener() {
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout$8.this.this$0;
                    if (smartRefreshLayout.reboundAnimator != null) {
                        smartRefreshLayout.mKernel.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                    }
                }
            });
            this.this$0.reboundAnimator.addListener(new AnimatorListenerAdapter() {
                public void onAnimationEnd(Animator animator) {
                    animator = SmartRefreshLayout$8.this.this$0;
                    if (animator.reboundAnimator != null) {
                        animator.reboundAnimator = null;
                        RefreshState refreshState = animator.mState;
                        RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                        if (refreshState != refreshState2) {
                            animator.mKernel.setState(refreshState2);
                        }
                        animator = SmartRefreshLayout$8.this;
                        animator.this$0.setStateRefreshing(animator.val$animationOnly ^ 1);
                    }
                }
            });
            this.this$0.reboundAnimator.start();
        }
    }
}
