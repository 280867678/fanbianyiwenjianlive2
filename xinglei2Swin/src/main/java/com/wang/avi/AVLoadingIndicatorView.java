package com.wang.avi;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.wang.avi.indicators.BallPulseIndicator;

public class AVLoadingIndicatorView extends View {
    private static final BallPulseIndicator DEFAULT_INDICATOR = new BallPulseIndicator();
    private static final int MIN_DELAY = 500;
    private static final int MIN_SHOW_TIME = 500;
    private static final String TAG = "AVLoadingIndicatorView";
    private final Runnable mDelayedHide = new Runnable() {
        public void run() {
            AVLoadingIndicatorView.this.mPostedHide = false;
            AVLoadingIndicatorView.this.mStartTime = -1;
            AVLoadingIndicatorView.this.setVisibility(8);
        }
    };
    private final Runnable mDelayedShow = new Runnable() {
        public void run() {
            AVLoadingIndicatorView.this.mPostedShow = false;
            if (!AVLoadingIndicatorView.this.mDismissed) {
                AVLoadingIndicatorView.this.mStartTime = System.currentTimeMillis();
                AVLoadingIndicatorView.this.setVisibility(0);
            }
        }
    };
    private boolean mDismissed = false;
    private Indicator mIndicator;
    private int mIndicatorColor;
    int mMaxHeight;
    int mMaxWidth;
    int mMinHeight;
    int mMinWidth;
    private boolean mPostedHide = false;
    private boolean mPostedShow = false;
    private boolean mShouldStartAnimationDrawable;
    private long mStartTime = -1;

    public AVLoadingIndicatorView(Context context) {
        super(context);
        init(context, null, 0, 0);
    }

    public AVLoadingIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet, 0, R.style.AVLoadingIndicatorView);
    }

    public AVLoadingIndicatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet, i, R.style.AVLoadingIndicatorView);
    }

    @TargetApi(21)
    public AVLoadingIndicatorView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context, attributeSet, i, R.style.AVLoadingIndicatorView);
    }

    private void init(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mMinWidth = 24;
        this.mMaxWidth = 48;
        this.mMinHeight = 24;
        this.mMaxHeight = 48;
        context = context.obtainStyledAttributes(attributeSet, R.styleable.AVLoadingIndicatorView, i, i2);
        this.mMinWidth = context.getDimensionPixelSize(R.styleable.AVLoadingIndicatorView_minWidth, this.mMinWidth);
        this.mMaxWidth = context.getDimensionPixelSize(R.styleable.AVLoadingIndicatorView_maxWidth, this.mMaxWidth);
        this.mMinHeight = context.getDimensionPixelSize(R.styleable.AVLoadingIndicatorView_minHeight, this.mMinHeight);
        this.mMaxHeight = context.getDimensionPixelSize(R.styleable.AVLoadingIndicatorView_maxHeight, this.mMaxHeight);
        String string = context.getString(R.styleable.AVLoadingIndicatorView_indicatorName);
        this.mIndicatorColor = context.getColor(R.styleable.AVLoadingIndicatorView_indicatorColor, -1);
        setIndicator(string);
        if (this.mIndicator == null) {
            setIndicator(DEFAULT_INDICATOR);
        }
        context.recycle();
    }

    public Indicator getIndicator() {
        return this.mIndicator;
    }

    public void setIndicator(Indicator indicator) {
        Drawable drawable = this.mIndicator;
        if (drawable != indicator) {
            if (drawable != null) {
                drawable.setCallback(null);
                unscheduleDrawable(this.mIndicator);
            }
            this.mIndicator = indicator;
            setIndicatorColor(this.mIndicatorColor);
            if (indicator != null) {
                indicator.setCallback(this);
            }
            postInvalidate();
        }
    }

    public void setIndicatorColor(int i) {
        this.mIndicatorColor = i;
        this.mIndicator.setColor(i);
    }

    public void setIndicator(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = android.text.TextUtils.isEmpty(r4);
        if (r0 == 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = ".";
        r2 = r4.contains(r1);
        if (r2 != 0) goto L_0x0029;
    L_0x0014:
        r2 = com.wang.avi.AVLoadingIndicatorView.class;
        r2 = r2.getPackage();
        r2 = r2.getName();
        r0.append(r2);
        r2 = ".indicators";
        r0.append(r2);
        r0.append(r1);
    L_0x0029:
        r0.append(r4);
        r4 = r0.toString();	 Catch:{ ClassNotFoundException -> 0x0048, InstantiationException -> 0x0043, IllegalAccessException -> 0x003e }
        r4 = java.lang.Class.forName(r4);	 Catch:{ ClassNotFoundException -> 0x0048, InstantiationException -> 0x0043, IllegalAccessException -> 0x003e }
        r4 = r4.newInstance();	 Catch:{ ClassNotFoundException -> 0x0048, InstantiationException -> 0x0043, IllegalAccessException -> 0x003e }
        r4 = (com.wang.avi.Indicator) r4;	 Catch:{ ClassNotFoundException -> 0x0048, InstantiationException -> 0x0043, IllegalAccessException -> 0x003e }
        r3.setIndicator(r4);	 Catch:{ ClassNotFoundException -> 0x0048, InstantiationException -> 0x0043, IllegalAccessException -> 0x003e }
        goto L_0x004f;
    L_0x003e:
        r4 = move-exception;
        r4.printStackTrace();
        goto L_0x004f;
    L_0x0043:
        r4 = move-exception;
        r4.printStackTrace();
        goto L_0x004f;
    L_0x0048:
        r4 = "AVLoadingIndicatorView";
        r0 = "Didn't find your class , check the name again !";
        android.util.Log.e(r4, r0);
    L_0x004f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wang.avi.AVLoadingIndicatorView.setIndicator(java.lang.String):void");
    }

    public void smoothToShow() {
        startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
        setVisibility(0);
    }

    public void smoothToHide() {
        startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
        setVisibility(8);
    }

    public void hide() {
        this.mDismissed = true;
        removeCallbacks(this.mDelayedShow);
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.mStartTime;
        currentTimeMillis -= j;
        if (currentTimeMillis < 500) {
            if (j != -1) {
                if (!this.mPostedHide) {
                    postDelayed(this.mDelayedHide, 500 - currentTimeMillis);
                    this.mPostedHide = true;
                    return;
                }
                return;
            }
        }
        setVisibility(8);
    }

    public void show() {
        this.mStartTime = -1;
        this.mDismissed = false;
        removeCallbacks(this.mDelayedHide);
        if (!this.mPostedShow) {
            postDelayed(this.mDelayedShow, 500);
            this.mPostedShow = true;
        }
    }

    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.mIndicator) {
            if (super.verifyDrawable(drawable) == null) {
                return null;
            }
        }
        return true;
    }

    void startAnimation() {
        if (getVisibility() == 0) {
            if (this.mIndicator instanceof Animatable) {
                this.mShouldStartAnimationDrawable = true;
            }
            postInvalidate();
        }
    }

    void stopAnimation() {
        Indicator indicator = this.mIndicator;
        if (indicator instanceof Animatable) {
            indicator.stop();
            this.mShouldStartAnimationDrawable = false;
        }
        postInvalidate();
    }

    public void setVisibility(int i) {
        if (getVisibility() != i) {
            super.setVisibility(i);
            if (i != 8) {
                if (i != 4) {
                    startAnimation();
                    return;
                }
            }
            stopAnimation();
        }
    }

    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 8) {
            if (i != 4) {
                startAnimation();
                return;
            }
        }
        stopAnimation();
    }

    public void invalidateDrawable(Drawable drawable) {
        if (verifyDrawable(drawable)) {
            drawable = drawable.getBounds();
            int scrollX = getScrollX() + getPaddingLeft();
            int scrollY = getScrollY() + getPaddingTop();
            invalidate(drawable.left + scrollX, drawable.top + scrollY, drawable.right + scrollX, drawable.bottom + scrollY);
            return;
        }
        super.invalidateDrawable(drawable);
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        updateDrawableBounds(i, i2);
    }

    private void updateDrawableBounds(int i, int i2) {
        i -= getPaddingRight() + getPaddingLeft();
        i2 -= getPaddingTop() + getPaddingBottom();
        Drawable drawable = this.mIndicator;
        if (drawable != null) {
            int i3;
            float intrinsicWidth = ((float) drawable.getIntrinsicWidth()) / ((float) this.mIndicator.getIntrinsicHeight());
            float f = (float) i;
            float f2 = (float) i2;
            float f3 = f / f2;
            int i4 = 0;
            if (intrinsicWidth != f3) {
                if (f3 > intrinsicWidth) {
                    i3 = (int) (f2 * intrinsicWidth);
                    i = (i - i3) / 2;
                    i4 = i;
                    i = i3 + i;
                } else {
                    i3 = (int) (f * (1.0f / intrinsicWidth));
                    i2 = (i2 - i3) / 2;
                    i3 += i2;
                    this.mIndicator.setBounds(i4, i2, i, i3);
                }
            }
            i3 = i2;
            i2 = 0;
            this.mIndicator.setBounds(i4, i2, i, i3);
        }
    }

    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawTrack(canvas);
    }

    void drawTrack(Canvas canvas) {
        Animatable animatable = this.mIndicator;
        if (animatable != null) {
            int save = canvas.save();
            canvas.translate((float) getPaddingLeft(), (float) getPaddingTop());
            animatable.draw(canvas);
            canvas.restoreToCount(save);
            if (this.mShouldStartAnimationDrawable != null && (animatable instanceof Animatable) != null) {
                animatable.start();
                this.mShouldStartAnimationDrawable = null;
            }
        }
    }

    protected synchronized void onMeasure(int i, int i2) {
        int max;
        int max2;
        Drawable drawable = this.mIndicator;
        if (drawable != null) {
            max = Math.max(this.mMinWidth, Math.min(this.mMaxWidth, drawable.getIntrinsicWidth()));
            max2 = Math.max(this.mMinHeight, Math.min(this.mMaxHeight, drawable.getIntrinsicHeight()));
        } else {
            max2 = 0;
            max = 0;
        }
        updateDrawableState();
        setMeasuredDimension(View.resolveSizeAndState(max + (getPaddingLeft() + getPaddingRight()), i, 0), View.resolveSizeAndState(max2 + (getPaddingTop() + getPaddingBottom()), i2, 0));
    }

    protected void drawableStateChanged() {
        super.drawableStateChanged();
        updateDrawableState();
    }

    private void updateDrawableState() {
        int[] drawableState = getDrawableState();
        Drawable drawable = this.mIndicator;
        if (drawable != null && drawable.isStateful()) {
            this.mIndicator.setState(drawableState);
        }
    }

    @TargetApi(21)
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.mIndicator;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAnimation();
        removeCallbacks();
    }

    protected void onDetachedFromWindow() {
        stopAnimation();
        super.onDetachedFromWindow();
        removeCallbacks();
    }

    private void removeCallbacks() {
        removeCallbacks(this.mDelayedHide);
        removeCallbacks(this.mDelayedShow);
    }
}
