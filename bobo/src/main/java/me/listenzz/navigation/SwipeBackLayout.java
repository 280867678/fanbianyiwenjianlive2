package me.listenzz.navigation;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewCompat;
import android.support.v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

public class SwipeBackLayout extends FrameLayout {
    private static final float DEFAULT_PARALLAX = 0.25f;
    private static final float DEFAULT_SCROLL_THRESHOLD = 0.5f;
    private static final int FULL_ALPHA = 255;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static String TAG = "SwipeBackLayout";
    private View mCapturedView;
    private ViewDragHelper mDragHelper;
    private boolean mInLayout;
    private int mLeft;
    private SwipeListener mListener;
    private float mParallaxOffset;
    private float mScrollPercent;
    private float mScrollThreshold;
    private Drawable mShadowLeft;
    private float mShadowOpacity;
    private Drawable mTabBar;
    private Rect mTabBarOriginBounds;
    private Rect mTmpRect;

    public interface SwipeListener {
        void onViewDragStateChanged(int i, float f);

        boolean shouldSwipeBack();
    }

    public SwipeBackLayout(Context context) {
        this(context, null);
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.mScrollThreshold = DEFAULT_SCROLL_THRESHOLD;
        this.mParallaxOffset = DEFAULT_PARALLAX;
        this.mTmpRect = new Rect();
        this.mShadowLeft = ContextCompat.getDrawable(context, R.drawable.nav_shadow_left);
        this.mDragHelper = ViewDragHelper.create(this, new ViewDragCallback());
        this.mDragHelper.setMinVelocity(getResources().getDisplayMetrics().density * 400.0f);
        this.mDragHelper.setEdgeTrackingEnabled(1);
    }

    public void setTabBar(Drawable drawable) {
        this.mTabBar = drawable;
        if (drawable != null) {
            this.mTabBarOriginBounds = drawable.copyBounds();
        }
    }

    public void setParallaxOffset(float f) {
        this.mParallaxOffset = f;
    }

    public void setSwipeListener(SwipeListener swipeListener) {
        this.mListener = swipeListener;
    }

    public void setScrollThresHold(float f) {
        if (f >= 1.0f || f <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.mScrollThreshold = f;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.mListener.shouldSwipeBack()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        try {
            return this.mDragHelper.shouldInterceptTouchEvent(motionEvent);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.mListener.shouldSwipeBack()) {
            return super.onTouchEvent(motionEvent);
        }
        this.mDragHelper.processTouchEvent(motionEvent);
        return this.mDragHelper.getViewDragState() != 0;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mInLayout = true;
        View view = this.mCapturedView;
        if (view != null) {
            int i5 = this.mLeft;
            view.layout(i5, 0, view.getMeasuredWidth() + i5, this.mCapturedView.getMeasuredHeight());
        }
        this.mInLayout = false;
    }

    public void requestLayout() {
        if (!this.mInLayout) {
            super.requestLayout();
        }
    }

    /* access modifiers changed from: protected */
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = view == this.mCapturedView;
        int indexOfChild = indexOfChild(view);
        if (this.mDragHelper.getViewDragState() != 0 && indexOfChild == getChildCount() - 2) {
            View childAt = getChildAt(getChildCount() - 1);
            canvas.save();
            canvas.clipRect(0, 0, childAt.getLeft(), getHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.mDragHelper.getViewDragState() != 0 && indexOfChild == getChildCount() - 2) {
            canvas.restore();
        }
        if (this.mTabBar != null && z) {
            drawTabBar(canvas, view);
        }
        if (this.mShadowOpacity > 0.0f && z && this.mDragHelper.getViewDragState() != 0) {
            drawShadow(canvas, view);
        }
        return drawChild;
    }

    private void drawShadow(Canvas canvas, View view) {
        Rect rect = this.mTmpRect;
        view.getHitRect(rect);
        this.mShadowLeft.setBounds(rect.left - this.mShadowLeft.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
        this.mShadowLeft.setAlpha((int) (this.mShadowOpacity * 255.0f));
        this.mShadowLeft.draw(canvas);
    }

    private void drawTabBar(Canvas canvas, View view) {
        canvas.save();
        canvas.clipRect(0, 0, view.getLeft(), getHeight());
        int left = (int) (((float) (this.mCapturedView.getLeft() - getWidth())) * this.mParallaxOffset * this.mShadowOpacity);
        this.mTabBar.setBounds(left, this.mTabBarOriginBounds.top, this.mTabBarOriginBounds.right + left, this.mTabBarOriginBounds.bottom);
        this.mTabBar.draw(canvas);
        canvas.restore();
    }

    public void computeScroll() {
        View view;
        this.mShadowOpacity = 1.0f - this.mScrollPercent;
        if (this.mDragHelper.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
        int childCount = getChildCount();
        float f = 0.0f;
        if (this.mShadowOpacity >= 0.0f && (view = this.mCapturedView) != null && childCount > 1) {
            int left = (int) (((float) (view.getLeft() - getWidth())) * this.mParallaxOffset * this.mShadowOpacity);
            View childAt = getChildAt(childCount - 2);
            if (left <= 0) {
                f = (float) left;
            }
            childAt.setX(f);
        }
    }

    private class ViewDragCallback extends ViewDragHelper.Callback {
        private ViewDragCallback() {
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(@NonNull View view, int i) {
            if (view.getAnimation() != null) {
                return false;
            }
            boolean isEdgeTouched = SwipeBackLayout.this.mDragHelper.isEdgeTouched(1, i);
            boolean z = !SwipeBackLayout.this.mDragHelper.checkTouchSlop(2, i);
            if (SwipeBackLayout.this.mDragHelper.getViewDragState() == 2 || (!isEdgeTouched || !z)) {
                return false;
            }
            return true;
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewCaptured(@NonNull View view, int i) {
            SwipeBackLayout.this.mCapturedView = view;
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(@NonNull View view) {
            return view.getWidth();
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(@NonNull View view, int i, int i2, int i3, int i4) {
            SwipeBackLayout swipeBackLayout = SwipeBackLayout.this;
            swipeBackLayout.mScrollPercent = Math.abs(((float) i) / ((float) swipeBackLayout.mCapturedView.getWidth()));
            SwipeBackLayout.this.mLeft = i;
            SwipeBackLayout.this.invalidate();
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewReleased(@NonNull View view, float f, float f2) {
            int width = view.getWidth();
            if (f <= 0.0f && (f != 0.0f || SwipeBackLayout.this.mScrollPercent <= SwipeBackLayout.this.mScrollThreshold)) {
                width = 0;
            }
            SwipeBackLayout.this.mDragHelper.settleCapturedViewAt(width, 0);
            SwipeBackLayout.this.invalidate();
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(@NonNull View view, int i, int i2) {
            return Math.min(view.getWidth(), Math.max(i, 0));
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            if (i == 0) {
                SwipeBackLayout.this.mCapturedView = null;
                SwipeBackLayout.this.mLeft = 0;
                int childCount = SwipeBackLayout.this.getChildCount();
                if (childCount > 1) {
                    SwipeBackLayout.this.getChildAt(childCount - 2).setX(0.0f);
                }
            }
            SwipeBackLayout.this.mListener.onViewDragStateChanged(i, SwipeBackLayout.this.mScrollPercent);
        }
    }
}
