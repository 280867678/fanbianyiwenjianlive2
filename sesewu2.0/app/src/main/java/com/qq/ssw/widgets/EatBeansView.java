package com.qq.ssw.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;

/* renamed from: com.qq.ssw.widgets.EatBeansView */
/* loaded from: classes.dex */
public class EatBeansView extends BaseView {

    /* renamed from: a */
    public Paint f3163a;

    /* renamed from: b */
    public Paint f3164b;

    /* renamed from: c */
    public float f3165c = 0.0f;

    /* renamed from: d */
    public float f3166d = 0.0f;

    /* renamed from: e */
    public float f3167e = 5.0f;

    /* renamed from: f */
    public float f3168f = 60.0f;

    /* renamed from: g */
    public float f3169g = 10.0f;

    /* renamed from: h */
    public float f3170h = 34.0f;

    /* renamed from: i */
    public float f3171i = 34.0f;

    /* renamed from: j */
    public float f3172j = 292.0f;

    public EatBeansView(Context context) {
        super(context);
    }

    @Override // com.p003qq.ssw.widgets.BaseView
    /* renamed from: a */
    public void mo11356a() {
        Paint paint = new Paint();
        this.f3163a = paint;
        paint.setAntiAlias(true);
        this.f3163a.setStyle(Paint.Style.FILL);
        this.f3163a.setColor(-1);
        Paint paint2 = new Paint();
        this.f3164b = paint2;
        paint2.setAntiAlias(true);
        this.f3164b.setStyle(Paint.Style.FILL);
        this.f3164b.setColor(-1);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.f3167e + this.f3168f + 0.0f;
        float f2 = this.f3166d;
        float f3 = this.f3168f;
        canvas.drawArc(new RectF(this.f3167e + 0.0f, (f2 / 2.0f) - (f3 / 2.0f), f, (f3 / 2.0f) + (f2 / 2.0f)), this.f3171i, this.f3172j, true, this.f3163a);
        float f4 = this.f3168f;
        canvas.drawCircle((f4 / 2.0f) + this.f3167e + 0.0f, (this.f3166d / 2.0f) - (f4 / 4.0f), this.f3169g / 2.0f, this.f3164b);
        int i = (int) ((((this.f3165c - (this.f3167e * 2.0f)) - this.f3168f) / this.f3169g) / 2.0f);
        for (int i2 = 0; i2 < i; i2++) {
            float f5 = this.f3169g;
            float f6 = (f5 / 2.0f) + (i * i2) + this.f3167e + this.f3168f;
            if (f6 > f) {
                canvas.drawCircle(f6, this.f3166d / 2.0f, f5 / 2.0f, this.f3163a);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f3165c = getMeasuredWidth();
        this.f3166d = getMeasuredHeight();
    }

    public void setEyeColor(int i) {
        this.f3164b.setColor(i);
        postInvalidate();
    }

    public void setViewColor(int i) {
        this.f3163a.setColor(i);
        postInvalidate();
    }

    public EatBeansView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EatBeansView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
