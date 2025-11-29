package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build.VERSION;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.DefaultRefreshFooterCreator;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.DefaultRefreshHeaderCreator;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.DefaultRefreshInitializer;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshContent;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshFooter;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.ScrollBoundaryDecider;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.DimensionStatus;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.footer.BallPulseFooter;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.BezierRadarHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.impl.RefreshContentWrapper;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.impl.RefreshFooterWrapper;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.impl.RefreshHeaderWrapper;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnMultiPurposeListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

@SuppressLint({"RestrictedApi"})
public class SmartRefreshLayout extends ViewGroup implements RefreshLayout, NestedScrollingParent {
    protected static MarginLayoutParams sDefaultMarginLP = new MarginLayoutParams(-1, -1);
    protected static DefaultRefreshFooterCreator sFooterCreator;
    protected static DefaultRefreshHeaderCreator sHeaderCreator;
    protected static DefaultRefreshInitializer sRefreshInitializer;
    protected Runnable animationRunnable;
    protected boolean mAttachedToWindow;
    protected int mCurrentVelocity;
    protected boolean mDisableContentWhenLoading;
    protected boolean mDisableContentWhenRefresh;
    protected char mDragDirection;
    protected float mDragRate;
    protected boolean mEnableAutoLoadMore;
    protected boolean mEnableClipFooterWhenFixedBehind;
    protected boolean mEnableClipHeaderWhenFixedBehind;
    protected boolean mEnableDisallowIntercept;
    protected boolean mEnableFooterFollowWhenNoMoreData;
    protected boolean mEnableFooterTranslationContent;
    protected boolean mEnableHeaderTranslationContent;
    protected boolean mEnableLoadMore;
    protected boolean mEnableLoadMoreWhenContentNotFull;
    protected boolean mEnableNestedScrolling;
    protected boolean mEnableOverScrollBounce;
    protected boolean mEnableOverScrollDrag;
    protected boolean mEnablePreviewInEditMode;
    protected boolean mEnablePureScrollMode;
    protected boolean mEnableRefresh;
    protected boolean mEnableScrollContentWhenLoaded;
    protected boolean mEnableScrollContentWhenRefreshed;
    protected MotionEvent mFalsifyEvent;
    protected int mFixedFooterViewId;
    protected int mFixedHeaderViewId;
    protected float mFloorBottomDragLayoutRate;
    protected int mFloorDuration;
    protected float mFloorOpenLayoutRate;
    protected int mFooterBackgroundColor;
    protected int mFooterHeight;
    protected DimensionStatus mFooterHeightStatus;
    protected int mFooterInsetStart;
    protected boolean mFooterLocked;
    protected float mFooterMaxDragRate;
    protected boolean mFooterNeedTouchEventWhenLoading;
    protected boolean mFooterNoMoreData;
    protected boolean mFooterNoMoreDataEffective;
    protected int mFooterTranslationViewId;
    protected float mFooterTriggerRate;
    protected Handler mHandler;
    protected int mHeaderBackgroundColor;
    protected int mHeaderHeight;
    protected DimensionStatus mHeaderHeightStatus;
    protected int mHeaderInsetStart;
    protected float mHeaderMaxDragRate;
    protected boolean mHeaderNeedTouchEventWhenRefreshing;
    protected int mHeaderTranslationViewId;
    protected float mHeaderTriggerRate;
    protected boolean mIsBeingDragged;
    protected RefreshKernel mKernel;
    protected long mLastOpenTime;
    protected int mLastSpinner;
    protected float mLastTouchX;
    protected float mLastTouchY;
    protected OnLoadMoreListener mLoadMoreListener;
    protected boolean mManualFooterTranslationContent;
    protected boolean mManualHeaderTranslationContent;
    protected boolean mManualLoadMore;
    protected int mMaximumVelocity;
    protected int mMinimumVelocity;
    protected NestedScrollingChildHelper mNestedChild;
    protected boolean mNestedInProgress;
    protected NestedScrollingParentHelper mNestedParent;
    protected OnMultiPurposeListener mOnMultiPurposeListener;
    protected Paint mPaint;
    protected int[] mParentOffsetInWindow;
    protected int[] mPrimaryColors;
    protected int mReboundDuration;
    protected Interpolator mReboundInterpolator;
    protected RefreshContent mRefreshContent;
    protected RefreshInternal mRefreshFooter;
    protected RefreshInternal mRefreshHeader;
    protected OnRefreshListener mRefreshListener;
    protected int mScreenHeightPixels;
    protected ScrollBoundaryDecider mScrollBoundaryDecider;
    protected Scroller mScroller;
    protected int mSpinner;
    protected RefreshState mState;
    protected boolean mSuperDispatchTouchEvent;
    protected int mTotalUnconsumed;
    protected int mTouchSlop;
    protected int mTouchSpinner;
    protected float mTouchX;
    protected float mTouchY;
    protected VelocityTracker mVelocityTracker;
    protected boolean mVerticalPermit;
    protected RefreshState mViceState;
    protected ValueAnimator reboundAnimator;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout$10 */
    static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.None;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownToRefresh;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullUpToLoad;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownCanceled;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullUpCanceled;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.ReleaseToRefresh;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.ReleaseToLoad;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.ReleaseToTwoLevel;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0062 }
            r2 = 8;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0062 }
        L_0x0062:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.RefreshReleased;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x006e }
            r2 = 9;	 Catch:{ NoSuchFieldError -> 0x006e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x006e }
        L_0x006e:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.LoadReleased;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x007a }
            r2 = 10;	 Catch:{ NoSuchFieldError -> 0x007a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x007a }
        L_0x007a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0086 }
            r2 = 11;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0086 }
        L_0x0086:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Loading;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0092 }
            r2 = 12;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0092 }
        L_0x0092:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.10.<clinit>():void");
        }
    }

    protected class BounceRunnable implements Runnable {
        int mFrame = 0;
        int mFrameDelay = 10;
        long mLastTime;
        float mOffset = 0.0f;
        int mSmoothDistance;
        float mVelocity;

        BounceRunnable(float f, int i) {
            this.mVelocity = f;
            this.mSmoothDistance = i;
            this.mLastTime = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.mHandler.postDelayed(this, (long) this.mFrameDelay);
            if (f > 0.0f) {
                SmartRefreshLayout.this.mKernel.setState(RefreshState.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.mKernel.setState(RefreshState.PullUpToLoad);
            }
        }

        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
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
                    SmartRefreshLayout.this.moveSpinnerInfinitely(this.mOffset);
                    SmartRefreshLayout.this.mHandler.postDelayed(this, (long) this.mFrameDelay);
                    return;
                }
                smartRefreshLayout = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout.mViceState;
                if (refreshState.isDragging && refreshState.isHeader) {
                    smartRefreshLayout.mKernel.setState(RefreshState.PullDownCanceled);
                } else {
                    smartRefreshLayout = SmartRefreshLayout.this;
                    refreshState = smartRefreshLayout.mViceState;
                    if (refreshState.isDragging && refreshState.isFooter) {
                        smartRefreshLayout.mKernel.setState(RefreshState.PullUpCanceled);
                    }
                }
                smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.animationRunnable = null;
                if (Math.abs(smartRefreshLayout.mSpinner) >= Math.abs(this.mSmoothDistance)) {
                    int min = Math.min(Math.max((int) SmartUtil.px2dp(Math.abs(SmartRefreshLayout.this.mSpinner - this.mSmoothDistance)), 30), 100) * 10;
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.animSpinner(this.mSmoothDistance, 0, smartRefreshLayout2.mReboundInterpolator, min);
                }
            }
        }
    }

    protected class FlingRunnable implements Runnable {
        float mDamping = 0.98f;
        int mFrame = 0;
        int mFrameDelay = 10;
        long mLastTime = AnimationUtils.currentAnimationTimeMillis();
        int mOffset;
        long mStartTime = 0;
        float mVelocity;

        FlingRunnable(float f) {
            this.mVelocity = f;
            this.mOffset = SmartRefreshLayout.this.mSpinner;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Runnable start() {
            /*
            r11 = this;
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.this;
            r1 = r0.mState;
            r2 = r1.isFinishing;
            r3 = 0;
            if (r2 == 0) goto L_0x000a;
        L_0x0009:
            return r3;
        L_0x000a:
            r2 = r0.mSpinner;
            if (r2 == 0) goto L_0x00b5;
        L_0x000e:
            r1 = r1.isOpening;
            if (r1 != 0) goto L_0x0026;
        L_0x0012:
            r1 = r0.mFooterNoMoreData;
            if (r1 == 0) goto L_0x0059;
        L_0x0016:
            r1 = r0.mEnableFooterFollowWhenNoMoreData;
            if (r1 == 0) goto L_0x0059;
        L_0x001a:
            r1 = r0.mFooterNoMoreDataEffective;
            if (r1 == 0) goto L_0x0059;
        L_0x001e:
            r1 = r0.mEnableLoadMore;
            r0 = r0.isEnableRefreshOrLoadMore(r1);
            if (r0 == 0) goto L_0x0059;
        L_0x0026:
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.this;
            r1 = r0.mState;
            r2 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Loading;
            if (r1 == r2) goto L_0x0042;
        L_0x002e:
            r1 = r0.mFooterNoMoreData;
            if (r1 == 0) goto L_0x004b;
        L_0x0032:
            r1 = r0.mEnableFooterFollowWhenNoMoreData;
            if (r1 == 0) goto L_0x004b;
        L_0x0036:
            r1 = r0.mFooterNoMoreDataEffective;
            if (r1 == 0) goto L_0x004b;
        L_0x003a:
            r1 = r0.mEnableLoadMore;
            r0 = r0.isEnableRefreshOrLoadMore(r1);
            if (r0 == 0) goto L_0x004b;
        L_0x0042:
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.this;
            r1 = r0.mSpinner;
            r0 = r0.mFooterHeight;
            r0 = -r0;
            if (r1 < r0) goto L_0x0059;
        L_0x004b:
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.this;
            r1 = r0.mState;
            r2 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;
            if (r1 != r2) goto L_0x00b5;
        L_0x0053:
            r1 = r0.mSpinner;
            r0 = r0.mHeaderHeight;
            if (r1 <= r0) goto L_0x00b5;
        L_0x0059:
            r0 = 0;
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.this;
            r1 = r1.mSpinner;
            r2 = r11.mVelocity;
            r0 = r1;
            r4 = 0;
        L_0x0062:
            r5 = r1 * r0;
            if (r5 <= 0) goto L_0x00b5;
        L_0x0066:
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
            if (r6 >= 0) goto L_0x00b1;
        L_0x0093:
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.this;
            r2 = r1.mState;
            r4 = r2.isOpening;
            if (r4 == 0) goto L_0x00b0;
        L_0x009b:
            r4 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;
            if (r2 != r4) goto L_0x00a3;
        L_0x009f:
            r1 = r1.mHeaderHeight;
            if (r0 > r1) goto L_0x00b0;
        L_0x00a3:
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.this;
            r2 = r1.mState;
            r4 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;
            if (r2 == r4) goto L_0x00b5;
        L_0x00ab:
            r1 = r1.mFooterHeight;
            r1 = -r1;
            if (r0 >= r1) goto L_0x00b5;
        L_0x00b0:
            return r3;
        L_0x00b1:
            r0 = (float) r0;
            r0 = r0 + r5;
            r0 = (int) r0;
            goto L_0x0062;
        L_0x00b5:
            r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
            r11.mStartTime = r0;
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.this;
            r0 = r0.mHandler;
            r1 = r11.mFrameDelay;
            r1 = (long) r1;
            r0.postDelayed(r11, r1);
            return r11;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.FlingRunnable.start():java.lang.Runnable");
        }

        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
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
                    smartRefreshLayout = SmartRefreshLayout.this;
                    int i = smartRefreshLayout.mSpinner;
                    int i2 = this.mOffset;
                    if (i * i2 > 0) {
                        smartRefreshLayout.mKernel.moveSpinner(i2, true);
                        SmartRefreshLayout.this.mHandler.postDelayed(this, (long) this.mFrameDelay);
                        return;
                    }
                    smartRefreshLayout.animationRunnable = null;
                    smartRefreshLayout.mKernel.moveSpinner(0, true);
                    SmartUtil.fling(SmartRefreshLayout.this.mRefreshContent.getScrollableView(), (int) (-this.mVelocity));
                    smartRefreshLayout = SmartRefreshLayout.this;
                    if (smartRefreshLayout.mFooterLocked && f > 0.0f) {
                        smartRefreshLayout.mFooterLocked = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.animationRunnable = null;
            }
        }
    }

    public static class LayoutParams extends MarginLayoutParams {
        public int backgroundColor = 0;
        public SpinnerStyle spinnerStyle = 0;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_SmartRefreshLayout_Layout);
            this.backgroundColor = context.getColor(R.styleable.Common_SmartRefreshLayout_Layout_common_layout_srlBackgroundColor, this.backgroundColor);
            if (context.hasValue(R.styleable.Common_SmartRefreshLayout_Layout_common_layout_srlSpinnerStyle) != null) {
                this.spinnerStyle = SpinnerStyle.values[context.getInt(R.styleable.Common_SmartRefreshLayout_Layout_common_layout_srlSpinnerStyle, SpinnerStyle.Translate.ordinal)];
            }
            context.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }
    }

    public class RefreshKernelImpl implements RefreshKernel {
        @NonNull
        public RefreshLayout getRefreshLayout() {
            return SmartRefreshLayout.this;
        }

        @NonNull
        public RefreshContent getRefreshContent() {
            return SmartRefreshLayout.this.mRefreshContent;
        }

        public RefreshKernel setState(@NonNull RefreshState refreshState) {
            RefreshState refreshState2;
            switch (AnonymousClass10.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState.ordinal()]) {
                case 1:
                    refreshState = SmartRefreshLayout.this;
                    refreshState2 = refreshState.mState;
                    RefreshState refreshState3 = RefreshState.None;
                    if (refreshState2 == refreshState3 || refreshState.mSpinner != 0) {
                        if (SmartRefreshLayout.this.mSpinner != null) {
                            animSpinner(null);
                            break;
                        }
                    }
                    refreshState.notifyStateChanged(refreshState3);
                    break;
                    break;
                case 2:
                    refreshState = SmartRefreshLayout.this;
                    if (!refreshState.mState.isOpening && refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableRefresh) != null) {
                        SmartRefreshLayout.this.notifyStateChanged(RefreshState.PullDownToRefresh);
                        break;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                    break;
                    break;
                case 3:
                    refreshState = SmartRefreshLayout.this;
                    if (refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableLoadMore) != null) {
                        refreshState = SmartRefreshLayout.this;
                        refreshState2 = refreshState.mState;
                        if (!(refreshState2.isOpening || refreshState2.isFinishing || (refreshState.mFooterNoMoreData && refreshState.mEnableFooterFollowWhenNoMoreData && refreshState.mFooterNoMoreDataEffective != null))) {
                            SmartRefreshLayout.this.notifyStateChanged(RefreshState.PullUpToLoad);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    break;
                case 4:
                    refreshState = SmartRefreshLayout.this;
                    if (!refreshState.mState.isOpening && refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableRefresh) != null) {
                        SmartRefreshLayout.this.notifyStateChanged(RefreshState.PullDownCanceled);
                        setState(RefreshState.None);
                        break;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                    break;
                case 5:
                    refreshState = SmartRefreshLayout.this;
                    if (refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableLoadMore) != null) {
                        refreshState = SmartRefreshLayout.this;
                        if (!(refreshState.mState.isOpening || (refreshState.mFooterNoMoreData && refreshState.mEnableFooterFollowWhenNoMoreData && refreshState.mFooterNoMoreDataEffective != null))) {
                            SmartRefreshLayout.this.notifyStateChanged(RefreshState.PullUpCanceled);
                            setState(RefreshState.None);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    break;
                case 6:
                    refreshState = SmartRefreshLayout.this;
                    if (!refreshState.mState.isOpening && refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableRefresh) != null) {
                        SmartRefreshLayout.this.notifyStateChanged(RefreshState.ReleaseToRefresh);
                        break;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                    break;
                    break;
                case 7:
                    refreshState = SmartRefreshLayout.this;
                    if (refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableLoadMore) != null) {
                        refreshState = SmartRefreshLayout.this;
                        refreshState2 = refreshState.mState;
                        if (!(refreshState2.isOpening || refreshState2.isFinishing || (refreshState.mFooterNoMoreData && refreshState.mEnableFooterFollowWhenNoMoreData && refreshState.mFooterNoMoreDataEffective != null))) {
                            SmartRefreshLayout.this.notifyStateChanged(RefreshState.ReleaseToLoad);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    break;
                case 8:
                    refreshState = SmartRefreshLayout.this;
                    if (!refreshState.mState.isOpening && refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableRefresh) != null) {
                        SmartRefreshLayout.this.notifyStateChanged(RefreshState.ReleaseToTwoLevel);
                        break;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                    break;
                    break;
                case 9:
                    refreshState = SmartRefreshLayout.this;
                    if (!refreshState.mState.isOpening && refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableRefresh) != null) {
                        SmartRefreshLayout.this.notifyStateChanged(RefreshState.RefreshReleased);
                        break;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                    break;
                    break;
                case 10:
                    refreshState = SmartRefreshLayout.this;
                    if (!refreshState.mState.isOpening && refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableLoadMore) != null) {
                        SmartRefreshLayout.this.notifyStateChanged(RefreshState.LoadReleased);
                        break;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                    break;
                    break;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    break;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    break;
                default:
                    SmartRefreshLayout.this.notifyStateChanged(refreshState);
                    break;
            }
            return null;
        }

        public RefreshKernel startTwoLevel(boolean z) {
            if (z) {
                z = new AnimatorListenerAdapter() {
                    public void onAnimationEnd(Animator animator) {
                        if (animator == null || animator.getDuration() != 0) {
                            SmartRefreshLayout.this.mKernel.setState(RefreshState.TwoLevel);
                        }
                    }
                };
                int measuredHeight = SmartRefreshLayout.this.getMeasuredHeight();
                float f = SmartRefreshLayout.this.mFloorOpenLayoutRate;
                ValueAnimator animSpinner = animSpinner(f > 1.0f ? (int) f : (int) (((float) measuredHeight) * f));
                if (animSpinner != null) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (animSpinner == smartRefreshLayout.reboundAnimator) {
                        animSpinner.setDuration((long) smartRefreshLayout.mFloorDuration);
                        animSpinner.addListener(z);
                    }
                }
                z.onAnimationEnd(null);
            } else if (!animSpinner(false)) {
                SmartRefreshLayout.this.notifyStateChanged(RefreshState.None);
            }
            return this;
        }

        public RefreshKernel finishTwoLevel() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.mState == RefreshState.TwoLevel) {
                smartRefreshLayout.mKernel.setState(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.mSpinner == 0) {
                    moveSpinner(0, false);
                    SmartRefreshLayout.this.notifyStateChanged(RefreshState.None);
                } else {
                    animSpinner(0).setDuration((long) SmartRefreshLayout.this.mFloorDuration);
                }
            }
            return this;
        }

        public RefreshKernel moveSpinner(int i, boolean z) {
            RefreshInternal refreshInternal;
            int i2;
            int i3;
            int max;
            int i4;
            int i5;
            int i6 = i;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.mSpinner == i6) {
                refreshInternal = smartRefreshLayout.mRefreshHeader;
                if (refreshInternal == null || !refreshInternal.isSupportHorizontalDrag()) {
                    refreshInternal = SmartRefreshLayout.this.mRefreshFooter;
                    if (refreshInternal == null || !refreshInternal.isSupportHorizontalDrag()) {
                        return r0;
                    }
                }
            }
            View view = SmartRefreshLayout.this;
            int i7 = view.mSpinner;
            view.mSpinner = i6;
            if (z) {
                RefreshState refreshState = view.mViceState;
                if (refreshState.isDragging || refreshState.isOpening) {
                    smartRefreshLayout = SmartRefreshLayout.this;
                    i2 = smartRefreshLayout.mSpinner;
                    if (((float) i2) > ((float) smartRefreshLayout.mHeaderHeight) * smartRefreshLayout.mHeaderTriggerRate) {
                        if (smartRefreshLayout.mState != RefreshState.ReleaseToTwoLevel) {
                            smartRefreshLayout.mKernel.setState(RefreshState.ReleaseToRefresh);
                        }
                    } else if (((float) (-i2)) <= ((float) smartRefreshLayout.mFooterHeight) * smartRefreshLayout.mFooterTriggerRate || smartRefreshLayout.mFooterNoMoreData) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        if (smartRefreshLayout.mSpinner >= 0 || smartRefreshLayout.mFooterNoMoreData) {
                            smartRefreshLayout = SmartRefreshLayout.this;
                            if (smartRefreshLayout.mSpinner > 0) {
                                smartRefreshLayout.mKernel.setState(RefreshState.PullDownToRefresh);
                            }
                        } else {
                            smartRefreshLayout.mKernel.setState(RefreshState.PullUpToLoad);
                        }
                    } else {
                        smartRefreshLayout.mKernel.setState(RefreshState.ReleaseToLoad);
                    }
                }
            }
            smartRefreshLayout = SmartRefreshLayout.this;
            int i8 = 1;
            if (smartRefreshLayout.mRefreshContent != null) {
                RefreshInternal refreshInternal2;
                Object obj;
                SmartRefreshLayout smartRefreshLayout2;
                RefreshInternal refreshInternal3;
                SmartRefreshLayout smartRefreshLayout3;
                RefreshInternal refreshInternal4;
                Object obj2;
                if (i6 >= 0) {
                    refreshInternal2 = smartRefreshLayout.mRefreshHeader;
                    if (refreshInternal2 != null) {
                        if (smartRefreshLayout.isEnableTranslationContent(smartRefreshLayout.mEnableHeaderTranslationContent, refreshInternal2)) {
                            i3 = i6;
                        } else if (i7 < 0) {
                            i3 = 0;
                        }
                        obj = 1;
                        if (i6 <= 0) {
                            smartRefreshLayout2 = SmartRefreshLayout.this;
                            refreshInternal3 = smartRefreshLayout2.mRefreshFooter;
                            if (refreshInternal3 != null) {
                                if (smartRefreshLayout2.isEnableTranslationContent(smartRefreshLayout2.mEnableFooterTranslationContent, refreshInternal3)) {
                                    i3 = i6;
                                } else if (i7 > 0) {
                                    i3 = 0;
                                }
                                obj = 1;
                            }
                        }
                        if (obj != null) {
                            smartRefreshLayout3 = SmartRefreshLayout.this;
                            smartRefreshLayout3.mRefreshContent.moveSpinner(i3, smartRefreshLayout3.mHeaderTranslationViewId, smartRefreshLayout3.mFooterTranslationViewId);
                            smartRefreshLayout3 = SmartRefreshLayout.this;
                            if (smartRefreshLayout3.mFooterNoMoreData && smartRefreshLayout3.mFooterNoMoreDataEffective && smartRefreshLayout3.mEnableFooterFollowWhenNoMoreData) {
                                refreshInternal2 = smartRefreshLayout3.mRefreshFooter;
                                if ((refreshInternal2 instanceof RefreshFooter) && refreshInternal2.getSpinnerStyle() == SpinnerStyle.Translate) {
                                    smartRefreshLayout3 = SmartRefreshLayout.this;
                                    if (smartRefreshLayout3.isEnableRefreshOrLoadMore(smartRefreshLayout3.mEnableLoadMore)) {
                                        SmartRefreshLayout.this.mRefreshFooter.getView().setTranslationY((float) Math.max(0, i3));
                                    }
                                }
                            }
                            smartRefreshLayout3 = SmartRefreshLayout.this;
                            if (smartRefreshLayout3.mEnableClipHeaderWhenFixedBehind) {
                                refreshInternal2 = smartRefreshLayout3.mRefreshHeader;
                                if (refreshInternal2 != null && refreshInternal2.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                                    obj = 1;
                                    if (obj == null) {
                                        if (SmartRefreshLayout.this.mHeaderBackgroundColor == 0) {
                                            obj = null;
                                            smartRefreshLayout2 = SmartRefreshLayout.this;
                                            if (smartRefreshLayout2.mEnableClipFooterWhenFixedBehind) {
                                                refreshInternal4 = smartRefreshLayout2.mRefreshFooter;
                                                if (refreshInternal4 != null && refreshInternal4.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                                                    obj2 = 1;
                                                    if (obj2 == null) {
                                                        if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                                            obj2 = null;
                                                            if ((obj != null && (i3 >= 0 || i7 > 0)) || (r4 != null && (i3 <= 0 || i7 < 0))) {
                                                                view.invalidate();
                                                            }
                                                        }
                                                    }
                                                    obj2 = 1;
                                                    view.invalidate();
                                                }
                                            }
                                            obj2 = null;
                                            if (obj2 == null) {
                                                if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                                    obj2 = null;
                                                    view.invalidate();
                                                }
                                            }
                                            obj2 = 1;
                                            view.invalidate();
                                        }
                                    }
                                    obj = 1;
                                    smartRefreshLayout2 = SmartRefreshLayout.this;
                                    if (smartRefreshLayout2.mEnableClipFooterWhenFixedBehind) {
                                        refreshInternal4 = smartRefreshLayout2.mRefreshFooter;
                                        obj2 = 1;
                                        if (obj2 == null) {
                                            if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                                obj2 = null;
                                                view.invalidate();
                                            }
                                        }
                                        obj2 = 1;
                                        view.invalidate();
                                    }
                                    obj2 = null;
                                    if (obj2 == null) {
                                        if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                            obj2 = null;
                                            view.invalidate();
                                        }
                                    }
                                    obj2 = 1;
                                    view.invalidate();
                                }
                            }
                            obj = null;
                            if (obj == null) {
                                if (SmartRefreshLayout.this.mHeaderBackgroundColor == 0) {
                                    obj = null;
                                    smartRefreshLayout2 = SmartRefreshLayout.this;
                                    if (smartRefreshLayout2.mEnableClipFooterWhenFixedBehind) {
                                        refreshInternal4 = smartRefreshLayout2.mRefreshFooter;
                                        obj2 = 1;
                                        if (obj2 == null) {
                                            if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                                obj2 = null;
                                                view.invalidate();
                                            }
                                        }
                                        obj2 = 1;
                                        view.invalidate();
                                    }
                                    obj2 = null;
                                    if (obj2 == null) {
                                        if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                            obj2 = null;
                                            view.invalidate();
                                        }
                                    }
                                    obj2 = 1;
                                    view.invalidate();
                                }
                            }
                            obj = 1;
                            smartRefreshLayout2 = SmartRefreshLayout.this;
                            if (smartRefreshLayout2.mEnableClipFooterWhenFixedBehind) {
                                refreshInternal4 = smartRefreshLayout2.mRefreshFooter;
                                obj2 = 1;
                                if (obj2 == null) {
                                    if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                        obj2 = null;
                                        view.invalidate();
                                    }
                                }
                                obj2 = 1;
                                view.invalidate();
                            }
                            obj2 = null;
                            if (obj2 == null) {
                                if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                    obj2 = null;
                                    view.invalidate();
                                }
                            }
                            obj2 = 1;
                            view.invalidate();
                        }
                    }
                }
                i3 = 0;
                obj = null;
                if (i6 <= 0) {
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    refreshInternal3 = smartRefreshLayout2.mRefreshFooter;
                    if (refreshInternal3 != null) {
                        if (smartRefreshLayout2.isEnableTranslationContent(smartRefreshLayout2.mEnableFooterTranslationContent, refreshInternal3)) {
                            i3 = i6;
                        } else if (i7 > 0) {
                            i3 = 0;
                        }
                        obj = 1;
                    }
                }
                if (obj != null) {
                    smartRefreshLayout3 = SmartRefreshLayout.this;
                    smartRefreshLayout3.mRefreshContent.moveSpinner(i3, smartRefreshLayout3.mHeaderTranslationViewId, smartRefreshLayout3.mFooterTranslationViewId);
                    smartRefreshLayout3 = SmartRefreshLayout.this;
                    refreshInternal2 = smartRefreshLayout3.mRefreshFooter;
                    smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.isEnableRefreshOrLoadMore(smartRefreshLayout3.mEnableLoadMore)) {
                        SmartRefreshLayout.this.mRefreshFooter.getView().setTranslationY((float) Math.max(0, i3));
                    }
                    smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.mEnableClipHeaderWhenFixedBehind) {
                        refreshInternal2 = smartRefreshLayout3.mRefreshHeader;
                        obj = 1;
                        if (obj == null) {
                            if (SmartRefreshLayout.this.mHeaderBackgroundColor == 0) {
                                obj = null;
                                smartRefreshLayout2 = SmartRefreshLayout.this;
                                if (smartRefreshLayout2.mEnableClipFooterWhenFixedBehind) {
                                    refreshInternal4 = smartRefreshLayout2.mRefreshFooter;
                                    obj2 = 1;
                                    if (obj2 == null) {
                                        if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                            obj2 = null;
                                            view.invalidate();
                                        }
                                    }
                                    obj2 = 1;
                                    view.invalidate();
                                }
                                obj2 = null;
                                if (obj2 == null) {
                                    if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                        obj2 = null;
                                        view.invalidate();
                                    }
                                }
                                obj2 = 1;
                                view.invalidate();
                            }
                        }
                        obj = 1;
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.mEnableClipFooterWhenFixedBehind) {
                            refreshInternal4 = smartRefreshLayout2.mRefreshFooter;
                            obj2 = 1;
                            if (obj2 == null) {
                                if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                    obj2 = null;
                                    view.invalidate();
                                }
                            }
                            obj2 = 1;
                            view.invalidate();
                        }
                        obj2 = null;
                        if (obj2 == null) {
                            if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                obj2 = null;
                                view.invalidate();
                            }
                        }
                        obj2 = 1;
                        view.invalidate();
                    }
                    obj = null;
                    if (obj == null) {
                        if (SmartRefreshLayout.this.mHeaderBackgroundColor == 0) {
                            obj = null;
                            smartRefreshLayout2 = SmartRefreshLayout.this;
                            if (smartRefreshLayout2.mEnableClipFooterWhenFixedBehind) {
                                refreshInternal4 = smartRefreshLayout2.mRefreshFooter;
                                obj2 = 1;
                                if (obj2 == null) {
                                    if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                        obj2 = null;
                                        view.invalidate();
                                    }
                                }
                                obj2 = 1;
                                view.invalidate();
                            }
                            obj2 = null;
                            if (obj2 == null) {
                                if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                    obj2 = null;
                                    view.invalidate();
                                }
                            }
                            obj2 = 1;
                            view.invalidate();
                        }
                    }
                    obj = 1;
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.mEnableClipFooterWhenFixedBehind) {
                        refreshInternal4 = smartRefreshLayout2.mRefreshFooter;
                        obj2 = 1;
                        if (obj2 == null) {
                            if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                                obj2 = null;
                                view.invalidate();
                            }
                        }
                        obj2 = 1;
                        view.invalidate();
                    }
                    obj2 = null;
                    if (obj2 == null) {
                        if (SmartRefreshLayout.this.mFooterBackgroundColor == 0) {
                            obj2 = null;
                            view.invalidate();
                        }
                    }
                    obj2 = 1;
                    view.invalidate();
                }
            }
            if ((i6 >= 0 || i7 > 0) && SmartRefreshLayout.this.mRefreshHeader != null) {
                int i9;
                OnMultiPurposeListener onMultiPurposeListener;
                max = Math.max(i6, 0);
                smartRefreshLayout = SmartRefreshLayout.this;
                i4 = smartRefreshLayout.mHeaderHeight;
                i5 = (int) (((float) i4) * smartRefreshLayout.mHeaderMaxDragRate);
                float f = (((float) max) * 1.0f) / ((float) (i4 == 0 ? 1 : i4));
                smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.isEnableRefreshOrLoadMore(smartRefreshLayout.mEnableRefresh)) {
                    if (SmartRefreshLayout.this.mState != RefreshState.RefreshFinish || z) {
                        i9 = i5;
                        smartRefreshLayout = SmartRefreshLayout.this;
                        if (i7 != smartRefreshLayout.mSpinner) {
                            onMultiPurposeListener = smartRefreshLayout.mOnMultiPurposeListener;
                            if (onMultiPurposeListener != null) {
                                refreshInternal = smartRefreshLayout.mRefreshHeader;
                                if (refreshInternal instanceof RefreshHeader) {
                                    onMultiPurposeListener.onHeaderMoving((RefreshHeader) refreshInternal, z, f, max, i4, i9);
                                }
                            }
                        }
                    }
                }
                smartRefreshLayout = SmartRefreshLayout.this;
                if (i7 != smartRefreshLayout.mSpinner) {
                    if (smartRefreshLayout.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Translate) {
                        SmartRefreshLayout.this.mRefreshHeader.getView().setTranslationY((float) SmartRefreshLayout.this.mSpinner);
                        smartRefreshLayout = SmartRefreshLayout.this;
                        if (!(smartRefreshLayout.mHeaderBackgroundColor == 0 || smartRefreshLayout.mPaint == null || smartRefreshLayout.isEnableTranslationContent(smartRefreshLayout.mEnableHeaderTranslationContent, smartRefreshLayout.mRefreshHeader))) {
                            view.invalidate();
                        }
                    } else if (SmartRefreshLayout.this.mRefreshHeader.getSpinnerStyle().scale) {
                        View view2 = SmartRefreshLayout.this.mRefreshHeader.getView();
                        android.view.ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                        MarginLayoutParams marginLayoutParams = layoutParams instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams : SmartRefreshLayout.sDefaultMarginLP;
                        view2.measure(MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), MeasureSpec.makeMeasureSpec(Math.max((SmartRefreshLayout.this.mSpinner - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                        int i10 = marginLayoutParams.leftMargin;
                        i2 = marginLayoutParams.topMargin + SmartRefreshLayout.this.mHeaderInsetStart;
                        view2.layout(i10, i2, view2.getMeasuredWidth() + i10, view2.getMeasuredHeight() + i2);
                    }
                    i9 = i5;
                    SmartRefreshLayout.this.mRefreshHeader.onMoving(z, f, max, i4, i5);
                } else {
                    i9 = i5;
                }
                if (z && SmartRefreshLayout.this.mRefreshHeader.isSupportHorizontalDrag()) {
                    i3 = (int) SmartRefreshLayout.this.mLastTouchX;
                    i2 = view.getWidth();
                    SmartRefreshLayout.this.mRefreshHeader.onHorizontalDrag(SmartRefreshLayout.this.mLastTouchX / ((float) (i2 == 0 ? 1 : i2)), i3, i2);
                }
                smartRefreshLayout = SmartRefreshLayout.this;
                if (i7 != smartRefreshLayout.mSpinner) {
                    onMultiPurposeListener = smartRefreshLayout.mOnMultiPurposeListener;
                    if (onMultiPurposeListener != null) {
                        refreshInternal = smartRefreshLayout.mRefreshHeader;
                        if (refreshInternal instanceof RefreshHeader) {
                            onMultiPurposeListener.onHeaderMoving((RefreshHeader) refreshInternal, z, f, max, i4, i9);
                        }
                    }
                }
            }
            if ((i6 <= 0 || i7 < 0) && SmartRefreshLayout.this.mRefreshFooter != null) {
                i5 = -Math.min(i6, 0);
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                max = smartRefreshLayout4.mFooterHeight;
                i4 = (int) (((float) max) * smartRefreshLayout4.mFooterMaxDragRate);
                float f2 = (((float) i5) * 1.0f) / ((float) (max == 0 ? 1 : max));
                smartRefreshLayout4 = SmartRefreshLayout.this;
                if (smartRefreshLayout4.isEnableRefreshOrLoadMore(smartRefreshLayout4.mEnableLoadMore) || (SmartRefreshLayout.this.mState == RefreshState.LoadFinish && !z)) {
                    smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (i7 != smartRefreshLayout4.mSpinner) {
                        if (smartRefreshLayout4.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.mRefreshFooter.getView().setTranslationY((float) SmartRefreshLayout.this.mSpinner);
                            smartRefreshLayout4 = SmartRefreshLayout.this;
                            if (!(smartRefreshLayout4.mFooterBackgroundColor == 0 || smartRefreshLayout4.mPaint == null || smartRefreshLayout4.isEnableTranslationContent(smartRefreshLayout4.mEnableFooterTranslationContent, smartRefreshLayout4.mRefreshFooter))) {
                                view.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.mRefreshFooter.getSpinnerStyle().scale) {
                            View view3 = SmartRefreshLayout.this.mRefreshFooter.getView();
                            android.view.ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                            MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams2 : SmartRefreshLayout.sDefaultMarginLP;
                            view3.measure(MeasureSpec.makeMeasureSpec(view3.getMeasuredWidth(), 1073741824), MeasureSpec.makeMeasureSpec(Math.max(((-SmartRefreshLayout.this.mSpinner) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), 1073741824));
                            i2 = marginLayoutParams2.leftMargin;
                            i3 = (marginLayoutParams2.topMargin + view.getMeasuredHeight()) - SmartRefreshLayout.this.mFooterInsetStart;
                            view3.layout(i2, i3 - view3.getMeasuredHeight(), view3.getMeasuredWidth() + i2, i3);
                        }
                        SmartRefreshLayout.this.mRefreshFooter.onMoving(z, f2, i5, max, i4);
                    }
                    if (z && SmartRefreshLayout.this.mRefreshFooter.isSupportHorizontalDrag()) {
                        i6 = (int) SmartRefreshLayout.this.mLastTouchX;
                        i3 = view.getWidth();
                        float f3 = SmartRefreshLayout.this.mLastTouchX;
                        if (i3 != 0) {
                            i8 = i3;
                        }
                        SmartRefreshLayout.this.mRefreshFooter.onHorizontalDrag(f3 / ((float) i8), i6, i3);
                    }
                }
                smartRefreshLayout4 = SmartRefreshLayout.this;
                if (i7 != smartRefreshLayout4.mSpinner) {
                    OnMultiPurposeListener onMultiPurposeListener2 = smartRefreshLayout4.mOnMultiPurposeListener;
                    if (onMultiPurposeListener2 != null) {
                        RefreshInternal refreshInternal5 = smartRefreshLayout4.mRefreshFooter;
                        if (refreshInternal5 instanceof RefreshFooter) {
                            onMultiPurposeListener2.onFooterMoving((RefreshFooter) refreshInternal5, z, f2, i5, max, i4);
                        }
                    }
                }
            }
            return r0;
        }

        public ValueAnimator animSpinner(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.animSpinner(i, 0, smartRefreshLayout.mReboundInterpolator, smartRefreshLayout.mReboundDuration);
        }

        public RefreshKernel requestDrawBackgroundFor(@NonNull RefreshInternal refreshInternal, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.mPaint == null && i != 0) {
                smartRefreshLayout.mPaint = new Paint();
            }
            if (refreshInternal.equals(SmartRefreshLayout.this.mRefreshHeader)) {
                SmartRefreshLayout.this.mHeaderBackgroundColor = i;
            } else if (refreshInternal.equals(SmartRefreshLayout.this.mRefreshFooter) != null) {
                SmartRefreshLayout.this.mFooterBackgroundColor = i;
            }
            return this;
        }

        public RefreshKernel requestNeedTouchEventFor(@NonNull RefreshInternal refreshInternal, boolean z) {
            if (refreshInternal.equals(SmartRefreshLayout.this.mRefreshHeader)) {
                SmartRefreshLayout.this.mHeaderNeedTouchEventWhenRefreshing = z;
            } else if (refreshInternal.equals(SmartRefreshLayout.this.mRefreshFooter) != null) {
                SmartRefreshLayout.this.mFooterNeedTouchEventWhenLoading = z;
            }
            return this;
        }

        public RefreshKernel requestDefaultTranslationContentFor(@NonNull RefreshInternal refreshInternal, boolean z) {
            if (refreshInternal.equals(SmartRefreshLayout.this.mRefreshHeader)) {
                refreshInternal = SmartRefreshLayout.this;
                if (!refreshInternal.mManualHeaderTranslationContent) {
                    refreshInternal.mManualHeaderTranslationContent = true;
                    refreshInternal.mEnableHeaderTranslationContent = z;
                }
            } else if (refreshInternal.equals(SmartRefreshLayout.this.mRefreshFooter) != null) {
                refreshInternal = SmartRefreshLayout.this;
                if (!refreshInternal.mManualFooterTranslationContent) {
                    refreshInternal.mManualFooterTranslationContent = true;
                    refreshInternal.mEnableFooterTranslationContent = z;
                }
            }
            return this;
        }

        public RefreshKernel requestRemeasureHeightFor(@NonNull RefreshInternal refreshInternal) {
            DimensionStatus dimensionStatus;
            if (refreshInternal.equals(SmartRefreshLayout.this.mRefreshHeader)) {
                refreshInternal = SmartRefreshLayout.this;
                dimensionStatus = refreshInternal.mHeaderHeightStatus;
                if (dimensionStatus.notified) {
                    refreshInternal.mHeaderHeightStatus = dimensionStatus.unNotify();
                }
            } else if (refreshInternal.equals(SmartRefreshLayout.this.mRefreshFooter) != null) {
                refreshInternal = SmartRefreshLayout.this;
                dimensionStatus = refreshInternal.mFooterHeightStatus;
                if (dimensionStatus.notified) {
                    refreshInternal.mFooterHeightStatus = dimensionStatus.unNotify();
                }
            }
            return this;
        }

        public RefreshKernel requestFloorParams(int i, float f, float f2) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.mFloorDuration = i;
            smartRefreshLayout.mFloorOpenLayoutRate = f;
            smartRefreshLayout.mFloorBottomDragLayoutRate = f2;
            return this;
        }
    }

    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFloorDuration = 300;
        this.mReboundDuration = 300;
        this.mFloorOpenLayoutRate = 1.0f;
        this.mFloorBottomDragLayoutRate = 0.16666667f;
        this.mDragRate = 0.5f;
        this.mDragDirection = 'n';
        this.mFixedHeaderViewId = -1;
        this.mFixedFooterViewId = -1;
        this.mHeaderTranslationViewId = -1;
        this.mFooterTranslationViewId = -1;
        this.mEnableRefresh = true;
        this.mEnableLoadMore = false;
        this.mEnableClipHeaderWhenFixedBehind = true;
        this.mEnableClipFooterWhenFixedBehind = true;
        this.mEnableHeaderTranslationContent = true;
        this.mEnableFooterTranslationContent = true;
        this.mEnableFooterFollowWhenNoMoreData = false;
        this.mEnablePreviewInEditMode = true;
        this.mEnableOverScrollBounce = true;
        this.mEnableOverScrollDrag = false;
        this.mEnableAutoLoadMore = true;
        this.mEnablePureScrollMode = false;
        this.mEnableScrollContentWhenLoaded = true;
        this.mEnableScrollContentWhenRefreshed = true;
        this.mEnableLoadMoreWhenContentNotFull = true;
        this.mEnableNestedScrolling = true;
        this.mDisableContentWhenRefresh = false;
        this.mDisableContentWhenLoading = false;
        this.mFooterNoMoreData = false;
        this.mFooterNoMoreDataEffective = false;
        this.mManualLoadMore = false;
        this.mManualHeaderTranslationContent = false;
        this.mManualFooterTranslationContent = false;
        this.mParentOffsetInWindow = new int[2];
        this.mNestedChild = new NestedScrollingChildHelper(this);
        this.mNestedParent = new NestedScrollingParentHelper(this);
        DimensionStatus dimensionStatus = DimensionStatus.DefaultUnNotify;
        this.mHeaderHeightStatus = dimensionStatus;
        this.mFooterHeightStatus = dimensionStatus;
        this.mHeaderMaxDragRate = 2.5f;
        this.mFooterMaxDragRate = 2.5f;
        this.mHeaderTriggerRate = 1.0f;
        this.mFooterTriggerRate = 1.0f;
        this.mKernel = new RefreshKernelImpl();
        RefreshState refreshState = RefreshState.None;
        this.mState = refreshState;
        this.mViceState = refreshState;
        this.mLastOpenTime = 0;
        this.mHeaderBackgroundColor = 0;
        this.mFooterBackgroundColor = 0;
        this.mFooterLocked = false;
        this.mVerticalPermit = false;
        this.mFalsifyEvent = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mHandler = new Handler();
        this.mScroller = new Scroller(context);
        this.mVelocityTracker = VelocityTracker.obtain();
        this.mScreenHeightPixels = context.getResources().getDisplayMetrics().heightPixels;
        this.mReboundInterpolator = new SmartUtil(SmartUtil.INTERPOLATOR_VISCOUS_FLUID);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mFooterHeight = SmartUtil.dp2px(60.0f);
        this.mHeaderHeight = SmartUtil.dp2px(100.0f);
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.Common_SmartRefreshLayout);
        if (!attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        DefaultRefreshInitializer defaultRefreshInitializer = sRefreshInitializer;
        if (defaultRefreshInitializer != null) {
            defaultRefreshInitializer.initialize(context, this);
        }
        this.mDragRate = attributeSet.getFloat(R.styleable.Common_SmartRefreshLayout_fq_srlDragRate, this.mDragRate);
        this.mHeaderMaxDragRate = attributeSet.getFloat(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderMaxDragRate, this.mHeaderMaxDragRate);
        this.mFooterMaxDragRate = attributeSet.getFloat(R.styleable.Common_SmartRefreshLayout_fq_srlFooterMaxDragRate, this.mFooterMaxDragRate);
        this.mHeaderTriggerRate = attributeSet.getFloat(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderTriggerRate, this.mHeaderTriggerRate);
        this.mFooterTriggerRate = attributeSet.getFloat(R.styleable.Common_SmartRefreshLayout_fq_srlFooterTriggerRate, this.mFooterTriggerRate);
        this.mEnableRefresh = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableRefresh, this.mEnableRefresh);
        this.mReboundDuration = attributeSet.getInt(R.styleable.Common_SmartRefreshLayout_fq_srlReboundDuration, this.mReboundDuration);
        this.mEnableLoadMore = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableLoadMore, this.mEnableLoadMore);
        this.mHeaderHeight = attributeSet.getDimensionPixelOffset(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight, this.mHeaderHeight);
        this.mFooterHeight = attributeSet.getDimensionPixelOffset(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight, this.mFooterHeight);
        this.mHeaderInsetStart = attributeSet.getDimensionPixelOffset(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderInsetStart, this.mHeaderInsetStart);
        this.mFooterInsetStart = attributeSet.getDimensionPixelOffset(R.styleable.Common_SmartRefreshLayout_fq_srlFooterInsetStart, this.mFooterInsetStart);
        this.mDisableContentWhenRefresh = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlDisableContentWhenRefresh, this.mDisableContentWhenRefresh);
        this.mDisableContentWhenLoading = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlDisableContentWhenLoading, this.mDisableContentWhenLoading);
        this.mEnableHeaderTranslationContent = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableHeaderTranslationContent, this.mEnableHeaderTranslationContent);
        this.mEnableFooterTranslationContent = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableFooterTranslationContent, this.mEnableFooterTranslationContent);
        this.mEnablePreviewInEditMode = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnablePreviewInEditMode, this.mEnablePreviewInEditMode);
        this.mEnableAutoLoadMore = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableAutoLoadMore, this.mEnableAutoLoadMore);
        this.mEnableOverScrollBounce = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableOverScrollBounce, this.mEnableOverScrollBounce);
        this.mEnablePureScrollMode = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnablePureScrollMode, this.mEnablePureScrollMode);
        this.mEnableScrollContentWhenLoaded = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableScrollContentWhenLoaded, this.mEnableScrollContentWhenLoaded);
        this.mEnableScrollContentWhenRefreshed = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableScrollContentWhenRefreshed, this.mEnableScrollContentWhenRefreshed);
        this.mEnableLoadMoreWhenContentNotFull = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableLoadMoreWhenContentNotFull, this.mEnableLoadMoreWhenContentNotFull);
        this.mEnableFooterFollowWhenNoMoreData = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableFooterFollowWhenLoadFinished, this.mEnableFooterFollowWhenNoMoreData);
        this.mEnableFooterFollowWhenNoMoreData = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableFooterFollowWhenNoMoreData, this.mEnableFooterFollowWhenNoMoreData);
        this.mEnableClipHeaderWhenFixedBehind = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableClipHeaderWhenFixedBehind, this.mEnableClipHeaderWhenFixedBehind);
        this.mEnableClipFooterWhenFixedBehind = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableClipFooterWhenFixedBehind, this.mEnableClipFooterWhenFixedBehind);
        this.mEnableOverScrollDrag = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableOverScrollDrag, this.mEnableOverScrollDrag);
        this.mFixedHeaderViewId = attributeSet.getResourceId(R.styleable.Common_SmartRefreshLayout_fq_srlFixedHeaderViewId, this.mFixedHeaderViewId);
        this.mFixedFooterViewId = attributeSet.getResourceId(R.styleable.Common_SmartRefreshLayout_fq_srlFixedFooterViewId, this.mFixedFooterViewId);
        this.mHeaderTranslationViewId = attributeSet.getResourceId(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderTranslationViewId, this.mHeaderTranslationViewId);
        this.mFooterTranslationViewId = attributeSet.getResourceId(R.styleable.Common_SmartRefreshLayout_fq_srlFooterTranslationViewId, this.mFooterTranslationViewId);
        this.mEnableNestedScrolling = attributeSet.getBoolean(R.styleable.Common_SmartRefreshLayout_fq_srlEnableNestedScrolling, this.mEnableNestedScrolling);
        this.mNestedChild.setNestedScrollingEnabled(this.mEnableNestedScrolling);
        if (this.mManualLoadMore == null) {
            if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlEnableLoadMore) == null) {
                context = null;
                this.mManualLoadMore = context;
                if (this.mManualHeaderTranslationContent == null) {
                    if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlEnableHeaderTranslationContent) != null) {
                        context = null;
                        this.mManualHeaderTranslationContent = context;
                        if (this.mManualFooterTranslationContent == null) {
                            if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlEnableFooterTranslationContent) == null) {
                                context = null;
                                this.mManualFooterTranslationContent = context;
                                this.mHeaderHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                                this.mFooterHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                                context = attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlAccentColor, 0);
                                if (attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlPrimaryColor, 0) == 0) {
                                    if (context == null) {
                                        this.mPrimaryColors = new int[]{r0, context};
                                    } else {
                                        this.mPrimaryColors = new int[]{r0};
                                    }
                                } else if (context != null) {
                                    this.mPrimaryColors = new int[]{0, context};
                                }
                                if (this.mEnablePureScrollMode != null && this.mManualLoadMore == null && this.mEnableLoadMore == null) {
                                    this.mEnableLoadMore = true;
                                }
                                attributeSet.recycle();
                            }
                        }
                        context = true;
                        this.mManualFooterTranslationContent = context;
                        if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null) {
                        }
                        this.mHeaderHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                        if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null) {
                        }
                        this.mFooterHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                        context = attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlAccentColor, 0);
                        if (attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlPrimaryColor, 0) == 0) {
                            if (context != null) {
                                this.mPrimaryColors = new int[]{0, context};
                            }
                        } else if (context == null) {
                            this.mPrimaryColors = new int[]{r0};
                        } else {
                            this.mPrimaryColors = new int[]{r0, context};
                        }
                        this.mEnableLoadMore = true;
                        attributeSet.recycle();
                    }
                }
                context = true;
                this.mManualHeaderTranslationContent = context;
                if (this.mManualFooterTranslationContent == null) {
                    if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlEnableFooterTranslationContent) == null) {
                        context = null;
                        this.mManualFooterTranslationContent = context;
                        if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null) {
                        }
                        this.mHeaderHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                        if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null) {
                        }
                        this.mFooterHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                        context = attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlAccentColor, 0);
                        if (attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlPrimaryColor, 0) == 0) {
                            if (context == null) {
                                this.mPrimaryColors = new int[]{r0, context};
                            } else {
                                this.mPrimaryColors = new int[]{r0};
                            }
                        } else if (context != null) {
                            this.mPrimaryColors = new int[]{0, context};
                        }
                        this.mEnableLoadMore = true;
                        attributeSet.recycle();
                    }
                }
                context = true;
                this.mManualFooterTranslationContent = context;
                if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null) {
                }
                this.mHeaderHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null) {
                }
                this.mFooterHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                context = attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlAccentColor, 0);
                if (attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlPrimaryColor, 0) == 0) {
                    if (context != null) {
                        this.mPrimaryColors = new int[]{0, context};
                    }
                } else if (context == null) {
                    this.mPrimaryColors = new int[]{r0};
                } else {
                    this.mPrimaryColors = new int[]{r0, context};
                }
                this.mEnableLoadMore = true;
                attributeSet.recycle();
            }
        }
        context = true;
        this.mManualLoadMore = context;
        if (this.mManualHeaderTranslationContent == null) {
            if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlEnableHeaderTranslationContent) != null) {
                context = null;
                this.mManualHeaderTranslationContent = context;
                if (this.mManualFooterTranslationContent == null) {
                    if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlEnableFooterTranslationContent) == null) {
                        context = null;
                        this.mManualFooterTranslationContent = context;
                        if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null) {
                        }
                        this.mHeaderHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                        if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null) {
                        }
                        this.mFooterHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                        context = attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlAccentColor, 0);
                        if (attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlPrimaryColor, 0) == 0) {
                            if (context == null) {
                                this.mPrimaryColors = new int[]{r0, context};
                            } else {
                                this.mPrimaryColors = new int[]{r0};
                            }
                        } else if (context != null) {
                            this.mPrimaryColors = new int[]{0, context};
                        }
                        this.mEnableLoadMore = true;
                        attributeSet.recycle();
                    }
                }
                context = true;
                this.mManualFooterTranslationContent = context;
                if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null) {
                }
                this.mHeaderHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null) {
                }
                this.mFooterHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                context = attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlAccentColor, 0);
                if (attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlPrimaryColor, 0) == 0) {
                    if (context != null) {
                        this.mPrimaryColors = new int[]{0, context};
                    }
                } else if (context == null) {
                    this.mPrimaryColors = new int[]{r0};
                } else {
                    this.mPrimaryColors = new int[]{r0, context};
                }
                this.mEnableLoadMore = true;
                attributeSet.recycle();
            }
        }
        context = true;
        this.mManualHeaderTranslationContent = context;
        if (this.mManualFooterTranslationContent == null) {
            if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlEnableFooterTranslationContent) == null) {
                context = null;
                this.mManualFooterTranslationContent = context;
                if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null) {
                }
                this.mHeaderHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null) {
                }
                this.mFooterHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                context = attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlAccentColor, 0);
                if (attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlPrimaryColor, 0) == 0) {
                    if (context == null) {
                        this.mPrimaryColors = new int[]{r0, context};
                    } else {
                        this.mPrimaryColors = new int[]{r0};
                    }
                } else if (context != null) {
                    this.mPrimaryColors = new int[]{0, context};
                }
                this.mEnableLoadMore = true;
                attributeSet.recycle();
            }
        }
        context = true;
        this.mManualFooterTranslationContent = context;
        if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null) {
        }
        this.mHeaderHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
        if (attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null) {
        }
        this.mFooterHeightStatus = attributeSet.hasValue(R.styleable.Common_SmartRefreshLayout_fq_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
        context = attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlAccentColor, 0);
        if (attributeSet.getColor(R.styleable.Common_SmartRefreshLayout_fq_srlPrimaryColor, 0) == 0) {
            if (context != null) {
                this.mPrimaryColors = new int[]{0, context};
            }
        } else if (context == null) {
            this.mPrimaryColors = new int[]{r0};
        } else {
            this.mPrimaryColors = new int[]{r0, context};
        }
        this.mEnableLoadMore = true;
        attributeSet.recycle();
    }

    public void onFinishInflate() {
        super.onFinishInflate();
        int childCount = super.getChildCount();
        if (childCount <= 3) {
            int i;
            int i2;
            View childAt;
            boolean z;
            int i3 = 0;
            int i4 = -1;
            Object obj = null;
            while (true) {
                i = 2;
                Object obj2 = 1;
                if (i3 >= childCount) {
                    break;
                }
                View childAt2 = super.getChildAt(i3);
                if (SmartUtil.isContentView(childAt2) && (r6 < 2 || i3 == 1)) {
                    i4 = i3;
                    obj = 2;
                } else if (!(childAt2 instanceof RefreshInternal) && r6 < 1) {
                    if (i3 <= 0) {
                        obj2 = null;
                    }
                    i4 = i3;
                    obj = obj2;
                }
                i3++;
            }
            if (i4 >= 0) {
                this.mRefreshContent = new RefreshContentWrapper(super.getChildAt(i4));
                if (i4 == 1) {
                    if (childCount == 3) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        i = -1;
                    }
                } else if (childCount == 2) {
                    i2 = -1;
                    i = 1;
                }
                for (i3 = 0; i3 < childCount; i3++) {
                    childAt = super.getChildAt(i3);
                    if (i3 != i2) {
                        if (i3 != i || i2 != -1 || this.mRefreshHeader != null || !(childAt instanceof RefreshHeader)) {
                            if (i3 == i || (i == -1 && (childAt instanceof RefreshFooter))) {
                                if (!this.mEnableLoadMore) {
                                    if (!this.mManualLoadMore) {
                                        z = false;
                                        this.mEnableLoadMore = z;
                                        this.mRefreshFooter = childAt instanceof RefreshFooter ? (RefreshFooter) childAt : new RefreshFooterWrapper(childAt);
                                    }
                                }
                                z = true;
                                this.mEnableLoadMore = z;
                                if (childAt instanceof RefreshFooter) {
                                }
                                this.mRefreshFooter = childAt instanceof RefreshFooter ? (RefreshFooter) childAt : new RefreshFooterWrapper(childAt);
                            }
                        }
                    }
                    this.mRefreshHeader = childAt instanceof RefreshHeader ? (RefreshHeader) childAt : new RefreshHeaderWrapper(childAt);
                }
                return;
            }
            i2 = -1;
            i = -1;
            while (i3 < childCount) {
                childAt = super.getChildAt(i3);
                if (i3 != i2) {
                    if (i3 != i) {
                    }
                    if (this.mEnableLoadMore) {
                        if (!this.mManualLoadMore) {
                            z = false;
                            this.mEnableLoadMore = z;
                            if (childAt instanceof RefreshFooter) {
                            }
                            this.mRefreshFooter = childAt instanceof RefreshFooter ? (RefreshFooter) childAt : new RefreshFooterWrapper(childAt);
                        }
                    }
                    z = true;
                    this.mEnableLoadMore = z;
                    if (childAt instanceof RefreshFooter) {
                    }
                    this.mRefreshFooter = childAt instanceof RefreshFooter ? (RefreshFooter) childAt : new RefreshFooterWrapper(childAt);
                }
                if (childAt instanceof RefreshHeader) {
                }
                this.mRefreshHeader = childAt instanceof RefreshHeader ? (RefreshHeader) childAt : new RefreshHeaderWrapper(childAt);
            }
            return;
        }
        throw new RuntimeException("最多只支持3个子View，Most only support three sub view");
    }

    protected void onAttachedToWindow() {
        RefreshContent refreshContent;
        RefreshInternal refreshInternal;
        super.onAttachedToWindow();
        boolean z = true;
        this.mAttachedToWindow = true;
        if (!isInEditMode()) {
            int i;
            View childAt;
            if (this.mRefreshHeader == null) {
                DefaultRefreshHeaderCreator defaultRefreshHeaderCreator = sHeaderCreator;
                if (defaultRefreshHeaderCreator != null) {
                    RefreshHeader createRefreshHeader = defaultRefreshHeaderCreator.createRefreshHeader(getContext(), this);
                    if (createRefreshHeader != null) {
                        setRefreshHeader(createRefreshHeader);
                    } else {
                        throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                    }
                }
                setRefreshHeader(new BezierRadarHeader(getContext()));
            }
            if (this.mRefreshFooter == null) {
                DefaultRefreshFooterCreator defaultRefreshFooterCreator = sFooterCreator;
                if (defaultRefreshFooterCreator != null) {
                    RefreshFooter createRefreshFooter = defaultRefreshFooterCreator.createRefreshFooter(getContext(), this);
                    if (createRefreshFooter != null) {
                        setRefreshFooter(createRefreshFooter);
                    } else {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                }
                z = this.mEnableLoadMore;
                setRefreshFooter(new BallPulseFooter(getContext()));
                this.mEnableLoadMore = z;
            } else {
                if (!this.mEnableLoadMore) {
                    if (this.mManualLoadMore) {
                        z = false;
                    }
                }
                this.mEnableLoadMore = z;
            }
            if (this.mRefreshContent == null) {
                int childCount = getChildCount();
                for (i = 0; i < childCount; i++) {
                    childAt = getChildAt(i);
                    RefreshInternal refreshInternal2 = this.mRefreshHeader;
                    if (refreshInternal2 == null || childAt != refreshInternal2.getView()) {
                        refreshInternal2 = this.mRefreshFooter;
                        if (refreshInternal2 == null || childAt != refreshInternal2.getView()) {
                            this.mRefreshContent = new RefreshContentWrapper(childAt);
                        }
                    }
                }
            }
            if (this.mRefreshContent == null) {
                i = SmartUtil.dp2px(20.0f);
                childAt = new TextView(getContext());
                childAt.setTextColor(-39424);
                childAt.setGravity(17);
                childAt.setTextSize(20.0f);
                childAt.setText(R.string.fq_srl_content_empty);
                super.addView(childAt, 0, new LayoutParams(-1, -1));
                this.mRefreshContent = new RefreshContentWrapper(childAt);
                this.mRefreshContent.getView().setPadding(i, i, i, i);
            }
            View findViewById = findViewById(this.mFixedHeaderViewId);
            View findViewById2 = findViewById(this.mFixedFooterViewId);
            this.mRefreshContent.setScrollBoundaryDecider(this.mScrollBoundaryDecider);
            this.mRefreshContent.setEnableLoadMoreWhenContentNotFull(this.mEnableLoadMoreWhenContentNotFull);
            this.mRefreshContent.setUpComponent(this.mKernel, findViewById, findViewById2);
            if (this.mSpinner != 0) {
                notifyStateChanged(RefreshState.None);
                refreshContent = this.mRefreshContent;
                this.mSpinner = 0;
                refreshContent.moveSpinner(0, this.mHeaderTranslationViewId, this.mFooterTranslationViewId);
            }
        }
        int[] iArr = this.mPrimaryColors;
        if (iArr != null) {
            RefreshInternal refreshInternal3 = this.mRefreshHeader;
            if (refreshInternal3 != null) {
                refreshInternal3.setPrimaryColors(iArr);
            }
            refreshInternal = this.mRefreshFooter;
            if (refreshInternal != null) {
                refreshInternal.setPrimaryColors(this.mPrimaryColors);
            }
        }
        refreshContent = this.mRefreshContent;
        if (refreshContent != null) {
            super.bringChildToFront(refreshContent.getView());
        }
        refreshInternal = this.mRefreshHeader;
        if (refreshInternal != null && refreshInternal.getSpinnerStyle().front) {
            super.bringChildToFront(this.mRefreshHeader.getView());
        }
        refreshInternal = this.mRefreshFooter;
        if (refreshInternal != null && refreshInternal.getSpinnerStyle().front) {
            super.bringChildToFront(this.mRefreshFooter.getView());
        }
    }

    protected void onMeasure(int i, int i2) {
        int i3 = i;
        int i4 = i2;
        Object obj = (isInEditMode() && this.mEnablePreviewInEditMode) ? 1 : null;
        int childCount = super.getChildCount();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < childCount) {
            int i8;
            View childAt = super.getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                if (childAt.getTag(R.string.fq_srl_component_falsify) != childAt) {
                    int childMeasureSpec;
                    int i9;
                    DimensionStatus dimensionStatus;
                    int measuredHeight;
                    RefreshInternal refreshInternal;
                    View view;
                    android.view.ViewGroup.LayoutParams layoutParams;
                    MarginLayoutParams marginLayoutParams;
                    int i10;
                    RefreshInternal refreshInternal2 = r0.mRefreshHeader;
                    if (refreshInternal2 == null || refreshInternal2.getView() != childAt) {
                        i8 = childCount;
                    } else {
                        int max;
                        DimensionStatus dimensionStatus2;
                        RefreshKernel refreshKernel;
                        View view2 = r0.mRefreshHeader.getView();
                        android.view.ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams2 : sDefaultMarginLP;
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                        i9 = r0.mHeaderHeight;
                        dimensionStatus = r0.mHeaderHeightStatus;
                        i8 = childCount;
                        if (dimensionStatus.ordinal < DimensionStatus.XmlLayoutUnNotify.ordinal) {
                            childCount = layoutParams2.height;
                            if (childCount > 0) {
                                i9 = (childCount + marginLayoutParams2.bottomMargin) + marginLayoutParams2.topMargin;
                                if (dimensionStatus.canReplaceWith(DimensionStatus.XmlExactUnNotify)) {
                                    r0.mHeaderHeight = (layoutParams2.height + marginLayoutParams2.bottomMargin) + marginLayoutParams2.topMargin;
                                    r0.mHeaderHeightStatus = DimensionStatus.XmlExactUnNotify;
                                }
                            } else if (childCount == -2 && !(r0.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.MatchLayout && r0.mHeaderHeightStatus.notified)) {
                                max = Math.max((MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                                view2.measure(childMeasureSpec, MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                                measuredHeight = view2.getMeasuredHeight();
                                if (measuredHeight > 0) {
                                    if (measuredHeight != max && r0.mHeaderHeightStatus.canReplaceWith(DimensionStatus.XmlWrapUnNotify)) {
                                        r0.mHeaderHeight = (measuredHeight + marginLayoutParams2.bottomMargin) + marginLayoutParams2.topMargin;
                                        r0.mHeaderHeightStatus = DimensionStatus.XmlWrapUnNotify;
                                    }
                                    i9 = -1;
                                }
                            }
                        }
                        if (r0.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                            i9 = MeasureSpec.getSize(i2);
                        } else if (r0.mRefreshHeader.getSpinnerStyle().scale && obj == null) {
                            if (isEnableRefreshOrLoadMore(r0.mEnableRefresh)) {
                                measuredHeight = r0.mSpinner;
                                max = 0;
                            } else {
                                max = 0;
                                measuredHeight = 0;
                            }
                            i9 = Math.max(max, measuredHeight);
                            if (i9 != -1) {
                                view2.measure(childMeasureSpec, MeasureSpec.makeMeasureSpec(Math.max((i9 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, max), 1073741824));
                            }
                            dimensionStatus2 = r0.mHeaderHeightStatus;
                            if (!dimensionStatus2.notified) {
                                r0.mHeaderHeightStatus = dimensionStatus2.notified();
                                refreshInternal = r0.mRefreshHeader;
                                refreshKernel = r0.mKernel;
                                childCount = r0.mHeaderHeight;
                                refreshInternal.onInitialized(refreshKernel, childCount, (int) (r0.mHeaderMaxDragRate * ((float) childCount)));
                            }
                            if (obj != null && isEnableRefreshOrLoadMore(r0.mEnableRefresh)) {
                                i6 += view2.getMeasuredWidth();
                                i7 += view2.getMeasuredHeight();
                            }
                        }
                        max = 0;
                        if (i9 != -1) {
                            view2.measure(childMeasureSpec, MeasureSpec.makeMeasureSpec(Math.max((i9 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, max), 1073741824));
                        }
                        dimensionStatus2 = r0.mHeaderHeightStatus;
                        if (dimensionStatus2.notified) {
                            r0.mHeaderHeightStatus = dimensionStatus2.notified();
                            refreshInternal = r0.mRefreshHeader;
                            refreshKernel = r0.mKernel;
                            childCount = r0.mHeaderHeight;
                            refreshInternal.onInitialized(refreshKernel, childCount, (int) (r0.mHeaderMaxDragRate * ((float) childCount)));
                        }
                        i6 += view2.getMeasuredWidth();
                        i7 += view2.getMeasuredHeight();
                    }
                    refreshInternal = r0.mRefreshFooter;
                    if (refreshInternal != null && refreshInternal.getView() == childAt) {
                        view = r0.mRefreshFooter.getView();
                        layoutParams = view.getLayoutParams();
                        marginLayoutParams = layoutParams instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams : sDefaultMarginLP;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                        i9 = r0.mFooterHeight;
                        DimensionStatus dimensionStatus3 = r0.mFooterHeightStatus;
                        if (dimensionStatus3.ordinal < DimensionStatus.XmlLayoutUnNotify.ordinal) {
                            i10 = layoutParams.height;
                            if (i10 > 0) {
                                i9 = (i10 + marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin;
                                if (dimensionStatus3.canReplaceWith(DimensionStatus.XmlExactUnNotify)) {
                                    r0.mFooterHeight = (layoutParams.height + marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin;
                                    r0.mFooterHeightStatus = DimensionStatus.XmlExactUnNotify;
                                }
                            } else if (i10 == -2 && !(r0.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.MatchLayout && r0.mFooterHeightStatus.notified)) {
                                measuredHeight = Math.max((MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                                view.measure(childMeasureSpec2, MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
                                childMeasureSpec = view.getMeasuredHeight();
                                if (childMeasureSpec > 0) {
                                    if (childMeasureSpec != measuredHeight && r0.mFooterHeightStatus.canReplaceWith(DimensionStatus.XmlWrapUnNotify)) {
                                        r0.mFooterHeight = (childMeasureSpec + marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin;
                                        r0.mFooterHeightStatus = DimensionStatus.XmlWrapUnNotify;
                                    }
                                    i9 = -1;
                                }
                            }
                        }
                        if (r0.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                            i9 = MeasureSpec.getSize(i2);
                            measuredHeight = -1;
                            childMeasureSpec = 0;
                        } else {
                            if (r0.mRefreshFooter.getSpinnerStyle().scale && obj == null) {
                                childMeasureSpec = 0;
                                i9 = Math.max(0, isEnableRefreshOrLoadMore(r0.mEnableLoadMore) ? -r0.mSpinner : 0);
                            } else {
                                childMeasureSpec = 0;
                            }
                            measuredHeight = -1;
                        }
                        if (i9 != measuredHeight) {
                            view.measure(childMeasureSpec2, MeasureSpec.makeMeasureSpec(Math.max((i9 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, childMeasureSpec), 1073741824));
                        }
                        dimensionStatus = r0.mFooterHeightStatus;
                        if (!dimensionStatus.notified) {
                            r0.mFooterHeightStatus = dimensionStatus.notified();
                            RefreshInternal refreshInternal3 = r0.mRefreshFooter;
                            RefreshKernel refreshKernel2 = r0.mKernel;
                            childMeasureSpec2 = r0.mFooterHeight;
                            refreshInternal3.onInitialized(refreshKernel2, childMeasureSpec2, (int) (r0.mFooterMaxDragRate * ((float) childMeasureSpec2)));
                        }
                        if (obj != null && isEnableRefreshOrLoadMore(r0.mEnableLoadMore)) {
                            i6 += view.getMeasuredWidth();
                            i7 += view.getMeasuredHeight();
                        }
                    }
                    RefreshContent refreshContent = r0.mRefreshContent;
                    if (refreshContent != null && refreshContent.getView() == childAt) {
                        view = r0.mRefreshContent.getView();
                        layoutParams = view.getLayoutParams();
                        marginLayoutParams = layoutParams instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams : sDefaultMarginLP;
                        Object obj2 = (r0.mRefreshHeader != null && isEnableRefreshOrLoadMore(r0.mEnableRefresh) && isEnableTranslationContent(r0.mEnableHeaderTranslationContent, r0.mRefreshHeader)) ? 1 : null;
                        Object obj3 = (r0.mRefreshFooter != null && isEnableRefreshOrLoadMore(r0.mEnableLoadMore) && isEnableTranslationContent(r0.mEnableFooterTranslationContent, r0.mRefreshFooter)) ? 1 : null;
                        i10 = ViewGroup.getChildMeasureSpec(i3, ((getPaddingLeft() + getPaddingRight()) + marginLayoutParams.leftMargin) + marginLayoutParams.rightMargin, layoutParams.width);
                        int paddingTop = ((getPaddingTop() + getPaddingBottom()) + marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin;
                        int i11 = (obj == null || obj2 == null) ? 0 : r0.mHeaderHeight;
                        paddingTop += i11;
                        i11 = (obj == null || obj3 == null) ? 0 : r0.mFooterHeight;
                        view.measure(i10, ViewGroup.getChildMeasureSpec(i4, paddingTop + i11, layoutParams.height));
                        i6 += (view.getMeasuredWidth() + marginLayoutParams.leftMargin) + marginLayoutParams.rightMargin;
                        i7 += (view.getMeasuredHeight() + marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin;
                    }
                    i5++;
                    childCount = i8;
                }
            }
            i8 = childCount;
            i5++;
            childCount = i8;
        }
        super.setMeasuredDimension(View.resolveSize(i6 + (getPaddingLeft() + getPaddingRight()), i3), View.resolveSize(i7 + (getPaddingTop() + getPaddingBottom()), i4));
        r0.mLastTouchX = ((float) getMeasuredWidth()) / 2.0f;
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z = getPaddingLeft();
        i = getPaddingTop();
        getPaddingBottom();
        i2 = super.getChildCount();
        for (i4 = 0; i4 < i2; i4++) {
            View childAt = super.getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                if (childAt.getTag(R.string.fq_srl_component_falsify) != childAt) {
                    Object obj;
                    View view;
                    android.view.ViewGroup.LayoutParams layoutParams;
                    MarginLayoutParams marginLayoutParams;
                    int i5;
                    int i6;
                    int measuredWidth;
                    int measuredHeight;
                    int i7;
                    RefreshContent refreshContent = this.mRefreshContent;
                    Object obj2 = 1;
                    if (refreshContent != null && refreshContent.getView() == childAt) {
                        obj = (isInEditMode() && this.mEnablePreviewInEditMode && isEnableRefreshOrLoadMore(this.mEnableRefresh) && this.mRefreshHeader != null) ? 1 : null;
                        view = this.mRefreshContent.getView();
                        layoutParams = view.getLayoutParams();
                        marginLayoutParams = layoutParams instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams : sDefaultMarginLP;
                        i5 = marginLayoutParams.leftMargin + z;
                        i6 = marginLayoutParams.topMargin + i;
                        measuredWidth = view.getMeasuredWidth() + i5;
                        measuredHeight = view.getMeasuredHeight() + i6;
                        if (obj != null && isEnableTranslationContent(this.mEnableHeaderTranslationContent, this.mRefreshHeader)) {
                            i7 = this.mHeaderHeight;
                            i6 += i7;
                            measuredHeight += i7;
                        }
                        view.layout(i5, i6, measuredWidth, measuredHeight);
                    }
                    RefreshInternal refreshInternal = this.mRefreshHeader;
                    if (refreshInternal != null && refreshInternal.getView() == childAt) {
                        obj = (isInEditMode() && this.mEnablePreviewInEditMode && isEnableRefreshOrLoadMore(this.mEnableRefresh)) ? 1 : null;
                        view = this.mRefreshHeader.getView();
                        layoutParams = view.getLayoutParams();
                        marginLayoutParams = layoutParams instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams : sDefaultMarginLP;
                        i5 = marginLayoutParams.leftMargin;
                        i6 = marginLayoutParams.topMargin + this.mHeaderInsetStart;
                        measuredWidth = view.getMeasuredWidth() + i5;
                        measuredHeight = view.getMeasuredHeight() + i6;
                        if (obj == null && this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Translate) {
                            i7 = this.mHeaderHeight;
                            i6 -= i7;
                            measuredHeight -= i7;
                        }
                        view.layout(i5, i6, measuredWidth, measuredHeight);
                    }
                    refreshInternal = this.mRefreshFooter;
                    if (refreshInternal != null && refreshInternal.getView() == childAt) {
                        if (!isInEditMode() || !this.mEnablePreviewInEditMode || !isEnableRefreshOrLoadMore(this.mEnableLoadMore)) {
                            obj2 = null;
                        }
                        childAt = this.mRefreshFooter.getView();
                        android.view.ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                        MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams2 : sDefaultMarginLP;
                        SpinnerStyle spinnerStyle = this.mRefreshFooter.getSpinnerStyle();
                        i6 = marginLayoutParams2.leftMargin;
                        i5 = (marginLayoutParams2.topMargin + getMeasuredHeight()) - this.mFooterInsetStart;
                        if (this.mFooterNoMoreData && this.mFooterNoMoreDataEffective && this.mEnableFooterFollowWhenNoMoreData && this.mRefreshContent != null && this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate && isEnableRefreshOrLoadMore(this.mEnableLoadMore)) {
                            View view2 = this.mRefreshContent.getView();
                            android.view.ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                            i5 = view2.getMeasuredHeight() + ((i + i) + (layoutParams3 instanceof MarginLayoutParams ? ((MarginLayoutParams) layoutParams3).topMargin : 0));
                        }
                        if (spinnerStyle == SpinnerStyle.MatchLayout) {
                            i5 = marginLayoutParams2.topMargin - this.mFooterInsetStart;
                        } else {
                            if (obj2 == null && spinnerStyle != SpinnerStyle.FixedFront) {
                                if (spinnerStyle != SpinnerStyle.FixedBehind) {
                                    if (spinnerStyle.scale && this.mSpinner < 0) {
                                        i7 = Math.max(isEnableRefreshOrLoadMore(this.mEnableLoadMore) ? -this.mSpinner : 0, 0);
                                        i5 -= i7;
                                    }
                                }
                            }
                            i7 = this.mFooterHeight;
                            i5 -= i7;
                        }
                        childAt.layout(i6, i5, childAt.getMeasuredWidth() + i6, childAt.getMeasuredHeight() + i5);
                    }
                }
            }
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mAttachedToWindow = false;
        this.mManualLoadMore = true;
        this.animationRunnable = null;
        Animator animator = this.reboundAnimator;
        if (animator != null) {
            animator.removeAllListeners();
            this.reboundAnimator.removeAllUpdateListeners();
            this.reboundAnimator.setDuration(0);
            this.reboundAnimator.cancel();
            this.reboundAnimator = null;
        }
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (refreshInternal != null && this.mState == RefreshState.Refreshing) {
            refreshInternal.onFinish(this, false);
        }
        refreshInternal = this.mRefreshFooter;
        if (refreshInternal != null && this.mState == RefreshState.Loading) {
            refreshInternal.onFinish(this, false);
        }
        if (this.mSpinner != 0) {
            this.mKernel.moveSpinner(0, true);
        }
        RefreshState refreshState = this.mState;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2) {
            notifyStateChanged(refreshState2);
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.mFooterLocked = false;
    }

    protected boolean drawChild(Canvas canvas, View view, long j) {
        int max;
        RefreshContent refreshContent = this.mRefreshContent;
        View view2 = refreshContent != null ? refreshContent.getView() : null;
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (refreshInternal != null && refreshInternal.getView() == view) {
            if (isEnableRefreshOrLoadMore(this.mEnableRefresh)) {
                if (this.mEnablePreviewInEditMode || !isInEditMode()) {
                    if (view2 != null) {
                        max = Math.max((view2.getTop() + view2.getPaddingTop()) + this.mSpinner, view.getTop());
                        int i = this.mHeaderBackgroundColor;
                        if (i != 0) {
                            Paint paint = this.mPaint;
                            if (paint != null) {
                                paint.setColor(i);
                                if (this.mRefreshHeader.getSpinnerStyle().scale) {
                                    max = view.getBottom();
                                } else if (this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Translate) {
                                    max = view.getBottom() + this.mSpinner;
                                }
                                canvas.drawRect(0.0f, (float) view.getTop(), (float) getWidth(), (float) max, this.mPaint);
                            }
                        }
                        if ((this.mEnableClipHeaderWhenFixedBehind && this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.FixedBehind) || this.mRefreshHeader.getSpinnerStyle().scale) {
                            canvas.save();
                            canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                            view = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return view;
                        }
                    }
                }
            }
            return true;
        }
        refreshInternal = this.mRefreshFooter;
        if (refreshInternal != null && refreshInternal.getView() == view) {
            if (isEnableRefreshOrLoadMore(this.mEnableLoadMore)) {
                if (this.mEnablePreviewInEditMode || !isInEditMode()) {
                    if (view2 != null) {
                        int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.mSpinner, view.getBottom());
                        max = this.mFooterBackgroundColor;
                        if (max != 0) {
                            Paint paint2 = this.mPaint;
                            if (paint2 != null) {
                                paint2.setColor(max);
                                if (this.mRefreshFooter.getSpinnerStyle().scale) {
                                    min = view.getTop();
                                } else if (this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate) {
                                    min = view.getTop() + this.mSpinner;
                                }
                                canvas.drawRect(0.0f, (float) min, (float) getWidth(), (float) view.getBottom(), this.mPaint);
                            }
                        }
                        if ((this.mEnableClipFooterWhenFixedBehind && this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.FixedBehind) || this.mRefreshFooter.getSpinnerStyle().scale) {
                            canvas.save();
                            canvas.clipRect(view.getLeft(), min, view.getRight(), view.getBottom());
                            view = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return view;
                        }
                    }
                }
            }
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public void computeScroll() {
        this.mScroller.getCurrY();
        if (this.mScroller.computeScrollOffset()) {
            int finalY = this.mScroller.getFinalY();
            if ((finalY >= 0 || !((this.mEnableRefresh || this.mEnableOverScrollDrag) && this.mRefreshContent.canRefresh())) && (finalY <= 0 || !((this.mEnableLoadMore || this.mEnableOverScrollDrag) && this.mRefreshContent.canLoadMore()))) {
                this.mVerticalPermit = true;
                invalidate();
                return;
            }
            if (this.mVerticalPermit) {
                float currVelocity = VERSION.SDK_INT >= 14 ? finalY > 0 ? -this.mScroller.getCurrVelocity() : this.mScroller.getCurrVelocity() : (((float) (this.mScroller.getCurrY() - finalY)) * 1.0f) / ((float) Math.max(this.mScroller.getDuration() - this.mScroller.timePassed(), 1));
                animSpinnerBounce(currVelocity);
            }
            this.mScroller.forceFinished(true);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean dispatchTouchEvent(android.view.MotionEvent r23) {
        /*
        r22 = this;
        r0 = r22;
        r1 = r23;
        r6 = r23.getActionMasked();
        r2 = 6;
        r10 = 0;
        r11 = 1;
        if (r6 != r2) goto L_0x000f;
    L_0x000d:
        r3 = 1;
        goto L_0x0010;
    L_0x000f:
        r3 = 0;
    L_0x0010:
        if (r3 == 0) goto L_0x0017;
    L_0x0012:
        r4 = r23.getActionIndex();
        goto L_0x0018;
    L_0x0017:
        r4 = -1;
    L_0x0018:
        r5 = r23.getPointerCount();
        r7 = 0;
        r8 = 0;
        r9 = 0;
        r12 = 0;
    L_0x0020:
        if (r8 >= r5) goto L_0x0032;
    L_0x0022:
        if (r4 != r8) goto L_0x0025;
    L_0x0024:
        goto L_0x002f;
    L_0x0025:
        r13 = r1.getX(r8);
        r9 = r9 + r13;
        r13 = r1.getY(r8);
        r12 = r12 + r13;
    L_0x002f:
        r8 = r8 + 1;
        goto L_0x0020;
    L_0x0032:
        if (r3 == 0) goto L_0x0036;
    L_0x0034:
        r5 = r5 + -1;
    L_0x0036:
        r3 = (float) r5;
        r9 = r9 / r3;
        r8 = r12 / r3;
        if (r6 == r2) goto L_0x003f;
    L_0x003c:
        r2 = 5;
        if (r6 != r2) goto L_0x004c;
    L_0x003f:
        r2 = r0.mIsBeingDragged;
        if (r2 == 0) goto L_0x004c;
    L_0x0043:
        r2 = r0.mTouchY;
        r3 = r0.mLastTouchY;
        r3 = r8 - r3;
        r2 = r2 + r3;
        r0.mTouchY = r2;
    L_0x004c:
        r0.mLastTouchX = r9;
        r0.mLastTouchY = r8;
        r2 = r0.mNestedInProgress;
        r3 = 2;
        if (r2 == 0) goto L_0x00a8;
    L_0x0055:
        r2 = r0.mTotalUnconsumed;
        r1 = super.dispatchTouchEvent(r23);
        if (r6 != r3) goto L_0x00a7;
    L_0x005d:
        r3 = r0.mTotalUnconsumed;
        if (r2 != r3) goto L_0x00a7;
    L_0x0061:
        r2 = r0.mLastTouchX;
        r2 = (int) r2;
        r3 = r22.getWidth();
        r4 = r0.mLastTouchX;
        if (r3 != 0) goto L_0x006d;
    L_0x006c:
        goto L_0x006e;
    L_0x006d:
        r11 = r3;
    L_0x006e:
        r5 = (float) r11;
        r4 = r4 / r5;
        r5 = r0.mEnableRefresh;
        r5 = r0.isEnableRefreshOrLoadMore(r5);
        if (r5 == 0) goto L_0x008c;
    L_0x0078:
        r5 = r0.mSpinner;
        if (r5 <= 0) goto L_0x008c;
    L_0x007c:
        r5 = r0.mRefreshHeader;
        if (r5 == 0) goto L_0x008c;
    L_0x0080:
        r5 = r5.isSupportHorizontalDrag();
        if (r5 == 0) goto L_0x008c;
    L_0x0086:
        r5 = r0.mRefreshHeader;
        r5.onHorizontalDrag(r4, r2, r3);
        goto L_0x00a7;
    L_0x008c:
        r5 = r0.mEnableLoadMore;
        r5 = r0.isEnableRefreshOrLoadMore(r5);
        if (r5 == 0) goto L_0x00a7;
    L_0x0094:
        r5 = r0.mSpinner;
        if (r5 >= 0) goto L_0x00a7;
    L_0x0098:
        r5 = r0.mRefreshFooter;
        if (r5 == 0) goto L_0x00a7;
    L_0x009c:
        r5 = r5.isSupportHorizontalDrag();
        if (r5 == 0) goto L_0x00a7;
    L_0x00a2:
        r5 = r0.mRefreshFooter;
        r5.onHorizontalDrag(r4, r2, r3);
    L_0x00a7:
        return r1;
    L_0x00a8:
        r2 = r22.isEnabled();
        if (r2 == 0) goto L_0x0384;
    L_0x00ae:
        r2 = r0.mEnableRefresh;
        if (r2 != 0) goto L_0x00ba;
    L_0x00b2:
        r2 = r0.mEnableLoadMore;
        if (r2 != 0) goto L_0x00ba;
    L_0x00b6:
        r2 = r0.mEnableOverScrollDrag;
        if (r2 == 0) goto L_0x0384;
    L_0x00ba:
        r2 = r0.mHeaderNeedTouchEventWhenRefreshing;
        if (r2 == 0) goto L_0x00ce;
    L_0x00be:
        r2 = r0.mState;
        r4 = r2.isOpening;
        if (r4 != 0) goto L_0x00c8;
    L_0x00c4:
        r2 = r2.isFinishing;
        if (r2 == 0) goto L_0x00ce;
    L_0x00c8:
        r2 = r0.mState;
        r2 = r2.isHeader;
        if (r2 != 0) goto L_0x0384;
    L_0x00ce:
        r2 = r0.mFooterNeedTouchEventWhenLoading;
        if (r2 == 0) goto L_0x00e4;
    L_0x00d2:
        r2 = r0.mState;
        r4 = r2.isOpening;
        if (r4 != 0) goto L_0x00dc;
    L_0x00d8:
        r2 = r2.isFinishing;
        if (r2 == 0) goto L_0x00e4;
    L_0x00dc:
        r2 = r0.mState;
        r2 = r2.isFooter;
        if (r2 == 0) goto L_0x00e4;
    L_0x00e2:
        goto L_0x0384;
    L_0x00e4:
        r2 = r0.interceptAnimatorByAction(r6);
        if (r2 != 0) goto L_0x0383;
    L_0x00ea:
        r2 = r0.mState;
        r4 = r2.isFinishing;
        if (r4 != 0) goto L_0x0383;
    L_0x00f0:
        r4 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Loading;
        if (r2 != r4) goto L_0x00f8;
    L_0x00f4:
        r2 = r0.mDisableContentWhenLoading;
        if (r2 != 0) goto L_0x0383;
    L_0x00f8:
        r2 = r0.mState;
        r4 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;
        if (r2 != r4) goto L_0x0104;
    L_0x00fe:
        r2 = r0.mDisableContentWhenRefresh;
        if (r2 == 0) goto L_0x0104;
    L_0x0102:
        goto L_0x0383;
    L_0x0104:
        r2 = 104; // 0x68 float:1.46E-43 double:5.14E-322;
        if (r6 == 0) goto L_0x0326;
    L_0x0108:
        r4 = 0;
        if (r6 == r11) goto L_0x02d8;
    L_0x010b:
        r5 = 3;
        if (r6 == r3) goto L_0x0112;
    L_0x010e:
        if (r6 == r5) goto L_0x02f3;
    L_0x0110:
        goto L_0x0321;
    L_0x0112:
        r3 = r0.mTouchX;
        r9 = r9 - r3;
        r3 = r0.mTouchY;
        r3 = r8 - r3;
        r6 = r0.mVelocityTracker;
        r6.addMovement(r1);
        r6 = r0.mIsBeingDragged;
        if (r6 != 0) goto L_0x01eb;
    L_0x0122:
        r6 = r0.mEnableDisallowIntercept;
        if (r6 != 0) goto L_0x01eb;
    L_0x0126:
        r6 = r0.mDragDirection;
        if (r6 == r2) goto L_0x01eb;
    L_0x012a:
        r12 = r0.mRefreshContent;
        if (r12 == 0) goto L_0x01eb;
    L_0x012e:
        r12 = 118; // 0x76 float:1.65E-43 double:5.83E-322;
        if (r6 == r12) goto L_0x0169;
    L_0x0132:
        r6 = java.lang.Math.abs(r3);
        r13 = r0.mTouchSlop;
        r13 = (float) r13;
        r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1));
        if (r6 < 0) goto L_0x014a;
    L_0x013d:
        r6 = java.lang.Math.abs(r9);
        r13 = java.lang.Math.abs(r3);
        r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1));
        if (r6 >= 0) goto L_0x014a;
    L_0x0149:
        goto L_0x0169;
    L_0x014a:
        r6 = java.lang.Math.abs(r9);
        r13 = r0.mTouchSlop;
        r13 = (float) r13;
        r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1));
        if (r6 < 0) goto L_0x01eb;
    L_0x0155:
        r6 = java.lang.Math.abs(r9);
        r13 = java.lang.Math.abs(r3);
        r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1));
        if (r6 <= 0) goto L_0x01eb;
    L_0x0161:
        r6 = r0.mDragDirection;
        if (r6 == r12) goto L_0x01eb;
    L_0x0165:
        r0.mDragDirection = r2;
        goto L_0x01eb;
    L_0x0169:
        r0.mDragDirection = r12;
        r2 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
        if (r2 <= 0) goto L_0x018d;
    L_0x016f:
        r2 = r0.mSpinner;
        if (r2 < 0) goto L_0x0183;
    L_0x0173:
        r2 = r0.mEnableOverScrollDrag;
        if (r2 != 0) goto L_0x017b;
    L_0x0177:
        r2 = r0.mEnableRefresh;
        if (r2 == 0) goto L_0x018d;
    L_0x017b:
        r2 = r0.mRefreshContent;
        r2 = r2.canRefresh();
        if (r2 == 0) goto L_0x018d;
    L_0x0183:
        r0.mIsBeingDragged = r11;
        r2 = r0.mTouchSlop;
        r2 = (float) r2;
        r2 = r8 - r2;
        r0.mTouchY = r2;
        goto L_0x01b7;
    L_0x018d:
        r2 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
        if (r2 >= 0) goto L_0x01b7;
    L_0x0191:
        r2 = r0.mSpinner;
        if (r2 > 0) goto L_0x01af;
    L_0x0195:
        r2 = r0.mEnableOverScrollDrag;
        if (r2 != 0) goto L_0x019d;
    L_0x0199:
        r2 = r0.mEnableLoadMore;
        if (r2 == 0) goto L_0x01b7;
    L_0x019d:
        r2 = r0.mState;
        r6 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Loading;
        if (r2 != r6) goto L_0x01a7;
    L_0x01a3:
        r2 = r0.mFooterLocked;
        if (r2 != 0) goto L_0x01af;
    L_0x01a7:
        r2 = r0.mRefreshContent;
        r2 = r2.canLoadMore();
        if (r2 == 0) goto L_0x01b7;
    L_0x01af:
        r0.mIsBeingDragged = r11;
        r2 = r0.mTouchSlop;
        r2 = (float) r2;
        r2 = r2 + r8;
        r0.mTouchY = r2;
    L_0x01b7:
        r2 = r0.mIsBeingDragged;
        if (r2 == 0) goto L_0x01eb;
    L_0x01bb:
        r2 = r0.mTouchY;
        r3 = r8 - r2;
        r2 = r0.mSuperDispatchTouchEvent;
        if (r2 == 0) goto L_0x01c9;
    L_0x01c3:
        r1.setAction(r5);
        super.dispatchTouchEvent(r23);
    L_0x01c9:
        r2 = r0.mKernel;
        r6 = r0.mSpinner;
        if (r6 > 0) goto L_0x01d9;
    L_0x01cf:
        if (r6 != 0) goto L_0x01d6;
    L_0x01d1:
        r6 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
        if (r6 <= 0) goto L_0x01d6;
    L_0x01d5:
        goto L_0x01d9;
    L_0x01d6:
        r6 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullUpToLoad;
        goto L_0x01db;
    L_0x01d9:
        r6 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownToRefresh;
    L_0x01db:
        r2.setState(r6);
        r2 = r22.getParent();
        r6 = r2 instanceof android.view.ViewGroup;
        if (r6 == 0) goto L_0x01eb;
    L_0x01e6:
        r2 = (android.view.ViewGroup) r2;
        r2.requestDisallowInterceptTouchEvent(r11);
    L_0x01eb:
        r2 = r0.mIsBeingDragged;
        if (r2 == 0) goto L_0x02c6;
    L_0x01ef:
        r2 = (int) r3;
        r6 = r0.mTouchSpinner;
        r2 = r2 + r6;
        r6 = r0.mViceState;
        r6 = r6.isHeader;
        if (r6 == 0) goto L_0x01ff;
    L_0x01f9:
        if (r2 < 0) goto L_0x020b;
    L_0x01fb:
        r6 = r0.mLastSpinner;
        if (r6 < 0) goto L_0x020b;
    L_0x01ff:
        r6 = r0.mViceState;
        r6 = r6.isFooter;
        if (r6 == 0) goto L_0x02c1;
    L_0x0205:
        if (r2 > 0) goto L_0x020b;
    L_0x0207:
        r6 = r0.mLastSpinner;
        if (r6 <= 0) goto L_0x02c1;
    L_0x020b:
        r0.mLastSpinner = r2;
        r20 = r23.getEventTime();
        r1 = r0.mFalsifyEvent;
        if (r1 != 0) goto L_0x0230;
    L_0x0215:
        r16 = 0;
        r1 = r0.mTouchX;
        r17 = r1 + r9;
        r1 = r0.mTouchY;
        r19 = 0;
        r12 = r20;
        r14 = r20;
        r18 = r1;
        r1 = android.view.MotionEvent.obtain(r12, r14, r16, r17, r18, r19);
        r0.mFalsifyEvent = r1;
        r1 = r0.mFalsifyEvent;
        super.dispatchTouchEvent(r1);
    L_0x0230:
        r16 = 2;
        r1 = r0.mTouchX;
        r17 = r1 + r9;
        r1 = r0.mTouchY;
        r6 = (float) r2;
        r18 = r1 + r6;
        r19 = 0;
        r12 = r20;
        r14 = r20;
        r1 = android.view.MotionEvent.obtain(r12, r14, r16, r17, r18, r19);
        super.dispatchTouchEvent(r1);
        r6 = r0.mFooterLocked;
        if (r6 == 0) goto L_0x0259;
    L_0x024c:
        r6 = r0.mTouchSlop;
        r6 = (float) r6;
        r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1));
        if (r3 <= 0) goto L_0x0259;
    L_0x0253:
        r3 = r0.mSpinner;
        if (r3 >= 0) goto L_0x0259;
    L_0x0257:
        r0.mFooterLocked = r10;
    L_0x0259:
        if (r2 <= 0) goto L_0x027a;
    L_0x025b:
        r3 = r0.mEnableOverScrollDrag;
        if (r3 != 0) goto L_0x0263;
    L_0x025f:
        r3 = r0.mEnableRefresh;
        if (r3 == 0) goto L_0x027a;
    L_0x0263:
        r3 = r0.mRefreshContent;
        r3 = r3.canRefresh();
        if (r3 == 0) goto L_0x027a;
    L_0x026b:
        r0.mLastTouchY = r8;
        r0.mTouchY = r8;
        r0.mTouchSpinner = r10;
        r2 = r0.mKernel;
        r3 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownToRefresh;
        r2.setState(r3);
    L_0x0278:
        r2 = 0;
        goto L_0x029a;
    L_0x027a:
        if (r2 >= 0) goto L_0x029a;
    L_0x027c:
        r3 = r0.mEnableOverScrollDrag;
        if (r3 != 0) goto L_0x0284;
    L_0x0280:
        r3 = r0.mEnableLoadMore;
        if (r3 == 0) goto L_0x029a;
    L_0x0284:
        r3 = r0.mRefreshContent;
        r3 = r3.canLoadMore();
        if (r3 == 0) goto L_0x029a;
    L_0x028c:
        r0.mLastTouchY = r8;
        r0.mTouchY = r8;
        r0.mTouchSpinner = r10;
        r2 = r0.mKernel;
        r3 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullUpToLoad;
        r2.setState(r3);
        goto L_0x0278;
    L_0x029a:
        r3 = r0.mViceState;
        r3 = r3.isHeader;
        if (r3 == 0) goto L_0x02a2;
    L_0x02a0:
        if (r2 < 0) goto L_0x02aa;
    L_0x02a2:
        r3 = r0.mViceState;
        r3 = r3.isFooter;
        if (r3 == 0) goto L_0x02b2;
    L_0x02a8:
        if (r2 <= 0) goto L_0x02b2;
    L_0x02aa:
        r1 = r0.mSpinner;
        if (r1 == 0) goto L_0x02b1;
    L_0x02ae:
        r0.moveSpinnerInfinitely(r7);
    L_0x02b1:
        return r11;
    L_0x02b2:
        r3 = r0.mFalsifyEvent;
        if (r3 == 0) goto L_0x02be;
    L_0x02b6:
        r0.mFalsifyEvent = r4;
        r1.setAction(r5);
        super.dispatchTouchEvent(r1);
    L_0x02be:
        r1.recycle();
    L_0x02c1:
        r1 = (float) r2;
        r0.moveSpinnerInfinitely(r1);
        return r11;
    L_0x02c6:
        r2 = r0.mFooterLocked;
        if (r2 == 0) goto L_0x0321;
    L_0x02ca:
        r2 = r0.mTouchSlop;
        r2 = (float) r2;
        r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1));
        if (r2 <= 0) goto L_0x0321;
    L_0x02d1:
        r2 = r0.mSpinner;
        if (r2 >= 0) goto L_0x0321;
    L_0x02d5:
        r0.mFooterLocked = r10;
        goto L_0x0321;
    L_0x02d8:
        r2 = r0.mVelocityTracker;
        r2.addMovement(r1);
        r2 = r0.mVelocityTracker;
        r3 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r5 = r0.mMaximumVelocity;
        r5 = (float) r5;
        r2.computeCurrentVelocity(r3, r5);
        r2 = r0.mVelocityTracker;
        r2 = r2.getYVelocity();
        r2 = (int) r2;
        r0.mCurrentVelocity = r2;
        r0.startFlingIfNeed(r7);
    L_0x02f3:
        r2 = r0.mVelocityTracker;
        r2.clear();
        r2 = 110; // 0x6e float:1.54E-43 double:5.43E-322;
        r0.mDragDirection = r2;
        r2 = r0.mFalsifyEvent;
        if (r2 == 0) goto L_0x0317;
    L_0x0300:
        r2.recycle();
        r0.mFalsifyEvent = r4;
        r4 = r23.getEventTime();
        r7 = r0.mTouchX;
        r9 = 0;
        r2 = r4;
        r2 = android.view.MotionEvent.obtain(r2, r4, r6, r7, r8, r9);
        super.dispatchTouchEvent(r2);
        r2.recycle();
    L_0x0317:
        r22.overSpinner();
        r2 = r0.mIsBeingDragged;
        if (r2 == 0) goto L_0x0321;
    L_0x031e:
        r0.mIsBeingDragged = r10;
        return r11;
    L_0x0321:
        r1 = super.dispatchTouchEvent(r23);
        return r1;
    L_0x0326:
        r0.mCurrentVelocity = r10;
        r3 = r0.mVelocityTracker;
        r3.addMovement(r1);
        r3 = r0.mScroller;
        r3.forceFinished(r11);
        r0.mTouchX = r9;
        r0.mTouchY = r8;
        r0.mLastSpinner = r10;
        r3 = r0.mSpinner;
        r0.mTouchSpinner = r3;
        r0.mIsBeingDragged = r10;
        r0.mEnableDisallowIntercept = r10;
        r3 = super.dispatchTouchEvent(r23);
        r0.mSuperDispatchTouchEvent = r3;
        r3 = r0.mState;
        r4 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.TwoLevel;
        if (r3 != r4) goto L_0x037b;
    L_0x034c:
        r3 = r22.getMeasuredHeight();
        r4 = r0.mFloorBottomDragLayoutRate;
        r5 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r6 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1));
        if (r6 > 0) goto L_0x0368;
    L_0x0358:
        r6 = r0.mTouchY;
        r7 = (float) r3;
        r4 = r5 - r4;
        r7 = r7 * r4;
        r4 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1));
        if (r4 >= 0) goto L_0x0368;
    L_0x0363:
        r0.mDragDirection = r2;
        r1 = r0.mSuperDispatchTouchEvent;
        return r1;
    L_0x0368:
        r4 = r0.mFloorBottomDragLayoutRate;
        r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1));
        if (r5 <= 0) goto L_0x037b;
    L_0x036e:
        r5 = r0.mTouchY;
        r3 = (float) r3;
        r3 = r3 - r4;
        r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1));
        if (r3 >= 0) goto L_0x037b;
    L_0x0376:
        r0.mDragDirection = r2;
        r1 = r0.mSuperDispatchTouchEvent;
        return r1;
    L_0x037b:
        r2 = r0.mRefreshContent;
        if (r2 == 0) goto L_0x0382;
    L_0x037f:
        r2.onActionDown(r1);
    L_0x0382:
        return r11;
    L_0x0383:
        return r10;
    L_0x0384:
        r1 = super.dispatchTouchEvent(r23);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void requestDisallowInterceptTouchEvent(boolean z) {
        View scrollableView = this.mRefreshContent.getScrollableView();
        if ((VERSION.SDK_INT >= 21 || !(scrollableView instanceof AbsListView)) && ViewCompat.isNestedScrollingEnabled(scrollableView)) {
            this.mEnableDisallowIntercept = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    protected boolean startFlingIfNeed(float f) {
        if (f == 0.0f) {
            f = (float) this.mCurrentVelocity;
        }
        if (VERSION.SDK_INT > 27 && this.mRefreshContent != null) {
            getScaleY();
            View view = this.mRefreshContent.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f = -f;
            }
        }
        if (Math.abs(f) > ((float) this.mMinimumVelocity)) {
            int i = this.mSpinner;
            if (((float) i) * f < 0.0f) {
                RefreshState refreshState = this.mState;
                if (!(refreshState == RefreshState.Refreshing || refreshState == RefreshState.Loading)) {
                    if (i >= 0 || !this.mFooterNoMoreData) {
                        if (this.mState.isReleaseToOpening) {
                            return true;
                        }
                    }
                }
                this.animationRunnable = new FlingRunnable(f).start();
                return true;
            }
            if ((f < 0.0f && ((this.mEnableOverScrollBounce && (this.mEnableLoadMore || this.mEnableOverScrollDrag)) || ((this.mState == RefreshState.Loading && this.mSpinner >= 0) || (this.mEnableAutoLoadMore && isEnableRefreshOrLoadMore(this.mEnableLoadMore))))) || (f > 0.0f && ((this.mEnableOverScrollBounce && this.mEnableRefresh) || this.mEnableOverScrollDrag || (this.mState == RefreshState.Refreshing && this.mSpinner <= 0)))) {
                this.mVerticalPermit = false;
                this.mScroller.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.mScroller.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    protected boolean interceptAnimatorByAction(int i) {
        boolean z = true;
        if (i == 0) {
            if (this.reboundAnimator != 0) {
                i = this.mState;
                if (!(i.isFinishing || i == RefreshState.TwoLevelReleased || i == RefreshState.RefreshReleased)) {
                    if (i != RefreshState.LoadReleased) {
                        if (i == RefreshState.PullDownCanceled) {
                            this.mKernel.setState(RefreshState.PullDownToRefresh);
                        } else if (i == RefreshState.PullUpCanceled) {
                            this.mKernel.setState(RefreshState.PullUpToLoad);
                        }
                        this.reboundAnimator.setDuration(0);
                        this.reboundAnimator.cancel();
                        this.reboundAnimator = null;
                    }
                }
                return true;
            }
            this.animationRunnable = null;
        }
        if (this.reboundAnimator == 0) {
            z = false;
        }
        return z;
    }

    protected void notifyStateChanged(RefreshState refreshState) {
        RefreshState refreshState2 = this.mState;
        if (refreshState2 != refreshState) {
            this.mState = refreshState;
            this.mViceState = refreshState;
            OnStateChangedListener onStateChangedListener = this.mRefreshHeader;
            OnStateChangedListener onStateChangedListener2 = this.mRefreshFooter;
            OnStateChangedListener onStateChangedListener3 = this.mOnMultiPurposeListener;
            if (onStateChangedListener != null) {
                onStateChangedListener.onStateChanged(this, refreshState2, refreshState);
            }
            if (onStateChangedListener2 != null) {
                onStateChangedListener2.onStateChanged(this, refreshState2, refreshState);
            }
            if (onStateChangedListener3 != null) {
                onStateChangedListener3.onStateChanged(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.mFooterLocked = null;
            }
        } else if (this.mViceState != refreshState2) {
            this.mViceState = refreshState2;
        }
    }

    protected void setStateDirectLoading(boolean z) {
        if (this.mState != RefreshState.Loading) {
            int i;
            this.mLastOpenTime = System.currentTimeMillis();
            this.mFooterLocked = true;
            notifyStateChanged(RefreshState.Loading);
            OnLoadMoreListener onLoadMoreListener = this.mLoadMoreListener;
            if (onLoadMoreListener != null) {
                if (z) {
                    onLoadMoreListener.onLoadMore(this);
                }
            } else if (this.mOnMultiPurposeListener == null) {
                finishLoadMore(2000);
            }
            RefreshInternal refreshInternal = this.mRefreshFooter;
            if (refreshInternal != null) {
                i = this.mFooterHeight;
                refreshInternal.onStartAnimator(this, i, (int) (this.mFooterMaxDragRate * ((float) i)));
            }
            onLoadMoreListener = this.mOnMultiPurposeListener;
            if (onLoadMoreListener != null && (this.mRefreshFooter instanceof RefreshFooter)) {
                if (z) {
                    onLoadMoreListener.onLoadMore(this);
                }
                z = this.mOnMultiPurposeListener;
                RefreshFooter refreshFooter = (RefreshFooter) this.mRefreshFooter;
                i = this.mFooterHeight;
                z.onFooterStartAnimator(refreshFooter, i, (int) (this.mFooterMaxDragRate * ((float) i)));
            }
        }
    }

    protected void setStateLoading(final boolean z) {
        Object anonymousClass1 = new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.setStateDirectLoading(z);
                }
            }
        };
        notifyStateChanged(RefreshState.LoadReleased);
        z = this.mKernel.animSpinner(-this.mFooterHeight);
        if (z) {
            z.addListener(anonymousClass1);
        }
        RefreshInternal refreshInternal = this.mRefreshFooter;
        if (refreshInternal != null) {
            int i = this.mFooterHeight;
            refreshInternal.onReleased(this, i, (int) (this.mFooterMaxDragRate * ((float) i)));
        }
        OnMultiPurposeListener onMultiPurposeListener = this.mOnMultiPurposeListener;
        if (onMultiPurposeListener != null) {
            RefreshInternal refreshInternal2 = this.mRefreshFooter;
            if (refreshInternal2 instanceof RefreshFooter) {
                RefreshFooter refreshFooter = (RefreshFooter) refreshInternal2;
                int i2 = this.mFooterHeight;
                onMultiPurposeListener.onFooterReleased(refreshFooter, i2, (int) (this.mFooterMaxDragRate * ((float) i2)));
            }
        }
        if (!z) {
            anonymousClass1.onAnimationEnd(false);
        }
    }

    protected void setStateRefreshing(final boolean z) {
        Object anonymousClass2 = new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.mLastOpenTime = System.currentTimeMillis();
                    SmartRefreshLayout.this.notifyStateChanged(RefreshState.Refreshing);
                    animator = SmartRefreshLayout.this;
                    OnRefreshListener onRefreshListener = animator.mRefreshListener;
                    if (onRefreshListener != null) {
                        if (z) {
                            onRefreshListener.onRefresh(animator);
                        }
                    } else if (animator.mOnMultiPurposeListener == null) {
                        animator.finishRefresh(3000);
                    }
                    animator = SmartRefreshLayout.this;
                    RefreshInternal refreshInternal = animator.mRefreshHeader;
                    if (refreshInternal != null) {
                        int i = animator.mHeaderHeight;
                        refreshInternal.onStartAnimator(animator, i, (int) (animator.mHeaderMaxDragRate * ((float) i)));
                    }
                    animator = SmartRefreshLayout.this;
                    onRefreshListener = animator.mOnMultiPurposeListener;
                    if (onRefreshListener != null && (animator.mRefreshHeader instanceof RefreshHeader)) {
                        if (z) {
                            onRefreshListener.onRefresh(animator);
                        }
                        animator = SmartRefreshLayout.this;
                        OnMultiPurposeListener onMultiPurposeListener = animator.mOnMultiPurposeListener;
                        RefreshHeader refreshHeader = (RefreshHeader) animator.mRefreshHeader;
                        int i2 = animator.mHeaderHeight;
                        onMultiPurposeListener.onHeaderStartAnimator(refreshHeader, i2, (int) (animator.mHeaderMaxDragRate * ((float) i2)));
                    }
                }
            }
        };
        notifyStateChanged(RefreshState.RefreshReleased);
        z = this.mKernel.animSpinner(this.mHeaderHeight);
        if (z) {
            z.addListener(anonymousClass2);
        }
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (refreshInternal != null) {
            int i = this.mHeaderHeight;
            refreshInternal.onReleased(this, i, (int) (this.mHeaderMaxDragRate * ((float) i)));
        }
        OnMultiPurposeListener onMultiPurposeListener = this.mOnMultiPurposeListener;
        if (onMultiPurposeListener != null) {
            RefreshInternal refreshInternal2 = this.mRefreshHeader;
            if (refreshInternal2 instanceof RefreshHeader) {
                RefreshHeader refreshHeader = (RefreshHeader) refreshInternal2;
                int i2 = this.mHeaderHeight;
                onMultiPurposeListener.onHeaderReleased(refreshHeader, i2, (int) (this.mHeaderMaxDragRate * ((float) i2)));
            }
        }
        if (!z) {
            anonymousClass2.onAnimationEnd(false);
        }
    }

    protected void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.mState;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            notifyStateChanged(RefreshState.None);
        }
        if (this.mViceState != refreshState) {
            this.mViceState = refreshState;
        }
    }

    protected boolean isEnableTranslationContent(boolean z, RefreshInternal refreshInternal) {
        if (!(z || this.mEnablePureScrollMode || refreshInternal == null)) {
            if (refreshInternal.getSpinnerStyle() != SpinnerStyle.FixedBehind) {
                return false;
            }
        }
        return true;
    }

    protected boolean isEnableRefreshOrLoadMore(boolean z) {
        return z && !this.mEnablePureScrollMode;
    }

    protected ValueAnimator animSpinner(int i, int i2, Interpolator interpolator, int i3) {
        if (this.mSpinner == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.reboundAnimator;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0);
            this.reboundAnimator.cancel();
            this.reboundAnimator = null;
        }
        this.animationRunnable = null;
        this.reboundAnimator = ValueAnimator.ofInt(new int[]{this.mSpinner, i});
        this.reboundAnimator.setDuration((long) i3);
        this.reboundAnimator.setInterpolator(interpolator);
        this.reboundAnimator.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    RefreshState refreshState;
                    animator = SmartRefreshLayout.this;
                    animator.reboundAnimator = null;
                    if (animator.mSpinner == 0) {
                        refreshState = animator.mState;
                        RefreshState refreshState2 = RefreshState.None;
                        if (!(refreshState == refreshState2 || refreshState.isOpening || refreshState.isDragging)) {
                            animator.notifyStateChanged(refreshState2);
                        }
                    }
                    animator = SmartRefreshLayout.this;
                    refreshState = animator.mState;
                    if (refreshState != animator.mViceState) {
                        animator.setViceState(refreshState);
                    }
                }
            }
        });
        this.reboundAnimator.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.reboundAnimator != null) {
                    smartRefreshLayout.mKernel.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
                }
            }
        });
        this.reboundAnimator.setStartDelay((long) i2);
        this.reboundAnimator.start();
        return this.reboundAnimator;
    }

    protected void animSpinnerBounce(float f) {
        if (this.reboundAnimator == null) {
            if (f > 0.0f) {
                RefreshState refreshState = this.mState;
                if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel) {
                    this.animationRunnable = new BounceRunnable(f, this.mHeaderHeight);
                    return;
                }
            }
            if (f < 0.0f && (this.mState == RefreshState.Loading || ((this.mEnableFooterFollowWhenNoMoreData && this.mFooterNoMoreData && this.mFooterNoMoreDataEffective && isEnableRefreshOrLoadMore(this.mEnableLoadMore)) || (this.mEnableAutoLoadMore && !this.mFooterNoMoreData && isEnableRefreshOrLoadMore(this.mEnableLoadMore) && this.mState != RefreshState.Refreshing)))) {
                this.animationRunnable = new BounceRunnable(f, -this.mFooterHeight);
            } else if (this.mSpinner == 0 && this.mEnableOverScrollBounce) {
                this.animationRunnable = new BounceRunnable(f, 0);
            }
        }
    }

    protected void overSpinner() {
        RefreshState refreshState = this.mState;
        int measuredHeight;
        if (refreshState == RefreshState.TwoLevel) {
            measuredHeight = getMeasuredHeight();
            float f = this.mFloorOpenLayoutRate;
            measuredHeight = f > 1.0f ? (int) f : (int) (((float) measuredHeight) * f);
            if (this.mCurrentVelocity > -1000 && this.mSpinner > measuredHeight / 2) {
                ValueAnimator animSpinner = this.mKernel.animSpinner(measuredHeight);
                if (animSpinner != null) {
                    animSpinner.setDuration((long) this.mFloorDuration);
                    return;
                }
                return;
            } else if (this.mIsBeingDragged) {
                this.mKernel.finishTwoLevel();
                return;
            } else {
                return;
            }
        }
        int i;
        if (refreshState != RefreshState.Loading) {
            if (!this.mEnableFooterFollowWhenNoMoreData || !this.mFooterNoMoreData || !this.mFooterNoMoreDataEffective || this.mSpinner >= 0 || !isEnableRefreshOrLoadMore(this.mEnableLoadMore)) {
                refreshState = this.mState;
                if (refreshState == RefreshState.Refreshing) {
                    measuredHeight = this.mSpinner;
                    i = this.mHeaderHeight;
                    if (measuredHeight > i) {
                        this.mKernel.animSpinner(i);
                        return;
                    } else if (measuredHeight < 0) {
                        this.mKernel.animSpinner(0);
                        return;
                    } else {
                        return;
                    }
                } else if (refreshState == RefreshState.PullDownToRefresh) {
                    this.mKernel.setState(RefreshState.PullDownCanceled);
                    return;
                } else if (refreshState == RefreshState.PullUpToLoad) {
                    this.mKernel.setState(RefreshState.PullUpCanceled);
                    return;
                } else if (refreshState == RefreshState.ReleaseToRefresh) {
                    this.mKernel.setState(RefreshState.Refreshing);
                    return;
                } else if (refreshState == RefreshState.ReleaseToLoad) {
                    this.mKernel.setState(RefreshState.Loading);
                    return;
                } else if (refreshState == RefreshState.ReleaseToTwoLevel) {
                    this.mKernel.setState(RefreshState.TwoLevelReleased);
                    return;
                } else if (refreshState == RefreshState.RefreshReleased) {
                    if (this.reboundAnimator == null) {
                        this.mKernel.animSpinner(this.mHeaderHeight);
                        return;
                    }
                    return;
                } else if (refreshState != RefreshState.LoadReleased) {
                    RefreshState refreshState2 = RefreshState.LoadFinish;
                    if (refreshState == refreshState2) {
                        this.mViceState = refreshState2;
                        return;
                    } else if (this.mSpinner != 0) {
                        this.mKernel.animSpinner(0);
                        return;
                    } else {
                        return;
                    }
                } else if (this.reboundAnimator == null) {
                    this.mKernel.animSpinner(-this.mFooterHeight);
                    return;
                } else {
                    return;
                }
            }
        }
        measuredHeight = this.mSpinner;
        i = this.mFooterHeight;
        if (measuredHeight < (-i)) {
            this.mKernel.animSpinner(-i);
        } else if (measuredHeight > 0) {
            this.mKernel.animSpinner(0);
        }
    }

    protected void moveSpinnerInfinitely(float f) {
        float f2;
        if (this.mNestedInProgress && !this.mEnableLoadMoreWhenContentNotFull && f < 0.0f && !this.mRefreshContent.canLoadMore()) {
            f = 0.0f;
        }
        if (f > ((float) (this.mScreenHeightPixels * 5)) && getTag() == null) {
            f2 = this.mLastTouchY;
            int i = this.mScreenHeightPixels;
            if (f2 < ((float) i) / 6.0f && this.mLastTouchX < ((float) i) / 16.0f) {
                CharSequence charSequence = "你这么死拉，臣妾做不到啊！";
                Toast.makeText(getContext(), charSequence, 0).show();
                setTag(charSequence);
            }
        }
        int measuredHeight;
        float f3;
        if (this.mState == RefreshState.TwoLevel && f > 0.0f && this.mRefreshContent != null) {
            measuredHeight = getMeasuredHeight();
            f3 = this.mFloorOpenLayoutRate;
            this.mKernel.moveSpinner(Math.min((int) f, f3 > 1.0f ? (int) f3 : (int) (((float) measuredHeight) * f3)), true);
        } else if (this.mState == RefreshState.Refreshing && f >= 0.0f) {
            measuredHeight = this.mHeaderHeight;
            if (f < ((float) measuredHeight)) {
                this.mKernel.moveSpinner((int) f, true);
            } else {
                f3 = (this.mHeaderMaxDragRate - 1.0f) * ((float) measuredHeight);
                measuredHeight = Math.max((this.mScreenHeightPixels * 4) / 3, getHeight());
                r8 = this.mHeaderHeight;
                f2 = (float) (measuredHeight - r8);
                r8 = Math.max(0.0f, (f - ((float) r8)) * this.mDragRate);
                r9 = -r8;
                if (f2 == 0.0f) {
                    f2 = 1.0f;
                }
                this.mKernel.moveSpinner(((int) Math.min(f3 * (1.0f - ((float) Math.pow(100.0d, (double) (r9 / f2)))), r8)) + this.mHeaderHeight, true);
            }
        } else if (f < 0.0f && (this.mState == RefreshState.Loading || ((this.mEnableFooterFollowWhenNoMoreData && this.mFooterNoMoreData && this.mFooterNoMoreDataEffective && isEnableRefreshOrLoadMore(this.mEnableLoadMore)) || (this.mEnableAutoLoadMore && !this.mFooterNoMoreData && isEnableRefreshOrLoadMore(this.mEnableLoadMore))))) {
            measuredHeight = this.mFooterHeight;
            if (f > ((float) (-measuredHeight))) {
                this.mKernel.moveSpinner((int) f, true);
            } else {
                f3 = (this.mFooterMaxDragRate - 1.0f) * ((float) measuredHeight);
                measuredHeight = Math.max((this.mScreenHeightPixels * 4) / 3, getHeight());
                r8 = this.mFooterHeight;
                f2 = (float) (measuredHeight - r8);
                r8 = -Math.min(0.0f, (((float) r8) + f) * this.mDragRate);
                r9 = -r8;
                if (f2 == 0.0f) {
                    f2 = 1.0f;
                }
                this.mKernel.moveSpinner(((int) (-Math.min(f3 * (1.0f - ((float) Math.pow(100.0d, (double) (r9 / f2)))), r8))) - this.mFooterHeight, true);
            }
        } else if (f >= 0.0f) {
            f2 = this.mHeaderMaxDragRate * ((float) this.mHeaderHeight);
            f3 = (float) Math.max(this.mScreenHeightPixels / 2, getHeight());
            r8 = Math.max(0.0f, this.mDragRate * f);
            r9 = -r8;
            if (f3 == 0.0f) {
                f3 = 1.0f;
            }
            this.mKernel.moveSpinner((int) Math.min(f2 * (1.0f - ((float) Math.pow(100.0d, (double) (r9 / f3)))), r8), true);
        } else {
            f2 = this.mFooterMaxDragRate * ((float) this.mFooterHeight);
            f3 = (float) Math.max(this.mScreenHeightPixels / 2, getHeight());
            r8 = -Math.min(0.0f, this.mDragRate * f);
            r9 = -r8;
            if (f3 == 0.0f) {
                f3 = 1.0f;
            }
            this.mKernel.moveSpinner((int) (-Math.min(f2 * (1.0f - ((float) Math.pow(100.0d, (double) (r9 / f3)))), r8)), true);
        }
        if (this.mEnableAutoLoadMore && !this.mFooterNoMoreData && isEnableRefreshOrLoadMore(this.mEnableLoadMore) && f < 0.0f) {
            f = this.mState;
            if (f != RefreshState.Refreshing && f != RefreshState.Loading && f != RefreshState.LoadFinish) {
                if (this.mDisableContentWhenLoading != null) {
                    this.animationRunnable = 0.0f;
                    this.mKernel.animSpinner(-this.mFooterHeight);
                }
                setStateDirectLoading(false);
                this.mHandler.postDelayed(new Runnable() {
                    public void run() {
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        OnLoadMoreListener onLoadMoreListener = smartRefreshLayout.mLoadMoreListener;
                        if (onLoadMoreListener != null) {
                            onLoadMoreListener.onLoadMore(smartRefreshLayout);
                        } else if (smartRefreshLayout.mOnMultiPurposeListener == null) {
                            smartRefreshLayout.finishLoadMore(2000);
                        }
                        RefreshLayout refreshLayout = SmartRefreshLayout.this;
                        onLoadMoreListener = refreshLayout.mOnMultiPurposeListener;
                        if (onLoadMoreListener != null) {
                            onLoadMoreListener.onLoadMore(refreshLayout);
                        }
                    }
                }, (long) this.mReboundDuration);
            }
        }
    }

    public android.view.ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getNestedScrollAxes() {
        return this.mNestedParent.getNestedScrollAxes();
    }

    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i) {
        view = (isEnabled() == null || isNestedScrollingEnabled() == null || (i & 2) == null) ? null : true;
        if (view != null) {
            if (this.mEnableOverScrollDrag != null || this.mEnableRefresh != null) {
                return true;
            }
            if (this.mEnableLoadMore != null) {
                return true;
            }
        }
        return null;
    }

    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i) {
        this.mNestedParent.onNestedScrollAccepted(view, view2, i);
        this.mNestedChild.startNestedScroll(i & 2);
        this.mTotalUnconsumed = this.mSpinner;
        this.mNestedInProgress = true;
        interceptAnimatorByAction(null);
    }

    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr) {
        view = this.mTotalUnconsumed;
        if (i2 * view > 0) {
            if (Math.abs(i2) > Math.abs(this.mTotalUnconsumed)) {
                view = this.mTotalUnconsumed;
                this.mTotalUnconsumed = 0;
            } else {
                this.mTotalUnconsumed -= i2;
                view = i2;
            }
            moveSpinnerInfinitely((float) this.mTotalUnconsumed);
        } else if (i2 <= 0 || !this.mFooterLocked) {
            view = null;
        } else {
            this.mTotalUnconsumed = view - i2;
            moveSpinnerInfinitely((float) this.mTotalUnconsumed);
            view = i2;
        }
        this.mNestedChild.dispatchNestedPreScroll(i, i2 - view, iArr, null);
        iArr[1] = iArr[1] + view;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onNestedScroll(@androidx.annotation.NonNull android.view.View r7, int r8, int r9, int r10, int r11) {
        /*
        r6 = this;
        r0 = r6.mNestedChild;
        r5 = r6.mParentOffsetInWindow;
        r1 = r8;
        r2 = r9;
        r3 = r10;
        r4 = r11;
        r7 = r0.dispatchNestedScroll(r1, r2, r3, r4, r5);
        r8 = r6.mParentOffsetInWindow;
        r10 = 1;
        r8 = r8[r10];
        r11 = r11 + r8;
        if (r11 >= 0) goto L_0x0030;
    L_0x0014:
        r8 = r6.mEnableRefresh;
        if (r8 != 0) goto L_0x001c;
    L_0x0018:
        r8 = r6.mEnableOverScrollDrag;
        if (r8 == 0) goto L_0x0030;
    L_0x001c:
        r8 = r6.mTotalUnconsumed;
        if (r8 != 0) goto L_0x004e;
    L_0x0020:
        r8 = r6.mScrollBoundaryDecider;
        if (r8 == 0) goto L_0x004e;
    L_0x0024:
        r0 = r6.mRefreshContent;
        r0 = r0.getView();
        r8 = r8.canRefresh(r0);
        if (r8 != 0) goto L_0x004e;
    L_0x0030:
        if (r11 <= 0) goto L_0x007c;
    L_0x0032:
        r8 = r6.mEnableLoadMore;
        if (r8 != 0) goto L_0x003a;
    L_0x0036:
        r8 = r6.mEnableOverScrollDrag;
        if (r8 == 0) goto L_0x007c;
    L_0x003a:
        r8 = r6.mTotalUnconsumed;
        if (r8 != 0) goto L_0x004e;
    L_0x003e:
        r8 = r6.mScrollBoundaryDecider;
        if (r8 == 0) goto L_0x004e;
    L_0x0042:
        r0 = r6.mRefreshContent;
        r0 = r0.getView();
        r8 = r8.canLoadMore(r0);
        if (r8 == 0) goto L_0x007c;
    L_0x004e:
        r8 = r6.mViceState;
        r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.None;
        if (r8 == r0) goto L_0x0058;
    L_0x0054:
        r8 = r8.isOpening;
        if (r8 == 0) goto L_0x0073;
    L_0x0058:
        r8 = r6.mKernel;
        if (r11 <= 0) goto L_0x005f;
    L_0x005c:
        r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullUpToLoad;
        goto L_0x0061;
    L_0x005f:
        r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownToRefresh;
    L_0x0061:
        r8.setState(r0);
        if (r7 != 0) goto L_0x0073;
    L_0x0066:
        r7 = r6.getParent();
        r8 = r7 instanceof android.view.ViewGroup;
        if (r8 == 0) goto L_0x0073;
    L_0x006e:
        r7 = (android.view.ViewGroup) r7;
        r7.requestDisallowInterceptTouchEvent(r10);
    L_0x0073:
        r7 = r6.mTotalUnconsumed;
        r7 = r7 - r11;
        r6.mTotalUnconsumed = r7;
        r7 = (float) r7;
        r6.moveSpinnerInfinitely(r7);
    L_0x007c:
        r7 = r6.mFooterLocked;
        if (r7 == 0) goto L_0x0085;
    L_0x0080:
        if (r9 >= 0) goto L_0x0085;
    L_0x0082:
        r7 = 0;
        r6.mFooterLocked = r7;
    L_0x0085:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout.onNestedScroll(android.view.View, int, int, int, int):void");
    }

    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        if ((this.mFooterLocked == null || f2 <= null) && startFlingIfNeed(-f2) == null) {
            if (this.mNestedChild.dispatchNestedPreFling(f, f2) == null) {
                return null;
            }
        }
        return true;
    }

    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        return this.mNestedChild.dispatchNestedFling(f, f2, z);
    }

    public void onStopNestedScroll(@NonNull View view) {
        this.mNestedParent.onStopNestedScroll(view);
        this.mNestedInProgress = false;
        this.mTotalUnconsumed = 0;
        overSpinner();
        this.mNestedChild.stopNestedScroll();
    }

    public void setNestedScrollingEnabled(boolean z) {
        this.mEnableNestedScrolling = z;
        this.mNestedChild.setNestedScrollingEnabled(z);
    }

    public boolean isNestedScrollingEnabled() {
        return this.mEnableNestedScrolling && (this.mEnableOverScrollDrag || this.mEnableRefresh || this.mEnableLoadMore);
    }

    public RefreshLayout setHeaderHeight(float f) {
        int dp2px = SmartUtil.dp2px(f);
        if (dp2px != this.mHeaderHeight && this.mHeaderHeightStatus.canReplaceWith(DimensionStatus.CodeExact)) {
            this.mHeaderHeight = dp2px;
            f = this.mRefreshHeader;
            if (f != null && this.mAttachedToWindow && this.mHeaderHeightStatus.notified) {
                int i;
                f = f.getSpinnerStyle();
                if (!(f == SpinnerStyle.MatchLayout || f.scale)) {
                    View view = this.mRefreshHeader.getView();
                    android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    MarginLayoutParams marginLayoutParams = layoutParams instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams : sDefaultMarginLP;
                    int i2 = 0;
                    view.measure(MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), MeasureSpec.makeMeasureSpec(Math.max((this.mHeaderHeight - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i3 = marginLayoutParams.leftMargin;
                    i = marginLayoutParams.topMargin + this.mHeaderInsetStart;
                    if (f == SpinnerStyle.Translate) {
                        i2 = this.mHeaderHeight;
                    }
                    i -= i2;
                    view.layout(i3, i, view.getMeasuredWidth() + i3, view.getMeasuredHeight() + i);
                }
                this.mHeaderHeightStatus = DimensionStatus.CodeExact;
                f = this.mRefreshHeader;
                RefreshKernel refreshKernel = this.mKernel;
                i = this.mHeaderHeight;
                f.onInitialized(refreshKernel, i, (int) (this.mHeaderMaxDragRate * ((float) i)));
            } else {
                this.mHeaderHeightStatus = DimensionStatus.CodeExactUnNotify;
            }
        }
        return this;
    }

    public RefreshLayout setFooterHeight(float f) {
        int dp2px = SmartUtil.dp2px(f);
        if (dp2px != this.mFooterHeight && this.mFooterHeightStatus.canReplaceWith(DimensionStatus.CodeExact)) {
            this.mFooterHeight = dp2px;
            f = this.mRefreshFooter;
            if (f != null && this.mAttachedToWindow && this.mFooterHeightStatus.notified) {
                int measuredHeight;
                f = f.getSpinnerStyle();
                if (!(f == SpinnerStyle.MatchLayout || f.scale)) {
                    View view = this.mRefreshFooter.getView();
                    android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    MarginLayoutParams marginLayoutParams = layoutParams instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams : sDefaultMarginLP;
                    int i = 0;
                    view.measure(MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), MeasureSpec.makeMeasureSpec(Math.max((this.mFooterHeight - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i2 = marginLayoutParams.leftMargin;
                    measuredHeight = (marginLayoutParams.topMargin + getMeasuredHeight()) - this.mFooterInsetStart;
                    if (f != SpinnerStyle.Translate) {
                        i = this.mFooterHeight;
                    }
                    measuredHeight -= i;
                    view.layout(i2, measuredHeight, view.getMeasuredWidth() + i2, view.getMeasuredHeight() + measuredHeight);
                }
                this.mFooterHeightStatus = DimensionStatus.CodeExact;
                f = this.mRefreshFooter;
                RefreshKernel refreshKernel = this.mKernel;
                measuredHeight = this.mFooterHeight;
                f.onInitialized(refreshKernel, measuredHeight, (int) (this.mFooterMaxDragRate * ((float) measuredHeight)));
            } else {
                this.mFooterHeightStatus = DimensionStatus.CodeExactUnNotify;
            }
        }
        return this;
    }

    public RefreshLayout setHeaderInsetStart(float f) {
        this.mHeaderInsetStart = SmartUtil.dp2px(f);
        return this;
    }

    public RefreshLayout setFooterInsetStart(float f) {
        this.mFooterInsetStart = SmartUtil.dp2px(f);
        return this;
    }

    public RefreshLayout setDragRate(float f) {
        this.mDragRate = f;
        return this;
    }

    public RefreshLayout setHeaderMaxDragRate(float f) {
        this.mHeaderMaxDragRate = f;
        f = this.mRefreshHeader;
        if (f == null || !this.mAttachedToWindow) {
            this.mHeaderHeightStatus = this.mHeaderHeightStatus.unNotify();
        } else {
            RefreshKernel refreshKernel = this.mKernel;
            int i = this.mHeaderHeight;
            f.onInitialized(refreshKernel, i, (int) (this.mHeaderMaxDragRate * ((float) i)));
        }
        return this;
    }

    public RefreshLayout setFooterMaxDragRate(float f) {
        this.mFooterMaxDragRate = f;
        f = this.mRefreshFooter;
        if (f == null || !this.mAttachedToWindow) {
            this.mFooterHeightStatus = this.mFooterHeightStatus.unNotify();
        } else {
            RefreshKernel refreshKernel = this.mKernel;
            int i = this.mFooterHeight;
            f.onInitialized(refreshKernel, i, (int) (((float) i) * this.mFooterMaxDragRate));
        }
        return this;
    }

    public RefreshLayout setHeaderTriggerRate(float f) {
        this.mHeaderTriggerRate = f;
        return this;
    }

    public RefreshLayout setFooterTriggerRate(float f) {
        this.mFooterTriggerRate = f;
        return this;
    }

    public RefreshLayout setReboundInterpolator(@NonNull Interpolator interpolator) {
        this.mReboundInterpolator = interpolator;
        return this;
    }

    public RefreshLayout setReboundDuration(int i) {
        this.mReboundDuration = i;
        return this;
    }

    public RefreshLayout setEnableLoadMore(boolean z) {
        this.mManualLoadMore = true;
        this.mEnableLoadMore = z;
        return this;
    }

    public RefreshLayout setEnableRefresh(boolean z) {
        this.mEnableRefresh = z;
        return this;
    }

    public RefreshLayout setEnableHeaderTranslationContent(boolean z) {
        this.mEnableHeaderTranslationContent = z;
        this.mManualHeaderTranslationContent = true;
        return this;
    }

    public RefreshLayout setEnableFooterTranslationContent(boolean z) {
        this.mEnableFooterTranslationContent = z;
        this.mManualFooterTranslationContent = true;
        return this;
    }

    public RefreshLayout setEnableAutoLoadMore(boolean z) {
        this.mEnableAutoLoadMore = z;
        return this;
    }

    public RefreshLayout setEnableOverScrollBounce(boolean z) {
        this.mEnableOverScrollBounce = z;
        return this;
    }

    public RefreshLayout setEnablePureScrollMode(boolean z) {
        this.mEnablePureScrollMode = z;
        return this;
    }

    public RefreshLayout setEnableScrollContentWhenLoaded(boolean z) {
        this.mEnableScrollContentWhenLoaded = z;
        return this;
    }

    public RefreshLayout setEnableScrollContentWhenRefreshed(boolean z) {
        this.mEnableScrollContentWhenRefreshed = z;
        return this;
    }

    public RefreshLayout setEnableLoadMoreWhenContentNotFull(boolean z) {
        this.mEnableLoadMoreWhenContentNotFull = z;
        RefreshContent refreshContent = this.mRefreshContent;
        if (refreshContent != null) {
            refreshContent.setEnableLoadMoreWhenContentNotFull(z);
        }
        return this;
    }

    public RefreshLayout setEnableOverScrollDrag(boolean z) {
        this.mEnableOverScrollDrag = z;
        return this;
    }

    @Deprecated
    public RefreshLayout setEnableFooterFollowWhenLoadFinished(boolean z) {
        this.mEnableFooterFollowWhenNoMoreData = z;
        return this;
    }

    public RefreshLayout setEnableFooterFollowWhenNoMoreData(boolean z) {
        this.mEnableFooterFollowWhenNoMoreData = z;
        return this;
    }

    public RefreshLayout setEnableClipHeaderWhenFixedBehind(boolean z) {
        this.mEnableClipHeaderWhenFixedBehind = z;
        return this;
    }

    public RefreshLayout setEnableClipFooterWhenFixedBehind(boolean z) {
        this.mEnableClipFooterWhenFixedBehind = z;
        return this;
    }

    public RefreshLayout setEnableNestedScroll(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    public RefreshLayout setDisableContentWhenRefresh(boolean z) {
        this.mDisableContentWhenRefresh = z;
        return this;
    }

    public RefreshLayout setDisableContentWhenLoading(boolean z) {
        this.mDisableContentWhenLoading = z;
        return this;
    }

    public RefreshLayout setRefreshHeader(@NonNull RefreshHeader refreshHeader) {
        return setRefreshHeader(refreshHeader, 0, 0);
    }

    public RefreshLayout setRefreshHeader(@NonNull RefreshHeader refreshHeader, int i, int i2) {
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (refreshInternal != null) {
            super.removeView(refreshInternal.getView());
        }
        this.mRefreshHeader = refreshHeader;
        this.mHeaderBackgroundColor = 0;
        this.mHeaderNeedTouchEventWhenRefreshing = false;
        this.mHeaderHeightStatus = DimensionStatus.DefaultUnNotify;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        android.view.ViewGroup.LayoutParams layoutParams = new LayoutParams(i, i2);
        i = this.mRefreshHeader.getView().getLayoutParams();
        if ((i instanceof LayoutParams) != 0) {
            layoutParams = (LayoutParams) i;
        }
        if (this.mRefreshHeader.getSpinnerStyle().front != 0) {
            super.addView(this.mRefreshHeader.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(this.mRefreshHeader.getView(), 0, layoutParams);
        }
        refreshHeader = this.mPrimaryColors;
        if (refreshHeader != null) {
            i = this.mRefreshHeader;
            if (i != 0) {
                i.setPrimaryColors(refreshHeader);
            }
        }
        return this;
    }

    public RefreshLayout setRefreshFooter(@NonNull RefreshFooter refreshFooter) {
        return setRefreshFooter(refreshFooter, 0, 0);
    }

    public RefreshLayout setRefreshFooter(@NonNull RefreshFooter refreshFooter, int i, int i2) {
        boolean z;
        android.view.ViewGroup.LayoutParams layoutParams;
        RefreshInternal refreshInternal = this.mRefreshFooter;
        if (refreshInternal != null) {
            super.removeView(refreshInternal.getView());
        }
        this.mRefreshFooter = refreshFooter;
        this.mFooterLocked = false;
        this.mFooterBackgroundColor = 0;
        this.mFooterNoMoreDataEffective = false;
        this.mFooterNeedTouchEventWhenLoading = false;
        this.mFooterHeightStatus = DimensionStatus.DefaultUnNotify;
        if (this.mManualLoadMore) {
            if (!this.mEnableLoadMore) {
                z = false;
                this.mEnableLoadMore = z;
                if (i == 0) {
                    i = -1;
                }
                if (i2 == 0) {
                    i2 = -2;
                }
                layoutParams = new LayoutParams(i, i2);
                i = this.mRefreshFooter.getView().getLayoutParams();
                if ((i instanceof LayoutParams) != 0) {
                    layoutParams = (LayoutParams) i;
                }
                if (this.mRefreshFooter.getSpinnerStyle().front == 0) {
                    super.addView(this.mRefreshFooter.getView(), getChildCount(), layoutParams);
                } else {
                    super.addView(this.mRefreshFooter.getView(), 0, layoutParams);
                }
                refreshFooter = this.mPrimaryColors;
                if (refreshFooter != null) {
                    i = this.mRefreshFooter;
                    if (i != 0) {
                        i.setPrimaryColors(refreshFooter);
                    }
                }
                return this;
            }
        }
        z = true;
        this.mEnableLoadMore = z;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        layoutParams = new LayoutParams(i, i2);
        i = this.mRefreshFooter.getView().getLayoutParams();
        if ((i instanceof LayoutParams) != 0) {
            layoutParams = (LayoutParams) i;
        }
        if (this.mRefreshFooter.getSpinnerStyle().front == 0) {
            super.addView(this.mRefreshFooter.getView(), 0, layoutParams);
        } else {
            super.addView(this.mRefreshFooter.getView(), getChildCount(), layoutParams);
        }
        refreshFooter = this.mPrimaryColors;
        if (refreshFooter != null) {
            i = this.mRefreshFooter;
            if (i != 0) {
                i.setPrimaryColors(refreshFooter);
            }
        }
        return this;
    }

    public RefreshLayout setRefreshContent(@NonNull View view) {
        return setRefreshContent(view, 0, 0);
    }

    public RefreshLayout setRefreshContent(@NonNull View view, int i, int i2) {
        RefreshContent refreshContent = this.mRefreshContent;
        if (refreshContent != null) {
            super.removeView(refreshContent.getView());
        }
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -1;
        }
        android.view.ViewGroup.LayoutParams layoutParams = new LayoutParams(i, i2);
        i = view.getLayoutParams();
        if ((i instanceof LayoutParams) != 0) {
            layoutParams = (LayoutParams) i;
        }
        super.addView(view, getChildCount(), layoutParams);
        this.mRefreshContent = new RefreshContentWrapper(view);
        if (this.mAttachedToWindow != null) {
            view = findViewById(this.mFixedHeaderViewId);
            i = findViewById(this.mFixedFooterViewId);
            this.mRefreshContent.setScrollBoundaryDecider(this.mScrollBoundaryDecider);
            this.mRefreshContent.setEnableLoadMoreWhenContentNotFull(this.mEnableLoadMoreWhenContentNotFull);
            this.mRefreshContent.setUpComponent(this.mKernel, view, i);
        }
        view = this.mRefreshHeader;
        if (!(view == null || view.getSpinnerStyle().front == null)) {
            super.bringChildToFront(this.mRefreshHeader.getView());
        }
        view = this.mRefreshFooter;
        if (!(view == null || view.getSpinnerStyle().front == null)) {
            super.bringChildToFront(this.mRefreshFooter.getView());
        }
        return this;
    }

    @Nullable
    public RefreshFooter getRefreshFooter() {
        RefreshInternal refreshInternal = this.mRefreshFooter;
        return refreshInternal instanceof RefreshFooter ? (RefreshFooter) refreshInternal : null;
    }

    @Nullable
    public RefreshHeader getRefreshHeader() {
        RefreshInternal refreshInternal = this.mRefreshHeader;
        return refreshInternal instanceof RefreshHeader ? (RefreshHeader) refreshInternal : null;
    }

    @NonNull
    public RefreshState getState() {
        return this.mState;
    }

    public RefreshLayout setOnRefreshListener(OnRefreshListener onRefreshListener) {
        this.mRefreshListener = onRefreshListener;
        return this;
    }

    public RefreshLayout setOnLoadMoreListener(OnLoadMoreListener onLoadMoreListener) {
        this.mLoadMoreListener = onLoadMoreListener;
        if (!this.mEnableLoadMore) {
            if (this.mManualLoadMore || onLoadMoreListener == null) {
                onLoadMoreListener = null;
                this.mEnableLoadMore = onLoadMoreListener;
                return this;
            }
        }
        onLoadMoreListener = true;
        this.mEnableLoadMore = onLoadMoreListener;
        return this;
    }

    public RefreshLayout setOnRefreshLoadMoreListener(OnRefreshLoadMoreListener onRefreshLoadMoreListener) {
        this.mRefreshListener = onRefreshLoadMoreListener;
        this.mLoadMoreListener = onRefreshLoadMoreListener;
        if (!this.mEnableLoadMore) {
            if (this.mManualLoadMore || onRefreshLoadMoreListener == null) {
                onRefreshLoadMoreListener = null;
                this.mEnableLoadMore = onRefreshLoadMoreListener;
                return this;
            }
        }
        onRefreshLoadMoreListener = true;
        this.mEnableLoadMore = onRefreshLoadMoreListener;
        return this;
    }

    public RefreshLayout setOnMultiPurposeListener(OnMultiPurposeListener onMultiPurposeListener) {
        this.mOnMultiPurposeListener = onMultiPurposeListener;
        return this;
    }

    public RefreshLayout setPrimaryColors(@ColorInt int... iArr) {
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (refreshInternal != null) {
            refreshInternal.setPrimaryColors(iArr);
        }
        refreshInternal = this.mRefreshFooter;
        if (refreshInternal != null) {
            refreshInternal.setPrimaryColors(iArr);
        }
        this.mPrimaryColors = iArr;
        return this;
    }

    public RefreshLayout setPrimaryColorsId(@ColorRes int... iArr) {
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = ContextCompat.getColor(getContext(), iArr[i]);
        }
        setPrimaryColors(iArr2);
        return this;
    }

    public RefreshLayout setScrollBoundaryDecider(ScrollBoundaryDecider scrollBoundaryDecider) {
        this.mScrollBoundaryDecider = scrollBoundaryDecider;
        RefreshContent refreshContent = this.mRefreshContent;
        if (refreshContent != null) {
            refreshContent.setScrollBoundaryDecider(scrollBoundaryDecider);
        }
        return this;
    }

    public RefreshLayout setNoMoreData(boolean z) {
        if (this.mState == RefreshState.Refreshing && z) {
            finishRefreshWithNoMoreData();
        } else if (this.mState == RefreshState.Loading && z) {
            finishLoadMoreWithNoMoreData();
        } else if (this.mFooterNoMoreData != z) {
            this.mFooterNoMoreData = z;
            RefreshInternal refreshInternal = this.mRefreshFooter;
            if (refreshInternal instanceof RefreshFooter) {
                if (((RefreshFooter) refreshInternal).setNoMoreData(z)) {
                    this.mFooterNoMoreDataEffective = true;
                    if (this.mFooterNoMoreData && this.mEnableFooterFollowWhenNoMoreData && this.mSpinner <= false && this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate && isEnableRefreshOrLoadMore(this.mEnableLoadMore) && isEnableTranslationContent(this.mEnableRefresh, this.mRefreshHeader)) {
                        this.mRefreshFooter.getView().setTranslationY((float) this.mSpinner);
                    }
                } else {
                    this.mFooterNoMoreDataEffective = false;
                    z = new StringBuilder();
                    z.append("Footer:");
                    z.append(this.mRefreshFooter);
                    z.append(" NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])");
                    new RuntimeException(z.toString()).printStackTrace();
                }
            }
        }
        return this;
    }

    public RefreshLayout resetNoMoreData() {
        return setNoMoreData(false);
    }

    public RefreshLayout finishRefresh() {
        return finishRefresh(true);
    }

    public RefreshLayout finishLoadMore() {
        return finishLoadMore(true);
    }

    public RefreshLayout finishRefresh(int i) {
        return finishRefresh(i, true, Boolean.FALSE);
    }

    public RefreshLayout finishRefresh(boolean z) {
        if (z) {
            return finishRefresh(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300) << 16, true, Boolean.FALSE);
        }
        return finishRefresh(0, false, false);
    }

    public RefreshLayout finishRefresh(int i, final boolean z, final Boolean bool) {
        final int i2 = i >> 16;
        i = (i << 16) >> 16;
        Runnable anonymousClass6 = new Runnable() {
            int count = null;

            public void run() {
                AnimatorUpdateListener animatorUpdateListener = null;
                if (this.count == 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (smartRefreshLayout.mState == RefreshState.None && smartRefreshLayout.mViceState == RefreshState.Refreshing) {
                        smartRefreshLayout.mViceState = RefreshState.None;
                    } else {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        if (smartRefreshLayout.reboundAnimator != null) {
                            RefreshState refreshState = smartRefreshLayout.mState;
                            if (refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                                SmartRefreshLayout.this.reboundAnimator.setDuration(0);
                                SmartRefreshLayout.this.reboundAnimator.cancel();
                                smartRefreshLayout = SmartRefreshLayout.this;
                                smartRefreshLayout.reboundAnimator = null;
                                if (smartRefreshLayout.mKernel.animSpinner(0) == null) {
                                    SmartRefreshLayout.this.notifyStateChanged(RefreshState.None);
                                } else {
                                    SmartRefreshLayout.this.notifyStateChanged(RefreshState.PullDownCanceled);
                                }
                            }
                        }
                        smartRefreshLayout = SmartRefreshLayout.this;
                        if (!(smartRefreshLayout.mState != RefreshState.Refreshing || smartRefreshLayout.mRefreshHeader == null || smartRefreshLayout.mRefreshContent == null)) {
                            this.count++;
                            smartRefreshLayout.mHandler.postDelayed(this, (long) i2);
                            SmartRefreshLayout.this.notifyStateChanged(RefreshState.RefreshFinish);
                            if (bool.equals(Boolean.FALSE)) {
                                SmartRefreshLayout.this.setNoMoreData(false);
                            }
                        }
                    }
                    if (bool.equals(Boolean.TRUE)) {
                        SmartRefreshLayout.this.setNoMoreData(true);
                        return;
                    }
                    return;
                }
                RefreshLayout refreshLayout = SmartRefreshLayout.this;
                int onFinish = refreshLayout.mRefreshHeader.onFinish(refreshLayout, z);
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                OnMultiPurposeListener onMultiPurposeListener = smartRefreshLayout2.mOnMultiPurposeListener;
                if (onMultiPurposeListener != null) {
                    RefreshInternal refreshInternal = smartRefreshLayout2.mRefreshHeader;
                    if (refreshInternal instanceof RefreshHeader) {
                        onMultiPurposeListener.onHeaderFinish((RefreshHeader) refreshInternal, z);
                    }
                }
                if (onFinish < Integer.MAX_VALUE) {
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.mIsBeingDragged || smartRefreshLayout2.mNestedInProgress) {
                        long currentTimeMillis = System.currentTimeMillis();
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.mIsBeingDragged) {
                            float f = smartRefreshLayout2.mLastTouchY;
                            smartRefreshLayout2.mTouchY = f;
                            smartRefreshLayout2.mTouchSpinner = 0;
                            smartRefreshLayout2.mIsBeingDragged = false;
                            long j = currentTimeMillis;
                            super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, j, 0, smartRefreshLayout2.mLastTouchX, (f + ((float) smartRefreshLayout2.mSpinner)) - ((float) (smartRefreshLayout2.mTouchSlop * 2)), 0));
                            smartRefreshLayout2 = SmartRefreshLayout.this;
                            super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, j, 2, smartRefreshLayout2.mLastTouchX, smartRefreshLayout2.mLastTouchY + ((float) smartRefreshLayout2.mSpinner), 0));
                        }
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.mNestedInProgress) {
                            smartRefreshLayout2.mTotalUnconsumed = 0;
                            super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout2.mLastTouchX, smartRefreshLayout2.mLastTouchY, 0));
                            smartRefreshLayout2 = SmartRefreshLayout.this;
                            smartRefreshLayout2.mNestedInProgress = false;
                            smartRefreshLayout2.mTouchSpinner = 0;
                        }
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    int i = smartRefreshLayout2.mSpinner;
                    if (i > 0) {
                        ValueAnimator animSpinner = smartRefreshLayout2.animSpinner(0, onFinish, smartRefreshLayout2.mReboundInterpolator, smartRefreshLayout2.mReboundDuration);
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (smartRefreshLayout3.mEnableScrollContentWhenRefreshed) {
                            animatorUpdateListener = smartRefreshLayout3.mRefreshContent.scrollContentWhenFinished(smartRefreshLayout3.mSpinner);
                        }
                        if (animSpinner != null && animatorUpdateListener != null) {
                            animSpinner.addUpdateListener(animatorUpdateListener);
                        }
                    } else if (i < 0) {
                        smartRefreshLayout2.animSpinner(0, onFinish, smartRefreshLayout2.mReboundInterpolator, smartRefreshLayout2.mReboundDuration);
                    } else {
                        smartRefreshLayout2.mKernel.moveSpinner(0, false);
                        SmartRefreshLayout.this.mKernel.setState(RefreshState.None);
                    }
                }
            }
        };
        if (i > 0) {
            this.mHandler.postDelayed(anonymousClass6, (long) i);
        } else {
            anonymousClass6.run();
        }
        return this;
    }

    public RefreshLayout finishRefreshWithNoMoreData() {
        return finishRefresh(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300) << 16, true, Boolean.TRUE);
    }

    public RefreshLayout finishLoadMore(int i) {
        return finishLoadMore(i, true, false);
    }

    public RefreshLayout finishLoadMore(boolean z) {
        return finishLoadMore(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300) << 16 : 0, z, false);
    }

    public RefreshLayout finishLoadMore(int i, final boolean z, final boolean z2) {
        final int i2 = i >> 16;
        i = (i << 16) >> 16;
        Runnable anonymousClass7 = new Runnable() {
            int count = null;

            public void run() {
                boolean z = true;
                if (this.count == 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (smartRefreshLayout.mState == RefreshState.None && smartRefreshLayout.mViceState == RefreshState.Loading) {
                        smartRefreshLayout.mViceState = RefreshState.None;
                    } else {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        if (smartRefreshLayout.reboundAnimator != null) {
                            RefreshState refreshState = smartRefreshLayout.mState;
                            if (refreshState.isDragging || refreshState == RefreshState.LoadReleased) {
                                smartRefreshLayout = SmartRefreshLayout.this;
                                if (smartRefreshLayout.mState.isFooter) {
                                    smartRefreshLayout.reboundAnimator.setDuration(0);
                                    SmartRefreshLayout.this.reboundAnimator.cancel();
                                    smartRefreshLayout = SmartRefreshLayout.this;
                                    smartRefreshLayout.reboundAnimator = null;
                                    if (smartRefreshLayout.mKernel.animSpinner(0) == null) {
                                        SmartRefreshLayout.this.notifyStateChanged(RefreshState.None);
                                    } else {
                                        SmartRefreshLayout.this.notifyStateChanged(RefreshState.PullUpCanceled);
                                    }
                                }
                            }
                        }
                        smartRefreshLayout = SmartRefreshLayout.this;
                        if (!(smartRefreshLayout.mState != RefreshState.Loading || smartRefreshLayout.mRefreshFooter == null || smartRefreshLayout.mRefreshContent == null)) {
                            r0.count++;
                            smartRefreshLayout.mHandler.postDelayed(r0, (long) i2);
                            SmartRefreshLayout.this.notifyStateChanged(RefreshState.LoadFinish);
                            return;
                        }
                    }
                    if (z2) {
                        SmartRefreshLayout.this.setNoMoreData(true);
                    }
                } else {
                    RefreshLayout refreshLayout = SmartRefreshLayout.this;
                    int onFinish = refreshLayout.mRefreshFooter.onFinish(refreshLayout, z);
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    OnMultiPurposeListener onMultiPurposeListener = smartRefreshLayout2.mOnMultiPurposeListener;
                    if (onMultiPurposeListener != null) {
                        RefreshInternal refreshInternal = smartRefreshLayout2.mRefreshFooter;
                        if (refreshInternal instanceof RefreshFooter) {
                            onMultiPurposeListener.onFooterFinish((RefreshFooter) refreshInternal, z);
                        }
                    }
                    if (onFinish < Integer.MAX_VALUE) {
                        int i;
                        final int max;
                        long currentTimeMillis;
                        int i2;
                        SmartRefreshLayout smartRefreshLayout3;
                        float f;
                        long j;
                        long j2;
                        SmartRefreshLayout smartRefreshLayout4;
                        if (z2) {
                            smartRefreshLayout2 = SmartRefreshLayout.this;
                            if (smartRefreshLayout2.mEnableFooterFollowWhenNoMoreData && smartRefreshLayout2.mSpinner < 0 && smartRefreshLayout2.mRefreshContent.canLoadMore()) {
                                smartRefreshLayout2 = SmartRefreshLayout.this;
                                i = smartRefreshLayout2.mSpinner;
                                max = i - (z ? Math.max(i, -smartRefreshLayout2.mFooterHeight) : 0);
                                smartRefreshLayout2 = SmartRefreshLayout.this;
                                if (smartRefreshLayout2.mIsBeingDragged || smartRefreshLayout2.mNestedInProgress) {
                                    currentTimeMillis = System.currentTimeMillis();
                                    smartRefreshLayout2 = SmartRefreshLayout.this;
                                    if (smartRefreshLayout2.mIsBeingDragged) {
                                        smartRefreshLayout2.mTouchY = smartRefreshLayout2.mLastTouchY;
                                        smartRefreshLayout2.mTouchSpinner = smartRefreshLayout2.mSpinner - max;
                                        smartRefreshLayout2.mIsBeingDragged = false;
                                        i2 = smartRefreshLayout2.mEnableFooterTranslationContent ? max : 0;
                                        smartRefreshLayout3 = SmartRefreshLayout.this;
                                        f = (float) i2;
                                        j = currentTimeMillis;
                                        j2 = currentTimeMillis;
                                        super.dispatchTouchEvent(MotionEvent.obtain(j, j2, 0, smartRefreshLayout3.mLastTouchX, (smartRefreshLayout3.mLastTouchY + f) + ((float) (smartRefreshLayout3.mTouchSlop * 2)), 0));
                                        smartRefreshLayout4 = SmartRefreshLayout.this;
                                        super.dispatchTouchEvent(MotionEvent.obtain(j, j2, 2, smartRefreshLayout4.mLastTouchX, smartRefreshLayout4.mLastTouchY + f, 0));
                                    }
                                    smartRefreshLayout4 = SmartRefreshLayout.this;
                                    if (smartRefreshLayout4.mNestedInProgress) {
                                        smartRefreshLayout4.mTotalUnconsumed = 0;
                                        super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout4.mLastTouchX, smartRefreshLayout4.mLastTouchY, 0));
                                        smartRefreshLayout4 = SmartRefreshLayout.this;
                                        smartRefreshLayout4.mNestedInProgress = false;
                                        smartRefreshLayout4.mTouchSpinner = 0;
                                    }
                                }
                                SmartRefreshLayout.this.mHandler.postDelayed(new Runnable() {
                                    public void run() {
                                        AnimatorUpdateListener animatorUpdateListener;
                                        ValueAnimator animSpinner;
                                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                                        if (!smartRefreshLayout.mEnableScrollContentWhenLoaded || max >= 0) {
                                            animatorUpdateListener = null;
                                        } else {
                                            animatorUpdateListener = smartRefreshLayout.mRefreshContent.scrollContentWhenFinished(smartRefreshLayout.mSpinner);
                                            if (animatorUpdateListener != null) {
                                                animatorUpdateListener.onAnimationUpdate(ValueAnimator.ofInt(new int[]{0, 0}));
                                            }
                                        }
                                        Object anonymousClass1 = new AnimatorListenerAdapter() {
                                            public void onAnimationEnd(Animator animator) {
                                                if (animator == null || animator.getDuration() != 0) {
                                                    animator = AnonymousClass7.this;
                                                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                                                    smartRefreshLayout.mFooterLocked = false;
                                                    if (z2 != null) {
                                                        smartRefreshLayout.setNoMoreData(true);
                                                    }
                                                    animator = SmartRefreshLayout.this;
                                                    if (animator.mState == RefreshState.LoadFinish) {
                                                        animator.notifyStateChanged(RefreshState.None);
                                                    }
                                                }
                                            }
                                        };
                                        AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                                        int i = smartRefreshLayout2.mSpinner;
                                        if (i > 0) {
                                            animSpinner = smartRefreshLayout2.mKernel.animSpinner(0);
                                        } else {
                                            if (animatorUpdateListener == null) {
                                                if (i != 0) {
                                                    if (z2 && smartRefreshLayout2.mEnableFooterFollowWhenNoMoreData) {
                                                        int i2 = smartRefreshLayout2.mFooterHeight;
                                                        if (i >= (-i2)) {
                                                            smartRefreshLayout2.notifyStateChanged(RefreshState.None);
                                                            animSpinner = null;
                                                        } else {
                                                            animSpinner = smartRefreshLayout2.mKernel.animSpinner(-i2);
                                                        }
                                                    } else {
                                                        animSpinner = SmartRefreshLayout.this.mKernel.animSpinner(0);
                                                    }
                                                }
                                            }
                                            animSpinner = SmartRefreshLayout.this.reboundAnimator;
                                            if (animSpinner != null) {
                                                animSpinner.setDuration(0);
                                                SmartRefreshLayout.this.reboundAnimator.cancel();
                                                SmartRefreshLayout.this.reboundAnimator = null;
                                            }
                                            SmartRefreshLayout.this.mKernel.moveSpinner(0, false);
                                            SmartRefreshLayout.this.mKernel.setState(RefreshState.None);
                                            animSpinner = null;
                                        }
                                        if (animSpinner != null) {
                                            animSpinner.addListener(anonymousClass1);
                                        } else {
                                            anonymousClass1.onAnimationEnd(null);
                                        }
                                    }
                                }, SmartRefreshLayout.this.mSpinner >= 0 ? (long) onFinish : 0);
                            }
                        }
                        z = false;
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        i = smartRefreshLayout2.mSpinner;
                        if (z) {
                        }
                        max = i - (z ? Math.max(i, -smartRefreshLayout2.mFooterHeight) : 0);
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        currentTimeMillis = System.currentTimeMillis();
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.mIsBeingDragged) {
                            smartRefreshLayout2.mTouchY = smartRefreshLayout2.mLastTouchY;
                            smartRefreshLayout2.mTouchSpinner = smartRefreshLayout2.mSpinner - max;
                            smartRefreshLayout2.mIsBeingDragged = false;
                            if (smartRefreshLayout2.mEnableFooterTranslationContent) {
                            }
                            smartRefreshLayout3 = SmartRefreshLayout.this;
                            f = (float) i2;
                            j = currentTimeMillis;
                            j2 = currentTimeMillis;
                            super.dispatchTouchEvent(MotionEvent.obtain(j, j2, 0, smartRefreshLayout3.mLastTouchX, (smartRefreshLayout3.mLastTouchY + f) + ((float) (smartRefreshLayout3.mTouchSlop * 2)), 0));
                            smartRefreshLayout4 = SmartRefreshLayout.this;
                            super.dispatchTouchEvent(MotionEvent.obtain(j, j2, 2, smartRefreshLayout4.mLastTouchX, smartRefreshLayout4.mLastTouchY + f, 0));
                        }
                        smartRefreshLayout4 = SmartRefreshLayout.this;
                        if (smartRefreshLayout4.mNestedInProgress) {
                            smartRefreshLayout4.mTotalUnconsumed = 0;
                            super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout4.mLastTouchX, smartRefreshLayout4.mLastTouchY, 0));
                            smartRefreshLayout4 = SmartRefreshLayout.this;
                            smartRefreshLayout4.mNestedInProgress = false;
                            smartRefreshLayout4.mTouchSpinner = 0;
                        }
                        if (SmartRefreshLayout.this.mSpinner >= 0) {
                        }
                        SmartRefreshLayout.this.mHandler.postDelayed(/* anonymous class already generated */, SmartRefreshLayout.this.mSpinner >= 0 ? (long) onFinish : 0);
                    }
                }
            }
        };
        if (i > 0) {
            this.mHandler.postDelayed(anonymousClass7, (long) i);
        } else {
            anonymousClass7.run();
        }
        return this;
    }

    public RefreshLayout finishLoadMoreWithNoMoreData() {
        return finishLoadMore(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300) << 16, true, true);
    }

    public RefreshLayout closeHeaderOrFooter() {
        RefreshState refreshState;
        if (this.mState == RefreshState.None) {
            refreshState = this.mViceState;
            if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.Loading) {
                this.mViceState = RefreshState.None;
            }
        }
        refreshState = this.mState;
        if (refreshState == RefreshState.Refreshing) {
            finishRefresh();
        } else if (refreshState == RefreshState.Loading) {
            finishLoadMore();
        } else if (this.mKernel.animSpinner(0) == null) {
            notifyStateChanged(RefreshState.None);
        } else if (this.mState.isHeader) {
            notifyStateChanged(RefreshState.PullDownCanceled);
        } else {
            notifyStateChanged(RefreshState.PullUpCanceled);
        }
        return this;
    }

    public boolean autoRefresh() {
        int i = this.mAttachedToWindow ? 0 : 400;
        int i2 = this.mReboundDuration;
        float f = (this.mHeaderMaxDragRate / 2.0f) + 0.5f;
        int i3 = this.mHeaderHeight;
        f = (f * ((float) i3)) * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return autoRefresh(i, i2, f / ((float) i3), false);
    }

    @Deprecated
    public boolean autoRefresh(int i) {
        int i2 = this.mReboundDuration;
        float f = (this.mHeaderMaxDragRate / 2.0f) + 0.5f;
        int i3 = this.mHeaderHeight;
        f = (f * ((float) i3)) * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return autoRefresh(i, i2, f / ((float) i3), false);
    }

    public boolean autoRefreshAnimationOnly() {
        int i = this.mAttachedToWindow ? 0 : 400;
        int i2 = this.mReboundDuration;
        float f = (this.mHeaderMaxDragRate / 2.0f) + 0.5f;
        int i3 = this.mHeaderHeight;
        f = (f * ((float) i3)) * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return autoRefresh(i, i2, f / ((float) i3), true);
    }

    public boolean autoRefresh(int i, final int i2, final float f, final boolean z) {
        if (this.mState != RefreshState.None || !isEnableRefreshOrLoadMore(this.mEnableRefresh)) {
            return false;
        }
        Runnable anonymousClass8 = new Runnable() {
            public void run() {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.mViceState == RefreshState.Refreshing) {
                    ValueAnimator valueAnimator = smartRefreshLayout.reboundAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.setDuration(0);
                        SmartRefreshLayout.this.reboundAnimator.cancel();
                        SmartRefreshLayout.this.reboundAnimator = null;
                    }
                    View view = SmartRefreshLayout.this;
                    view.mLastTouchX = ((float) view.getMeasuredWidth()) / 2.0f;
                    SmartRefreshLayout.this.mKernel.setState(RefreshState.PullDownToRefresh);
                    SmartRefreshLayout.this.reboundAnimator = ValueAnimator.ofInt(new int[]{smartRefreshLayout.mSpinner, (int) (((float) SmartRefreshLayout.this.mHeaderHeight) * f)});
                    SmartRefreshLayout.this.reboundAnimator.setDuration((long) i2);
                    SmartRefreshLayout.this.reboundAnimator.setInterpolator(new SmartUtil(SmartUtil.INTERPOLATOR_VISCOUS_FLUID));
                    SmartRefreshLayout.this.reboundAnimator.addUpdateListener(new AnimatorUpdateListener() {
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                            if (smartRefreshLayout.reboundAnimator != null && smartRefreshLayout.mRefreshHeader != null) {
                                smartRefreshLayout.mKernel.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                            }
                        }
                    });
                    SmartRefreshLayout.this.reboundAnimator.addListener(new AnimatorListenerAdapter() {
                        public void onAnimationEnd(Animator animator) {
                            if (animator == null || animator.getDuration() != 0) {
                                animator = SmartRefreshLayout.this;
                                animator.reboundAnimator = null;
                                if (animator.mRefreshHeader != null) {
                                    RefreshState refreshState = animator.mState;
                                    RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                                    if (refreshState != refreshState2) {
                                        animator.mKernel.setState(refreshState2);
                                    }
                                    animator = AnonymousClass8.this;
                                    SmartRefreshLayout.this.setStateRefreshing(z ^ 1);
                                } else {
                                    animator.mKernel.setState(RefreshState.None);
                                }
                            }
                        }
                    });
                    SmartRefreshLayout.this.reboundAnimator.start();
                }
            }
        };
        setViceState(RefreshState.Refreshing);
        if (i > 0) {
            this.mHandler.postDelayed(anonymousClass8, (long) i);
        } else {
            anonymousClass8.run();
        }
        return true;
    }

    public boolean autoLoadMore() {
        int i = this.mReboundDuration;
        int i2 = this.mFooterHeight;
        float f = (((float) i2) * ((this.mFooterMaxDragRate / 2.0f) + 0.5f)) * 1.0f;
        if (i2 == 0) {
            i2 = 1;
        }
        return autoLoadMore(0, i, f / ((float) i2), false);
    }

    public boolean autoLoadMoreAnimationOnly() {
        int i = this.mReboundDuration;
        int i2 = this.mFooterHeight;
        float f = (((float) i2) * ((this.mFooterMaxDragRate / 2.0f) + 0.5f)) * 1.0f;
        if (i2 == 0) {
            i2 = 1;
        }
        return autoLoadMore(0, i, f / ((float) i2), true);
    }

    public boolean autoLoadMore(int i, final int i2, final float f, final boolean z) {
        if (this.mState != RefreshState.None || !isEnableRefreshOrLoadMore(this.mEnableLoadMore) || this.mFooterNoMoreData) {
            return false;
        }
        Runnable anonymousClass9 = new Runnable() {
            public void run() {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.mViceState == RefreshState.Loading) {
                    ValueAnimator valueAnimator = smartRefreshLayout.reboundAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.setDuration(0);
                        SmartRefreshLayout.this.reboundAnimator.cancel();
                        SmartRefreshLayout.this.reboundAnimator = null;
                    }
                    View view = SmartRefreshLayout.this;
                    view.mLastTouchX = ((float) view.getMeasuredWidth()) / 2.0f;
                    SmartRefreshLayout.this.mKernel.setState(RefreshState.PullUpToLoad);
                    SmartRefreshLayout.this.reboundAnimator = ValueAnimator.ofInt(new int[]{smartRefreshLayout.mSpinner, -((int) (((float) SmartRefreshLayout.this.mFooterHeight) * f))});
                    SmartRefreshLayout.this.reboundAnimator.setDuration((long) i2);
                    SmartRefreshLayout.this.reboundAnimator.setInterpolator(new SmartUtil(SmartUtil.INTERPOLATOR_VISCOUS_FLUID));
                    SmartRefreshLayout.this.reboundAnimator.addUpdateListener(new AnimatorUpdateListener() {
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                            if (smartRefreshLayout.reboundAnimator != null && smartRefreshLayout.mRefreshFooter != null) {
                                smartRefreshLayout.mKernel.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                            }
                        }
                    });
                    SmartRefreshLayout.this.reboundAnimator.addListener(new AnimatorListenerAdapter() {
                        public void onAnimationEnd(Animator animator) {
                            if (animator == null || animator.getDuration() != 0) {
                                animator = SmartRefreshLayout.this;
                                animator.reboundAnimator = null;
                                if (animator.mRefreshFooter != null) {
                                    RefreshState refreshState = animator.mState;
                                    RefreshState refreshState2 = RefreshState.ReleaseToLoad;
                                    if (refreshState != refreshState2) {
                                        animator.mKernel.setState(refreshState2);
                                    }
                                    animator = AnonymousClass9.this;
                                    SmartRefreshLayout.this.setStateLoading(z ^ 1);
                                } else {
                                    animator.mKernel.setState(RefreshState.None);
                                }
                            }
                        }
                    });
                    SmartRefreshLayout.this.reboundAnimator.start();
                }
            }
        };
        setViceState(RefreshState.Loading);
        if (i > 0) {
            this.mHandler.postDelayed(anonymousClass9, (long) i);
        } else {
            anonymousClass9.run();
        }
        return true;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull DefaultRefreshHeaderCreator defaultRefreshHeaderCreator) {
        sHeaderCreator = defaultRefreshHeaderCreator;
    }

    public static void setDefaultRefreshFooterCreator(@NonNull DefaultRefreshFooterCreator defaultRefreshFooterCreator) {
        sFooterCreator = defaultRefreshFooterCreator;
    }

    public static void setDefaultRefreshInitializer(@NonNull DefaultRefreshInitializer defaultRefreshInitializer) {
        sRefreshInitializer = defaultRefreshInitializer;
    }
}
