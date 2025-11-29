package com.scwang.smartrefresh.layout;

import android.animation.Animator;
import android.animation.ValueAnimator;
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
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.animation.Interpolator;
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
import com.scwang.smartrefresh.layout.api.DefaultRefreshFooterCreator;
import com.scwang.smartrefresh.layout.api.DefaultRefreshHeaderCreator;
import com.scwang.smartrefresh.layout.api.DefaultRefreshInitializer;
import com.scwang.smartrefresh.layout.api.RefreshContent;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshInternal;
import com.scwang.smartrefresh.layout.api.RefreshKernel;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.api.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.constant.DimensionStatus;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.BezierRadarHeader;
import com.scwang.smartrefresh.layout.impl.RefreshContentWrapper;
import com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper;
import com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnMultiPurposeListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnStateChangedListener;
import com.scwang.smartrefresh.layout.util.DensityUtil;
import com.scwang.smartrefresh.layout.util.SmartUtil;
import com.scwang.smartrefresh.layout.util.ViscousFluidInterpolator;
import java.io.PrintStream;

@SuppressLint({"RestrictedApi"})
public class SmartRefreshLayout extends ViewGroup implements RefreshLayout, NestedScrollingParent {
    protected static MarginLayoutParams sDefaultMarginLP = new MarginLayoutParams(-1, -1);
    protected static DefaultRefreshFooterCreator sFooterCreator;
    protected static DefaultRefreshHeaderCreator sHeaderCreator;
    protected static DefaultRefreshInitializer sRefreshInitializer;
    protected Runnable animationRunnable;
    protected int mCurrentVelocity;
    protected boolean mDisableContentWhenLoading;
    protected boolean mDisableContentWhenRefresh;
    protected char mDragDirection;
    protected float mDragRate;
    protected boolean mEnableAutoLoadMore;
    protected boolean mEnableClipFooterWhenFixedBehind;
    protected boolean mEnableClipHeaderWhenFixedBehind;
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
    protected int mFloorDuration;
    protected int mFooterBackgroundColor;
    protected int mFooterHeight;
    protected DimensionStatus mFooterHeightStatus;
    protected int mFooterInsetStart;
    protected boolean mFooterLocked;
    protected float mFooterMaxDragRate;
    protected boolean mFooterNeedTouchEventWhenLoading;
    protected boolean mFooterNoMoreData;
    protected int mFooterTranslationViewId;
    protected float mFooterTriggerRate;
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
            switch (SmartRefreshLayout$10.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[refreshState.ordinal()]) {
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
                        if (!(refreshState2.isOpening || refreshState2.isFinishing || (refreshState.mFooterNoMoreData && refreshState.mEnableFooterFollowWhenNoMoreData != null))) {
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
                    break;
                case 5:
                    refreshState = SmartRefreshLayout.this;
                    if (refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableLoadMore) != null) {
                        refreshState = SmartRefreshLayout.this;
                        if (!refreshState.mState.isOpening && (!refreshState.mFooterNoMoreData || refreshState.mEnableFooterFollowWhenNoMoreData == null)) {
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
                        if (!(refreshState2.isOpening || refreshState2.isFinishing || (refreshState.mFooterNoMoreData && refreshState.mEnableFooterFollowWhenNoMoreData != null))) {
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
                case 9:
                    refreshState = SmartRefreshLayout.this;
                    if (!refreshState.mState.isOpening && refreshState.isEnableRefreshOrLoadMore(refreshState.mEnableRefresh) != null) {
                        SmartRefreshLayout.this.notifyStateChanged(RefreshState.RefreshReleased);
                        break;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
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
                case 13:
                    refreshState = SmartRefreshLayout.this;
                    if (refreshState.mState == RefreshState.Refreshing) {
                        refreshState.notifyStateChanged(RefreshState.RefreshFinish);
                        break;
                    }
                    break;
                case 14:
                    refreshState = SmartRefreshLayout.this;
                    if (refreshState.mState == RefreshState.Loading) {
                        refreshState.notifyStateChanged(RefreshState.LoadFinish);
                        break;
                    }
                    break;
                case 15:
                    SmartRefreshLayout.this.notifyStateChanged(RefreshState.TwoLevelReleased);
                    break;
                case 16:
                    SmartRefreshLayout.this.notifyStateChanged(RefreshState.TwoLevelFinish);
                    break;
                case 17:
                    SmartRefreshLayout.this.notifyStateChanged(RefreshState.TwoLevel);
                    break;
                default:
                    break;
            }
            return null;
        }

        public RefreshKernel startTwoLevel(boolean z) {
            if (z) {
                z = new SmartRefreshLayout$RefreshKernelImpl$1(this);
                ValueAnimator animSpinner = animSpinner(SmartRefreshLayout.this.getMeasuredHeight());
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
            int i4 = i;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.mSpinner == i4) {
                refreshInternal = smartRefreshLayout.mRefreshHeader;
                if (refreshInternal == null || !refreshInternal.isSupportHorizontalDrag()) {
                    refreshInternal = SmartRefreshLayout.this.mRefreshFooter;
                    if (refreshInternal == null || !refreshInternal.isSupportHorizontalDrag()) {
                        return r0;
                    }
                }
            }
            View view = SmartRefreshLayout.this;
            int i5 = view.mSpinner;
            view.mSpinner = i4;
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
            int i6 = 1;
            if (smartRefreshLayout.mRefreshContent != null) {
                RefreshInternal refreshInternal2;
                Object obj;
                SmartRefreshLayout smartRefreshLayout2;
                RefreshInternal refreshInternal3;
                SmartRefreshLayout smartRefreshLayout3;
                RefreshInternal refreshInternal4;
                Object obj2;
                if (i4 >= 0) {
                    refreshInternal2 = smartRefreshLayout.mRefreshHeader;
                    if (refreshInternal2 != null) {
                        if (smartRefreshLayout.isEnableTranslationContent(smartRefreshLayout.mEnableHeaderTranslationContent, refreshInternal2)) {
                            i3 = i4;
                        } else if (i5 < 0) {
                            i3 = 0;
                        }
                        obj = 1;
                        if (i4 <= 0) {
                            smartRefreshLayout2 = SmartRefreshLayout.this;
                            refreshInternal3 = smartRefreshLayout2.mRefreshFooter;
                            if (refreshInternal3 != null) {
                                if (smartRefreshLayout2.isEnableTranslationContent(smartRefreshLayout2.mEnableFooterTranslationContent, refreshInternal3)) {
                                    i3 = i4;
                                } else if (i5 > 0) {
                                    i3 = 0;
                                }
                                obj = 1;
                            }
                        }
                        if (obj != null) {
                            smartRefreshLayout3 = SmartRefreshLayout.this;
                            smartRefreshLayout3.mRefreshContent.moveSpinner(i3, smartRefreshLayout3.mHeaderTranslationViewId, smartRefreshLayout3.mFooterTranslationViewId);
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
                                                            if ((obj != null && (i3 >= 0 || i5 > 0)) || (r4 != null && (i3 <= 0 || i5 < 0))) {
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
                if (i4 <= 0) {
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    refreshInternal3 = smartRefreshLayout2.mRefreshFooter;
                    if (refreshInternal3 != null) {
                        if (smartRefreshLayout2.isEnableTranslationContent(smartRefreshLayout2.mEnableFooterTranslationContent, refreshInternal3)) {
                            i3 = i4;
                        } else if (i5 > 0) {
                            i3 = 0;
                        }
                        obj = 1;
                    }
                }
                if (obj != null) {
                    smartRefreshLayout3 = SmartRefreshLayout.this;
                    smartRefreshLayout3.mRefreshContent.moveSpinner(i3, smartRefreshLayout3.mHeaderTranslationViewId, smartRefreshLayout3.mFooterTranslationViewId);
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
            if ((i4 >= 0 || i5 > 0) && SmartRefreshLayout.this.mRefreshHeader != null) {
                max = Math.max(i4, 0);
                smartRefreshLayout = SmartRefreshLayout.this;
                int i7 = smartRefreshLayout.mHeaderHeight;
                int i8 = (int) (((float) i7) * smartRefreshLayout.mHeaderMaxDragRate);
                float f = (((float) max) * 1.0f) / ((float) (i7 == 0 ? 1 : i7));
                smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.isEnableRefreshOrLoadMore(smartRefreshLayout.mEnableRefresh) || (SmartRefreshLayout.this.mState == RefreshState.RefreshFinish && !z)) {
                    smartRefreshLayout = SmartRefreshLayout.this;
                    if (i5 != smartRefreshLayout.mSpinner) {
                        if (smartRefreshLayout.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.mRefreshHeader.getView().setTranslationY((float) SmartRefreshLayout.this.mSpinner);
                            smartRefreshLayout = SmartRefreshLayout.this;
                            if (!(smartRefreshLayout.mHeaderBackgroundColor == 0 || smartRefreshLayout.mPaint == null || smartRefreshLayout.isEnableTranslationContent(smartRefreshLayout.mEnableHeaderTranslationContent, smartRefreshLayout.mRefreshHeader))) {
                                view.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Scale) {
                            SmartRefreshLayout.this.mRefreshHeader.getView().requestLayout();
                        }
                        SmartRefreshLayout.this.mRefreshHeader.onMoving(z, f, max, i7, i8);
                    }
                    if (z && SmartRefreshLayout.this.mRefreshHeader.isSupportHorizontalDrag()) {
                        i3 = (int) SmartRefreshLayout.this.mLastTouchX;
                        i2 = view.getWidth();
                        SmartRefreshLayout.this.mRefreshHeader.onHorizontalDrag(SmartRefreshLayout.this.mLastTouchX / ((float) (i2 == 0 ? 1 : i2)), i3, i2);
                    }
                }
                smartRefreshLayout = SmartRefreshLayout.this;
                if (i5 != smartRefreshLayout.mSpinner) {
                    OnMultiPurposeListener onMultiPurposeListener = smartRefreshLayout.mOnMultiPurposeListener;
                    if (onMultiPurposeListener != null) {
                        refreshInternal = smartRefreshLayout.mRefreshHeader;
                        if (refreshInternal instanceof RefreshHeader) {
                            onMultiPurposeListener.onHeaderMoving((RefreshHeader) refreshInternal, z, f, max, i7, i8);
                        }
                    }
                }
            }
            if ((i4 <= 0 || i5 < 0) && SmartRefreshLayout.this.mRefreshFooter != null) {
                int i9 = -Math.min(i4, 0);
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                max = smartRefreshLayout4.mFooterHeight;
                int i10 = (int) (((float) max) * smartRefreshLayout4.mFooterMaxDragRate);
                float f2 = (((float) i9) * 1.0f) / ((float) (max == 0 ? 1 : max));
                smartRefreshLayout4 = SmartRefreshLayout.this;
                if (smartRefreshLayout4.isEnableRefreshOrLoadMore(smartRefreshLayout4.mEnableLoadMore) || (SmartRefreshLayout.this.mState == RefreshState.LoadFinish && !z)) {
                    smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (i5 != smartRefreshLayout4.mSpinner) {
                        if (smartRefreshLayout4.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.mRefreshFooter.getView().setTranslationY((float) SmartRefreshLayout.this.mSpinner);
                            smartRefreshLayout4 = SmartRefreshLayout.this;
                            if (!(smartRefreshLayout4.mFooterBackgroundColor == 0 || smartRefreshLayout4.mPaint == null || smartRefreshLayout4.isEnableTranslationContent(smartRefreshLayout4.mEnableFooterTranslationContent, smartRefreshLayout4.mRefreshFooter))) {
                                view.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Scale) {
                            SmartRefreshLayout.this.mRefreshFooter.getView().requestLayout();
                        }
                        SmartRefreshLayout.this.mRefreshFooter.onMoving(z, f2, i9, max, i10);
                    }
                    if (z && SmartRefreshLayout.this.mRefreshFooter.isSupportHorizontalDrag()) {
                        i4 = (int) SmartRefreshLayout.this.mLastTouchX;
                        i3 = view.getWidth();
                        float f3 = SmartRefreshLayout.this.mLastTouchX;
                        if (i3 != 0) {
                            i6 = i3;
                        }
                        SmartRefreshLayout.this.mRefreshFooter.onHorizontalDrag(f3 / ((float) i6), i4, i3);
                    }
                }
                smartRefreshLayout4 = SmartRefreshLayout.this;
                if (i5 != smartRefreshLayout4.mSpinner) {
                    OnMultiPurposeListener onMultiPurposeListener2 = smartRefreshLayout4.mOnMultiPurposeListener;
                    if (onMultiPurposeListener2 != null) {
                        RefreshInternal refreshInternal5 = smartRefreshLayout4.mRefreshFooter;
                        if (refreshInternal5 instanceof RefreshFooter) {
                            onMultiPurposeListener2.onFooterMoving((RefreshFooter) refreshInternal5, z, f2, i9, max, i10);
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

        public RefreshKernel requestFloorDuration(int i) {
            SmartRefreshLayout.this.mFloorDuration = i;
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
        this(context, attributeSet, 0);
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mFloorDuration = 250;
        this.mReboundDuration = 250;
        this.mDragRate = 1056964608;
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
        super.setClipToPadding(false);
        DensityUtil densityUtil = new DensityUtil();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mScroller = new Scroller(context);
        this.mVelocityTracker = VelocityTracker.obtain();
        this.mScreenHeightPixels = context.getResources().getDisplayMetrics().heightPixels;
        this.mReboundInterpolator = new ViscousFluidInterpolator();
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mFooterHeight = densityUtil.dip2px(60.0f);
        this.mHeaderHeight = densityUtil.dip2px(100.0f);
        DefaultRefreshInitializer defaultRefreshInitializer = sRefreshInitializer;
        if (defaultRefreshInitializer != null) {
            defaultRefreshInitializer.initialize(context, this);
        }
        context = context.obtainStyledAttributes(attributeSet, R.styleable.SmartRefreshLayout);
        this.mDragRate = context.getFloat(R.styleable.SmartRefreshLayout_srlDragRate, this.mDragRate);
        this.mHeaderMaxDragRate = context.getFloat(R.styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.mHeaderMaxDragRate);
        this.mFooterMaxDragRate = context.getFloat(R.styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.mFooterMaxDragRate);
        this.mHeaderTriggerRate = context.getFloat(R.styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.mHeaderTriggerRate);
        this.mFooterTriggerRate = context.getFloat(R.styleable.SmartRefreshLayout_srlFooterTriggerRate, this.mFooterTriggerRate);
        this.mEnableRefresh = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableRefresh, this.mEnableRefresh);
        this.mReboundDuration = context.getInt(R.styleable.SmartRefreshLayout_srlReboundDuration, this.mReboundDuration);
        this.mEnableLoadMore = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableLoadMore, this.mEnableLoadMore);
        this.mHeaderHeight = context.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlHeaderHeight, this.mHeaderHeight);
        this.mFooterHeight = context.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlFooterHeight, this.mFooterHeight);
        this.mHeaderInsetStart = context.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlHeaderInsetStart, this.mHeaderInsetStart);
        this.mFooterInsetStart = context.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlFooterInsetStart, this.mFooterInsetStart);
        this.mDisableContentWhenRefresh = context.getBoolean(R.styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.mDisableContentWhenRefresh);
        this.mDisableContentWhenLoading = context.getBoolean(R.styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.mDisableContentWhenLoading);
        this.mEnableHeaderTranslationContent = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.mEnableHeaderTranslationContent);
        this.mEnableFooterTranslationContent = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.mEnableFooterTranslationContent);
        this.mEnablePreviewInEditMode = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.mEnablePreviewInEditMode);
        this.mEnableAutoLoadMore = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.mEnableAutoLoadMore);
        this.mEnableOverScrollBounce = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.mEnableOverScrollBounce);
        this.mEnablePureScrollMode = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.mEnablePureScrollMode);
        this.mEnableScrollContentWhenLoaded = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.mEnableScrollContentWhenLoaded);
        this.mEnableScrollContentWhenRefreshed = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.mEnableScrollContentWhenRefreshed);
        this.mEnableLoadMoreWhenContentNotFull = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.mEnableLoadMoreWhenContentNotFull);
        this.mEnableFooterFollowWhenNoMoreData = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.mEnableFooterFollowWhenNoMoreData);
        this.mEnableFooterFollowWhenNoMoreData = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, this.mEnableFooterFollowWhenNoMoreData);
        this.mEnableClipHeaderWhenFixedBehind = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.mEnableClipHeaderWhenFixedBehind);
        this.mEnableClipFooterWhenFixedBehind = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.mEnableClipFooterWhenFixedBehind);
        this.mEnableOverScrollDrag = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.mEnableOverScrollDrag);
        this.mFixedHeaderViewId = context.getResourceId(R.styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.mFixedHeaderViewId);
        this.mFixedFooterViewId = context.getResourceId(R.styleable.SmartRefreshLayout_srlFixedFooterViewId, this.mFixedFooterViewId);
        this.mHeaderTranslationViewId = context.getResourceId(R.styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.mHeaderTranslationViewId);
        this.mFooterTranslationViewId = context.getResourceId(R.styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.mFooterTranslationViewId);
        this.mEnableNestedScrolling = context.getBoolean(R.styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.mEnableNestedScrolling);
        this.mNestedChild.setNestedScrollingEnabled(this.mEnableNestedScrolling);
        if (this.mManualLoadMore == null) {
            if (context.hasValue(R.styleable.SmartRefreshLayout_srlEnableLoadMore) == null) {
                attributeSet = null;
                this.mManualLoadMore = attributeSet;
                if (this.mManualHeaderTranslationContent == null) {
                    if (context.hasValue(R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent) != null) {
                        attributeSet = null;
                        this.mManualHeaderTranslationContent = attributeSet;
                        if (this.mManualFooterTranslationContent == null) {
                            if (context.hasValue(R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent) == null) {
                                attributeSet = null;
                                this.mManualFooterTranslationContent = attributeSet;
                                this.mHeaderHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                                this.mFooterHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                                attributeSet = context.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
                                if (context.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0) == 0) {
                                    if (attributeSet == null) {
                                        this.mPrimaryColors = new int[]{r2, attributeSet};
                                    } else {
                                        this.mPrimaryColors = new int[]{r2};
                                    }
                                } else if (attributeSet != null) {
                                    this.mPrimaryColors = new int[]{0, attributeSet};
                                }
                                if (this.mEnablePureScrollMode != null && this.mManualLoadMore == null && this.mEnableLoadMore == null) {
                                    this.mEnableLoadMore = true;
                                }
                                context.recycle();
                            }
                        }
                        attributeSet = true;
                        this.mManualFooterTranslationContent = attributeSet;
                        if (context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null) {
                        }
                        this.mHeaderHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                        if (context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null) {
                        }
                        this.mFooterHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                        attributeSet = context.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
                        if (context.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0) == 0) {
                            if (attributeSet != null) {
                                this.mPrimaryColors = new int[]{0, attributeSet};
                            }
                        } else if (attributeSet == null) {
                            this.mPrimaryColors = new int[]{r2};
                        } else {
                            this.mPrimaryColors = new int[]{r2, attributeSet};
                        }
                        this.mEnableLoadMore = true;
                        context.recycle();
                    }
                }
                attributeSet = true;
                this.mManualHeaderTranslationContent = attributeSet;
                if (this.mManualFooterTranslationContent == null) {
                    if (context.hasValue(R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent) == null) {
                        attributeSet = null;
                        this.mManualFooterTranslationContent = attributeSet;
                        if (context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null) {
                        }
                        this.mHeaderHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                        if (context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null) {
                        }
                        this.mFooterHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                        attributeSet = context.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
                        if (context.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0) == 0) {
                            if (attributeSet == null) {
                                this.mPrimaryColors = new int[]{r2, attributeSet};
                            } else {
                                this.mPrimaryColors = new int[]{r2};
                            }
                        } else if (attributeSet != null) {
                            this.mPrimaryColors = new int[]{0, attributeSet};
                        }
                        this.mEnableLoadMore = true;
                        context.recycle();
                    }
                }
                attributeSet = true;
                this.mManualFooterTranslationContent = attributeSet;
                if (context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null) {
                }
                this.mHeaderHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                if (context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null) {
                }
                this.mFooterHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                attributeSet = context.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
                if (context.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0) == 0) {
                    if (attributeSet != null) {
                        this.mPrimaryColors = new int[]{0, attributeSet};
                    }
                } else if (attributeSet == null) {
                    this.mPrimaryColors = new int[]{r2};
                } else {
                    this.mPrimaryColors = new int[]{r2, attributeSet};
                }
                this.mEnableLoadMore = true;
                context.recycle();
            }
        }
        attributeSet = true;
        this.mManualLoadMore = attributeSet;
        if (this.mManualHeaderTranslationContent == null) {
            if (context.hasValue(R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent) != null) {
                attributeSet = null;
                this.mManualHeaderTranslationContent = attributeSet;
                if (this.mManualFooterTranslationContent == null) {
                    if (context.hasValue(R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent) == null) {
                        attributeSet = null;
                        this.mManualFooterTranslationContent = attributeSet;
                        if (context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null) {
                        }
                        this.mHeaderHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                        if (context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null) {
                        }
                        this.mFooterHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                        attributeSet = context.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
                        if (context.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0) == 0) {
                            if (attributeSet == null) {
                                this.mPrimaryColors = new int[]{r2, attributeSet};
                            } else {
                                this.mPrimaryColors = new int[]{r2};
                            }
                        } else if (attributeSet != null) {
                            this.mPrimaryColors = new int[]{0, attributeSet};
                        }
                        this.mEnableLoadMore = true;
                        context.recycle();
                    }
                }
                attributeSet = true;
                this.mManualFooterTranslationContent = attributeSet;
                if (context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null) {
                }
                this.mHeaderHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                if (context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null) {
                }
                this.mFooterHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                attributeSet = context.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
                if (context.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0) == 0) {
                    if (attributeSet != null) {
                        this.mPrimaryColors = new int[]{0, attributeSet};
                    }
                } else if (attributeSet == null) {
                    this.mPrimaryColors = new int[]{r2};
                } else {
                    this.mPrimaryColors = new int[]{r2, attributeSet};
                }
                this.mEnableLoadMore = true;
                context.recycle();
            }
        }
        attributeSet = true;
        this.mManualHeaderTranslationContent = attributeSet;
        if (this.mManualFooterTranslationContent == null) {
            if (context.hasValue(R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent) == null) {
                attributeSet = null;
                this.mManualFooterTranslationContent = attributeSet;
                if (context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null) {
                }
                this.mHeaderHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
                if (context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null) {
                }
                this.mFooterHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
                attributeSet = context.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
                if (context.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0) == 0) {
                    if (attributeSet == null) {
                        this.mPrimaryColors = new int[]{r2, attributeSet};
                    } else {
                        this.mPrimaryColors = new int[]{r2};
                    }
                } else if (attributeSet != null) {
                    this.mPrimaryColors = new int[]{0, attributeSet};
                }
                this.mEnableLoadMore = true;
                context.recycle();
            }
        }
        attributeSet = true;
        this.mManualFooterTranslationContent = attributeSet;
        if (context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null) {
        }
        this.mHeaderHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mHeaderHeightStatus;
        if (context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null) {
        }
        this.mFooterHeightStatus = context.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) == null ? DimensionStatus.XmlLayoutUnNotify : this.mFooterHeightStatus;
        attributeSet = context.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
        if (context.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0) == 0) {
            if (attributeSet != null) {
                this.mPrimaryColors = new int[]{0, attributeSet};
            }
        } else if (attributeSet == null) {
            this.mPrimaryColors = new int[]{r2};
        } else {
            this.mPrimaryColors = new int[]{r2, attributeSet};
        }
        this.mEnableLoadMore = true;
        context.recycle();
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
        if (!isInEditMode()) {
            int childCount;
            int i;
            View childAt;
            if (this.mRefreshHeader == null) {
                DefaultRefreshHeaderCreator defaultRefreshHeaderCreator = sHeaderCreator;
                if (defaultRefreshHeaderCreator != null) {
                    setRefreshHeader(defaultRefreshHeaderCreator.createRefreshHeader(getContext(), this));
                } else {
                    setRefreshHeader(new BezierRadarHeader(getContext()));
                }
            }
            boolean z;
            if (this.mRefreshFooter == null) {
                DefaultRefreshFooterCreator defaultRefreshFooterCreator = sFooterCreator;
                if (defaultRefreshFooterCreator != null) {
                    setRefreshFooter(defaultRefreshFooterCreator.createRefreshFooter(getContext(), this));
                } else {
                    z = this.mEnableLoadMore;
                    setRefreshFooter(new BallPulseFooter(getContext()));
                    this.mEnableLoadMore = z;
                }
            } else {
                if (!this.mEnableLoadMore) {
                    if (this.mManualLoadMore) {
                        z = false;
                        this.mEnableLoadMore = z;
                    }
                }
                z = true;
                this.mEnableLoadMore = z;
            }
            if (this.mRefreshContent == null) {
                childCount = getChildCount();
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
                i = DensityUtil.dp2px(20.0f);
                childAt = new TextView(getContext());
                childAt.setTextColor(-39424);
                childAt.setGravity(17);
                childAt.setTextSize(20.0f);
                childAt.setText(R.string.srl_content_empty);
                super.addView(childAt, -1, -1);
                this.mRefreshContent = new RefreshContentWrapper(childAt);
                this.mRefreshContent.getView().setPadding(i, i, i, i);
            }
            childCount = this.mFixedHeaderViewId;
            View view = null;
            View findViewById = childCount > 0 ? findViewById(childCount) : null;
            int i2 = this.mFixedFooterViewId;
            if (i2 > 0) {
                view = findViewById(i2);
            }
            this.mRefreshContent.setScrollBoundaryDecider(this.mScrollBoundaryDecider);
            this.mRefreshContent.setEnableLoadMoreWhenContentNotFull(this.mEnableLoadMoreWhenContentNotFull);
            this.mRefreshContent.setUpComponent(this.mKernel, findViewById, view);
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
        if (!(refreshInternal == null || refreshInternal.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
            super.bringChildToFront(this.mRefreshHeader.getView());
        }
        refreshInternal = this.mRefreshFooter;
        if (refreshInternal != null && refreshInternal.getSpinnerStyle() != SpinnerStyle.FixedBehind) {
            super.bringChildToFront(this.mRefreshFooter.getView());
        }
    }

    protected void onMeasure(int i, int i2) {
        int i3 = i;
        int i4 = i2;
        Object obj = (isInEditMode() && this.mEnablePreviewInEditMode) ? 1 : null;
        int childCount = super.getChildCount();
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = super.getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                if (childAt.getTag(R.string.srl_component_falsify) != childAt) {
                    int childMeasureSpec;
                    int i7;
                    int i8;
                    int measuredHeight;
                    RefreshInternal refreshInternal;
                    View view;
                    LayoutParams layoutParams;
                    RefreshInternal refreshInternal2 = r0.mRefreshHeader;
                    if (refreshInternal2 != null && refreshInternal2.getView() == childAt) {
                        View view2 = r0.mRefreshHeader.getView();
                        LayoutParams layoutParams2 = view2.getLayoutParams();
                        MarginLayoutParams marginLayoutParams = layoutParams2 instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams2 : sDefaultMarginLP;
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams2.width);
                        i7 = r0.mHeaderHeight;
                        if (r0.mHeaderHeightStatus.ordinal() < DimensionStatus.XmlLayoutUnNotify.ordinal()) {
                            i8 = layoutParams2.height;
                            if (i8 > 0) {
                                i7 = (i8 + marginLayoutParams.bottomMargin) + marginLayoutParams.topMargin;
                                if (r0.mHeaderHeightStatus.canReplaceWith(DimensionStatus.XmlExactUnNotify)) {
                                    r0.mHeaderHeight = (layoutParams2.height + marginLayoutParams.bottomMargin) + marginLayoutParams.topMargin;
                                    r0.mHeaderHeightStatus = DimensionStatus.XmlExactUnNotify;
                                }
                            } else if (i8 == -2 && !(r0.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.MatchLayout && r0.mHeaderHeightStatus.notified)) {
                                i8 = Math.max((MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                                view2.measure(childMeasureSpec, MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE));
                                measuredHeight = view2.getMeasuredHeight();
                                if (measuredHeight > 0) {
                                    if (measuredHeight != i8 && r0.mHeaderHeightStatus.canReplaceWith(DimensionStatus.XmlWrapUnNotify)) {
                                        r0.mHeaderHeight = (measuredHeight + marginLayoutParams.bottomMargin) + marginLayoutParams.topMargin;
                                        r0.mHeaderHeightStatus = DimensionStatus.XmlWrapUnNotify;
                                    }
                                    i7 = -1;
                                }
                            }
                        }
                        if (r0.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                            i7 = MeasureSpec.getSize(i2);
                            i8 = -1;
                            measuredHeight = 0;
                        } else {
                            if (r0.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Scale && obj == null) {
                                measuredHeight = 0;
                                i7 = Math.max(0, isEnableRefreshOrLoadMore(r0.mEnableRefresh) ? r0.mSpinner : 0);
                            } else {
                                measuredHeight = 0;
                            }
                            i8 = -1;
                        }
                        if (i7 != i8) {
                            view2.measure(childMeasureSpec, MeasureSpec.makeMeasureSpec(Math.max((i7 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, measuredHeight), 1073741824));
                        }
                        DimensionStatus dimensionStatus = r0.mHeaderHeightStatus;
                        if (!dimensionStatus.notified) {
                            r0.mHeaderHeightStatus = dimensionStatus.notified();
                            refreshInternal = r0.mRefreshHeader;
                            RefreshKernel refreshKernel = r0.mKernel;
                            measuredHeight = r0.mHeaderHeight;
                            refreshInternal.onInitialized(refreshKernel, measuredHeight, (int) (r0.mHeaderMaxDragRate * ((float) measuredHeight)));
                        }
                        if (obj != null && isEnableRefreshOrLoadMore(r0.mEnableRefresh)) {
                            i5 += view2.getMeasuredHeight();
                        }
                    }
                    refreshInternal = r0.mRefreshFooter;
                    if (refreshInternal != null && refreshInternal.getView() == childAt) {
                        view = r0.mRefreshFooter.getView();
                        layoutParams = view.getLayoutParams();
                        MarginLayoutParams marginLayoutParams2 = layoutParams instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams : sDefaultMarginLP;
                        measuredHeight = ViewGroup.getChildMeasureSpec(i3, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams.width);
                        i7 = r0.mFooterHeight;
                        if (r0.mFooterHeightStatus.ordinal() < DimensionStatus.XmlLayoutUnNotify.ordinal()) {
                            childMeasureSpec = layoutParams.height;
                            if (childMeasureSpec > 0) {
                                i7 = (childMeasureSpec + marginLayoutParams2.topMargin) + marginLayoutParams2.bottomMargin;
                                if (r0.mFooterHeightStatus.canReplaceWith(DimensionStatus.XmlExactUnNotify)) {
                                    r0.mFooterHeight = (layoutParams.height + marginLayoutParams2.topMargin) + marginLayoutParams2.bottomMargin;
                                    r0.mFooterHeightStatus = DimensionStatus.XmlExactUnNotify;
                                }
                            } else if (childMeasureSpec == -2 && !(r0.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.MatchLayout && r0.mFooterHeightStatus.notified)) {
                                i8 = Math.max((MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                                view.measure(measuredHeight, MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE));
                                childMeasureSpec = view.getMeasuredHeight();
                                if (childMeasureSpec > 0) {
                                    if (childMeasureSpec != i8 && r0.mFooterHeightStatus.canReplaceWith(DimensionStatus.XmlWrapUnNotify)) {
                                        r0.mFooterHeight = (childMeasureSpec + marginLayoutParams2.topMargin) + marginLayoutParams2.bottomMargin;
                                        r0.mFooterHeightStatus = DimensionStatus.XmlWrapUnNotify;
                                    }
                                    i7 = -1;
                                }
                            }
                        }
                        if (r0.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                            i7 = MeasureSpec.getSize(i2);
                            i8 = -1;
                            childMeasureSpec = 0;
                        } else {
                            if (r0.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Scale && obj == null) {
                                childMeasureSpec = 0;
                                i7 = Math.max(0, isEnableRefreshOrLoadMore(r0.mEnableLoadMore) ? -r0.mSpinner : 0);
                            } else {
                                childMeasureSpec = 0;
                            }
                            i8 = -1;
                        }
                        if (i7 != i8) {
                            view.measure(measuredHeight, MeasureSpec.makeMeasureSpec(Math.max((i7 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, childMeasureSpec), 1073741824));
                        }
                        DimensionStatus dimensionStatus2 = r0.mFooterHeightStatus;
                        if (!dimensionStatus2.notified) {
                            r0.mFooterHeightStatus = dimensionStatus2.notified();
                            RefreshInternal refreshInternal3 = r0.mRefreshFooter;
                            RefreshKernel refreshKernel2 = r0.mKernel;
                            measuredHeight = r0.mFooterHeight;
                            refreshInternal3.onInitialized(refreshKernel2, measuredHeight, (int) (r0.mFooterMaxDragRate * ((float) measuredHeight)));
                        }
                        if (obj != null && isEnableRefreshOrLoadMore(r0.mEnableLoadMore)) {
                            i5 += view.getMeasuredHeight();
                        }
                    }
                    RefreshContent refreshContent = r0.mRefreshContent;
                    if (refreshContent != null && refreshContent.getView() == childAt) {
                        view = r0.mRefreshContent.getView();
                        layoutParams = view.getLayoutParams();
                        MarginLayoutParams marginLayoutParams3 = layoutParams instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams : sDefaultMarginLP;
                        Object obj2 = (r0.mRefreshHeader != null && isEnableRefreshOrLoadMore(r0.mEnableRefresh) && isEnableTranslationContent(r0.mEnableHeaderTranslationContent, r0.mRefreshHeader)) ? 1 : null;
                        Object obj3 = (r0.mRefreshFooter != null && isEnableRefreshOrLoadMore(r0.mEnableLoadMore) && isEnableTranslationContent(r0.mEnableFooterTranslationContent, r0.mRefreshFooter)) ? 1 : null;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, ((getPaddingLeft() + getPaddingRight()) + marginLayoutParams3.leftMargin) + marginLayoutParams3.rightMargin, layoutParams.width);
                        i7 = ((getPaddingTop() + getPaddingBottom()) + marginLayoutParams3.topMargin) + marginLayoutParams3.bottomMargin;
                        int i9 = (obj == null || obj2 == null) ? 0 : r0.mHeaderHeight;
                        i7 += i9;
                        i9 = (obj == null || obj3 == null) ? 0 : r0.mFooterHeight;
                        view.measure(childMeasureSpec2, ViewGroup.getChildMeasureSpec(i4, i7 + i9, layoutParams.height));
                        i5 += view.getMeasuredHeight();
                    }
                }
            }
        }
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i3), View.resolveSize(i5, i4));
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
                if (childAt.getTag(R.string.srl_component_falsify) != childAt) {
                    Object obj;
                    View view;
                    LayoutParams layoutParams;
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
                        LayoutParams layoutParams2 = childAt.getLayoutParams();
                        MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof MarginLayoutParams ? (MarginLayoutParams) layoutParams2 : sDefaultMarginLP;
                        SpinnerStyle spinnerStyle = this.mRefreshFooter.getSpinnerStyle();
                        i6 = marginLayoutParams2.leftMargin;
                        i5 = marginLayoutParams2.topMargin + getMeasuredHeight();
                        measuredWidth = this.mFooterInsetStart;
                        i5 -= measuredWidth;
                        if (spinnerStyle == SpinnerStyle.MatchLayout) {
                            i5 = marginLayoutParams2.topMargin - measuredWidth;
                        } else {
                            if (obj2 == null && spinnerStyle != SpinnerStyle.FixedFront) {
                                if (spinnerStyle != SpinnerStyle.FixedBehind) {
                                    if (spinnerStyle == SpinnerStyle.Scale && this.mSpinner < 0) {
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
        this.mKernel.moveSpinner(0, true);
        notifyStateChanged(RefreshState.None);
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.mManualLoadMore = true;
        this.animationRunnable = null;
        Animator animator = this.reboundAnimator;
        if (animator != null) {
            animator.removeAllListeners();
            this.reboundAnimator.removeAllUpdateListeners();
            this.reboundAnimator.cancel();
            this.reboundAnimator = null;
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
                                if (this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Scale) {
                                    max = view.getBottom();
                                } else if (this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Translate) {
                                    max = view.getBottom() + this.mSpinner;
                                }
                                canvas.drawRect(0.0f, (float) view.getTop(), (float) getWidth(), (float) max, this.mPaint);
                            }
                        }
                        if (this.mEnableClipHeaderWhenFixedBehind && this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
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
                                if (this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Scale) {
                                    min = view.getTop();
                                } else if (this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate) {
                                    min = view.getTop() + this.mSpinner;
                                }
                                canvas.drawRect(0.0f, (float) min, (float) getWidth(), (float) view.getBottom(), this.mPaint);
                            }
                        }
                        if (this.mEnableClipFooterWhenFixedBehind && this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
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
        r3 = 5;
        if (r6 == r2) goto L_0x003f;
    L_0x003d:
        if (r6 != r3) goto L_0x004c;
    L_0x003f:
        r4 = r0.mIsBeingDragged;
        if (r4 == 0) goto L_0x004c;
    L_0x0043:
        r4 = r0.mTouchY;
        r5 = r0.mLastTouchY;
        r5 = r8 - r5;
        r4 = r4 + r5;
        r0.mTouchY = r4;
    L_0x004c:
        r0.mLastTouchX = r9;
        r0.mLastTouchY = r8;
        r4 = r0.mNestedInProgress;
        r5 = 2;
        if (r4 == 0) goto L_0x00a8;
    L_0x0055:
        r2 = r0.mTotalUnconsumed;
        r1 = super.dispatchTouchEvent(r23);
        if (r6 != r5) goto L_0x00a7;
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
        r4 = r22.isEnabled();
        if (r4 == 0) goto L_0x035a;
    L_0x00ae:
        r4 = r0.mEnableRefresh;
        if (r4 != 0) goto L_0x00b6;
    L_0x00b2:
        r4 = r0.mEnableLoadMore;
        if (r4 == 0) goto L_0x035a;
    L_0x00b6:
        r4 = r0.mHeaderNeedTouchEventWhenRefreshing;
        if (r4 == 0) goto L_0x00ca;
    L_0x00ba:
        r4 = r0.mState;
        r12 = r4.isOpening;
        if (r12 != 0) goto L_0x00c4;
    L_0x00c0:
        r4 = r4.isFinishing;
        if (r4 == 0) goto L_0x00ca;
    L_0x00c4:
        r4 = r0.mState;
        r4 = r4.isHeader;
        if (r4 != 0) goto L_0x035a;
    L_0x00ca:
        r4 = r0.mFooterNeedTouchEventWhenLoading;
        if (r4 == 0) goto L_0x00e0;
    L_0x00ce:
        r4 = r0.mState;
        r12 = r4.isOpening;
        if (r12 != 0) goto L_0x00d8;
    L_0x00d4:
        r4 = r4.isFinishing;
        if (r4 == 0) goto L_0x00e0;
    L_0x00d8:
        r4 = r0.mState;
        r4 = r4.isFooter;
        if (r4 == 0) goto L_0x00e0;
    L_0x00de:
        goto L_0x035a;
    L_0x00e0:
        r4 = r0.interceptAnimatorByAction(r6);
        if (r4 != 0) goto L_0x0359;
    L_0x00e6:
        r4 = r0.mState;
        r12 = r4.isFinishing;
        if (r12 != 0) goto L_0x0359;
    L_0x00ec:
        r12 = com.scwang.smartrefresh.layout.constant.RefreshState.Loading;
        if (r4 != r12) goto L_0x00f4;
    L_0x00f0:
        r4 = r0.mDisableContentWhenLoading;
        if (r4 != 0) goto L_0x0359;
    L_0x00f4:
        r4 = r0.mState;
        r12 = com.scwang.smartrefresh.layout.constant.RefreshState.Refreshing;
        if (r4 != r12) goto L_0x0100;
    L_0x00fa:
        r4 = r0.mDisableContentWhenRefresh;
        if (r4 == 0) goto L_0x0100;
    L_0x00fe:
        goto L_0x0359;
    L_0x0100:
        r4 = 104; // 0x68 float:1.46E-43 double:5.14E-322;
        if (r6 == 0) goto L_0x031a;
    L_0x0104:
        r2 = 0;
        if (r6 == r11) goto L_0x02cc;
    L_0x0107:
        r3 = 3;
        if (r6 == r5) goto L_0x010e;
    L_0x010a:
        if (r6 == r3) goto L_0x02e7;
    L_0x010c:
        goto L_0x0315;
    L_0x010e:
        r5 = r0.mTouchX;
        r9 = r9 - r5;
        r5 = r0.mTouchY;
        r5 = r8 - r5;
        r6 = r0.mVelocityTracker;
        r6.addMovement(r1);
        r6 = r0.mIsBeingDragged;
        if (r6 != 0) goto L_0x01df;
    L_0x011e:
        r6 = r0.mDragDirection;
        if (r6 == r4) goto L_0x01df;
    L_0x0122:
        r12 = r0.mRefreshContent;
        if (r12 == 0) goto L_0x01df;
    L_0x0126:
        r12 = 118; // 0x76 float:1.65E-43 double:5.83E-322;
        if (r6 == r12) goto L_0x0161;
    L_0x012a:
        r6 = java.lang.Math.abs(r5);
        r13 = r0.mTouchSlop;
        r13 = (float) r13;
        r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1));
        if (r6 < 0) goto L_0x0142;
    L_0x0135:
        r6 = java.lang.Math.abs(r9);
        r13 = java.lang.Math.abs(r5);
        r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1));
        if (r6 >= 0) goto L_0x0142;
    L_0x0141:
        goto L_0x0161;
    L_0x0142:
        r6 = java.lang.Math.abs(r9);
        r13 = r0.mTouchSlop;
        r13 = (float) r13;
        r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1));
        if (r6 < 0) goto L_0x01df;
    L_0x014d:
        r6 = java.lang.Math.abs(r9);
        r13 = java.lang.Math.abs(r5);
        r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1));
        if (r6 <= 0) goto L_0x01df;
    L_0x0159:
        r6 = r0.mDragDirection;
        if (r6 == r12) goto L_0x01df;
    L_0x015d:
        r0.mDragDirection = r4;
        goto L_0x01df;
    L_0x0161:
        r0.mDragDirection = r12;
        r4 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1));
        if (r4 <= 0) goto L_0x0185;
    L_0x0167:
        r4 = r0.mSpinner;
        if (r4 < 0) goto L_0x017b;
    L_0x016b:
        r4 = r0.mEnableOverScrollDrag;
        if (r4 != 0) goto L_0x0173;
    L_0x016f:
        r4 = r0.mEnableRefresh;
        if (r4 == 0) goto L_0x0185;
    L_0x0173:
        r4 = r0.mRefreshContent;
        r4 = r4.canRefresh();
        if (r4 == 0) goto L_0x0185;
    L_0x017b:
        r0.mIsBeingDragged = r11;
        r4 = r0.mTouchSlop;
        r4 = (float) r4;
        r4 = r8 - r4;
        r0.mTouchY = r4;
        goto L_0x01af;
    L_0x0185:
        r4 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1));
        if (r4 >= 0) goto L_0x01af;
    L_0x0189:
        r4 = r0.mSpinner;
        if (r4 > 0) goto L_0x01a7;
    L_0x018d:
        r4 = r0.mEnableOverScrollDrag;
        if (r4 != 0) goto L_0x0195;
    L_0x0191:
        r4 = r0.mEnableLoadMore;
        if (r4 == 0) goto L_0x01af;
    L_0x0195:
        r4 = r0.mState;
        r6 = com.scwang.smartrefresh.layout.constant.RefreshState.Loading;
        if (r4 != r6) goto L_0x019f;
    L_0x019b:
        r4 = r0.mFooterLocked;
        if (r4 != 0) goto L_0x01a7;
    L_0x019f:
        r4 = r0.mRefreshContent;
        r4 = r4.canLoadMore();
        if (r4 == 0) goto L_0x01af;
    L_0x01a7:
        r0.mIsBeingDragged = r11;
        r4 = r0.mTouchSlop;
        r4 = (float) r4;
        r4 = r4 + r8;
        r0.mTouchY = r4;
    L_0x01af:
        r4 = r0.mIsBeingDragged;
        if (r4 == 0) goto L_0x01df;
    L_0x01b3:
        r4 = r0.mTouchY;
        r5 = r8 - r4;
        r4 = r0.mSuperDispatchTouchEvent;
        if (r4 == 0) goto L_0x01c1;
    L_0x01bb:
        r1.setAction(r3);
        super.dispatchTouchEvent(r23);
    L_0x01c1:
        r4 = r0.mKernel;
        r6 = r0.mSpinner;
        if (r6 > 0) goto L_0x01d1;
    L_0x01c7:
        if (r6 != 0) goto L_0x01ce;
    L_0x01c9:
        r6 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1));
        if (r6 <= 0) goto L_0x01ce;
    L_0x01cd:
        goto L_0x01d1;
    L_0x01ce:
        r6 = com.scwang.smartrefresh.layout.constant.RefreshState.PullUpToLoad;
        goto L_0x01d3;
    L_0x01d1:
        r6 = com.scwang.smartrefresh.layout.constant.RefreshState.PullDownToRefresh;
    L_0x01d3:
        r4.setState(r6);
        r4 = r22.getParent();
        if (r4 == 0) goto L_0x01df;
    L_0x01dc:
        r4.requestDisallowInterceptTouchEvent(r11);
    L_0x01df:
        r4 = r0.mIsBeingDragged;
        if (r4 == 0) goto L_0x02ba;
    L_0x01e3:
        r4 = (int) r5;
        r6 = r0.mTouchSpinner;
        r4 = r4 + r6;
        r6 = r0.mViceState;
        r6 = r6.isHeader;
        if (r6 == 0) goto L_0x01f3;
    L_0x01ed:
        if (r4 < 0) goto L_0x01ff;
    L_0x01ef:
        r6 = r0.mLastSpinner;
        if (r6 < 0) goto L_0x01ff;
    L_0x01f3:
        r6 = r0.mViceState;
        r6 = r6.isFooter;
        if (r6 == 0) goto L_0x02b5;
    L_0x01f9:
        if (r4 > 0) goto L_0x01ff;
    L_0x01fb:
        r6 = r0.mLastSpinner;
        if (r6 <= 0) goto L_0x02b5;
    L_0x01ff:
        r0.mLastSpinner = r4;
        r20 = r23.getEventTime();
        r1 = r0.mFalsifyEvent;
        if (r1 != 0) goto L_0x0224;
    L_0x0209:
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
    L_0x0224:
        r16 = 2;
        r1 = r0.mTouchX;
        r17 = r1 + r9;
        r1 = r0.mTouchY;
        r6 = (float) r4;
        r18 = r1 + r6;
        r19 = 0;
        r12 = r20;
        r14 = r20;
        r1 = android.view.MotionEvent.obtain(r12, r14, r16, r17, r18, r19);
        super.dispatchTouchEvent(r1);
        r6 = r0.mFooterLocked;
        if (r6 == 0) goto L_0x024d;
    L_0x0240:
        r6 = r0.mTouchSlop;
        r6 = (float) r6;
        r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1));
        if (r5 <= 0) goto L_0x024d;
    L_0x0247:
        r5 = r0.mSpinner;
        if (r5 >= 0) goto L_0x024d;
    L_0x024b:
        r0.mFooterLocked = r10;
    L_0x024d:
        if (r4 <= 0) goto L_0x026e;
    L_0x024f:
        r5 = r0.mEnableOverScrollDrag;
        if (r5 != 0) goto L_0x0257;
    L_0x0253:
        r5 = r0.mEnableRefresh;
        if (r5 == 0) goto L_0x026e;
    L_0x0257:
        r5 = r0.mRefreshContent;
        r5 = r5.canRefresh();
        if (r5 == 0) goto L_0x026e;
    L_0x025f:
        r0.mLastTouchY = r8;
        r0.mTouchY = r8;
        r0.mTouchSpinner = r10;
        r4 = r0.mKernel;
        r5 = com.scwang.smartrefresh.layout.constant.RefreshState.PullDownToRefresh;
        r4.setState(r5);
    L_0x026c:
        r4 = 0;
        goto L_0x028e;
    L_0x026e:
        if (r4 >= 0) goto L_0x028e;
    L_0x0270:
        r5 = r0.mEnableOverScrollDrag;
        if (r5 != 0) goto L_0x0278;
    L_0x0274:
        r5 = r0.mEnableLoadMore;
        if (r5 == 0) goto L_0x028e;
    L_0x0278:
        r5 = r0.mRefreshContent;
        r5 = r5.canLoadMore();
        if (r5 == 0) goto L_0x028e;
    L_0x0280:
        r0.mLastTouchY = r8;
        r0.mTouchY = r8;
        r0.mTouchSpinner = r10;
        r4 = r0.mKernel;
        r5 = com.scwang.smartrefresh.layout.constant.RefreshState.PullUpToLoad;
        r4.setState(r5);
        goto L_0x026c;
    L_0x028e:
        r5 = r0.mViceState;
        r5 = r5.isHeader;
        if (r5 == 0) goto L_0x0296;
    L_0x0294:
        if (r4 < 0) goto L_0x029e;
    L_0x0296:
        r5 = r0.mViceState;
        r5 = r5.isFooter;
        if (r5 == 0) goto L_0x02a6;
    L_0x029c:
        if (r4 <= 0) goto L_0x02a6;
    L_0x029e:
        r1 = r0.mSpinner;
        if (r1 == 0) goto L_0x02a5;
    L_0x02a2:
        r0.moveSpinnerInfinitely(r7);
    L_0x02a5:
        return r11;
    L_0x02a6:
        r5 = r0.mFalsifyEvent;
        if (r5 == 0) goto L_0x02b2;
    L_0x02aa:
        r0.mFalsifyEvent = r2;
        r1.setAction(r3);
        super.dispatchTouchEvent(r1);
    L_0x02b2:
        r1.recycle();
    L_0x02b5:
        r1 = (float) r4;
        r0.moveSpinnerInfinitely(r1);
        return r11;
    L_0x02ba:
        r2 = r0.mFooterLocked;
        if (r2 == 0) goto L_0x0315;
    L_0x02be:
        r2 = r0.mTouchSlop;
        r2 = (float) r2;
        r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1));
        if (r2 <= 0) goto L_0x0315;
    L_0x02c5:
        r2 = r0.mSpinner;
        if (r2 >= 0) goto L_0x0315;
    L_0x02c9:
        r0.mFooterLocked = r10;
        goto L_0x0315;
    L_0x02cc:
        r3 = r0.mVelocityTracker;
        r3.addMovement(r1);
        r3 = r0.mVelocityTracker;
        r4 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r5 = r0.mMaximumVelocity;
        r5 = (float) r5;
        r3.computeCurrentVelocity(r4, r5);
        r3 = r0.mVelocityTracker;
        r3 = r3.getYVelocity();
        r3 = (int) r3;
        r0.mCurrentVelocity = r3;
        r0.startFlingIfNeed(r7);
    L_0x02e7:
        r3 = r0.mVelocityTracker;
        r3.clear();
        r3 = 110; // 0x6e float:1.54E-43 double:5.43E-322;
        r0.mDragDirection = r3;
        r3 = r0.mFalsifyEvent;
        if (r3 == 0) goto L_0x030b;
    L_0x02f4:
        r3.recycle();
        r0.mFalsifyEvent = r2;
        r4 = r23.getEventTime();
        r7 = r0.mTouchX;
        r9 = 0;
        r2 = r4;
        r2 = android.view.MotionEvent.obtain(r2, r4, r6, r7, r8, r9);
        super.dispatchTouchEvent(r2);
        r2.recycle();
    L_0x030b:
        r22.overSpinner();
        r2 = r0.mIsBeingDragged;
        if (r2 == 0) goto L_0x0315;
    L_0x0312:
        r0.mIsBeingDragged = r10;
        return r11;
    L_0x0315:
        r1 = super.dispatchTouchEvent(r23);
        return r1;
    L_0x031a:
        r0.mCurrentVelocity = r10;
        r5 = r0.mVelocityTracker;
        r5.addMovement(r1);
        r5 = r0.mScroller;
        r5.forceFinished(r11);
        r0.mTouchX = r9;
        r0.mTouchY = r8;
        r0.mLastSpinner = r10;
        r5 = r0.mSpinner;
        r0.mTouchSpinner = r5;
        r0.mIsBeingDragged = r10;
        r5 = super.dispatchTouchEvent(r23);
        r0.mSuperDispatchTouchEvent = r5;
        r5 = r0.mState;
        r6 = com.scwang.smartrefresh.layout.constant.RefreshState.TwoLevel;
        if (r5 != r6) goto L_0x0351;
    L_0x033e:
        r5 = r0.mTouchY;
        r6 = r22.getMeasuredHeight();
        r6 = r6 * 5;
        r6 = r6 / r2;
        r2 = (float) r6;
        r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1));
        if (r2 >= 0) goto L_0x0351;
    L_0x034c:
        r0.mDragDirection = r4;
        r1 = r0.mSuperDispatchTouchEvent;
        return r1;
    L_0x0351:
        r2 = r0.mRefreshContent;
        if (r2 == 0) goto L_0x0358;
    L_0x0355:
        r2.onActionDown(r1);
    L_0x0358:
        return r11;
    L_0x0359:
        return r10;
    L_0x035a:
        r1 = super.dispatchTouchEvent(r23);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    protected boolean startFlingIfNeed(float f) {
        if (f == 0.0f) {
            f = (float) this.mCurrentVelocity;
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
                this.animationRunnable = new SmartRefreshLayout$FlingRunnable(this, f).start();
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
                if (!i.isFinishing) {
                    if (i != RefreshState.TwoLevelReleased) {
                        if (i == RefreshState.PullDownCanceled) {
                            this.mKernel.setState(RefreshState.PullDownToRefresh);
                        } else if (i == RefreshState.PullUpCanceled) {
                            this.mKernel.setState(RefreshState.PullUpToLoad);
                        }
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

    protected void setStateLoading(boolean z) {
        Object smartRefreshLayout$1 = new SmartRefreshLayout$1(this, z);
        notifyStateChanged(RefreshState.LoadReleased);
        z = this.mKernel.animSpinner(-this.mFooterHeight);
        if (z) {
            z.addListener(smartRefreshLayout$1);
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
            smartRefreshLayout$1.onAnimationEnd(false);
        }
    }

    protected void setStateRefreshing(boolean z) {
        Object smartRefreshLayout$2 = new SmartRefreshLayout$2(this, z);
        notifyStateChanged(RefreshState.RefreshReleased);
        z = this.mKernel.animSpinner(this.mHeaderHeight);
        if (z) {
            z.addListener(smartRefreshLayout$2);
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
            smartRefreshLayout$2.onAnimationEnd(false);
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
            valueAnimator.cancel();
        }
        this.animationRunnable = null;
        this.reboundAnimator = ValueAnimator.ofInt(new int[]{this.mSpinner, i});
        this.reboundAnimator.setDuration((long) i3);
        this.reboundAnimator.setInterpolator(interpolator);
        this.reboundAnimator.addListener(new SmartRefreshLayout$3(this));
        this.reboundAnimator.addUpdateListener(new SmartRefreshLayout$4(this));
        this.reboundAnimator.setStartDelay((long) i2);
        this.reboundAnimator.start();
        return this.reboundAnimator;
    }

    protected void animSpinnerBounce(float f) {
        if (this.reboundAnimator == null) {
            if (f > 0.0f) {
                RefreshState refreshState = this.mState;
                if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel) {
                    this.animationRunnable = new SmartRefreshLayout$BounceRunnable(this, f, this.mHeaderHeight);
                    return;
                }
            }
            if (f < 0.0f && (this.mState == RefreshState.Loading || ((this.mEnableFooterFollowWhenNoMoreData && this.mFooterNoMoreData && isEnableRefreshOrLoadMore(this.mEnableLoadMore)) || (this.mEnableAutoLoadMore && !this.mFooterNoMoreData && isEnableRefreshOrLoadMore(this.mEnableLoadMore) && this.mState != RefreshState.Refreshing)))) {
                this.animationRunnable = new SmartRefreshLayout$BounceRunnable(this, f, -this.mFooterHeight);
            } else if (this.mSpinner == 0 && this.mEnableOverScrollBounce) {
                this.animationRunnable = new SmartRefreshLayout$BounceRunnable(this, f, 0);
            }
        }
    }

    protected void overSpinner() {
        RefreshState refreshState = this.mState;
        if (refreshState != RefreshState.TwoLevel) {
            int i;
            int i2;
            if (refreshState != RefreshState.Loading) {
                if (!this.mEnableFooterFollowWhenNoMoreData || !this.mFooterNoMoreData || this.mSpinner >= 0 || !isEnableRefreshOrLoadMore(this.mEnableLoadMore)) {
                    refreshState = this.mState;
                    if (refreshState == RefreshState.Refreshing) {
                        i = this.mSpinner;
                        i2 = this.mHeaderHeight;
                        if (i > i2) {
                            this.mKernel.animSpinner(i2);
                            return;
                        } else if (i < 0) {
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
                    } else if (refreshState == RefreshState.LoadReleased) {
                        if (this.reboundAnimator == null) {
                            this.mKernel.animSpinner(-this.mFooterHeight);
                            return;
                        }
                        return;
                    } else if (this.mSpinner != 0) {
                        this.mKernel.animSpinner(0);
                        return;
                    } else {
                        return;
                    }
                }
            }
            i = this.mSpinner;
            i2 = this.mFooterHeight;
            if (i < (-i2)) {
                this.mKernel.animSpinner(-i2);
            } else if (i > 0) {
                this.mKernel.animSpinner(0);
            }
        } else if (this.mCurrentVelocity > -1000 && this.mSpinner > getMeasuredHeight() / 2) {
            ValueAnimator animSpinner = this.mKernel.animSpinner(getMeasuredHeight());
            if (animSpinner != null) {
                animSpinner.setDuration((long) this.mFloorDuration);
            }
        } else if (this.mIsBeingDragged) {
            this.mKernel.finishTwoLevel();
        }
    }

    protected void moveSpinnerInfinitely(float f) {
        float f2 = (!this.mNestedInProgress || r0.mEnableLoadMoreWhenContentNotFull || f >= 0.0f || r0.mRefreshContent.canLoadMore()) ? f : 0.0f;
        if (f2 > ((float) (r0.mScreenHeightPixels * 3)) && getTag() == null) {
            CharSequence charSequence = "不要再往下拉了";
            Toast.makeText(getContext(), charSequence, 0).show();
            setTag(charSequence);
        }
        if (r0.mState == RefreshState.TwoLevel && f2 > 0.0f) {
            r0.mKernel.moveSpinner(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (r0.mState == RefreshState.Refreshing && f2 >= 0.0f) {
            int i = r0.mHeaderHeight;
            if (f2 < ((float) i)) {
                r0.mKernel.moveSpinner((int) f2, true);
            } else {
                r14 = (double) ((r0.mHeaderMaxDragRate - 1.0f) * ((float) i));
                i = Math.max((r0.mScreenHeightPixels * 4) / 3, getHeight());
                r5 = r0.mHeaderHeight;
                r6 = (double) (i - r5);
                r4 = (double) Math.max(0.0f, (f2 - ((float) r5)) * r0.mDragRate);
                Double.isNaN(r4);
                r2 = -r4;
                if (r6 == 0.0d) {
                    r6 = 1.0d;
                }
                r12 = 1.0d - Math.pow(100.0d, r2 / r6);
                Double.isNaN(r14);
                r0.mKernel.moveSpinner(((int) Math.min(r14 * r12, r4)) + r0.mHeaderHeight, true);
            }
        } else if (f2 < 0.0f && (r0.mState == RefreshState.Loading || ((r0.mEnableFooterFollowWhenNoMoreData && r0.mFooterNoMoreData && isEnableRefreshOrLoadMore(r0.mEnableLoadMore)) || (r0.mEnableAutoLoadMore && !r0.mFooterNoMoreData && isEnableRefreshOrLoadMore(r0.mEnableLoadMore))))) {
            int i2 = r0.mFooterHeight;
            if (f2 > ((float) (-i2))) {
                r0.mKernel.moveSpinner((int) f2, true);
            } else {
                r2 = (double) ((r0.mFooterMaxDragRate - 1.0f) * ((float) i2));
                int max = Math.max((r0.mScreenHeightPixels * 4) / 3, getHeight());
                r5 = r0.mFooterHeight;
                r6 = (double) (max - r5);
                r4 = (double) (-Math.min(0.0f, (((float) r5) + f2) * r0.mDragRate));
                Double.isNaN(r4);
                r14 = -r4;
                if (r6 == 0.0d) {
                    r6 = 1.0d;
                }
                r12 = 1.0d - Math.pow(100.0d, r14 / r6);
                Double.isNaN(r2);
                r0.mKernel.moveSpinner(((int) (-Math.min(r2 * r12, r4))) - r0.mFooterHeight, true);
            }
        } else if (f2 >= 0.0f) {
            r2 = (double) (r0.mHeaderMaxDragRate * ((float) r0.mHeaderHeight));
            r4 = (double) Math.max(r0.mScreenHeightPixels / 2, getHeight());
            r6 = (double) Math.max(0.0f, r0.mDragRate * f2);
            Double.isNaN(r6);
            r14 = -r6;
            if (r4 == 0.0d) {
                r4 = 1.0d;
            }
            r12 = 1.0d - Math.pow(100.0d, r14 / r4);
            Double.isNaN(r2);
            r0.mKernel.moveSpinner((int) Math.min(r2 * r12, r6), true);
        } else {
            r2 = (double) (r0.mFooterMaxDragRate * ((float) r0.mFooterHeight));
            r4 = (double) Math.max(r0.mScreenHeightPixels / 2, getHeight());
            r6 = (double) (-Math.min(0.0f, r0.mDragRate * f2));
            Double.isNaN(r6);
            r14 = -r6;
            if (r4 == 0.0d) {
                r4 = 1.0d;
            }
            r12 = 1.0d - Math.pow(100.0d, r14 / r4);
            Double.isNaN(r2);
            r0.mKernel.moveSpinner((int) (-Math.min(r2 * r12, r6)), true);
        }
        if (r0.mEnableAutoLoadMore && !r0.mFooterNoMoreData && isEnableRefreshOrLoadMore(r0.mEnableLoadMore) && f2 < 0.0f) {
            RefreshState refreshState = r0.mState;
            if (refreshState != RefreshState.Refreshing && refreshState != RefreshState.Loading && refreshState != RefreshState.LoadFinish) {
                if (r0.mDisableContentWhenLoading) {
                    r0.animationRunnable = null;
                    r0.mKernel.animSpinner(-r0.mFooterHeight);
                }
                setStateDirectLoading(false);
                postDelayed(new SmartRefreshLayout$5(r0), (long) r0.mReboundDuration);
            }
        }
    }

    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new SmartRefreshLayout$LayoutParams(getContext(), attributeSet);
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

    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        this.mNestedChild.dispatchNestedScroll(i, i2, i3, i4, this.mParentOffsetInWindow);
        i4 += this.mParentOffsetInWindow[1];
        if ((i4 < 0 && !(this.mEnableRefresh == null && this.mEnableOverScrollDrag == null)) || (i4 > 0 && !(this.mEnableLoadMore == null && this.mEnableOverScrollDrag == null))) {
            view = this.mViceState;
            if (view == RefreshState.None || view.isOpening != null) {
                this.mKernel.setState(i4 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
            }
            view = this.mTotalUnconsumed - i4;
            this.mTotalUnconsumed = view;
            moveSpinnerInfinitely((float) view);
        }
        if (this.mFooterLocked != null && i2 < 0) {
            this.mFooterLocked = null;
        }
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
        return this.mEnableNestedScrolling;
    }

    public RefreshLayout setFooterHeight(float f) {
        if (this.mFooterHeightStatus.canReplaceWith(DimensionStatus.CodeExact)) {
            this.mFooterHeight = DensityUtil.dp2px(f);
            this.mFooterHeightStatus = DimensionStatus.CodeExactUnNotify;
            f = this.mRefreshFooter;
            if (f != null) {
                f.getView().requestLayout();
            }
        }
        return this;
    }

    public RefreshLayout setHeaderHeight(float f) {
        if (this.mHeaderHeightStatus.canReplaceWith(DimensionStatus.CodeExact)) {
            this.mHeaderHeight = DensityUtil.dp2px(f);
            this.mHeaderHeightStatus = DimensionStatus.CodeExactUnNotify;
            f = this.mRefreshHeader;
            if (f != null) {
                f.getView().requestLayout();
            }
        }
        return this;
    }

    public RefreshLayout setHeaderInsetStart(float f) {
        this.mHeaderInsetStart = DensityUtil.dp2px(f);
        return this;
    }

    public RefreshLayout setFooterInsetStart(float f) {
        this.mFooterInsetStart = DensityUtil.dp2px(f);
        return this;
    }

    public RefreshLayout setDragRate(float f) {
        this.mDragRate = f;
        return this;
    }

    public RefreshLayout setHeaderMaxDragRate(float f) {
        this.mHeaderMaxDragRate = f;
        if (this.mRefreshHeader == null || getHandler() == null) {
            this.mHeaderHeightStatus = this.mHeaderHeightStatus.unNotify();
        } else {
            f = this.mRefreshHeader;
            RefreshKernel refreshKernel = this.mKernel;
            int i = this.mHeaderHeight;
            f.onInitialized(refreshKernel, i, (int) (this.mHeaderMaxDragRate * ((float) i)));
        }
        return this;
    }

    public RefreshLayout setFooterMaxDragRate(float f) {
        this.mFooterMaxDragRate = f;
        if (this.mRefreshFooter == null || getHandler() == null) {
            this.mFooterHeightStatus = this.mFooterHeightStatus.unNotify();
        } else {
            f = this.mRefreshFooter;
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
        return setRefreshHeader(refreshHeader, -1, -2);
    }

    public RefreshLayout setRefreshHeader(@NonNull RefreshHeader refreshHeader, int i, int i2) {
        RefreshInternal refreshInternal = this.mRefreshHeader;
        if (refreshInternal != null) {
            super.removeView(refreshInternal.getView());
        }
        this.mRefreshHeader = refreshHeader;
        this.mHeaderBackgroundColor = 0;
        this.mHeaderNeedTouchEventWhenRefreshing = false;
        this.mHeaderHeightStatus = this.mHeaderHeightStatus.unNotify();
        if (this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
            super.addView(this.mRefreshHeader.getView(), 0, new SmartRefreshLayout$LayoutParams(i, i2));
        } else {
            super.addView(this.mRefreshHeader.getView(), i, i2);
        }
        return this;
    }

    public RefreshLayout setRefreshFooter(@NonNull RefreshFooter refreshFooter) {
        return setRefreshFooter(refreshFooter, -1, -2);
    }

    public RefreshLayout setRefreshFooter(@NonNull RefreshFooter refreshFooter, int i, int i2) {
        boolean z;
        RefreshInternal refreshInternal = this.mRefreshFooter;
        if (refreshInternal != null) {
            super.removeView(refreshInternal.getView());
        }
        this.mRefreshFooter = refreshFooter;
        this.mFooterBackgroundColor = 0;
        this.mFooterNeedTouchEventWhenLoading = false;
        this.mFooterHeightStatus = this.mFooterHeightStatus.unNotify();
        if (this.mManualLoadMore) {
            if (!this.mEnableLoadMore) {
                z = false;
                this.mEnableLoadMore = z;
                if (this.mRefreshFooter.getSpinnerStyle() != SpinnerStyle.FixedBehind) {
                    super.addView(this.mRefreshFooter.getView(), 0, new SmartRefreshLayout$LayoutParams(i, i2));
                } else {
                    super.addView(this.mRefreshFooter.getView(), i, i2);
                }
                return this;
            }
        }
        z = true;
        this.mEnableLoadMore = z;
        if (this.mRefreshFooter.getSpinnerStyle() != SpinnerStyle.FixedBehind) {
            super.addView(this.mRefreshFooter.getView(), i, i2);
        } else {
            super.addView(this.mRefreshFooter.getView(), 0, new SmartRefreshLayout$LayoutParams(i, i2));
        }
        return this;
    }

    public RefreshLayout setRefreshContent(@NonNull View view) {
        return setRefreshContent(view, -1, -1);
    }

    public RefreshLayout setRefreshContent(@NonNull View view, int i, int i2) {
        RefreshContent refreshContent = this.mRefreshContent;
        if (refreshContent != null) {
            super.removeView(refreshContent.getView());
        }
        super.addView(view, 0, new SmartRefreshLayout$LayoutParams(i, i2));
        i = this.mRefreshHeader;
        if (i == 0 || i.getSpinnerStyle() != SpinnerStyle.FixedBehind) {
            i = this.mRefreshFooter;
            if (i != 0 && i.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                super.bringChildToFront(view);
                i = this.mRefreshHeader;
                if (i != 0 && i.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                    super.bringChildToFront(this.mRefreshHeader.getView());
                }
            }
        } else {
            super.bringChildToFront(view);
            i = this.mRefreshFooter;
            if (!(i == 0 || i.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
                super.bringChildToFront(this.mRefreshFooter.getView());
            }
        }
        this.mRefreshContent = new RefreshContentWrapper(view);
        if (getHandler() != null) {
            view = this.mFixedHeaderViewId;
            i = 0;
            view = view > null ? findViewById(view) : null;
            i2 = this.mFixedFooterViewId;
            if (i2 > 0) {
                i = findViewById(i2);
            }
            this.mRefreshContent.setScrollBoundaryDecider(this.mScrollBoundaryDecider);
            this.mRefreshContent.setEnableLoadMoreWhenContentNotFull(this.mEnableLoadMoreWhenContentNotFull);
            this.mRefreshContent.setUpComponent(this.mKernel, view, i);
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

    @Deprecated
    public RefreshLayout setNoMoreData(boolean z) {
        if (this.mState == RefreshState.Loading && z) {
            finishLoadMoreWithNoMoreData();
            return this;
        }
        this.mFooterNoMoreData = z;
        RefreshInternal refreshInternal = this.mRefreshFooter;
        if ((refreshInternal instanceof RefreshFooter) && !((RefreshFooter) refreshInternal).setNoMoreData(z)) {
            z = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Footer:");
            stringBuilder.append(this.mRefreshFooter);
            stringBuilder.append(" NoMoreData is not supported.(不支持NoMoreData，请使用ClassicsFooter或者自定义)");
            z.println(stringBuilder.toString());
        }
        return this;
    }

    public RefreshLayout resetNoMoreData() {
        this.mFooterNoMoreData = false;
        RefreshInternal refreshInternal = this.mRefreshFooter;
        if ((refreshInternal instanceof RefreshFooter) && !((RefreshFooter) refreshInternal).setNoMoreData(false)) {
            PrintStream printStream = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Footer:");
            stringBuilder.append(this.mRefreshFooter);
            stringBuilder.append(" NoMoreData is not supported.(不支持NoMoreData，请使用ClassicsFooter或者自定义)");
            printStream.println(stringBuilder.toString());
        }
        return this;
    }

    public RefreshLayout finishRefresh() {
        return finishRefresh(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300));
    }

    public RefreshLayout finishLoadMore() {
        return finishLoadMore(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300));
    }

    public RefreshLayout finishRefresh(int i) {
        return finishRefresh(i, true, Boolean.FALSE);
    }

    public RefreshLayout finishRefresh(boolean z) {
        long currentTimeMillis = System.currentTimeMillis() - this.mLastOpenTime;
        int i = 0;
        if (z) {
            i = Math.min(Math.max(0, 300 - ((int) currentTimeMillis)), 300);
        }
        return finishRefresh(i, z, !z ? Boolean.FALSE : null);
    }

    public RefreshLayout finishRefresh(int i, boolean z, Boolean bool) {
        postDelayed(new SmartRefreshLayout$6(this, bool, z), i <= 0 ? 1 : (long) i);
        return this;
    }

    public RefreshLayout finishRefreshWithNoMoreData() {
        return finishRefresh(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300), true, Boolean.TRUE);
    }

    public RefreshLayout finishLoadMore(int i) {
        return finishLoadMore(i, true, false);
    }

    public RefreshLayout finishLoadMore(boolean z) {
        return finishLoadMore(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300) : 0, z, false);
    }

    public RefreshLayout finishLoadMore(int i, boolean z, boolean z2) {
        postDelayed(new SmartRefreshLayout$7(this, z, z2), i <= 0 ? 1 : (long) i);
        return this;
    }

    public RefreshLayout finishLoadMoreWithNoMoreData() {
        return finishLoadMore(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300), true, true);
    }

    public RefreshLayout closeHeaderOrFooter() {
        RefreshState refreshState = this.mState;
        if (refreshState == RefreshState.Refreshing) {
            finishRefresh();
        } else if (refreshState == RefreshState.Loading) {
            finishLoadMore();
        } else if (this.mSpinner != 0) {
            animSpinner(0, 0, this.mReboundInterpolator, this.mReboundDuration);
        }
        return this;
    }

    public boolean autoRefresh() {
        int i = getHandler() == null ? 400 : 0;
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
        int i = getHandler() == null ? 400 : 0;
        int i2 = this.mReboundDuration;
        float f = (this.mHeaderMaxDragRate / 2.0f) + 0.5f;
        int i3 = this.mHeaderHeight;
        f = (f * ((float) i3)) * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return autoRefresh(i, i2, f / ((float) i3), true);
    }

    public boolean autoRefresh(int i, int i2, float f, boolean z) {
        if (this.mState != RefreshState.None || !isEnableRefreshOrLoadMore(this.mEnableRefresh)) {
            return false;
        }
        Runnable smartRefreshLayout$8 = new SmartRefreshLayout$8(this, f, i2, z);
        setViceState(RefreshState.Refreshing);
        if (i > 0) {
            postDelayed(smartRefreshLayout$8, (long) i);
        } else {
            smartRefreshLayout$8.run();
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

    public boolean autoLoadMore(int i, int i2, float f, boolean z) {
        if (this.mState != RefreshState.None || !isEnableRefreshOrLoadMore(this.mEnableLoadMore) || this.mFooterNoMoreData) {
            return false;
        }
        Runnable smartRefreshLayout$9 = new SmartRefreshLayout$9(this, f, i2, z);
        setViceState(RefreshState.Loading);
        if (i > 0) {
            postDelayed(smartRefreshLayout$9, (long) i);
        } else {
            smartRefreshLayout$9.run();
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
