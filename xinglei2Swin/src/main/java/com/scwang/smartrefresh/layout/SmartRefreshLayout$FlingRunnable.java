package com.scwang.smartrefresh.layout;

import android.view.animation.AnimationUtils;
import com.scwang.smartrefresh.layout.util.SmartUtil;

protected class SmartRefreshLayout$FlingRunnable implements Runnable {
    float mDamping = 0.98f;
    int mFrame = 0;
    int mFrameDelay = 10;
    long mLastTime = AnimationUtils.currentAnimationTimeMillis();
    int mOffset;
    long mStartTime = 0;
    float mVelocity;
    final /* synthetic */ SmartRefreshLayout this$0;

    SmartRefreshLayout$FlingRunnable(SmartRefreshLayout smartRefreshLayout, float f) {
        this.this$0 = smartRefreshLayout;
        this.mVelocity = f;
        this.mOffset = smartRefreshLayout.mSpinner;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Runnable start() {
        /*
        r11 = this;
        r0 = r11.this$0;
        r1 = r0.mState;
        r2 = r1.isFinishing;
        r3 = 0;
        if (r2 == 0) goto L_0x000a;
    L_0x0009:
        return r3;
    L_0x000a:
        r2 = r0.mSpinner;
        if (r2 == 0) goto L_0x00ad;
    L_0x000e:
        r1 = r1.isOpening;
        if (r1 != 0) goto L_0x0022;
    L_0x0012:
        r1 = r0.mFooterNoMoreData;
        if (r1 == 0) goto L_0x0051;
    L_0x0016:
        r1 = r0.mEnableFooterFollowWhenNoMoreData;
        if (r1 == 0) goto L_0x0051;
    L_0x001a:
        r1 = r0.mEnableLoadMore;
        r0 = r0.isEnableRefreshOrLoadMore(r1);
        if (r0 == 0) goto L_0x0051;
    L_0x0022:
        r0 = r11.this$0;
        r1 = r0.mState;
        r2 = com.scwang.smartrefresh.layout.constant.RefreshState.Loading;
        if (r1 == r2) goto L_0x003a;
    L_0x002a:
        r1 = r0.mFooterNoMoreData;
        if (r1 == 0) goto L_0x0043;
    L_0x002e:
        r1 = r0.mEnableFooterFollowWhenNoMoreData;
        if (r1 == 0) goto L_0x0043;
    L_0x0032:
        r1 = r0.mEnableLoadMore;
        r0 = r0.isEnableRefreshOrLoadMore(r1);
        if (r0 == 0) goto L_0x0043;
    L_0x003a:
        r0 = r11.this$0;
        r1 = r0.mSpinner;
        r0 = r0.mFooterHeight;
        r0 = -r0;
        if (r1 < r0) goto L_0x0051;
    L_0x0043:
        r0 = r11.this$0;
        r1 = r0.mState;
        r2 = com.scwang.smartrefresh.layout.constant.RefreshState.Refreshing;
        if (r1 != r2) goto L_0x00ad;
    L_0x004b:
        r1 = r0.mSpinner;
        r0 = r0.mHeaderHeight;
        if (r1 <= r0) goto L_0x00ad;
    L_0x0051:
        r0 = 0;
        r1 = r11.this$0;
        r1 = r1.mSpinner;
        r2 = r11.mVelocity;
        r0 = r1;
        r4 = 0;
    L_0x005a:
        r5 = r1 * r0;
        if (r5 <= 0) goto L_0x00ad;
    L_0x005e:
        r5 = (double) r2;
        r2 = r11.mDamping;
        r7 = (double) r2;
        r4 = r4 + 1;
        r2 = r11.mFrameDelay;
        r2 = r2 * r4;
        r2 = (float) r2;
        r9 = 1092616192; // 0x41200000 float:10.0 double:5.398241246E-315;
        r2 = r2 / r9;
        r9 = (double) r2;
        r7 = java.lang.Math.pow(r7, r9);
        java.lang.Double.isNaN(r5);
        r5 = r5 * r7;
        r2 = (float) r5;
        r5 = r11.mFrameDelay;
        r5 = (float) r5;
        r6 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r5 = r5 * r6;
        r7 = 1148846080; // 0x447a0000 float:1000.0 double:5.676053805E-315;
        r5 = r5 / r7;
        r5 = r5 * r2;
        r7 = java.lang.Math.abs(r5);
        r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1));
        if (r6 >= 0) goto L_0x00a9;
    L_0x008b:
        r1 = r11.this$0;
        r2 = r1.mState;
        r4 = r2.isOpening;
        if (r4 == 0) goto L_0x00a8;
    L_0x0093:
        r4 = com.scwang.smartrefresh.layout.constant.RefreshState.Refreshing;
        if (r2 != r4) goto L_0x009b;
    L_0x0097:
        r1 = r1.mHeaderHeight;
        if (r0 > r1) goto L_0x00a8;
    L_0x009b:
        r1 = r11.this$0;
        r2 = r1.mState;
        r4 = com.scwang.smartrefresh.layout.constant.RefreshState.Refreshing;
        if (r2 == r4) goto L_0x00ad;
    L_0x00a3:
        r1 = r1.mFooterHeight;
        r1 = -r1;
        if (r0 >= r1) goto L_0x00ad;
    L_0x00a8:
        return r3;
    L_0x00a9:
        r0 = (float) r0;
        r0 = r0 + r5;
        r0 = (int) r0;
        goto L_0x005a;
    L_0x00ad:
        r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
        r11.mStartTime = r0;
        r0 = r11.this$0;
        r1 = r11.mFrameDelay;
        r1 = (long) r1;
        r0.postDelayed(r11, r1);
        return r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout$FlingRunnable.start():java.lang.Runnable");
    }

    public void run() {
        SmartRefreshLayout smartRefreshLayout = this.this$0;
        if (smartRefreshLayout.animationRunnable == this && !smartRefreshLayout.mState.isFinishing) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = currentAnimationTimeMillis - this.mLastTime;
            double d = (double) this.mVelocity;
            double pow = Math.pow((double) this.mDamping, (double) (((float) (currentAnimationTimeMillis - this.mStartTime)) / (1000.0f / ((float) this.mFrameDelay))));
            Double.isNaN(d);
            this.mVelocity = (float) (d * pow);
            float f = this.mVelocity * ((((float) j) * 1.0f) / 1000.0f);
            if (Math.abs(f) > 1.0f) {
                this.mLastTime = currentAnimationTimeMillis;
                this.mOffset = (int) (((float) this.mOffset) + f);
                smartRefreshLayout = this.this$0;
                int i = smartRefreshLayout.mSpinner;
                int i2 = this.mOffset;
                if (i * i2 > 0) {
                    smartRefreshLayout.mKernel.moveSpinner(i2, true);
                    this.this$0.postDelayed(this, (long) this.mFrameDelay);
                    return;
                }
                smartRefreshLayout.animationRunnable = null;
                smartRefreshLayout.mKernel.moveSpinner(0, true);
                SmartUtil.fling(this.this$0.mRefreshContent.getScrollableView(), (int) (-this.mVelocity));
                smartRefreshLayout = this.this$0;
                if (smartRefreshLayout.mFooterLocked && f > 0.0f) {
                    smartRefreshLayout.mFooterLocked = false;
                    return;
                }
                return;
            }
            this.this$0.animationRunnable = null;
        }
    }
}
