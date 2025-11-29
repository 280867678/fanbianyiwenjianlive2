package com.scwang.smartrefresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.MotionEvent;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.api.RefreshInternal;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.listener.OnMultiPurposeListener;

class SmartRefreshLayout$7 implements Runnable {
    final /* synthetic */ SmartRefreshLayout this$0;
    final /* synthetic */ boolean val$noMoreData;
    final /* synthetic */ boolean val$success;

    SmartRefreshLayout$7(SmartRefreshLayout smartRefreshLayout, boolean z, boolean z2) {
        this.this$0 = smartRefreshLayout;
        this.val$success = z;
        this.val$noMoreData = z2;
    }

    public void run() {
        SmartRefreshLayout smartRefreshLayout = this.this$0;
        boolean z = true;
        if (smartRefreshLayout.mState != RefreshState.Loading || smartRefreshLayout.mRefreshFooter == null || smartRefreshLayout.mRefreshContent == null) {
            smartRefreshLayout = this.this$0;
            if (smartRefreshLayout.mState == RefreshState.None && smartRefreshLayout.mViceState == RefreshState.Loading) {
                smartRefreshLayout.mViceState = RefreshState.None;
            } else {
                smartRefreshLayout = this.this$0;
                if (smartRefreshLayout.reboundAnimator != null) {
                    RefreshState refreshState = smartRefreshLayout.mState;
                    if (refreshState.isDragging || refreshState == RefreshState.LoadReleased) {
                        smartRefreshLayout = this.this$0;
                        if (smartRefreshLayout.mState.isFooter) {
                            ValueAnimator valueAnimator = smartRefreshLayout.reboundAnimator;
                            smartRefreshLayout.reboundAnimator = null;
                            valueAnimator.cancel();
                            this.this$0.mKernel.setState(RefreshState.None);
                        }
                    }
                }
            }
            if (this.val$noMoreData) {
                this.this$0.setNoMoreData(true);
                return;
            }
            return;
        }
        smartRefreshLayout.notifyStateChanged(RefreshState.LoadFinish);
        RefreshLayout refreshLayout = this.this$0;
        int onFinish = refreshLayout.mRefreshFooter.onFinish(refreshLayout, this.val$success);
        SmartRefreshLayout smartRefreshLayout2 = this.this$0;
        OnMultiPurposeListener onMultiPurposeListener = smartRefreshLayout2.mOnMultiPurposeListener;
        if (onMultiPurposeListener != null) {
            RefreshInternal refreshInternal = smartRefreshLayout2.mRefreshFooter;
            if (refreshInternal instanceof RefreshFooter) {
                onMultiPurposeListener.onFooterFinish((RefreshFooter) refreshInternal, this.val$success);
            }
        }
        if (onFinish < Integer.MAX_VALUE) {
            int i;
            final int max;
            SmartRefreshLayout smartRefreshLayout3;
            long currentTimeMillis;
            int i2;
            SmartRefreshLayout smartRefreshLayout4;
            float f;
            long j;
            if (this.val$noMoreData) {
                smartRefreshLayout2 = this.this$0;
                if (smartRefreshLayout2.mEnableFooterFollowWhenNoMoreData && smartRefreshLayout2.mSpinner < 0 && smartRefreshLayout2.mRefreshContent.canLoadMore()) {
                    smartRefreshLayout2 = this.this$0;
                    i = smartRefreshLayout2.mSpinner;
                    max = i - (z ? Math.max(i, -smartRefreshLayout2.mFooterHeight) : 0);
                    smartRefreshLayout3 = this.this$0;
                    if (smartRefreshLayout3.mIsBeingDragged || smartRefreshLayout3.mNestedInProgress) {
                        currentTimeMillis = System.currentTimeMillis();
                        smartRefreshLayout3 = this.this$0;
                        if (smartRefreshLayout3.mIsBeingDragged) {
                            smartRefreshLayout3.mTouchY = smartRefreshLayout3.mLastTouchY;
                            smartRefreshLayout3.mTouchSpinner = smartRefreshLayout3.mSpinner - max;
                            smartRefreshLayout3.mIsBeingDragged = false;
                            i2 = smartRefreshLayout3.mEnableFooterTranslationContent ? max : 0;
                            smartRefreshLayout4 = this.this$0;
                            f = (float) i2;
                            j = currentTimeMillis;
                            SmartRefreshLayout.access$301(smartRefreshLayout4, MotionEvent.obtain(currentTimeMillis, j, 0, smartRefreshLayout4.mLastTouchX, (smartRefreshLayout4.mLastTouchY + f) + ((float) (smartRefreshLayout4.mTouchSlop * 2)), 0));
                            smartRefreshLayout4 = this.this$0;
                            SmartRefreshLayout.access$401(smartRefreshLayout4, MotionEvent.obtain(currentTimeMillis, j, 2, smartRefreshLayout4.mLastTouchX, smartRefreshLayout4.mLastTouchY + f, 0));
                        }
                        smartRefreshLayout3 = this.this$0;
                        if (smartRefreshLayout3.mNestedInProgress) {
                            smartRefreshLayout3.mTotalUnconsumed = 0;
                            SmartRefreshLayout.access$501(smartRefreshLayout3, MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout3.mLastTouchX, smartRefreshLayout3.mLastTouchY, 0));
                            smartRefreshLayout3 = this.this$0;
                            smartRefreshLayout3.mNestedInProgress = false;
                            smartRefreshLayout3.mTouchSpinner = 0;
                        }
                    }
                    this.this$0.postDelayed(new Runnable() {
                        public void run() {
                            ValueAnimator animSpinner;
                            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout$7.this.this$0;
                            AnimatorUpdateListener scrollContentWhenFinished = (!smartRefreshLayout.mEnableScrollContentWhenLoaded || max >= 0) ? null : smartRefreshLayout.mRefreshContent.scrollContentWhenFinished(smartRefreshLayout.mSpinner);
                            if (scrollContentWhenFinished != null) {
                                scrollContentWhenFinished.onAnimationUpdate(ValueAnimator.ofInt(new int[]{0, 0}));
                            }
                            Object anonymousClass1 = new AnimatorListenerAdapter() {
                                public void onAnimationEnd(Animator animator) {
                                    animator = SmartRefreshLayout$7.this;
                                    SmartRefreshLayout smartRefreshLayout = animator.this$0;
                                    smartRefreshLayout.mFooterLocked = false;
                                    if (animator.val$noMoreData != null) {
                                        smartRefreshLayout.setNoMoreData(true);
                                    }
                                    animator = SmartRefreshLayout$7.this.this$0;
                                    if (animator.mState == RefreshState.LoadFinish) {
                                        animator.notifyStateChanged(RefreshState.None);
                                    }
                                }
                            };
                            SmartRefreshLayout$7 smartRefreshLayout$7 = SmartRefreshLayout$7.this;
                            SmartRefreshLayout smartRefreshLayout2 = smartRefreshLayout$7.this$0;
                            int i = smartRefreshLayout2.mSpinner;
                            if (i > 0) {
                                animSpinner = smartRefreshLayout2.mKernel.animSpinner(0);
                            } else {
                                if (scrollContentWhenFinished == null) {
                                    if (i != 0) {
                                        if (smartRefreshLayout$7.val$noMoreData && smartRefreshLayout2.mEnableFooterFollowWhenNoMoreData) {
                                            int i2 = smartRefreshLayout2.mFooterHeight;
                                            if (i >= (-i2)) {
                                                smartRefreshLayout2.notifyStateChanged(RefreshState.None);
                                                animSpinner = null;
                                            } else {
                                                animSpinner = smartRefreshLayout2.mKernel.animSpinner(-i2);
                                            }
                                        } else {
                                            animSpinner = SmartRefreshLayout$7.this.this$0.mKernel.animSpinner(0);
                                        }
                                    }
                                }
                                animSpinner = SmartRefreshLayout$7.this.this$0.reboundAnimator;
                                if (animSpinner != null) {
                                    animSpinner.cancel();
                                    SmartRefreshLayout$7.this.this$0.reboundAnimator = null;
                                }
                                SmartRefreshLayout$7.this.this$0.mKernel.moveSpinner(0, false);
                                SmartRefreshLayout$7.this.this$0.mKernel.setState(RefreshState.None);
                                animSpinner = null;
                            }
                            if (animSpinner != null) {
                                animSpinner.addListener(anonymousClass1);
                            } else {
                                anonymousClass1.onAnimationEnd(null);
                            }
                        }
                    }, this.this$0.mSpinner >= 0 ? (long) onFinish : 0);
                }
            }
            z = false;
            smartRefreshLayout2 = this.this$0;
            i = smartRefreshLayout2.mSpinner;
            if (z) {
            }
            max = i - (z ? Math.max(i, -smartRefreshLayout2.mFooterHeight) : 0);
            smartRefreshLayout3 = this.this$0;
            currentTimeMillis = System.currentTimeMillis();
            smartRefreshLayout3 = this.this$0;
            if (smartRefreshLayout3.mIsBeingDragged) {
                smartRefreshLayout3.mTouchY = smartRefreshLayout3.mLastTouchY;
                smartRefreshLayout3.mTouchSpinner = smartRefreshLayout3.mSpinner - max;
                smartRefreshLayout3.mIsBeingDragged = false;
                if (smartRefreshLayout3.mEnableFooterTranslationContent) {
                }
                smartRefreshLayout4 = this.this$0;
                f = (float) i2;
                j = currentTimeMillis;
                SmartRefreshLayout.access$301(smartRefreshLayout4, MotionEvent.obtain(currentTimeMillis, j, 0, smartRefreshLayout4.mLastTouchX, (smartRefreshLayout4.mLastTouchY + f) + ((float) (smartRefreshLayout4.mTouchSlop * 2)), 0));
                smartRefreshLayout4 = this.this$0;
                SmartRefreshLayout.access$401(smartRefreshLayout4, MotionEvent.obtain(currentTimeMillis, j, 2, smartRefreshLayout4.mLastTouchX, smartRefreshLayout4.mLastTouchY + f, 0));
            }
            smartRefreshLayout3 = this.this$0;
            if (smartRefreshLayout3.mNestedInProgress) {
                smartRefreshLayout3.mTotalUnconsumed = 0;
                SmartRefreshLayout.access$501(smartRefreshLayout3, MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout3.mLastTouchX, smartRefreshLayout3.mLastTouchY, 0));
                smartRefreshLayout3 = this.this$0;
                smartRefreshLayout3.mNestedInProgress = false;
                smartRefreshLayout3.mTouchSpinner = 0;
            }
            if (this.this$0.mSpinner >= 0) {
            }
            this.this$0.postDelayed(/* anonymous class already generated */, this.this$0.mSpinner >= 0 ? (long) onFinish : 0);
        }
    }
}
