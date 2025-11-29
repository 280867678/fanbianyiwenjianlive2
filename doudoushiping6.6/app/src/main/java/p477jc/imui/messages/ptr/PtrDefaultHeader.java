package p477jc.imui.messages.ptr;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import p477jc.imui.messages.MaterialProgressDrawable;

/* renamed from: jc.imui.messages.ptr.PtrDefaultHeader */
/* loaded from: classes.dex */
public class PtrDefaultHeader extends View implements PtrUIHandler {
    private MaterialProgressDrawable mDrawable;
    private PullToRefreshLayout mPtrFrameLayout;
    private float mScale = 1.0f;
    private Animation mScaleAnimation = new Animation() { // from class: jc.imui.messages.ptr.PtrDefaultHeader.1
        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            PtrDefaultHeader.this.mScale = 1.0f - f;
            PtrDefaultHeader.this.mDrawable.setAlpha((int) (PtrDefaultHeader.this.mScale * 255.0f));
            PtrDefaultHeader.this.invalidate();
        }
    };

    @Override // p477jc.imui.messages.ptr.PtrUIHandler
    public void onUIRefreshPrepare(PullToRefreshLayout pullToRefreshLayout) {
    }

    public PtrDefaultHeader(Context context) {
        super(context);
        initView();
    }

    public PtrDefaultHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    public PtrDefaultHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void setPtrFrameLayout(PullToRefreshLayout pullToRefreshLayout) {
        final PtrUIHandlerHook ptrUIHandlerHook = new PtrUIHandlerHook() { // from class: jc.imui.messages.ptr.PtrDefaultHeader.2
            @Override // java.lang.Runnable
            public void run() {
                PtrDefaultHeader ptrDefaultHeader = PtrDefaultHeader.this;
                ptrDefaultHeader.startAnimation(ptrDefaultHeader.mScaleAnimation);
            }
        };
        this.mScaleAnimation.setDuration(200L);
        this.mScaleAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: jc.imui.messages.ptr.PtrDefaultHeader.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                ptrUIHandlerHook.resume();
            }
        });
        this.mPtrFrameLayout = pullToRefreshLayout;
        this.mPtrFrameLayout.setRefreshCompleteHook(ptrUIHandlerHook);
    }

    private void initView() {
        this.mDrawable = new MaterialProgressDrawable(getContext(), this);
        this.mDrawable.setBackgroundColor(-1);
        this.mDrawable.setCallback(this);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (drawable == this.mDrawable) {
            invalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void setColorSchemeColors(int[] iArr) {
        this.mDrawable.setColorSchemeColors(iArr);
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.mDrawable.getIntrinsicHeight() + getPaddingTop() + getPaddingBottom(), 1073741824));
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int intrinsicHeight = this.mDrawable.getIntrinsicHeight();
        this.mDrawable.setBounds(0, 0, intrinsicHeight, intrinsicHeight);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int save = canvas.save();
        Rect bounds = this.mDrawable.getBounds();
        canvas.translate(getPaddingLeft() + ((getMeasuredWidth() - this.mDrawable.getIntrinsicWidth()) / 2), getPaddingTop());
        float f = this.mScale;
        canvas.scale(f, f, bounds.exactCenterX(), bounds.exactCenterY());
        this.mDrawable.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // p477jc.imui.messages.ptr.PtrUIHandler
    public void onUIReset(PullToRefreshLayout pullToRefreshLayout) {
        this.mScale = 1.0f;
        this.mDrawable.stop();
    }

    @Override // p477jc.imui.messages.ptr.PtrUIHandler
    public void onUIRefreshBegin(PullToRefreshLayout pullToRefreshLayout) {
        this.mDrawable.setAlpha(255);
        this.mDrawable.start();
    }

    @Override // p477jc.imui.messages.ptr.PtrUIHandler
    public void onUIRefreshComplete(PullToRefreshLayout pullToRefreshLayout) {
        this.mDrawable.stop();
    }

    @Override // p477jc.imui.messages.ptr.PtrUIHandler
    public void onUIPositionChange(PullToRefreshLayout pullToRefreshLayout, boolean z, byte b, PtrIndicator ptrIndicator) {
        float min = Math.min(1.0f, ptrIndicator.getCurrentPercent());
        if (b == 2) {
            this.mDrawable.setAlpha((int) (255.0f * min));
            this.mDrawable.showArrow(true);
            this.mDrawable.setStartEndTrim(0.0f, Math.min(0.8f, min * 0.8f));
            this.mDrawable.setArrowScale(Math.min(1.0f, min));
            this.mDrawable.setProgressRotation((((0.4f * min) - 0.25f) + (min * 2.0f)) * 0.5f);
            invalidate();
        }
    }
}
