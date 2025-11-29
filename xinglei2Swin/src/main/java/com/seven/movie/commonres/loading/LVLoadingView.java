package com.seven.movie.commonres.loading;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.Path.Op;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.seven.movie.commonres.R$styleable;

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
        this.RADIUS = dp2px(1086324736);
        this.GAP = dp2px(SCALE_END_FRACTION);
        this.isAnimCanceled = false;
        this.isLtr = true;
        context = context.obtainStyledAttributes(attributeSet, R$styleable.LVLoadingView);
        this.radius1 = context.getDimension(R$styleable.LVLoadingView_radius1, this.RADIUS);
        this.radius2 = context.getDimension(R$styleable.LVLoadingView_radius2, this.RADIUS);
        this.gap = context.getDimension(R$styleable.LVLoadingView_gap, this.GAP);
        this.rtlScale = context.getFloat(R$styleable.LVLoadingView_rtlScale, 0.7f);
        this.ltrScale = context.getFloat(R$styleable.LVLoadingView_ltrScale, LTR_SCALR);
        this.color1 = context.getColor(R$styleable.LVLoadingView_color1, LEFT_COLOR);
        this.color2 = context.getColor(R$styleable.LVLoadingView_color2, RIGHT_COLOR);
        this.mixColor = context.getColor(R$styleable.LVLoadingView_mixColor, -16777216);
        this.duration = context.getInt(R$styleable.LVLoadingView_duration, DURATION);
        this.pauseDuration = context.getInt(R$styleable.LVLoadingView_pauseDuration, 80);
        this.scaleStartFraction = context.getFloat(R$styleable.LVLoadingView_scaleStartFraction, SCALE_START_FRACTION);
        this.scaleEndFraction = context.getFloat(R$styleable.LVLoadingView_scaleEndFraction, SCALE_END_FRACTION);
        context.recycle();
        checkAttr();
        this.distance = (this.gap + this.radius1) + this.radius2;
        initDraw();
        initAnim();
    }

    private void checkAttr() {
        float f = this.radius1;
        if (f <= 0.0f) {
            f = this.RADIUS;
        }
        this.radius1 = f;
        f = this.radius2;
        if (f <= 0.0f) {
            f = this.RADIUS;
        }
        this.radius2 = f;
        f = this.gap;
        if (f < 0.0f) {
            f = this.GAP;
        }
        this.gap = f;
        f = this.rtlScale;
        if (f < 0.0f) {
            f = 0.7f;
        }
        this.rtlScale = f;
        f = this.ltrScale;
        if (f < 0.0f) {
            f = LTR_SCALR;
        }
        this.ltrScale = f;
        int i = this.duration;
        if (i <= 0) {
            i = DURATION;
        }
        this.duration = i;
        i = this.pauseDuration;
        if (i < 0) {
            i = 80;
        }
        this.pauseDuration = i;
        f = this.scaleStartFraction;
        if (f < 0.0f || f > 0.5f) {
            this.scaleStartFraction = SCALE_START_FRACTION;
        }
        f = this.scaleEndFraction;
        if (((double) f) < 0.5d || f > 1.0f) {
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
        this.anim = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.anim.setDuration((long) this.duration);
        int i = this.pauseDuration;
        if (i > 0) {
            this.anim.setStartDelay((long) i);
            this.anim.setInterpolator(new AccelerateDecelerateInterpolator());
        } else {
            this.anim.setRepeatCount(-1);
            this.anim.setRepeatMode(1);
            this.anim.setInterpolator(new LinearInterpolator());
        }
        this.anim.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LVLoadingView.this.fraction = valueAnimator.getAnimatedFraction();
                LVLoadingView.this.invalidate();
            }
        });
        this.anim.addListener(new AnimatorListenerAdapter() {
            public void onAnimationStart(Animator animator) {
                animator = LVLoadingView.this;
                animator.isLtr ^= 1;
            }

            public void onAnimationRepeat(Animator animator) {
                animator = LVLoadingView.this;
                animator.isLtr ^= 1;
            }

            public void onAnimationCancel(Animator animator) {
                LVLoadingView.this.isAnimCanceled = true;
            }

            public void onAnimationEnd(Animator animator) {
                if (LVLoadingView.this.anim != null) {
                    animator = LVLoadingView.this;
                    if (!animator.isAnimCanceled) {
                        animator.anim.start();
                    }
                }
            }
        });
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = MeasureSpec.getSize(i);
        i = MeasureSpec.getMode(i);
        int size2 = MeasureSpec.getSize(i2);
        i2 = MeasureSpec.getMode(i2);
        float max = Math.max(Math.max(this.rtlScale, this.ltrScale), 1.0f);
        if (i != 1073741824) {
            size = (int) ((this.gap + (((this.radius1 * 2.0f) + (this.radius2 * 2.0f)) * max)) + dp2px(1.0f));
        }
        if (i2 != 1073741824) {
            size2 = (int) (((Math.max(this.radius1, this.radius2) * 1073741824) * max) + dp2px(1.0f));
        }
        setMeasuredDimension(size, size2);
    }

    protected void onDraw(Canvas canvas) {
        float f;
        float f2;
        Paint paint;
        Paint paint2;
        super.onDraw(canvas);
        float measuredHeight = ((float) getMeasuredHeight()) / 2.0f;
        if (this.isLtr) {
            f = this.radius1;
            f2 = this.radius2;
            paint = this.paint1;
            paint2 = this.paint2;
        } else {
            f = this.radius2;
            f2 = this.radius1;
            paint = this.paint2;
            paint2 = this.paint1;
        }
        float measuredWidth = ((float) getMeasuredWidth()) / 2.0f;
        float f3 = this.distance;
        measuredWidth = (measuredWidth - (f3 / 2.0f)) + (f3 * this.fraction);
        f3 = ((float) getMeasuredWidth()) / 2.0f;
        float f4 = this.distance;
        f3 += f4 / 2.0f;
        float f5 = this.fraction;
        f3 -= f4 * f5;
        f4 = this.scaleStartFraction;
        if (f5 <= f4) {
            f4 = (1.0f / f4) * f5;
            f *= ((this.ltrScale - 1.0f) * f4) + 1.0f;
            f5 = ((this.rtlScale - 1.0f) * f4) + 1.0f;
        } else {
            f4 = this.scaleEndFraction;
            if (f5 >= f4) {
                f5 = (f5 - 1.0f) / (f4 - 1.0f);
                f *= ((this.ltrScale - 1.0f) * f5) + 1.0f;
                f2 *= ((this.rtlScale - 1.0f) * f5) + 1.0f;
                this.ltrPath.reset();
                this.ltrPath.addCircle(measuredWidth, measuredHeight, f, Direction.CW);
                this.rtlPath.reset();
                this.rtlPath.addCircle(f3, measuredHeight, f2, Direction.CW);
                this.mixPath.op(this.ltrPath, this.rtlPath, Op.INTERSECT);
                canvas.drawPath(this.ltrPath, paint);
                canvas.drawPath(this.rtlPath, paint2);
                canvas.drawPath(this.mixPath, this.mixPaint);
            }
            f *= this.ltrScale;
            f5 = this.rtlScale;
        }
        f2 *= f5;
        this.ltrPath.reset();
        this.ltrPath.addCircle(measuredWidth, measuredHeight, f, Direction.CW);
        this.rtlPath.reset();
        this.rtlPath.addCircle(f3, measuredHeight, f2, Direction.CW);
        this.mixPath.op(this.ltrPath, this.rtlPath, Op.INTERSECT);
        canvas.drawPath(this.ltrPath, paint);
        canvas.drawPath(this.rtlPath, paint2);
        canvas.drawPath(this.mixPath, this.mixPaint);
    }

    protected void onDetachedFromWindow() {
        stop();
        super.onDetachedFromWindow();
    }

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
        post(new Runnable() {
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
        this.distance = (f3 + f) + f2;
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
