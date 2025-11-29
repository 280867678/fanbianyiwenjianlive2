package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.seven.movie.commonres.R$styleable;

public class BatteryView extends View {
    private int height;
    private int mColor;
    private int mPower = 100;
    private int orientation;
    private int width;

    public BatteryView(Context context) {
        super(context);
    }

    public BatteryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context = context.obtainStyledAttributes(attributeSet, R$styleable.Battery);
        this.mColor = context.getColor(R$styleable.Battery_batteryColor, -1);
        this.orientation = context.getInt(R$styleable.Battery_batteryOrientation, 0);
        this.mPower = context.getInt(R$styleable.Battery_batteryPower, 100);
        this.width = getMeasuredWidth();
        this.height = getMeasuredHeight();
        context.recycle();
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.width = getMeasuredWidth();
        this.height = getMeasuredHeight();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.orientation == 0) {
            drawHorizontalBattery(canvas);
        } else {
            drawVerticalBattery(canvas);
        }
    }

    private void drawHorizontalBattery(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(this.mColor);
        paint.setStyle(Style.STROKE);
        float f = ((float) this.width) / 20.0f;
        float f2 = f / 2.0f;
        paint.setStrokeWidth(f);
        RectF rectF = new RectF(f2, f2, (((float) this.width) - f) - f2, ((float) this.height) - f2);
        paint.setColor(-1);
        canvas.drawRect(rectF, paint);
        paint.setStrokeWidth(0.0f);
        paint.setStyle(Style.FILL);
        RectF rectF2 = new RectF(f, f, ((((float) this.width) - (2.0f * f)) * ((float) this.mPower)) / 100.0f, ((float) this.height) - f);
        if (this.mPower < 30) {
            paint.setColor(-1);
        }
        int i = this.mPower;
        if (i >= 30 && i < 50) {
            paint.setColor(-1);
        }
        if (this.mPower >= 50) {
            paint.setColor(-1);
        }
        canvas.drawRect(rectF2, paint);
        i = this.width;
        float f3 = ((float) i) - f;
        int i2 = this.height;
        rectF2 = new RectF(f3, ((float) i2) * 0.25f, (float) i, ((float) i2) * 0.75f);
        paint.setColor(-1);
        canvas.drawRect(rectF2, paint);
    }

    private void drawVerticalBattery(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(this.mColor);
        paint.setStyle(Style.STROKE);
        float f = ((float) this.height) / 20.0f;
        float f2 = f / 2.0f;
        paint.setStrokeWidth(f);
        int i = (int) (0.5f + f);
        float f3 = (float) i;
        canvas.drawRect(new RectF(f2, f3 + f2, ((float) this.width) - f2, ((float) this.height) - f2), paint);
        paint.setStrokeWidth(0.0f);
        int i2 = this.height;
        RectF rectF = new RectF(f, (f3 + f) + (((((float) (i2 - i)) - f) * ((float) (100 - this.mPower))) / 100.0f), ((float) this.width) - f, ((float) i2) - f);
        paint.setStyle(Style.FILL);
        canvas.drawRect(rectF, paint);
        i = this.width;
        canvas.drawRect(new RectF(((float) i) / 4.0f, 0.0f, ((float) i) * 0.75f, f3), paint);
    }

    public void setPower(int i) {
        this.mPower = i;
        if (this.mPower < 0) {
            this.mPower = 100;
        }
        invalidate();
    }

    public void setColor(int i) {
        this.mColor = i;
        invalidate();
    }

    public int getPower() {
        return this.mPower;
    }
}
