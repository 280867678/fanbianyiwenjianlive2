package com.umeng.socialize.shareboard;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes5.dex */
class IndicatorView extends View {

    /* renamed from: a */
    private int f51519a;

    /* renamed from: b */
    private int f51520b;

    /* renamed from: c */
    private int f51521c;

    /* renamed from: d */
    private int f51522d;

    /* renamed from: e */
    private float f51523e;

    /* renamed from: f */
    private Paint f51524f;

    /* renamed from: g */
    private Paint f51525g;

    public IndicatorView(Context context) {
        super(context);
    }

    public IndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public IndicatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @TargetApi(21)
    public IndicatorView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(m22788c(i), m22787d(i2));
    }

    /* renamed from: c */
    private int m22788c(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i2 = this.f51519a;
        int i3 = this.f51521c;
        int i4 = paddingLeft + (i2 * i3 * 2) + (this.f51520b * (i3 - 1));
        this.f51523e = ((getMeasuredWidth() - i4) / 2.0f) + getPaddingLeft();
        if (mode == 1073741824) {
            return Math.max(i4, size);
        }
        return mode == Integer.MIN_VALUE ? Math.min(i4, size) : i4;
    }

    /* renamed from: d */
    private int m22787d(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = getPaddingTop() + getPaddingBottom() + (this.f51519a * 2);
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f51524f != null && this.f51525g != null) {
            float f = this.f51523e + this.f51519a;
            int i = 0;
            while (i < this.f51521c) {
                int i2 = this.f51519a;
                canvas.drawCircle(f, i2, i2, i == this.f51522d ? this.f51524f : this.f51525g);
                f += this.f51520b + (this.f51519a * 2);
                i++;
            }
        }
    }

    /* renamed from: a */
    public void m22792a(int i) {
        this.f51522d = i;
        invalidate();
    }

    /* renamed from: b */
    public void m22790b(int i) {
        this.f51521c = i;
        invalidate();
    }

    /* renamed from: a */
    public void m22791a(int i, int i2) {
        this.f51520b = m22793a(i2);
        this.f51519a = m22793a(i);
    }

    /* renamed from: b */
    public void m22789b(int i, int i2) {
        this.f51524f = new Paint();
        this.f51524f.setStyle(Paint.Style.FILL);
        this.f51524f.setAntiAlias(true);
        this.f51524f.setColor(i2);
        this.f51525g = new Paint();
        this.f51525g.setStyle(Paint.Style.FILL);
        this.f51525g.setAntiAlias(true);
        this.f51525g.setColor(i);
    }

    /* renamed from: a */
    protected int m22793a(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
