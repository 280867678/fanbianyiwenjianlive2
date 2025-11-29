package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.storehouse;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.PointF;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.util.Random;

public class StoreHouseBarItem extends Animation {
    public int index;
    protected PointF mCEndPoint;
    protected PointF mCStartPoint;
    protected float mFromAlpha = 1.0f;
    protected final Paint mPaint = new Paint();
    protected float mToAlpha = 0.4f;
    public PointF midPoint;
    public float translationX;

    public StoreHouseBarItem(int i, PointF pointF, PointF pointF2, int i2, int i3) {
        this.index = i;
        this.midPoint = new PointF((pointF.x + pointF2.x) / 2.0f, (pointF.y + pointF2.y) / 2.0f);
        float f = pointF.x;
        PointF pointF3 = this.midPoint;
        this.mCStartPoint = new PointF(f - pointF3.x, pointF.y - pointF3.y);
        pointF = pointF2.x;
        PointF pointF4 = this.midPoint;
        this.mCEndPoint = new PointF(pointF - pointF4.x, pointF2.y - pointF4.y);
        setColor(i2);
        setLineWidth(i3);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Style.STROKE);
    }

    public void setLineWidth(int i) {
        this.mPaint.setStrokeWidth((float) i);
    }

    public void setColor(int i) {
        this.mPaint.setColor(i);
    }

    public void resetPosition(int i) {
        this.translationX = (float) ((-new Random().nextInt(i)) + i);
    }

    protected void applyTransformation(float f, Transformation transformation) {
        transformation = this.mFromAlpha;
        setAlpha(transformation + ((this.mToAlpha - transformation) * f));
    }

    public void start(float f, float f2) {
        this.mFromAlpha = f;
        this.mToAlpha = f2;
        super.start();
    }

    public void setAlpha(float f) {
        this.mPaint.setAlpha((int) (f * 255.0f));
    }

    public void draw(Canvas canvas) {
        PointF pointF = this.mCStartPoint;
        float f = pointF.x;
        float f2 = pointF.y;
        pointF = this.mCEndPoint;
        canvas.drawLine(f, f2, pointF.x, pointF.y, this.mPaint);
    }
}
