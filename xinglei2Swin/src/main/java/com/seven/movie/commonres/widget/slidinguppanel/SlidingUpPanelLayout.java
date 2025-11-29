package com.seven.movie.commonres.widget.slidinguppanel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.animation.AnimationUtils;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.widget.slidinguppanel.ViewDragHelper.Callback;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SlidingUpPanelLayout extends ViewGroup {
    private static final float DEFAULT_ANCHOR_POINT = 1.0f;
    private static final int[] DEFAULT_ATTRS = new int[]{16842927};
    private static final boolean DEFAULT_CLIP_PANEL_FLAG = true;
    private static final int DEFAULT_FADE_COLOR = -1728053248;
    private static final int DEFAULT_MIN_FLING_VELOCITY = 400;
    private static final boolean DEFAULT_OVERLAY_FLAG = false;
    private static final int DEFAULT_PANEL_HEIGHT = 68;
    private static final int DEFAULT_PARALLAX_OFFSET = 0;
    private static final int DEFAULT_SHADOW_HEIGHT = 4;
    private static PanelState DEFAULT_SLIDE_STATE = PanelState.COLLAPSED;
    public static final String SLIDING_STATE = "sliding_state";
    private static final String TAG = SlidingUpPanelLayout.class.getSimpleName();
    private float mAnchorPoint;
    private boolean mClipPanel;
    private int mCoveredFadeColor;
    private final Paint mCoveredFadePaint;
    private final ViewDragHelper mDragHelper;
    private View mDragView;
    private int mDragViewResId;
    private OnClickListener mFadeOnClickListener;
    private boolean mFirstLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private boolean mIsScrollableViewHandlingTouch;
    private boolean mIsSlidingUp;
    private boolean mIsTouchEnabled;
    private boolean mIsUnableToDrag;
    private PanelState mLastNotDraggingSlideState;
    private View mMainView;
    private int mMinFlingVelocity;
    private boolean mOverlayContent;
    private int mPanelHeight;
    private final List<PanelSlideListener> mPanelSlideListeners;
    private int mParallaxOffset;
    private float mPrevMotionX;
    private float mPrevMotionY;
    private View mScrollableView;
    private ScrollableViewHelper mScrollableViewHelper;
    private int mScrollableViewResId;
    private final Drawable mShadowDrawable;
    private int mShadowHeight;
    private float mSlideOffset;
    private int mSlideRange;
    private PanelState mSlideState;
    private View mSlideableView;
    private final Rect mTmpRect;

    /* renamed from: com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$seven$movie$commonres$widget$slidinguppanel$SlidingUpPanelLayout$PanelState = new int[PanelState.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout.PanelState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$seven$movie$commonres$widget$slidinguppanel$SlidingUpPanelLayout$PanelState = r0;
            r0 = $SwitchMap$com$seven$movie$commonres$widget$slidinguppanel$SlidingUpPanelLayout$PanelState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout.PanelState.EXPANDED;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$seven$movie$commonres$widget$slidinguppanel$SlidingUpPanelLayout$PanelState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout.PanelState.ANCHORED;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$seven$movie$commonres$widget$slidinguppanel$SlidingUpPanelLayout$PanelState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout.PanelState.HIDDEN;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$seven$movie$commonres$widget$slidinguppanel$SlidingUpPanelLayout$PanelState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout.PanelState.COLLAPSED;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout.2.<clinit>():void");
        }
    }

    private class DragHelperCallback extends Callback {
        private DragHelperCallback() {
        }

        public boolean tryCaptureView(View view, int i) {
            return (SlidingUpPanelLayout.this.mIsUnableToDrag == 0 && view == SlidingUpPanelLayout.this.mSlideableView) ? true : null;
        }

        public void onViewDragStateChanged(int i) {
            if (SlidingUpPanelLayout.this.mDragHelper != 0 && SlidingUpPanelLayout.this.mDragHelper.getViewDragState() == 0) {
                i = SlidingUpPanelLayout.this;
                i.mSlideOffset = i.computeSlideOffset(i.mSlideableView.getTop());
                SlidingUpPanelLayout.this.applyParallaxForCurrentSlideOffset();
                if (SlidingUpPanelLayout.this.mSlideOffset == 1065353216) {
                    SlidingUpPanelLayout.this.updateObscuredViewVisibility();
                    SlidingUpPanelLayout.this.setPanelStateInternal(PanelState.EXPANDED);
                } else if (SlidingUpPanelLayout.this.mSlideOffset == 0) {
                    SlidingUpPanelLayout.this.setPanelStateInternal(PanelState.COLLAPSED);
                } else if (SlidingUpPanelLayout.this.mSlideOffset < 0) {
                    SlidingUpPanelLayout.this.setPanelStateInternal(PanelState.HIDDEN);
                    SlidingUpPanelLayout.this.mSlideableView.setVisibility(4);
                } else {
                    SlidingUpPanelLayout.this.updateObscuredViewVisibility();
                    SlidingUpPanelLayout.this.setPanelStateInternal(PanelState.ANCHORED);
                }
            }
        }

        public void onViewCaptured(View view, int i) {
            SlidingUpPanelLayout.this.setAllChildrenVisible();
        }

        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            SlidingUpPanelLayout.this.onPanelDragged(i2);
            SlidingUpPanelLayout.this.invalidate();
        }

        public void onViewReleased(View view, float f, float f2) {
            if (SlidingUpPanelLayout.this.mIsSlidingUp != null) {
                f2 = -f2;
            }
            if (f2 > 0.0f && SlidingUpPanelLayout.this.mSlideOffset <= SlidingUpPanelLayout.this.mAnchorPoint) {
                f = SlidingUpPanelLayout.this;
                f = f.computePanelTopPosition(f.mAnchorPoint);
            } else if (f2 > 0.0f && SlidingUpPanelLayout.this.mSlideOffset > SlidingUpPanelLayout.this.mAnchorPoint) {
                f = SlidingUpPanelLayout.this.computePanelTopPosition(1.0f);
            } else if (f2 < 0.0f && SlidingUpPanelLayout.this.mSlideOffset >= SlidingUpPanelLayout.this.mAnchorPoint) {
                f = SlidingUpPanelLayout.this;
                f = f.computePanelTopPosition(f.mAnchorPoint);
            } else if (f2 < 0.0f && SlidingUpPanelLayout.this.mSlideOffset < SlidingUpPanelLayout.this.mAnchorPoint) {
                f = SlidingUpPanelLayout.this.computePanelTopPosition(0.0f);
            } else if (SlidingUpPanelLayout.this.mSlideOffset >= (SlidingUpPanelLayout.this.mAnchorPoint + 1.0f) / 2.0f) {
                f = SlidingUpPanelLayout.this.computePanelTopPosition(1.0f);
            } else if (SlidingUpPanelLayout.this.mSlideOffset >= SlidingUpPanelLayout.this.mAnchorPoint / 2.0f) {
                f = SlidingUpPanelLayout.this;
                f = f.computePanelTopPosition(f.mAnchorPoint);
            } else {
                f = SlidingUpPanelLayout.this.computePanelTopPosition(0.0f);
            }
            if (SlidingUpPanelLayout.this.mDragHelper != null) {
                SlidingUpPanelLayout.this.mDragHelper.settleCapturedViewAt(view.getLeft(), f);
            }
            SlidingUpPanelLayout.this.invalidate();
        }

        public int getViewVerticalDragRange(View view) {
            return SlidingUpPanelLayout.this.mSlideRange;
        }

        public int clampViewPositionVertical(View view, int i, int i2) {
            view = SlidingUpPanelLayout.this.computePanelTopPosition(0);
            i2 = SlidingUpPanelLayout.this.computePanelTopPosition(1.0f);
            if (SlidingUpPanelLayout.this.mIsSlidingUp) {
                return Math.min(Math.max(i, i2), view);
            }
            return Math.min(Math.max(i, view), i2);
        }
    }

    public static class LayoutParams extends MarginLayoutParams {
        private static final int[] ATTRS = new int[]{16843137};
        public float weight = 0.0f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(int i, int i2, float f) {
            super(i, i2);
            this.weight = f;
        }

        public LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            context = context.obtainStyledAttributes(attributeSet, ATTRS);
            if (context != null) {
                this.weight = context.getFloat(null, 0.0f);
                context.recycle();
            }
        }
    }

    public interface PanelSlideListener {
        void onPanelSlide(View view, float f);

        void onPanelStateChanged(View view, PanelState panelState, PanelState panelState2);
    }

    public enum PanelState {
        EXPANDED,
        COLLAPSED,
        ANCHORED,
        HIDDEN,
        DRAGGING
    }

    public static class SimplePanelSlideListener implements PanelSlideListener {
        public void onPanelSlide(View view, float f) {
        }

        public void onPanelStateChanged(View view, PanelState panelState, PanelState panelState2) {
        }
    }

    public SlidingUpPanelLayout(Context context) {
        this(context, null);
    }

    public SlidingUpPanelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingUpPanelLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMinFlingVelocity = 400;
        this.mCoveredFadeColor = DEFAULT_FADE_COLOR;
        this.mCoveredFadePaint = new Paint();
        this.mPanelHeight = -1;
        this.mShadowHeight = -1;
        this.mParallaxOffset = -1;
        this.mOverlayContent = false;
        this.mClipPanel = true;
        this.mDragViewResId = -1;
        this.mScrollableViewHelper = new ScrollableViewHelper();
        PanelState panelState = DEFAULT_SLIDE_STATE;
        this.mSlideState = panelState;
        this.mLastNotDraggingSlideState = panelState;
        this.mAnchorPoint = 1.0f;
        this.mIsScrollableViewHandlingTouch = false;
        this.mPanelSlideListeners = new CopyOnWriteArrayList();
        this.mFirstLayout = true;
        this.mTmpRect = new Rect();
        if (isInEditMode()) {
            this.mShadowDrawable = null;
            this.mDragHelper = null;
            return;
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DEFAULT_ATTRS);
            if (obtainStyledAttributes != null) {
                setGravity(obtainStyledAttributes.getInt(0, 0));
                obtainStyledAttributes.recycle();
            }
            attributeSet = context.obtainStyledAttributes(attributeSet, R$styleable.SlidingUpPanelLayout);
            if (attributeSet != null) {
                this.mPanelHeight = attributeSet.getDimensionPixelSize(R$styleable.SlidingUpPanelLayout_umanoPanelHeight, -1);
                this.mShadowHeight = attributeSet.getDimensionPixelSize(R$styleable.SlidingUpPanelLayout_umanoShadowHeight, -1);
                this.mParallaxOffset = attributeSet.getDimensionPixelSize(R$styleable.SlidingUpPanelLayout_umanoParallaxOffset, -1);
                this.mMinFlingVelocity = attributeSet.getInt(R$styleable.SlidingUpPanelLayout_umanoFlingVelocity, 400);
                this.mCoveredFadeColor = attributeSet.getColor(R$styleable.SlidingUpPanelLayout_umanoFadeColor, DEFAULT_FADE_COLOR);
                this.mDragViewResId = attributeSet.getResourceId(R$styleable.SlidingUpPanelLayout_umanoDragView, -1);
                this.mScrollableViewResId = attributeSet.getResourceId(R$styleable.SlidingUpPanelLayout_umanoScrollableView, -1);
                this.mOverlayContent = attributeSet.getBoolean(R$styleable.SlidingUpPanelLayout_umanoOverlay, false);
                this.mClipPanel = attributeSet.getBoolean(R$styleable.SlidingUpPanelLayout_umanoClipPanel, true);
                this.mAnchorPoint = attributeSet.getFloat(R$styleable.SlidingUpPanelLayout_umanoAnchorPoint, 1.0f);
                this.mSlideState = PanelState.values()[attributeSet.getInt(R$styleable.SlidingUpPanelLayout_umanoInitialState, DEFAULT_SLIDE_STATE.ordinal())];
                i = attributeSet.getResourceId(R$styleable.SlidingUpPanelLayout_umanoScrollInterpolator, -1);
                i = i != -1 ? AnimationUtils.loadInterpolator(context, i) : 0;
                attributeSet.recycle();
                context = context.getResources().getDisplayMetrics().density;
                if (this.mPanelHeight == -1) {
                    this.mPanelHeight = (int) ((1116209152 * context) + 1056964608);
                }
                if (this.mShadowHeight == -1) {
                    this.mShadowHeight = (int) ((1082130432 * context) + 1056964608);
                }
                if (this.mParallaxOffset == -1) {
                    this.mParallaxOffset = (int) (null * context);
                }
                if (this.mShadowHeight > null) {
                    this.mShadowDrawable = null;
                } else if (this.mIsSlidingUp == null) {
                    this.mShadowDrawable = getResources().getDrawable(R$drawable.above_shadow);
                } else {
                    this.mShadowDrawable = getResources().getDrawable(R$drawable.below_shadow);
                }
                setWillNotDraw(false);
                this.mDragHelper = ViewDragHelper.create(this, 0.5f, i, new DragHelperCallback());
                this.mDragHelper.setMinVelocity(((float) this.mMinFlingVelocity) * context);
                this.mIsTouchEnabled = true;
            }
        }
        i = 0;
        context = context.getResources().getDisplayMetrics().density;
        if (this.mPanelHeight == -1) {
            this.mPanelHeight = (int) ((1116209152 * context) + 1056964608);
        }
        if (this.mShadowHeight == -1) {
            this.mShadowHeight = (int) ((1082130432 * context) + 1056964608);
        }
        if (this.mParallaxOffset == -1) {
            this.mParallaxOffset = (int) (null * context);
        }
        if (this.mShadowHeight > null) {
            this.mShadowDrawable = null;
        } else if (this.mIsSlidingUp == null) {
            this.mShadowDrawable = getResources().getDrawable(R$drawable.below_shadow);
        } else {
            this.mShadowDrawable = getResources().getDrawable(R$drawable.above_shadow);
        }
        setWillNotDraw(false);
        this.mDragHelper = ViewDragHelper.create(this, 0.5f, i, new DragHelperCallback());
        this.mDragHelper.setMinVelocity(((float) this.mMinFlingVelocity) * context);
        this.mIsTouchEnabled = true;
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.mDragViewResId;
        if (i != -1) {
            setDragView(findViewById(i));
        }
        i = this.mScrollableViewResId;
        if (i != -1) {
            setScrollableView(findViewById(i));
        }
    }

    public void setGravity(int i) {
        if (i != 48) {
            if (i != 80) {
                throw new IllegalArgumentException("gravity must be set to either top or bottom");
            }
        }
        this.mIsSlidingUp = i == 80 ? 1 : 0;
        if (this.mFirstLayout == 0) {
            requestLayout();
        }
    }

    public void setCoveredFadeColor(int i) {
        this.mCoveredFadeColor = i;
        requestLayout();
    }

    public int getCoveredFadeColor() {
        return this.mCoveredFadeColor;
    }

    public void setTouchEnabled(boolean z) {
        this.mIsTouchEnabled = z;
    }

    public boolean isTouchEnabled() {
        return (!this.mIsTouchEnabled || this.mSlideableView == null || this.mSlideState == PanelState.HIDDEN) ? false : true;
    }

    public void setPanelHeight(int i) {
        if (getPanelHeight() != i) {
            this.mPanelHeight = i;
            if (this.mFirstLayout == 0) {
                requestLayout();
            }
            if (getPanelState() == PanelState.COLLAPSED) {
                smoothToBottom();
                invalidate();
            }
        }
    }

    protected void smoothToBottom() {
        smoothSlideTo(0.0f, 0);
    }

    public int getShadowHeight() {
        return this.mShadowHeight;
    }

    public void setShadowHeight(int i) {
        this.mShadowHeight = i;
        if (this.mFirstLayout == 0) {
            invalidate();
        }
    }

    public int getPanelHeight() {
        return this.mPanelHeight;
    }

    public int getCurrentParallaxOffset() {
        int max = (int) (((float) this.mParallaxOffset) * Math.max(this.mSlideOffset, 0.0f));
        return this.mIsSlidingUp ? -max : max;
    }

    public void setParallaxOffset(int i) {
        this.mParallaxOffset = i;
        if (this.mFirstLayout == 0) {
            requestLayout();
        }
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public void setMinFlingVelocity(int i) {
        this.mMinFlingVelocity = i;
    }

    public void addPanelSlideListener(PanelSlideListener panelSlideListener) {
        synchronized (this.mPanelSlideListeners) {
            this.mPanelSlideListeners.add(panelSlideListener);
        }
    }

    public void removePanelSlideListener(PanelSlideListener panelSlideListener) {
        synchronized (this.mPanelSlideListeners) {
            this.mPanelSlideListeners.remove(panelSlideListener);
        }
    }

    public void setFadeOnClickListener(OnClickListener onClickListener) {
        this.mFadeOnClickListener = onClickListener;
    }

    public void setDragView(View view) {
        View view2 = this.mDragView;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        this.mDragView = view;
        view = this.mDragView;
        if (view != null) {
            view.setClickable(true);
            this.mDragView.setFocusable(false);
            this.mDragView.setFocusableInTouchMode(false);
            this.mDragView.setOnClickListener(new OnClickListener() {
                public void onClick(View view) {
                    if (SlidingUpPanelLayout.this.isEnabled() == null) {
                        return;
                    }
                    if (SlidingUpPanelLayout.this.isTouchEnabled() != null) {
                        if (SlidingUpPanelLayout.this.mSlideState == PanelState.EXPANDED || SlidingUpPanelLayout.this.mSlideState == PanelState.ANCHORED) {
                            SlidingUpPanelLayout.this.setPanelState(PanelState.COLLAPSED);
                        } else if (SlidingUpPanelLayout.this.mAnchorPoint < 1.0f) {
                            SlidingUpPanelLayout.this.setPanelState(PanelState.ANCHORED);
                        } else {
                            SlidingUpPanelLayout.this.setPanelState(PanelState.EXPANDED);
                        }
                    }
                }
            });
        }
    }

    public void setDragView(int i) {
        this.mDragViewResId = i;
        setDragView(findViewById(i));
    }

    public void setScrollableView(View view) {
        this.mScrollableView = view;
    }

    public void setScrollableViewHelper(ScrollableViewHelper scrollableViewHelper) {
        this.mScrollableViewHelper = scrollableViewHelper;
    }

    public void setAnchorPoint(float f) {
        if (f > 0.0f && f <= 1.0f) {
            this.mAnchorPoint = f;
            this.mFirstLayout = true;
            requestLayout();
        }
    }

    public float getAnchorPoint() {
        return this.mAnchorPoint;
    }

    public void setOverlayed(boolean z) {
        this.mOverlayContent = z;
    }

    public boolean isOverlayed() {
        return this.mOverlayContent;
    }

    public void setClipPanel(boolean z) {
        this.mClipPanel = z;
    }

    public boolean isClipPanel() {
        return this.mClipPanel;
    }

    void dispatchOnPanelSlide(View view) {
        synchronized (this.mPanelSlideListeners) {
            for (PanelSlideListener onPanelSlide : this.mPanelSlideListeners) {
                onPanelSlide.onPanelSlide(view, this.mSlideOffset);
            }
        }
    }

    void dispatchOnPanelStateChanged(View view, PanelState panelState, PanelState panelState2) {
        synchronized (this.mPanelSlideListeners) {
            for (PanelSlideListener onPanelStateChanged : this.mPanelSlideListeners) {
                onPanelStateChanged.onPanelStateChanged(view, panelState, panelState2);
            }
        }
        sendAccessibilityEvent(32);
    }

    void updateObscuredViewVisibility() {
        if (getChildCount() != 0) {
            int i;
            int paddingLeft = getPaddingLeft();
            int width = getWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int height = getHeight() - getPaddingBottom();
            View view = this.mSlideableView;
            int i2 = 0;
            int i3;
            int i4;
            int i5;
            if (view == null || !hasOpaqueBackground(view)) {
                i = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
            } else {
                i = this.mSlideableView.getLeft();
                i3 = this.mSlideableView.getRight();
                i4 = this.mSlideableView.getTop();
                i5 = this.mSlideableView.getBottom();
            }
            View childAt = getChildAt(0);
            paddingLeft = Math.max(paddingLeft, childAt.getLeft());
            paddingTop = Math.max(paddingTop, childAt.getTop());
            width = Math.min(width, childAt.getRight());
            height = Math.min(height, childAt.getBottom());
            if (paddingLeft >= i && paddingTop >= r7 && width <= r6 && height <= r8) {
                i2 = 4;
            }
            childAt.setVisibility(i2);
        }
    }

    void setAllChildrenVisible() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    private static boolean hasOpaqueBackground(View view) {
        view = view.getBackground();
        return (view == null || view.getOpacity() != -1) ? null : true;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mFirstLayout = true;
    }

    protected void onMeasure(int i, int i2) {
        int mode = MeasureSpec.getMode(i);
        i = MeasureSpec.getSize(i);
        int mode2 = MeasureSpec.getMode(i2);
        i2 = MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            if (mode != Integer.MIN_VALUE) {
                throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
            }
        }
        if (mode2 != 1073741824) {
            if (mode2 != Integer.MIN_VALUE) {
                throw new IllegalStateException("Height must have an exact value or MATCH_PARENT");
            }
        }
        mode = getChildCount();
        if (mode == 2) {
            mode2 = 0;
            this.mMainView = getChildAt(0);
            this.mSlideableView = getChildAt(1);
            if (this.mDragView == null) {
                setDragView(this.mSlideableView);
            }
            if (this.mSlideableView.getVisibility() != 0) {
                this.mSlideState = PanelState.HIDDEN;
            }
            int paddingTop = (i2 - getPaddingTop()) - getPaddingBottom();
            int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
            while (mode2 < mode) {
                View childAt = getChildAt(mode2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (childAt.getVisibility() != 8 || mode2 != 0) {
                    int i3;
                    int i4;
                    int makeMeasureSpec;
                    if (childAt == this.mMainView) {
                        i3 = (this.mOverlayContent || this.mSlideState == PanelState.HIDDEN) ? paddingTop : paddingTop - this.mPanelHeight;
                        i4 = paddingLeft - (layoutParams.leftMargin + layoutParams.rightMargin);
                    } else {
                        i3 = childAt == this.mSlideableView ? paddingTop - layoutParams.topMargin : paddingTop;
                        i4 = paddingLeft;
                    }
                    if (layoutParams.width == -2) {
                        i4 = MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
                    } else if (layoutParams.width == -1) {
                        i4 = MeasureSpec.makeMeasureSpec(i4, 1073741824);
                    } else {
                        i4 = MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824);
                    }
                    if (layoutParams.height == -2) {
                        makeMeasureSpec = MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                    } else {
                        float f = layoutParams.weight;
                        if (f > 0.0f && f < 1.0f) {
                            i3 = (int) (((float) i3) * f);
                        } else if (layoutParams.height != -1) {
                            i3 = layoutParams.height;
                        }
                        makeMeasureSpec = MeasureSpec.makeMeasureSpec(i3, 1073741824);
                    }
                    childAt.measure(i4, makeMeasureSpec);
                    View view = this.mSlideableView;
                    if (childAt == view) {
                        this.mSlideRange = view.getMeasuredHeight() - this.mPanelHeight;
                    }
                }
                mode2++;
            }
            setMeasuredDimension(i, i2);
            return;
        }
        throw new IllegalStateException("Sliding up panel layout must have exactly 2 children!");
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z = getPaddingLeft();
        i = getPaddingTop();
        i2 = getChildCount();
        if (this.mFirstLayout != 0) {
            i3 = AnonymousClass2.$SwitchMap$com$seven$movie$commonres$widget$slidinguppanel$SlidingUpPanelLayout$PanelState[this.mSlideState.ordinal()];
            if (i3 == 1) {
                this.mSlideOffset = 1065353216;
            } else if (i3 == 2) {
                this.mSlideOffset = this.mAnchorPoint;
            } else if (i3 != 3) {
                this.mSlideOffset = 0.0f;
            } else {
                this.mSlideOffset = computeSlideOffset(computePanelTopPosition(0.0f) + (this.mIsSlidingUp != 0 ? this.mPanelHeight : -this.mPanelHeight));
            }
        }
        for (i4 = 0; i4 < i2; i4++) {
            View childAt = getChildAt(i4);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                if (i4 != 0) {
                    if (this.mFirstLayout) {
                    }
                }
            }
            int measuredHeight = childAt.getMeasuredHeight();
            int computePanelTopPosition = childAt == this.mSlideableView ? computePanelTopPosition(this.mSlideOffset) : i;
            if (!(this.mIsSlidingUp || childAt != this.mMainView || this.mOverlayContent)) {
                computePanelTopPosition = computePanelTopPosition(this.mSlideOffset) + this.mSlideableView.getMeasuredHeight();
            }
            int i5 = layoutParams.leftMargin + z;
            childAt.layout(i5, computePanelTopPosition, childAt.getMeasuredWidth() + i5, measuredHeight + computePanelTopPosition);
        }
        if (this.mFirstLayout) {
            updateObscuredViewVisibility();
        }
        applyParallaxForCurrentSlideOffset();
        this.mFirstLayout = false;
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            this.mFirstLayout = true;
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.mIsScrollableViewHandlingTouch) {
            if (isTouchEnabled()) {
                int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float abs = Math.abs(x - this.mInitialMotionX);
                float abs2 = Math.abs(y - this.mInitialMotionY);
                int touchSlop = this.mDragHelper.getTouchSlop();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                            }
                        } else if (abs2 > ((float) touchSlop) && abs > abs2) {
                            this.mDragHelper.cancel();
                            this.mIsUnableToDrag = true;
                            return false;
                        }
                    }
                    if (this.mDragHelper.isDragging()) {
                        this.mDragHelper.processTouchEvent(motionEvent);
                        return true;
                    }
                    float f = (float) touchSlop;
                    if (abs2 <= f && abs <= f && this.mSlideOffset > 0.0f && !isViewUnder(this.mSlideableView, (int) this.mInitialMotionX, (int) this.mInitialMotionY) && this.mFadeOnClickListener != null) {
                        playSoundEffect(0);
                        this.mFadeOnClickListener.onClick(this);
                        return true;
                    }
                }
                this.mIsUnableToDrag = false;
                this.mInitialMotionX = x;
                this.mInitialMotionY = y;
                if (!isViewUnder(this.mDragView, (int) x, (int) y)) {
                    this.mDragHelper.cancel();
                    this.mIsUnableToDrag = true;
                    return false;
                }
                return this.mDragHelper.shouldInterceptTouchEvent(motionEvent);
            }
        }
        this.mDragHelper.abort();
        return false;
    }

    public boolean onTouchEvent(android.view.MotionEvent r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.isEnabled();
        if (r0 == 0) goto L_0x0016;
    L_0x0006:
        r0 = r1.isTouchEnabled();
        if (r0 != 0) goto L_0x000d;
    L_0x000c:
        goto L_0x0016;
    L_0x000d:
        r0 = r1.mDragHelper;	 Catch:{ Exception -> 0x0014 }
        r0.processTouchEvent(r2);	 Catch:{ Exception -> 0x0014 }
        r2 = 1;
        return r2;
    L_0x0014:
        r2 = 0;
        return r2;
    L_0x0016:
        r2 = super.onTouchEvent(r2);
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (isEnabled() && isTouchEnabled()) {
            if (!this.mIsUnableToDrag || actionMasked == 0) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (actionMasked == 0) {
                    this.mIsScrollableViewHandlingTouch = false;
                    this.mPrevMotionX = x;
                    this.mPrevMotionY = y;
                } else if (actionMasked == 2) {
                    float f = x - this.mPrevMotionX;
                    float f2 = y - this.mPrevMotionY;
                    this.mPrevMotionX = x;
                    this.mPrevMotionY = y;
                    if (Math.abs(f) > Math.abs(f2)) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    if (!isViewUnder(this.mScrollableView, (int) this.mInitialMotionX, (int) this.mInitialMotionY)) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = -1;
                    if (((float) (this.mIsSlidingUp ? 1 : -1)) * f2 <= 0.0f) {
                        if (this.mIsSlidingUp) {
                            i = 1;
                        }
                        if (f2 * ((float) i) < 0.0f) {
                            if (this.mSlideOffset < 1.0f) {
                                this.mIsScrollableViewHandlingTouch = false;
                                return onTouchEvent(motionEvent);
                            }
                            if (!this.mIsScrollableViewHandlingTouch && this.mDragHelper.isDragging()) {
                                this.mDragHelper.cancel();
                                motionEvent.setAction(0);
                            }
                            this.mIsScrollableViewHandlingTouch = true;
                            return super.dispatchTouchEvent(motionEvent);
                        }
                    } else if (this.mScrollableViewHelper.getScrollableViewScrollPosition(this.mScrollableView, this.mIsSlidingUp) > 0) {
                        this.mIsScrollableViewHandlingTouch = true;
                        return super.dispatchTouchEvent(motionEvent);
                    } else {
                        if (this.mIsScrollableViewHandlingTouch) {
                            MotionEvent obtain = MotionEvent.obtain(motionEvent);
                            obtain.setAction(3);
                            super.dispatchTouchEvent(obtain);
                            obtain.recycle();
                            motionEvent.setAction(0);
                        }
                        this.mIsScrollableViewHandlingTouch = false;
                        return onTouchEvent(motionEvent);
                    }
                } else if (actionMasked == 1 && this.mIsScrollableViewHandlingTouch) {
                    this.mDragHelper.setDragState(0);
                }
                return super.dispatchTouchEvent(motionEvent);
            }
        }
        this.mDragHelper.abort();
        return super.dispatchTouchEvent(motionEvent);
    }

    private boolean isViewUnder(View view, int i, int i2) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        int i3 = iArr2[0] + i;
        i = 1;
        int i4 = iArr2[1] + i2;
        if (i3 < iArr[0] || i3 >= iArr[0] + view.getWidth() || i4 < iArr[1] || i4 >= iArr[1] + view.getHeight()) {
            i = 0;
        }
        return i;
    }

    private int computePanelTopPosition(float f) {
        View view = this.mSlideableView;
        int measuredHeight = view != null ? view.getMeasuredHeight() : 0;
        f = (int) (f * ((float) this.mSlideRange));
        if (this.mIsSlidingUp) {
            return ((getMeasuredHeight() - getPaddingBottom()) - this.mPanelHeight) - f;
        }
        return ((getPaddingTop() - measuredHeight) + this.mPanelHeight) + f;
    }

    private float computeSlideOffset(int i) {
        int computePanelTopPosition = computePanelTopPosition(0.0f);
        return (this.mIsSlidingUp ? (float) (computePanelTopPosition - i) : (float) (i - computePanelTopPosition)) / ((float) this.mSlideRange);
    }

    public PanelState getPanelState() {
        return this.mSlideState;
    }

    public void setPanelState(PanelState panelState) {
        if (this.mDragHelper.getViewDragState() == 2) {
            Log.d(TAG, "View is settling. Aborting animation.");
            this.mDragHelper.abort();
        }
        if (panelState == null || panelState == PanelState.DRAGGING) {
            throw new IllegalArgumentException("Panel state cannot be null or DRAGGING.");
        } else if (!isEnabled()) {
        } else {
            if (this.mFirstLayout || this.mSlideableView != null) {
                PanelState panelState2 = this.mSlideState;
                if (panelState == panelState2) {
                    return;
                }
                if (panelState2 != PanelState.DRAGGING) {
                    if (this.mFirstLayout) {
                        setPanelStateInternal(panelState);
                        return;
                    }
                    if (panelState2 == PanelState.HIDDEN) {
                        this.mSlideableView.setVisibility(0);
                        requestLayout();
                    }
                    panelState = AnonymousClass2.$SwitchMap$com$seven$movie$commonres$widget$slidinguppanel$SlidingUpPanelLayout$PanelState[panelState.ordinal()];
                    if (panelState == 1) {
                        smoothSlideTo(1.0f, 0);
                    } else if (panelState == 2) {
                        smoothSlideTo(this.mAnchorPoint, 0);
                    } else if (panelState == 3) {
                        smoothSlideTo(computeSlideOffset(computePanelTopPosition(0.0f) + (this.mIsSlidingUp ? this.mPanelHeight : -this.mPanelHeight)), 0);
                    } else if (panelState == 4) {
                        smoothSlideTo(0.0f, 0);
                    }
                }
            }
        }
    }

    private void setPanelStateInternal(PanelState panelState) {
        PanelState panelState2 = this.mSlideState;
        if (panelState2 != panelState) {
            this.mSlideState = panelState;
            dispatchOnPanelStateChanged(this, panelState2, panelState);
        }
    }

    @SuppressLint({"NewApi"})
    private void applyParallaxForCurrentSlideOffset() {
        if (this.mParallaxOffset > 0) {
            ViewCompat.setTranslationY(this.mMainView, (float) getCurrentParallaxOffset());
        }
    }

    private void onPanelDragged(int i) {
        PanelState panelState = this.mSlideState;
        if (panelState != PanelState.DRAGGING) {
            this.mLastNotDraggingSlideState = panelState;
        }
        setPanelStateInternal(PanelState.DRAGGING);
        this.mSlideOffset = computeSlideOffset(i);
        applyParallaxForCurrentSlideOffset();
        dispatchOnPanelSlide(this.mSlideableView);
        LayoutParams layoutParams = (LayoutParams) this.mMainView.getLayoutParams();
        int height = ((getHeight() - getPaddingBottom()) - getPaddingTop()) - this.mPanelHeight;
        if (this.mSlideOffset <= 0.0f && !this.mOverlayContent) {
            layoutParams.height = this.mIsSlidingUp ? i - getPaddingBottom() : ((getHeight() - getPaddingBottom()) - this.mSlideableView.getMeasuredHeight()) - i;
            if (layoutParams.height == height) {
                layoutParams.height = -1;
            }
            this.mMainView.requestLayout();
        } else if (layoutParams.height != -1 && this.mOverlayContent == 0) {
            layoutParams.height = -1;
            this.mMainView.requestLayout();
        }
    }

    protected boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        View view2 = this.mSlideableView;
        if (view2 == null || view2 == view) {
            view = super.drawChild(canvas, view, j);
        } else {
            canvas.getClipBounds(this.mTmpRect);
            if (!this.mOverlayContent) {
                Rect rect;
                if (this.mIsSlidingUp) {
                    rect = this.mTmpRect;
                    rect.bottom = Math.min(rect.bottom, this.mSlideableView.getTop());
                } else {
                    rect = this.mTmpRect;
                    rect.top = Math.max(rect.top, this.mSlideableView.getBottom());
                }
            }
            if (this.mClipPanel) {
                canvas.clipRect(this.mTmpRect);
            }
            view = super.drawChild(canvas, view, j);
            j = this.mCoveredFadeColor;
            if (j != null) {
                float f = this.mSlideOffset;
                if (f > 0.0f) {
                    this.mCoveredFadePaint.setColor((j & 16777215) | (((int) (((float) ((-16777216 & j) >>> 24)) * f)) << 24));
                    canvas.drawRect(this.mTmpRect, this.mCoveredFadePaint);
                }
            }
        }
        canvas.restoreToCount(save);
        return view;
    }

    boolean smoothSlideTo(float f, int i) {
        if (isEnabled() != 0) {
            if (this.mSlideableView != 0) {
                f = computePanelTopPosition(f);
                i = this.mDragHelper;
                View view = this.mSlideableView;
                if (i.smoothSlideViewTo(view, view.getLeft(), f) != null) {
                    setAllChildrenVisible();
                    ViewCompat.postInvalidateOnAnimation(this);
                    return true;
                }
            }
        }
        return false;
    }

    public void computeScroll() {
        ViewDragHelper viewDragHelper = this.mDragHelper;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            if (isEnabled()) {
                ViewCompat.postInvalidateOnAnimation(this);
            } else {
                this.mDragHelper.abort();
            }
        }
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.mShadowDrawable != null) {
            View view = this.mSlideableView;
            if (view != null) {
                int top;
                int top2;
                int right = view.getRight();
                if (this.mIsSlidingUp) {
                    top = this.mSlideableView.getTop() - this.mShadowHeight;
                    top2 = this.mSlideableView.getTop();
                } else {
                    top = this.mSlideableView.getBottom();
                    top2 = this.mSlideableView.getBottom() + this.mShadowHeight;
                }
                this.mShadowDrawable.setBounds(this.mSlideableView.getLeft(), top, right, top2);
                this.mShadowDrawable.draw(canvas);
            }
        }
    }

    protected boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        View view2 = view;
        boolean z2 = true;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i4 = i2 + scrollX;
                if (i4 >= childAt.getLeft() && i4 < childAt.getRight()) {
                    int i5 = i3 + scrollY;
                    if (i5 >= childAt.getTop() && i5 < childAt.getBottom()) {
                        if (canScroll(childAt, true, i, i4 - childAt.getLeft(), i5 - childAt.getTop())) {
                            return true;
                        }
                    }
                }
            }
        }
        if (!z || !ViewCompat.canScrollHorizontally(view, -i)) {
            z2 = false;
        }
        return z2;
    }

    protected android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    protected android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof MarginLayoutParams ? new LayoutParams((MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return (!(layoutParams instanceof LayoutParams) || super.checkLayoutParams(layoutParams) == null) ? null : true;
    }

    public android.view.ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public Parcelable onSaveInstanceState() {
        Parcelable bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        Serializable serializable = this.mSlideState;
        if (serializable == PanelState.DRAGGING) {
            serializable = this.mLastNotDraggingSlideState;
        }
        bundle.putSerializable(SLIDING_STATE, serializable);
        return bundle;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.mSlideState = (PanelState) bundle.getSerializable(SLIDING_STATE);
            PanelState panelState = this.mSlideState;
            if (panelState == null) {
                panelState = DEFAULT_SLIDE_STATE;
            }
            this.mSlideState = panelState;
            parcelable = bundle.getParcelable("superState");
        }
        super.onRestoreInstanceState(parcelable);
    }
}
