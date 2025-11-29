package com.hex.wanshiwu.widgets;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class EatBeansView extends BaseView {

    /* renamed from: b */
    public Paint f32378b;

    /* renamed from: c */
    public Paint f32379c;

    /* renamed from: a */
    public int f32377a = 5;

    /* renamed from: d */
    public float f32380d = 0.0f;

    /* renamed from: e */
    public float f32381e = 0.0f;

    /* renamed from: f */
    public float f32382f = 5.0f;

    /* renamed from: g */
    public float f32383g = 60.0f;

    /* renamed from: h */
    public float f32384h = 0.0f;

    /* renamed from: i */
    public float f32385i = 10.0f;

    /* renamed from: j */
    public float f32386j = 34.0f;

    /* renamed from: k */
    public float f32387k = this.f32386j;

    /* renamed from: l */
    public float f32388l = 360.0f - (this.f32387k * 2.0f);

    public EatBeansView(Context context) {
        super(context);
    }

    @Override // com.hex.wanshiwu.widgets.BaseView
    /* renamed from: a */
    public void mo8798a() {
        m8795b();
    }

    @Override // com.hex.wanshiwu.widgets.BaseView
    /* renamed from: a */
    public void mo8797a(Animator animator) {
    }

    /* renamed from: b */
    public final void m8795b() {
        this.f32378b = new Paint();
        this.f32378b.setAntiAlias(true);
        this.f32378b.setStyle(Paint.Style.FILL);
        this.f32378b.setColor(-1);
        this.f32379c = new Paint();
        this.f32379c.setAntiAlias(true);
        this.f32379c.setStyle(Paint.Style.FILL);
        this.f32379c.setColor(-1);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.f32382f;
        float f2 = this.f32383g;
        float f3 = this.f32384h;
        float f4 = f + f2 + f3;
        float f5 = f + f3;
        float f6 = this.f32381e;
        canvas.drawArc(new RectF(f5, (f6 / 2.0f) - (f2 / 2.0f), f4, (f6 / 2.0f) + (f2 / 2.0f)), this.f32387k, this.f32388l, true, this.f32378b);
        float f7 = this.f32382f + this.f32384h;
        float f8 = this.f32383g;
        canvas.drawCircle(f7 + (f8 / 2.0f), (this.f32381e / 2.0f) - (f8 / 4.0f), this.f32385i / 2.0f, this.f32379c);
        int i = (int) ((((this.f32380d - (this.f32382f * 2.0f)) - this.f32383g) / this.f32385i) / 2.0f);
        for (int i2 = 0; i2 < i; i2++) {
            float f9 = this.f32385i;
            float f10 = (i * i2) + (f9 / 2.0f) + this.f32382f + this.f32383g;
            if (f10 > f4) {
                canvas.drawCircle(f10, this.f32381e / 2.0f, f9 / 2.0f, this.f32378b);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f32380d = getMeasuredWidth();
        this.f32381e = getMeasuredHeight();
    }

    public void setEyeColor(int i) {
        this.f32379c.setColor(i);
        postInvalidate();
    }

    public void setViewColor(int i) {
        this.f32378b.setColor(i);
        postInvalidate();
    }

    @Override // com.hex.wanshiwu.widgets.BaseView
    /* renamed from: a */
    public void mo8796a(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f32384h = ((this.f32380d - (this.f32382f * 2.0f)) - this.f32383g) * floatValue;
        float f = this.f32386j;
        int i = this.f32377a;
        this.f32387k = f * (1.0f - ((i * floatValue) - ((int) (floatValue * i))));
        this.f32388l = 360.0f - (this.f32387k * 2.0f);
        invalidate();
    }

    public EatBeansView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EatBeansView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
