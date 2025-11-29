package com.hex.wanshiwu.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import us.ljj.vip01.C5413R;

/* loaded from: classes2.dex */
public class LabelView extends View {

    /* renamed from: a */
    public String f32389a;

    /* renamed from: b */
    public int f32390b;

    /* renamed from: c */
    public float f32391c;

    /* renamed from: d */
    public boolean f32392d;

    /* renamed from: e */
    public boolean f32393e;

    /* renamed from: f */
    public boolean f32394f;

    /* renamed from: g */
    public int f32395g;

    /* renamed from: h */
    public float f32396h;

    /* renamed from: i */
    public float f32397i;

    /* renamed from: j */
    public int f32398j;

    /* renamed from: k */
    public Paint f32399k;

    /* renamed from: l */
    public Paint f32400l;

    /* renamed from: m */
    public Path f32401m;

    public LabelView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m8790a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.LabelView);
        this.f32389a = obtainStyledAttributes.getString(5);
        this.f32390b = obtainStyledAttributes.getColor(8, Color.parseColor("#ffffff"));
        this.f32391c = obtainStyledAttributes.getDimension(9, m8789b(11.0f));
        this.f32392d = obtainStyledAttributes.getBoolean(7, true);
        this.f32394f = obtainStyledAttributes.getBoolean(6, true);
        this.f32393e = obtainStyledAttributes.getBoolean(1, false);
        this.f32395g = obtainStyledAttributes.getColor(0, Color.parseColor("#FF4081"));
        this.f32396h = obtainStyledAttributes.getDimension(3, m8794a(this.f32393e ? 35.0f : 50.0f));
        this.f32397i = obtainStyledAttributes.getDimension(4, m8794a(3.5f));
        this.f32398j = obtainStyledAttributes.getInt(2, 51);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public int m8789b(float f) {
        return (int) ((f * getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public int getBgColor() {
        return this.f32395g;
    }

    public int getGravity() {
        return this.f32398j;
    }

    public float getMinSize() {
        return this.f32396h;
    }

    public float getPadding() {
        return this.f32397i;
    }

    public String getText() {
        return this.f32389a;
    }

    public int getTextColor() {
        return this.f32390b;
    }

    public float getTextSize() {
        return this.f32391c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int height = getHeight();
        this.f32399k.setColor(this.f32390b);
        this.f32399k.setTextSize(this.f32391c);
        this.f32399k.setFakeBoldText(this.f32392d);
        this.f32400l.setColor(this.f32395g);
        float descent = this.f32399k.descent() - this.f32399k.ascent();
        if (this.f32393e) {
            int i = this.f32398j;
            if (i == 51) {
                this.f32401m.reset();
                this.f32401m.moveTo(0.0f, 0.0f);
                float f = height;
                this.f32401m.lineTo(0.0f, f);
                this.f32401m.lineTo(f, 0.0f);
                this.f32401m.close();
                canvas.drawPath(this.f32401m, this.f32400l);
                m8791a(height, -45.0f, canvas, true);
            } else if (i == 53) {
                this.f32401m.reset();
                float f2 = height;
                this.f32401m.moveTo(f2, 0.0f);
                this.f32401m.lineTo(0.0f, 0.0f);
                this.f32401m.lineTo(f2, f2);
                this.f32401m.close();
                canvas.drawPath(this.f32401m, this.f32400l);
                m8791a(height, 45.0f, canvas, true);
            } else if (i == 83) {
                this.f32401m.reset();
                float f3 = height;
                this.f32401m.moveTo(0.0f, f3);
                this.f32401m.lineTo(0.0f, 0.0f);
                this.f32401m.lineTo(f3, f3);
                this.f32401m.close();
                canvas.drawPath(this.f32401m, this.f32400l);
                m8791a(height, 45.0f, canvas, false);
            } else if (i == 85) {
                this.f32401m.reset();
                float f4 = height;
                this.f32401m.moveTo(f4, f4);
                this.f32401m.lineTo(0.0f, f4);
                this.f32401m.lineTo(f4, 0.0f);
                this.f32401m.close();
                canvas.drawPath(this.f32401m, this.f32400l);
                m8791a(height, -45.0f, canvas, false);
            }
        } else {
            double sqrt = ((this.f32397i * 2.0f) + descent) * Math.sqrt(2.0d);
            int i2 = this.f32398j;
            if (i2 == 51) {
                this.f32401m.reset();
                float f5 = (float) (height - sqrt);
                this.f32401m.moveTo(0.0f, f5);
                float f6 = height;
                this.f32401m.lineTo(0.0f, f6);
                this.f32401m.lineTo(f6, 0.0f);
                this.f32401m.lineTo(f5, 0.0f);
                this.f32401m.close();
                canvas.drawPath(this.f32401m, this.f32400l);
                m8792a(height, -45.0f, canvas, descent, true);
            } else if (i2 == 53) {
                this.f32401m.reset();
                this.f32401m.moveTo(0.0f, 0.0f);
                this.f32401m.lineTo((float) sqrt, 0.0f);
                float f7 = height;
                this.f32401m.lineTo(f7, (float) (height - sqrt));
                this.f32401m.lineTo(f7, f7);
                this.f32401m.close();
                canvas.drawPath(this.f32401m, this.f32400l);
                m8792a(height, 45.0f, canvas, descent, true);
            } else if (i2 == 83) {
                this.f32401m.reset();
                this.f32401m.moveTo(0.0f, 0.0f);
                this.f32401m.lineTo(0.0f, (float) sqrt);
                float f8 = height;
                this.f32401m.lineTo((float) (height - sqrt), f8);
                this.f32401m.lineTo(f8, f8);
                this.f32401m.close();
                canvas.drawPath(this.f32401m, this.f32400l);
                m8792a(height, 45.0f, canvas, descent, false);
            } else if (i2 == 85) {
                this.f32401m.reset();
                float f9 = height;
                this.f32401m.moveTo(0.0f, f9);
                float f10 = (float) sqrt;
                this.f32401m.lineTo(f10, f9);
                this.f32401m.lineTo(f9, f10);
                this.f32401m.lineTo(f9, 0.0f);
                this.f32401m.close();
                canvas.drawPath(this.f32401m, this.f32400l);
                m8792a(height, -45.0f, canvas, descent, false);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int a = m8793a(i);
        setMeasuredDimension(a, a);
    }

    public void setBgColor(int i) {
        this.f32395g = i;
        invalidate();
    }

    public void setFillTriangle(boolean z) {
        this.f32393e = z;
        invalidate();
    }

    public void setGravity(int i) {
        this.f32398j = i;
    }

    public void setMinSize(float f) {
        this.f32396h = m8794a(f);
        invalidate();
    }

    public void setPadding(float f) {
        this.f32397i = m8794a(f);
        invalidate();
    }

    public void setText(String str) {
        this.f32389a = str;
        invalidate();
    }

    public void setTextAllCaps(boolean z) {
        this.f32394f = z;
        invalidate();
    }

    public void setTextBold(boolean z) {
        this.f32392d = z;
        invalidate();
    }

    public void setTextColor(int i) {
        this.f32390b = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f32391c = m8789b(f);
        invalidate();
    }

    public LabelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32399k = new Paint(1);
        this.f32400l = new Paint(1);
        this.f32401m = new Path();
        m8790a(context, attributeSet);
        this.f32399k.setTextAlign(Paint.Align.CENTER);
    }

    /* renamed from: a */
    public final void m8792a(int i, float f, Canvas canvas, float f2, boolean z) {
        canvas.save();
        float f3 = i / 2.0f;
        canvas.rotate(f, f3, f3);
        canvas.drawText(this.f32394f ? this.f32389a.toUpperCase() : this.f32389a, getPaddingLeft() + (((i - getPaddingLeft()) - getPaddingRight()) / 2), ((i / 2) - ((this.f32399k.descent() + this.f32399k.ascent()) / 2.0f)) + (z ? (-(f2 + (this.f32397i * 2.0f))) / 2.0f : (f2 + (this.f32397i * 2.0f)) / 2.0f), this.f32399k);
        canvas.restore();
    }

    /* renamed from: a */
    public final void m8791a(int i, float f, Canvas canvas, boolean z) {
        canvas.save();
        float f2 = i / 2.0f;
        canvas.rotate(f, f2, f2);
        canvas.drawText(this.f32394f ? this.f32389a.toUpperCase() : this.f32389a, getPaddingLeft() + (((i - getPaddingLeft()) - getPaddingRight()) / 2), ((i / 2) - ((this.f32399k.descent() + this.f32399k.ascent()) / 2.0f)) + (z ? (-i) / 4 : i / 4), this.f32399k);
        canvas.restore();
    }

    /* renamed from: a */
    public final int m8793a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        this.f32399k.setColor(this.f32390b);
        this.f32399k.setTextSize(this.f32391c);
        Paint paint = this.f32399k;
        int measureText = (int) ((paddingLeft + ((int) paint.measureText(this.f32389a + ""))) * Math.sqrt(2.0d));
        if (mode == Integer.MIN_VALUE) {
            measureText = Math.min(measureText, size);
        }
        return Math.max((int) this.f32396h, measureText);
    }

    /* renamed from: a */
    public int m8794a(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }
}
