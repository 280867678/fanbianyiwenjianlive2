package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waterdrop;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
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
        this.mPaint.setStyle(Style.FILL_AND_STROKE);
        context = this.mPaint;
        int dp2px = SmartUtil.dp2px(1.0f);
        STROKE_WIDTH = dp2px;
        context.setStrokeWidth((float) dp2px);
        context = this.mPaint;
        dp2px = STROKE_WIDTH;
        context.setShadowLayer((float) dp2px, ((float) dp2px) / 2.0f, (float) dp2px, -1728053248);
        setLayerType(1, null);
        context = STROKE_WIDTH * 4;
        setPadding(context, context, context, context);
        this.mPaint.setColor(-7829368);
        this.mMaxCircleRadius = SmartUtil.dp2px(20.0f);
        context = this.mMaxCircleRadius;
        this.mMinCircleRadius = context / 5;
        Circle circle = this.topCircle;
        circle.radius = (float) context;
        Circle circle2 = this.bottomCircle;
        circle2.radius = (float) context;
        dp2px = STROKE_WIDTH;
        circle.x = (float) (dp2px + context);
        circle.y = (float) (dp2px + context);
        circle2.x = (float) (dp2px + context);
        circle2.y = (float) (dp2px + context);
    }

    public int getMaxCircleRadius() {
        return this.mMaxCircleRadius;
    }

    protected void onMeasure(int i, int i2) {
        i = this.mMaxCircleRadius;
        int i3 = STROKE_WIDTH;
        i = (i + i3) * 2;
        Circle circle = this.bottomCircle;
        super.setMeasuredDimension((i + getPaddingLeft()) + getPaddingRight(), View.resolveSize((((int) Math.ceil((double) ((circle.y + circle.radius) + ((float) (i3 * 2))))) + getPaddingTop()) + getPaddingBottom(), i2));
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateCompleteState(getHeight());
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        canvas.save();
        float f = (float) height;
        float f2 = this.topCircle.radius;
        float f3 = (float) paddingTop;
        float f4 = (float) paddingBottom;
        if (f <= ((f2 * 2.0f) + f3) + f4) {
            canvas.translate((float) paddingLeft, (f - (f2 * 2.0f)) - f4);
            Circle circle = this.topCircle;
            canvas.drawCircle(circle.x, circle.y, circle.radius, this.mPaint);
        } else {
            canvas.translate((float) paddingLeft, f3);
            makeBezierPath();
            canvas.drawPath(this.mPath, this.mPaint);
        }
        canvas.restore();
    }

    protected void makeBezierPath() {
        this.mPath.reset();
        Path path = this.mPath;
        Circle circle = this.topCircle;
        path.addCircle(circle.x, circle.y, circle.radius, Direction.CCW);
        if (this.bottomCircle.y > this.topCircle.y + ((float) SmartUtil.dp2px(1.0f))) {
            path = this.mPath;
            circle = this.bottomCircle;
            path.addCircle(circle.x, circle.y, circle.radius, Direction.CCW);
            double angle = getAngle();
            Circle circle2 = this.topCircle;
            double d = (double) circle2.x;
            double d2 = (double) circle2.radius;
            double cos = Math.cos(angle);
            Double.isNaN(d2);
            d2 *= cos;
            Double.isNaN(d);
            float f = (float) (d - d2);
            Circle circle3 = this.topCircle;
            double d3 = (double) circle3.y;
            double d4 = (double) circle3.radius;
            double sin = Math.sin(angle);
            Double.isNaN(d4);
            d4 *= sin;
            Double.isNaN(d3);
            float f2 = (float) (d3 + d4);
            Circle circle4 = this.topCircle;
            d2 = (double) circle4.x;
            cos = (double) circle4.radius;
            double cos2 = Math.cos(angle);
            Double.isNaN(cos);
            cos *= cos2;
            Double.isNaN(d2);
            float f3 = (float) (d2 + cos);
            Circle circle5 = this.bottomCircle;
            d4 = (double) circle5.x;
            sin = (double) circle5.radius;
            double cos3 = Math.cos(angle);
            Double.isNaN(sin);
            sin *= cos3;
            Double.isNaN(d4);
            float f4 = (float) (d4 - sin);
            Circle circle6 = this.bottomCircle;
            cos = (double) circle6.y;
            cos2 = (double) circle6.radius;
            double sin2 = Math.sin(angle);
            Double.isNaN(cos2);
            cos2 *= sin2;
            Double.isNaN(cos);
            float f5 = (float) (cos + cos2);
            Circle circle7 = this.bottomCircle;
            sin = (double) circle7.x;
            cos3 = (double) circle7.radius;
            angle = Math.cos(angle);
            Double.isNaN(cos3);
            cos3 *= angle;
            Double.isNaN(sin);
            float f6 = (float) (sin + cos3);
            Path path2 = this.mPath;
            circle7 = this.topCircle;
            path2.moveTo(circle7.x, circle7.y);
            this.mPath.lineTo(f, f2);
            path2 = this.mPath;
            circle2 = this.bottomCircle;
            path2.quadTo(circle2.x - circle2.radius, (circle2.y + this.topCircle.y) / 2.0f, f4, f5);
            this.mPath.lineTo(f6, f5);
            path = this.mPath;
            circle = this.bottomCircle;
            path.quadTo(circle.x + circle.radius, (circle.y + f2) / 2.0f, f3, f2);
        }
        this.mPath.close();
    }

    protected double getAngle() {
        Circle circle = this.bottomCircle;
        float f = circle.radius;
        Circle circle2 = this.topCircle;
        float f2 = circle2.radius;
        if (f > f2) {
            return 0.0d;
        }
        return Math.asin((double) ((f2 - f) / (circle.y - circle2.y)));
    }

    public ValueAnimator createAnimator() {
        ValueAnimator duration = ValueAnimator.ofFloat(new float[]{1.0f, 0.001f}).setDuration(180);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new AnimatorUpdateListener() {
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
        d2 *= 0.25d;
        double d3 = (double) i;
        Double.isNaN(d3);
        d2 *= d3;
        Double.isNaN(d);
        float f2 = (float) (d - d2);
        float f3 = (((float) (this.mMinCircleRadius - i)) * f) + ((float) i);
        f = (f * 4.0f) * ((float) i);
        Circle circle = this.topCircle;
        circle.radius = f2;
        Circle circle2 = this.bottomCircle;
        circle2.radius = f3;
        circle2.y = circle.y + f;
    }

    public void updateCompleteState(int i) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i2 = this.mMaxCircleRadius;
        float f = (float) (((i2 * 2) + paddingTop) + paddingBottom);
        float f2 = (float) i;
        if (f2 < f) {
            i = this.topCircle;
            i.radius = (float) i2;
            Circle circle = this.bottomCircle;
            circle.radius = (float) i2;
            circle.y = i.y;
            return;
        }
        float f3 = (float) (i2 - this.mMinCircleRadius);
        f = Math.max(0.0f, f2 - f);
        double d = (double) f3;
        double pow = 1.0d - Math.pow(100.0d, (double) ((-f) / ((float) SmartUtil.dp2px(200.0f))));
        Double.isNaN(d);
        f3 = (float) (d * pow);
        Circle circle2 = this.topCircle;
        int i3 = this.mMaxCircleRadius;
        circle2.radius = ((float) i3) - (f3 / 4.0f);
        circle2 = this.bottomCircle;
        circle2.radius = ((float) i3) - f3;
        circle2.y = ((float) ((i - paddingTop) - paddingBottom)) - circle2.radius;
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
