package com.seven.movie.commonres.loading;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class LVLoadingView extends View {
    private static final int DURATION = 350;
    private static final int LEFT_COLOR = -12562433;
    private static final float LTR_SCALR = 1.3f;
    private static final int MIX_COLOR = -16777216;
    private static final int PAUSE_DUARTION = 80;
    private static final int RIGHT_COLOR = -10139;
    private static final float RTL_SCALE = 0.7f;
    private static final float SCALE_END_FRACTION = 0.8f;
    private static final float SCALE_START_FRACTION = 0.2f;
    private final float GAP;
    private final float RADIUS;
    private ValueAnimator anim;
    private int color1;
    private int color2;
    private float distance;
    private int duration;
    private float fraction;
    private float gap;
    boolean isAnimCanceled;
    boolean isLtr;
    private Path ltrPath;
    private float ltrScale;
    private int mixColor;
    private Paint mixPaint;
    private Path mixPath;
    private Paint paint1;
    private Paint paint2;
    private int pauseDuration;
    private float radius1;
    private float radius2;
    private Path rtlPath;
    private float rtlScale;
    private float scaleEndFraction;
    private float scaleStartFraction;

    public LVLoadingView(Context context) {
        this(context, null);
    }

    public LVLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LVLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.RADIUS = dp2px(6.0f);
        this.GAP = dp2px(SCALE_END_FRACTION);
        this.isAnimCanceled = false;
        this.isLtr = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4053R.styleable.LVLoadingView);
        this.radius1 = obtainStyledAttributes.getDimension(C4053R.styleable.LVLoadingView_radius1, this.RADIUS);
        this.radius2 = obtainStyledAttributes.getDimension(C4053R.styleable.LVLoadingView_radius2, this.RADIUS);
        this.gap = obtainStyledAttributes.getDimension(C4053R.styleable.LVLoadingView_gap, this.GAP);
        this.rtlScale = obtainStyledAttributes.getFloat(C4053R.styleable.LVLoadingView_rtlScale, 0.7f);
        this.ltrScale = obtainStyledAttributes.getFloat(C4053R.styleable.LVLoadingView_ltrScale, LTR_SCALR);
        this.color1 = obtainStyledAttributes.getColor(C4053R.styleable.LVLoadingView_color1, LEFT_COLOR);
        this.color2 = obtainStyledAttributes.getColor(C4053R.styleable.LVLoadingView_color2, RIGHT_COLOR);
        this.mixColor = obtainStyledAttributes.getColor(C4053R.styleable.LVLoadingView_mixColor, -16777216);
        this.duration = obtainStyledAttributes.getInt(C4053R.styleable.LVLoadingView_duration, DURATION);
        this.pauseDuration = obtainStyledAttributes.getInt(C4053R.styleable.LVLoadingView_pauseDuration, 80);
        this.scaleStartFraction = obtainStyledAttributes.getFloat(C4053R.styleable.LVLoadingView_scaleStartFraction, SCALE_START_FRACTION);
        this.scaleEndFraction = obtainStyledAttributes.getFloat(C4053R.styleable.LVLoadingView_scaleEndFraction, SCALE_END_FRACTION);
        obtainStyledAttributes.recycle();
        checkAttr();
        this.distance = this.gap + this.radius1 + this.radius2;
        initDraw();
        initAnim();
    }

    private void checkAttr() {
        float f = this.radius1;
        if (f <= 0.0f) {
            f = this.RADIUS;
        }
        this.radius1 = f;
        float f2 = this.radius2;
        if (f2 <= 0.0f) {
            f2 = this.RADIUS;
        }
        this.radius2 = f2;
        float f3 = this.gap;
        if (f3 < 0.0f) {
            f3 = this.GAP;
        }
        this.gap = f3;
        float f4 = this.rtlScale;
        if (f4 < 0.0f) {
            f4 = 0.7f;
        }
        this.rtlScale = f4;
        float f5 = this.ltrScale;
        if (f5 < 0.0f) {
            f5 = LTR_SCALR;
        }
        this.ltrScale = f5;
        int i = this.duration;
        if (i <= 0) {
            i = DURATION;
        }
        this.duration = i;
        int i2 = this.pauseDuration;
        if (i2 < 0) {
            i2 = 80;
        }
        this.pauseDuration = i2;
        float f6 = this.scaleStartFraction;
        if (f6 < 0.0f || f6 > 0.5f) {
            this.scaleStartFraction = SCALE_START_FRACTION;
        }
        float f7 = this.scaleEndFraction;
        if (f7 < 0.5d || f7 > 1.0f) {
            this.scaleEndFraction = SCALE_END_FRACTION;
        }
    }

    private void initDraw() {
        this.paint1 = new Paint(1);
        this.paint2 = new Paint(1);
        this.mixPaint = new Paint(1);
        this.paint1.setColor(this.color1);
        this.paint2.setColor(this.color2);
        this.mixPaint.setColor(this.mixColor);
        this.ltrPath = new Path();
        this.rtlPath = new Path();
        this.mixPath = new Path();
    }

    private void initAnim() {
        this.fraction = 0.0f;
        stop();
        this.anim = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.anim.setDuration(this.duration);
        int i = this.pauseDuration;
        if (i > 0) {
            this.anim.setStartDelay(i);
            this.anim.setInterpolator(new AccelerateDecelerateInterpolator());
        } else {
            this.anim.setRepeatCount(-1);
            this.anim.setRepeatMode(1);
            this.anim.setInterpolator(new LinearInterpolator());
        }
        this.anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.commonres.loading.LVLoadingView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LVLoadingView.this.fraction = valueAnimator.getAnimatedFraction();
                LVLoadingView.this.invalidate();
            }
        });
        this.anim.addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.commonres.loading.LVLoadingView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                LVLoadingView lVLoadingView = LVLoadingView.this;
                lVLoadingView.isLtr = !lVLoadingView.isLtr;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                LVLoadingView lVLoadingView = LVLoadingView.this;
                lVLoadingView.isLtr = !lVLoadingView.isLtr;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                LVLoadingView.this.isAnimCanceled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (LVLoadingView.this.anim != null) {
                    LVLoadingView lVLoadingView = LVLoadingView.this;
                    if (!lVLoadingView.isAnimCanceled) {
                        lVLoadingView.anim.start();
                    }
                }
            }
        });
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        float max = Math.max(Math.max(this.rtlScale, this.ltrScale), 1.0f);
        if (mode != 1073741824) {
            size = (int) (this.gap + (((this.radius1 * 2.0f) + (this.radius2 * 2.0f)) * max) + dp2px(1.0f));
        }
        if (mode2 != 1073741824) {
            size2 = (int) ((Math.max(this.radius1, this.radius2) * 2.0f * max) + dp2px(1.0f));
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint;
        Paint paint2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        super.onDraw(canvas);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (this.isLtr) {
            f2 = this.radius1;
            f = this.radius2;
            paint2 = this.paint1;
            paint = this.paint2;
        } else {
            f2 = this.radius2;
            f = this.radius1;
            paint2 = this.paint2;
            paint = this.paint1;
        }
        float f6 = this.distance;
        float measuredWidth = ((getMeasuredWidth() / 2.0f) - (f6 / 2.0f)) + (f6 * this.fraction);
        float f7 = this.distance;
        float measuredWidth2 = (getMeasuredWidth() / 2.0f) + (f7 / 2.0f);
        float f8 = this.fraction;
        float f9 = measuredWidth2 - (f7 * f8);
        float f10 = this.scaleStartFraction;
        if (f8 <= f10) {
            float f11 = (1.0f / f10) * f8;
            f4 = f2 * (((this.ltrScale - 1.0f) * f11) + 1.0f);
            f5 = ((this.rtlScale - 1.0f) * f11) + 1.0f;
        } else {
            float f12 = this.scaleEndFraction;
            if (f8 >= f12) {
                float f13 = (f8 - 1.0f) / (f12 - 1.0f);
                f4 = f2 * (((this.ltrScale - 1.0f) * f13) + 1.0f);
                f3 = f * (((this.rtlScale - 1.0f) * f13) + 1.0f);
                this.ltrPath.reset();
                this.ltrPath.addCircle(measuredWidth, measuredHeight, f4, Path.Direction.CW);
                this.rtlPath.reset();
                this.rtlPath.addCircle(f9, measuredHeight, f3, Path.Direction.CW);
                this.mixPath.op(this.ltrPath, this.rtlPath, Path.Op.INTERSECT);
                canvas.drawPath(this.ltrPath, paint2);
                canvas.drawPath(this.rtlPath, paint);
                canvas.drawPath(this.mixPath, this.mixPaint);
            }
            f4 = f2 * this.ltrScale;
            f5 = this.rtlScale;
        }
        f3 = f * f5;
        this.ltrPath.reset();
        this.ltrPath.addCircle(measuredWidth, measuredHeight, f4, Path.Direction.CW);
        this.rtlPath.reset();
        this.rtlPath.addCircle(f9, measuredHeight, f3, Path.Direction.CW);
        this.mixPath.op(this.ltrPath, this.rtlPath, Path.Op.INTERSECT);
        canvas.drawPath(this.ltrPath, paint2);
        canvas.drawPath(this.rtlPath, paint);
        canvas.drawPath(this.mixPath, this.mixPaint);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        stop();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        start();
        super.onAttachedToWindow();
    }

    private float dp2px(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public void stop() {
        ValueAnimator valueAnimator = this.anim;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.anim = null;
        }
    }

    public void start() {
        if (this.anim == null) {
            initAnim();
        }
        if (this.anim.isRunning()) {
            this.anim.cancel();
        }
        post(new Runnable() { // from class: com.seven.movie.commonres.loading.LVLoadingView.3
            @Override // java.lang.Runnable
            public void run() {
                LVLoadingView lVLoadingView = LVLoadingView.this;
                lVLoadingView.isAnimCanceled = false;
                lVLoadingView.isLtr = false;
                lVLoadingView.anim.start();
            }
        });
    }

    public void setRadius(float f, float f2, float f3) {
        stop();
        this.radius1 = f;
        this.radius2 = f2;
        this.gap = f3;
        checkAttr();
        this.distance = f3 + f + f2;
        requestLayout();
    }

    public void setColors(int i, int i2, int i3) {
        this.color1 = i;
        this.color2 = i2;
        this.mixColor = i2;
        checkAttr();
        this.paint1.setColor(i);
        this.paint2.setColor(i2);
        this.mixPaint.setColor(i3);
        invalidate();
    }

    public void setDuration(int i, int i2) {
        this.duration = i;
        this.pauseDuration = i2;
        checkAttr();
        initAnim();
    }

    public void setScales(float f, float f2) {
        stop();
        this.ltrScale = f;
        this.rtlScale = f2;
        checkAttr();
        requestLayout();
    }

    public void setStartEndFraction(float f, float f2) {
        this.scaleStartFraction = f;
        this.scaleEndFraction = f2;
        checkAttr();
        invalidate();
    }

    public float getRadius1() {
        return this.radius1;
    }

    public float getRadius2() {
        return this.radius2;
    }

    public float getGap() {
        return this.gap;
    }

    public float getRtlScale() {
        return this.rtlScale;
    }

    public float getLtrScale() {
        return this.ltrScale;
    }

    public int getColor1() {
        return this.color1;
    }

    public int getColor2() {
        return this.color2;
    }

    public int getMixColor() {
        return this.mixColor;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getPauseDuration() {
        return this.pauseDuration;
    }

    public float getScaleStartFraction() {
        return this.scaleStartFraction;
    }

    public float getScaleEndFraction() {
        return this.scaleEndFraction;
    }
}
