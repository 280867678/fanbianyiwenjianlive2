package com.gg.ssp.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;

public class SspRoundProgressBar extends View {
    private Paint a;
    private int b;
    private int c;
    private int d;
    private float e;
    private int f;
    private float g;
    private int h;
    private int i;
    private boolean j;
    private int k;

    public SspRoundProgressBar(Context context) {
        this(context, null);
    }

    public SspRoundProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SspRoundProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.b = Color.parseColor("#929292");
        this.c = Color.parseColor("#FFFFFF");
        this.d = Color.parseColor("#00000000");
        this.h = 100;
        this.j = false;
        this.k = 0;
        this.a = new Paint();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        float f2 = (float) width;
        int i2 = (int) (f2 - (this.e / 2.0f));
        this.a.setColor(this.b);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.e);
        this.a.setAntiAlias(true);
        float height = (float) (getHeight() / 2);
        float f3 = (float) i2;
        canvas.drawCircle(f2, height, f3, this.a);
        this.a.setColor(this.d);
        this.a.setStyle(Paint.Style.FILL);
        this.a.setAntiAlias(true);
        canvas.drawCircle(f2, height, f3 - (this.e / 2.0f), this.a);
        this.a.setStrokeWidth(this.e);
        this.a.setColor(this.c);
        float f4 = (float) (width - i2);
        float f5 = (float) (width + i2);
        RectF rectF = new RectF(f4, f4, f5, f5);
        int i3 = this.k;
        if (i3 == 0) {
            this.a.setStyle(Paint.Style.STROKE);
            canvas.drawArc(rectF, -90.0f, (float) ((this.i * 360) / this.h), false, this.a);
        } else if (i3 == 1) {
            this.a.setStyle(Paint.Style.FILL);
            int i4 = this.i;
            if (i4 != 0) {
                canvas.drawArc(rectF, -90.0f, (float) ((i4 * 360) / this.h), true, this.a);
            }
        }
        this.a.setStrokeWidth(0.0f);
        this.a.setColor(this.f);
        this.a.setTextSize(this.g);
        this.a.setTypeface(Typeface.DEFAULT_BOLD);
        int i5 = (int) ((((float) this.i) / ((float) this.h)) * 100.0f);
        if (this.j && this.k == 0 && i5 != 0) {
            Paint paint = this.a;
            float measureText = paint.measureText(i5 + "%");
            canvas.drawText(i5 + "%", f2 - (measureText / 2.0f), f2 + (this.g / 2.0f), this.a);
        }
    }

    public Paint getPaint() {
        return this.a;
    }

    public void setPaint(Paint paint) {
        this.a = paint;
    }

    public int getRoundColor() {
        return this.b;
    }

    public void setRoundColor(int i2) {
        this.b = i2;
    }

    public int getRoundProgressColor() {
        return this.c;
    }

    public void setRoundProgressColor(int i2) {
        this.c = i2;
    }

    public float getRoundWidth() {
        return this.e;
    }

    public void setRoundWidth(float f2) {
        this.e = f2;
    }

    public int getTextColor() {
        return this.f;
    }

    public void setTextColor(int i2) {
        this.f = i2;
    }

    public float getTextSize() {
        return this.g;
    }

    public void setTextSize(float f2) {
        this.g = f2;
    }

    public synchronized int getMax() {
        return this.h;
    }

    public synchronized void setMax(int i2) {
        if (i2 >= 0) {
            this.h = i2;
        } else {
            throw new IllegalArgumentException("max must more than 0");
        }
    }

    public synchronized int getProgress() {
        return this.i;
    }

    public synchronized void setProgress(int i2) {
        if (i2 >= 0) {
            if (i2 > this.h) {
                this.i = i2;
            }
            if (i2 <= this.h) {
                this.i = i2;
                postInvalidate();
            }
        } else {
            throw new IllegalArgumentException("progress must more than 0");
        }
    }

    public void setDisplayText(boolean z) {
        this.j = z;
    }

    public int getStyle() {
        return this.k;
    }

    public void setStyle(int i2) {
        this.k = i2;
    }
}
