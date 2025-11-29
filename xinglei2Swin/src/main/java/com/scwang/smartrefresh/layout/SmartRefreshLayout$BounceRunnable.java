package com.scwang.smartrefresh.layout;

import android.view.animation.AnimationUtils;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.util.DensityUtil;

protected class SmartRefreshLayout$BounceRunnable implements Runnable {
    int mFrame = 0;
    int mFrameDelay = 10;
    long mLastTime;
    float mOffset = 0.0f;
    int mSmoothDistance;
    float mVelocity;
    final /* synthetic */ SmartRefreshLayout this$0;

    SmartRefreshLayout$BounceRunnable(SmartRefreshLayout smartRefreshLayout, float f, int i) {
        this.this$0 = smartRefreshLayout;
        this.mVelocity = f;
        this.mSmoothDistance = i;
        this.mLastTime = AnimationUtils.currentAnimationTimeMillis();
        smartRefreshLayout.postDelayed(this, (long) this.mFrameDelay);
        if (f > 0.0f) {
            smartRefreshLayout.mKernel.setState(RefreshState.PullDownToRefresh);
        } else {
            smartRefreshLayout.mKernel.setState(RefreshState.PullUpToLoad);
        }
    }

    public void run() {
        SmartRefreshLayout smartRefreshLayout = this.this$0;
        if (smartRefreshLayout.animationRunnable == this && !smartRefreshLayout.mState.isFinishing) {
            double d;
            int i;
            double pow;
            if (Math.abs(smartRefreshLayout.mSpinner) < Math.abs(this.mSmoothDistance)) {
                d = (double) this.mVelocity;
                i = this.mFrame + 1;
                this.mFrame = i;
                pow = Math.pow(0.949999988079071d, (double) (i * 2));
                Double.isNaN(d);
                this.mVelocity = (float) (d * pow);
            } else if (this.mSmoothDistance != 0) {
                d = (double) this.mVelocity;
                i = this.mFrame + 1;
                this.mFrame = i;
                pow = Math.pow(0.44999998807907104d, (double) (i * 2));
                Double.isNaN(d);
                this.mVelocity = (float) (d * pow);
            } else {
                d = (double) this.mVelocity;
                i = this.mFrame + 1;
                this.mFrame = i;
                pow = Math.pow(0.8500000238418579d, (double) (i * 2));
                Double.isNaN(d);
                this.mVelocity = (float) (d * pow);
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.mVelocity * ((((float) (currentAnimationTimeMillis - this.mLastTime)) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.mLastTime = currentAnimationTimeMillis;
                this.mOffset += f;
                this.this$0.moveSpinnerInfinitely(this.mOffset);
                this.this$0.postDelayed(this, (long) this.mFrameDelay);
                return;
            }
            smartRefreshLayout = this.this$0;
            RefreshState refreshState = smartRefreshLayout.mViceState;
            if (refreshState.isDragging && refreshState.isHeader) {
                smartRefreshLayout.mKernel.setState(RefreshState.PullDownCanceled);
            } else {
                smartRefreshLayout = this.this$0;
                refreshState = smartRefreshLayout.mViceState;
                if (refreshState.isDragging && refreshState.isFooter) {
                    smartRefreshLayout.mKernel.setState(RefreshState.PullUpCanceled);
                }
            }
            smartRefreshLayout = this.this$0;
            smartRefreshLayout.animationRunnable = null;
            if (Math.abs(smartRefreshLayout.mSpinner) >= Math.abs(this.mSmoothDistance)) {
                int min = Math.min(Math.max((int) DensityUtil.px2dp(Math.abs(this.this$0.mSpinner - this.mSmoothDistance)), 30), 100) * 10;
                SmartRefreshLayout smartRefreshLayout2 = this.this$0;
                smartRefreshLayout2.animSpinner(this.mSmoothDistance, 0, smartRefreshLayout2.mReboundInterpolator, min);
            }
        }
    }
}
