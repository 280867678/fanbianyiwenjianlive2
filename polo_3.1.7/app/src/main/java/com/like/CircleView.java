package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.support.annotation.ColorInt;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import e.o.d;

/* loaded from: classes.dex */
public class CircleView extends View {
    public static final Property<CircleView, Float> n = new a(Float.class, "innerCircleRadiusProgress");
    public static final Property<CircleView, Float> o = new b(Float.class, "outerCircleRadiusProgress");

    /* renamed from: g  reason: collision with root package name */
    public Bitmap f2798g;

    /* renamed from: h  reason: collision with root package name */
    public Canvas f2799h;
    public int m;

    /* renamed from: b  reason: collision with root package name */
    public int f2793b = -43230;

    /* renamed from: c  reason: collision with root package name */
    public int f2794c = -16121;

    /* renamed from: d  reason: collision with root package name */
    public ArgbEvaluator f2795d = new ArgbEvaluator();

    /* renamed from: e  reason: collision with root package name */
    public Paint f2796e = new Paint();

    /* renamed from: f  reason: collision with root package name */
    public Paint f2797f = new Paint();

    /* renamed from: i  reason: collision with root package name */
    public float f2800i = 0.0f;
    public float j = 0.0f;
    public int k = 0;
    public int l = 0;

    /* loaded from: classes.dex */
    public static class a extends Property<CircleView, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getInnerCircleRadiusProgress());
        }

        /* renamed from: a */
        public void set(CircleView circleView, Float f2) {
            circleView.setInnerCircleRadiusProgress(f2.floatValue());
        }
    }

    /* loaded from: classes.dex */
    public static class b extends Property<CircleView, Float> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getOuterCircleRadiusProgress());
        }

        /* renamed from: a */
        public void set(CircleView circleView, Float f2) {
            circleView.setOuterCircleRadiusProgress(f2.floatValue());
        }
    }

    public CircleView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        this.f2796e.setStyle(Paint.Style.FILL);
        this.f2797f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void b() {
        this.f2796e.setColor(((Integer) this.f2795d.evaluate((float) d.a((float) d.a(this.f2800i, 0.5d, 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f2793b), Integer.valueOf(this.f2794c))).intValue());
    }

    public float getInnerCircleRadiusProgress() {
        return this.j;
    }

    public float getOuterCircleRadiusProgress() {
        return this.f2800i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f2799h.drawColor(ViewCompat.MEASURED_SIZE_MASK, PorterDuff.Mode.CLEAR);
        this.f2799h.drawCircle(getWidth() / 2, getHeight() / 2, this.f2800i * this.m, this.f2796e);
        this.f2799h.drawCircle(getWidth() / 2, getHeight() / 2, this.j * this.m, this.f2797f);
        canvas.drawBitmap(this.f2798g, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        super.onMeasure(i2, i3);
        int i5 = this.k;
        if (i5 != 0 && (i4 = this.l) != 0) {
            setMeasuredDimension(i5, i4);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.m = i2 / 2;
        this.f2798g = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f2799h = new Canvas(this.f2798g);
    }

    public void setEndColor(@ColorInt int i2) {
        this.f2794c = i2;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f2) {
        this.j = f2;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f2) {
        this.f2800i = f2;
        b();
        postInvalidate();
    }

    public void setSize(int i2, int i3) {
        this.k = i2;
        this.l = i3;
        invalidate();
    }

    public void setStartColor(@ColorInt int i2) {
        this.f2793b = i2;
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }
}
