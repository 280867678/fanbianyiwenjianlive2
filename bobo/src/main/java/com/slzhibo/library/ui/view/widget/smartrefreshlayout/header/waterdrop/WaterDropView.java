package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waterdrop;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.support.annotation.ColorInt;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public class WaterDropView extends View {
    protected static final int BACK_ANIM_DURATION = 180;
    protected static int STROKE_WIDTH = 2;
    protected Circle bottomCircle = new Circle();
    protected int mMaxCircleRadius;
    protected int mMinCircleRadius;
    protected Paint mPaint = new Paint();
    protected Path mPath = new Path();
    protected Circle topCircle = new Circle();

    public void updateCompleteState(int i, int i2) {
    }

    public WaterDropView(Context context) {
        super(context);
        this.mPaint.setColor(-7829368);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        Paint paint = this.mPaint;
        int dp2px = SmartUtil.dp2px(1.0f);
        STROKE_WIDTH = dp2px;
        paint.setStrokeWidth((float) dp2px);
        Paint paint2 = this.mPaint;
        int i = STROKE_WIDTH;
        paint2.setShadowLayer((float) i, ((float) i) / 2.0f, (float) i, -1728053248);
        setLayerType(1, null);
        int i2 = STROKE_WIDTH * 4;
        setPadding(i2, i2, i2, i2);
        this.mPaint.setColor(-7829368);
        this.mMaxCircleRadius = SmartUtil.dp2px(20.0f);
        int i3 = this.mMaxCircleRadius;
        this.mMinCircleRadius = i3 / 5;
        Circle circle = this.topCircle;
        circle.radius = (float) i3;
        Circle circle2 = this.bottomCircle;
        circle2.radius = (float) i3;
        int i4 = STROKE_WIDTH;
        circle.x = (float) (i4 + i3);
        circle.y = (float) (i4 + i3);
        circle2.x = (float) (i4 + i3);
        circle2.y = (float) (i4 + i3);
    }

    public int getMaxCircleRadius() {
        return this.mMaxCircleRadius;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        super.setMeasuredDimension(((this.mMaxCircleRadius + STROKE_WIDTH) * 2) + getPaddingLeft() + getPaddingRight(), View.resolveSize(((int) Math.ceil((double) (this.bottomCircle.y + this.bottomCircle.radius + ((float) (STROKE_WIDTH * 2))))) + getPaddingTop() + getPaddingBottom(), i2));
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateCompleteState(getHeight());
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        canvas.save();
        float f = (float) height;
        float f2 = (float) paddingTop;
        float f3 = (float) paddingBottom;
        if (f <= (this.topCircle.radius * 2.0f) + f2 + f3) {
            canvas.translate((float) paddingLeft, (f - (this.topCircle.radius * 2.0f)) - f3);
            canvas.drawCircle(this.topCircle.x, this.topCircle.y, this.topCircle.radius, this.mPaint);
        } else {
            canvas.translate((float) paddingLeft, f2);
            makeBezierPath();
            canvas.drawPath(this.mPath, this.mPaint);
        }
        canvas.restore();
    }

    /* access modifiers changed from: protected */
    public void makeBezierPath() {
        this.mPath.reset();
        this.mPath.addCircle(this.topCircle.x, this.topCircle.y, this.topCircle.radius, Path.Direction.CCW);
        if (this.bottomCircle.y > this.topCircle.y + ((float) SmartUtil.dp2px(1.0f))) {
            this.mPath.addCircle(this.bottomCircle.x, this.bottomCircle.y, this.bottomCircle.radius, Path.Direction.CCW);
            double angle = getAngle();
            double d = (double) this.topCircle.x;
            double d2 = (double) this.topCircle.radius;
            double cos = Math.cos(angle);
            Double.isNaN(d2);
            Double.isNaN(d);
            double d3 = (double) this.topCircle.y;
            double d4 = (double) this.topCircle.radius;
            double sin = Math.sin(angle);
            Double.isNaN(d4);
            Double.isNaN(d3);
            float f = (float) (d3 + (d4 * sin));
            double d5 = (double) this.topCircle.x;
            double d6 = (double) this.topCircle.radius;
            double cos2 = Math.cos(angle);
            Double.isNaN(d6);
            Double.isNaN(d5);
            double d7 = (double) this.bottomCircle.x;
            double d8 = (double) this.bottomCircle.radius;
            double cos3 = Math.cos(angle);
            Double.isNaN(d8);
            Double.isNaN(d7);
            double d9 = (double) this.bottomCircle.y;
            double d10 = (double) this.bottomCircle.radius;
            double sin2 = Math.sin(angle);
            Double.isNaN(d10);
            Double.isNaN(d9);
            float f2 = (float) (d9 + (d10 * sin2));
            double d11 = (double) this.bottomCircle.x;
            double d12 = (double) this.bottomCircle.radius;
            double cos4 = Math.cos(angle);
            Double.isNaN(d12);
            Double.isNaN(d11);
            float f3 = (float) (d11 + (d12 * cos4));
            this.mPath.moveTo(this.topCircle.x, this.topCircle.y);
            this.mPath.lineTo((float) (d - (d2 * cos)), f);
            this.mPath.quadTo(this.bottomCircle.x - this.bottomCircle.radius, (this.bottomCircle.y + this.topCircle.y) / 2.0f, (float) (d7 - (d8 * cos3)), f2);
            this.mPath.lineTo(f3, f2);
            this.mPath.quadTo(this.bottomCircle.x + this.bottomCircle.radius, (this.bottomCircle.y + f) / 2.0f, (float) (d5 + (d6 * cos2)), f);
        }
        this.mPath.close();
    }

    /* access modifiers changed from: protected */
    public double getAngle() {
        if (this.bottomCircle.radius > this.topCircle.radius) {
            return 0.0d;
        }
        return Math.asin((double) ((this.topCircle.radius - this.bottomCircle.radius) / (this.bottomCircle.y - this.topCircle.y)));
    }

    public ValueAnimator createAnimator() {
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.001f).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waterdrop.WaterDropView.AnonymousClass1 */

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                WaterDropView.this.updateCompleteState(((Float) valueAnimator.getAnimatedValue()).floatValue());
                WaterDropView.this.postInvalidate();
            }
        });
        return duration;
    }

    public void updateCompleteState(float f) {
        int i = this.mMaxCircleRadius;
        double d = (double) i;
        double d2 = (double) f;
        Double.isNaN(d2);
        double d3 = (double) i;
        Double.isNaN(d3);
        Double.isNaN(d);
        float f2 = f * 4.0f * ((float) i);
        Circle circle = this.topCircle;
        circle.radius = (float) (d - ((d2 * 0.25d) * d3));
        Circle circle2 = this.bottomCircle;
        circle2.radius = (((float) (this.mMinCircleRadius - i)) * f) + ((float) i);
        circle2.y = circle.y + f2;
    }

    public void updateCompleteState(int i) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i2 = this.mMaxCircleRadius;
        float f = (float) ((i2 * 2) + paddingTop + paddingBottom);
        float f2 = (float) i;
        if (f2 < f) {
            Circle circle = this.topCircle;
            circle.radius = (float) i2;
            Circle circle2 = this.bottomCircle;
            circle2.radius = (float) i2;
            circle2.y = circle.y;
            return;
        }
        float max = Math.max(0.0f, f2 - f);
        double d = (double) ((float) (i2 - this.mMinCircleRadius));
        Double.isNaN(d);
        float pow = (float) (d * (1.0d - Math.pow(100.0d, (double) ((-max) / ((float) SmartUtil.dp2px(200.0f))))));
        Circle circle3 = this.topCircle;
        int i3 = this.mMaxCircleRadius;
        circle3.radius = ((float) i3) - (pow / 4.0f);
        Circle circle4 = this.bottomCircle;
        circle4.radius = ((float) i3) - pow;
        circle4.y = ((float) ((i - paddingTop) - paddingBottom)) - circle4.radius;
    }

    public Circle getTopCircle() {
        return this.topCircle;
    }

    public Circle getBottomCircle() {
        return this.bottomCircle;
    }

    public void setIndicatorColor(@ColorInt int i) {
        this.mPaint.setColor(i);
    }

    public int getIndicatorColor() {
        return this.mPaint.getColor();
    }
}
