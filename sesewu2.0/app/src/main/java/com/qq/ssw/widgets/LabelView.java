package com.qq.ssw.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import tencent.p314jb.C2640a;

/* renamed from: com.qq.ssw.widgets.LabelView */
/* loaded from: classes.dex */
public class LabelView extends View {

    /* renamed from: a */
    public String f3173a;

    /* renamed from: b */
    public int f3174b;

    /* renamed from: c */
    public float f3175c;

    /* renamed from: d */
    public boolean f3176d;

    /* renamed from: e */
    public boolean f3177e;

    /* renamed from: f */
    public boolean f3178f;

    /* renamed from: g */
    public int f3179g;

    /* renamed from: h */
    public float f3180h;

    /* renamed from: i */
    public float f3181i;

    /* renamed from: j */
    public int f3182j;

    /* renamed from: k */
    public Paint f3183k;

    /* renamed from: l */
    public Paint f3184l;

    /* renamed from: m */
    public Path f3185m;

    public LabelView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public int m11355a(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public final void m11354b(int i, float f, Canvas canvas, float f2, boolean z) {
        canvas.save();
        float f3 = i / 2.0f;
        canvas.rotate(f, f3, f3);
        float f4 = (this.f3181i * 2.0f) + f2;
        if (z) {
            f4 = -f4;
        }
        float ascent = ((i / 2) - ((this.f3183k.ascent() + this.f3183k.descent()) / 2.0f)) + (f4 / 2.0f);
        canvas.drawText(this.f3178f ? this.f3173a.toUpperCase() : this.f3173a, (((i - getPaddingLeft()) - getPaddingRight()) / 2) + getPaddingLeft(), ascent, this.f3183k);
        canvas.restore();
    }

    /* renamed from: c */
    public final void m11353c(int i, float f, Canvas canvas, boolean z) {
        canvas.save();
        float f2 = i / 2.0f;
        canvas.rotate(f, f2, f2);
        float ascent = ((i / 2) - ((this.f3183k.ascent() + this.f3183k.descent()) / 2.0f)) + (z ? (-i) / 4 : i / 4);
        canvas.drawText(this.f3178f ? this.f3173a.toUpperCase() : this.f3173a, (((i - getPaddingLeft()) - getPaddingRight()) / 2) + getPaddingLeft(), ascent, this.f3183k);
        canvas.restore();
    }

    public int getBgColor() {
        return this.f3179g;
    }

    public int getGravity() {
        return this.f3182j;
    }

    public float getMinSize() {
        return this.f3180h;
    }

    public float getPadding() {
        return this.f3181i;
    }

    public String getText() {
        return this.f3173a;
    }

    public int getTextColor() {
        return this.f3174b;
    }

    public float getTextSize() {
        return this.f3175c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int height = getHeight();
        this.f3183k.setColor(this.f3174b);
        this.f3183k.setTextSize(this.f3175c);
        this.f3183k.setFakeBoldText(this.f3176d);
        this.f3184l.setColor(this.f3179g);
        float descent = this.f3183k.descent() - this.f3183k.ascent();
        if (this.f3177e) {
            int i = this.f3182j;
            if (i == 51) {
                this.f3185m.reset();
                this.f3185m.moveTo(0.0f, 0.0f);
                float f = height;
                this.f3185m.lineTo(0.0f, f);
                this.f3185m.lineTo(f, 0.0f);
                this.f3185m.close();
                canvas.drawPath(this.f3185m, this.f3184l);
                m11353c(height, -45.0f, canvas, true);
            } else if (i == 53) {
                this.f3185m.reset();
                float f2 = height;
                this.f3185m.moveTo(f2, 0.0f);
                this.f3185m.lineTo(0.0f, 0.0f);
                this.f3185m.lineTo(f2, f2);
                this.f3185m.close();
                canvas.drawPath(this.f3185m, this.f3184l);
                m11353c(height, 45.0f, canvas, true);
            } else if (i == 83) {
                this.f3185m.reset();
                float f3 = height;
                this.f3185m.moveTo(0.0f, f3);
                this.f3185m.lineTo(0.0f, 0.0f);
                this.f3185m.lineTo(f3, f3);
                this.f3185m.close();
                canvas.drawPath(this.f3185m, this.f3184l);
                m11353c(height, 45.0f, canvas, false);
            } else if (i == 85) {
                this.f3185m.reset();
                float f4 = height;
                this.f3185m.moveTo(f4, f4);
                this.f3185m.lineTo(0.0f, f4);
                this.f3185m.lineTo(f4, 0.0f);
                this.f3185m.close();
                canvas.drawPath(this.f3185m, this.f3184l);
                m11353c(height, -45.0f, canvas, false);
            }
        } else {
            double sqrt = Math.sqrt(2.0d) * ((this.f3181i * 2.0f) + descent);
            int i2 = this.f3182j;
            if (i2 == 51) {
                this.f3185m.reset();
                float f5 = (float) (height - sqrt);
                this.f3185m.moveTo(0.0f, f5);
                float f6 = height;
                this.f3185m.lineTo(0.0f, f6);
                this.f3185m.lineTo(f6, 0.0f);
                this.f3185m.lineTo(f5, 0.0f);
                this.f3185m.close();
                canvas.drawPath(this.f3185m, this.f3184l);
                m11354b(height, -45.0f, canvas, descent, true);
            } else if (i2 == 53) {
                this.f3185m.reset();
                this.f3185m.moveTo(0.0f, 0.0f);
                this.f3185m.lineTo((float) sqrt, 0.0f);
                float f7 = height;
                this.f3185m.lineTo(f7, (float) (height - sqrt));
                this.f3185m.lineTo(f7, f7);
                this.f3185m.close();
                canvas.drawPath(this.f3185m, this.f3184l);
                m11354b(height, 45.0f, canvas, descent, true);
            } else if (i2 == 83) {
                this.f3185m.reset();
                this.f3185m.moveTo(0.0f, 0.0f);
                this.f3185m.lineTo(0.0f, (float) sqrt);
                float f8 = height;
                this.f3185m.lineTo((float) (height - sqrt), f8);
                this.f3185m.lineTo(f8, f8);
                this.f3185m.close();
                canvas.drawPath(this.f3185m, this.f3184l);
                m11354b(height, 45.0f, canvas, descent, false);
            } else if (i2 == 85) {
                this.f3185m.reset();
                float f9 = height;
                this.f3185m.moveTo(0.0f, f9);
                float f10 = (float) sqrt;
                this.f3185m.lineTo(f10, f9);
                this.f3185m.lineTo(f9, f10);
                this.f3185m.lineTo(f9, 0.0f);
                this.f3185m.close();
                canvas.drawPath(this.f3185m, this.f3184l);
                m11354b(height, -45.0f, canvas, descent, false);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            this.f3183k.setColor(this.f3174b);
            this.f3183k.setTextSize(this.f3175c);
            Paint paint = this.f3183k;
            int sqrt = (int) (Math.sqrt(2.0d) * (paddingRight + ((int) paint.measureText(this.f3173a + ""))));
            if (mode == Integer.MIN_VALUE) {
                sqrt = Math.min(sqrt, size);
            }
            size = Math.max((int) this.f3180h, sqrt);
        }
        setMeasuredDimension(size, size);
    }

    public void setBgColor(int i) {
        this.f3179g = i;
        invalidate();
    }

    public void setFillTriangle(boolean z) {
        this.f3177e = z;
        invalidate();
    }

    public void setGravity(int i) {
        this.f3182j = i;
    }

    public void setMinSize(float f) {
        this.f3180h = m11355a(f);
        invalidate();
    }

    public void setPadding(float f) {
        this.f3181i = m11355a(f);
        invalidate();
    }

    public void setText(String str) {
        this.f3173a = str;
        invalidate();
    }

    public void setTextAllCaps(boolean z) {
        this.f3178f = z;
        invalidate();
    }

    public void setTextBold(boolean z) {
        this.f3176d = z;
        invalidate();
    }

    public void setTextColor(int i) {
        this.f3174b = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f3175c = (int) ((f * getResources().getDisplayMetrics().scaledDensity) + 0.5f);
        invalidate();
    }

    public LabelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3183k = new Paint(1);
        this.f3184l = new Paint(1);
        this.f3185m = new Path();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2640a.f11760a);
        this.f3173a = obtainStyledAttributes.getString(5);
        this.f3174b = obtainStyledAttributes.getColor(8, Color.parseColor("#ffffff"));
        this.f3175c = obtainStyledAttributes.getDimension(9, (int) ((getResources().getDisplayMetrics().scaledDensity * 11.0f) + 0.5f));
        this.f3176d = obtainStyledAttributes.getBoolean(7, true);
        this.f3178f = obtainStyledAttributes.getBoolean(6, true);
        this.f3177e = obtainStyledAttributes.getBoolean(1, false);
        this.f3179g = obtainStyledAttributes.getColor(0, Color.parseColor("#FF4081"));
        this.f3180h = obtainStyledAttributes.getDimension(3, m11355a(this.f3177e ? 35.0f : 50.0f));
        this.f3181i = obtainStyledAttributes.getDimension(4, m11355a(3.5f));
        this.f3182j = obtainStyledAttributes.getInt(2, 51);
        obtainStyledAttributes.recycle();
        this.f3183k.setTextAlign(Paint.Align.CENTER);
    }
}
