package com.scwang.smartrefresh.layout;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.MotionEvent;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshInternal;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.listener.OnMultiPurposeListener;

class SmartRefreshLayout$6 implements Runnable {
    final /* synthetic */ SmartRefreshLayout this$0;
    final /* synthetic */ Boolean val$noMoreData;
    final /* synthetic */ boolean val$success;

    SmartRefreshLayout$6(SmartRefreshLayout smartRefreshLayout, Boolean bool, boolean z) {
        this.this$0 = smartRefreshLayout;
        this.val$noMoreData = bool;
        this.val$success = z;
    }

    public void run() {
        SmartRefreshLayout smartRefreshLayout = this.this$0;
        AnimatorUpdateListener animatorUpdateListener = null;
        if (smartRefreshLayout.mState != RefreshState.Refreshing || smartRefreshLayout.mRefreshHeader == null || smartRefreshLayout.mRefreshContent == null) {
            smartRefreshLayout = this.this$0;
            if (smartRefreshLayout.mState == RefreshState.None && smartRefreshLayout.mViceState == RefreshState.Refreshing) {
                smartRefreshLayout.mViceState = RefreshState.None;
                return;
            }
            smartRefreshLayout = this.this$0;
            if (smartRefreshLayout.reboundAnimator != null) {
                RefreshState refreshState = smartRefreshLayout.mState;
                if (!refreshState.isHeader) {
                    return;
                }
                if (refreshState.isDragging || refreshState == RefreshState.RefreshReleased) {
                    smartRefreshLayout = this.this$0;
                    ValueAnimator valueAnimator = smartRefreshLayout.reboundAnimator;
                    smartRefreshLayout.reboundAnimator = null;
                    valueAnimator.cancel();
                    this.this$0.mKernel.setState(RefreshState.None);
                    return;
                }
                return;
            }
            return;
        }
        Boolean bool = this.val$noMoreData;
        if (bool != null) {
            smartRefreshLayout.setNoMoreData(bool == Boolean.TRUE);
        }
        this.this$0.notifyStateChanged(RefreshState.RefreshFinish);
        RefreshLayout refreshLayout = this.this$0;
        int onFinish = refreshLayout.mRefreshHeader.onFinish(refreshLayout, this.val$success);
        SmartRefreshLayout smartRefreshLayout2 = this.this$0;
        OnMultiPurposeListener onMultiPurposeListener = smartRefreshLayout2.mOnMultiPurposeListener;
        if (onMultiPurposeListener != null) {
            RefreshInternal refreshInternal = smartRefreshLayout2.mRefreshHeader;
            if (refreshInternal instanceof RefreshHeader) {
                onMultiPurposeListener.onHeaderFinish((RefreshHeader) refreshInternal, this.val$success);
            }
        }
        if (onFinish < Integer.MAX_VALUE) {
            smartRefreshLayout2 = this.this$0;
            if (smartRefreshLayout2.mIsBeingDragged || smartRefreshLayout2.mNestedInProgress) {
                long currentTimeMillis = System.currentTimeMillis();
                smartRefreshLayout2 = this.this$0;
                if (smartRefreshLayout2.mIsBeingDragged) {
                    float f = smartRefreshLayout2.mLastTouchY;
                    smartRefreshLayout2.mTouchY = f;
                    smartRefreshLayout2.mTouchSpinner = 0;
                    smartRefreshLayout2.mIsBeingDragged = false;
                    long j = currentTimeMillis;
                    SmartRefreshLayout.access$001(smartRefreshLayout2, MotionEvent.obtain(currentTimeMillis, j, 0, smartRefreshLayout2.mLastTouchX, (f + ((float) smartRefreshLayout2.mSpinner)) - ((float) (smartRefreshLayout2.mTouchSlop * 2)), 0));
                    smartRefreshLayout2 = this.this$0;
                    SmartRefreshLayout.access$101(smartRefreshLayout2, MotionEvent.obtain(currentTimeMillis, j, 2, smartRefreshLayout2.mLastTouchX, smartRefreshLayout2.mLastTouchY + ((float) smartRefreshLayout2.mSpinner), 0));
                }
                smartRefreshLayout2 = this.this$0;
                if (smartRefreshLayout2.mNestedInProgress) {
                    smartRefreshLayout2.mTotalUnconsumed = 0;
                    SmartRefreshLayout.access$201(smartRefreshLayout2, MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout2.mLastTouchX, smartRefreshLayout2.mLastTouchY, 0));
                    smartRefreshLayout2 = this.this$0;
                    smartRefreshLayout2.mNestedInProgress = false;
                    smartRefreshLayout2.mTouchSpinner = 0;
                }
            }
            smartRefreshLayout2 = this.this$0;
            int i = smartRefreshLayout2.mSpinner;
            if (i > 0) {
                ValueAnimator animSpinner = smartRefreshLayout2.animSpinner(0, onFinish, smartRefreshLayout2.mReboundInterpolator, smartRefreshLayout2.mReboundDuration);
                smartRefreshLayout2 = this.this$0;
                if (smartRefreshLayout2.mEnableScrollContentWhenRefreshed) {
                    animatorUpdateListener = smartRefreshLayout2.mRefreshContent.scrollContentWhenFinished(smartRefreshLayout2.mSpinner);
                }
                if (animSpinner != null && animatorUpdateListener != null) {
                    animSpinner.addUpdateListener(animatorUpdateListener);
                }
            } else if (i < 0) {
                smartRefreshLayout2.animSpinner(0, onFinish, smartRefreshLayout2.mReboundInterpolator, smartRefreshLayout2.mReboundDuration);
            } else {
                smartRefreshLayout2.mKernel.moveSpinner(0, false);
                this.this$0.mKernel.setState(RefreshState.None);
            }
        }
    }
}
