package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.support.annotation.ColorInt;
import android.support.p001v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import p067e.p265o.C4723d;

/* loaded from: classes.dex */
public class CircleView extends View {

    /* renamed from: n */
    public static final Property<CircleView, Float> f3958n = new C1634a(Float.class, "innerCircleRadiusProgress");

    /* renamed from: o */
    public static final Property<CircleView, Float> f3959o = new C1635b(Float.class, "outerCircleRadiusProgress");

    /* renamed from: g */
    public Bitmap f3965g;

    /* renamed from: h */
    public Canvas f3966h;

    /* renamed from: m */
    public int f3971m;

    /* renamed from: b */
    public int f3960b = -43230;

    /* renamed from: c */
    public int f3961c = -16121;

    /* renamed from: d */
    public ArgbEvaluator f3962d = new ArgbEvaluator();

    /* renamed from: e */
    public Paint f3963e = new Paint();

    /* renamed from: f */
    public Paint f3964f = new Paint();

    /* renamed from: i */
    public float f3967i = 0.0f;

    /* renamed from: j */
    public float f3968j = 0.0f;

    /* renamed from: k */
    public int f3969k = 0;

    /* renamed from: l */
    public int f3970l = 0;

    /* renamed from: com.like.CircleView$a */
    /* loaded from: classes.dex */
    public static class C1634a extends Property<CircleView, Float> {
        public C1634a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getInnerCircleRadiusProgress());
        }

        /* renamed from: a */
        public void set(CircleView circleView, Float f) {
            circleView.setInnerCircleRadiusProgress(f.floatValue());
        }
    }

    /* renamed from: com.like.CircleView$b */
    /* loaded from: classes.dex */
    public static class C1635b extends Property<CircleView, Float> {
        public C1635b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getOuterCircleRadiusProgress());
        }

        /* renamed from: a */
        public void set(CircleView circleView, Float f) {
            circleView.setOuterCircleRadiusProgress(f.floatValue());
        }
    }

    public CircleView(Context context) {
        super(context);
        m18725a();
    }

    /* renamed from: a */
    public final void m18725a() {
        this.f3963e.setStyle(Paint.Style.FILL);
        this.f3964f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* renamed from: b */
    public final void m18724b() {
        this.f3963e.setColor(((Integer) this.f3962d.evaluate((float) C4723d.m4913a((float) C4723d.m4914a(this.f3967i, 0.5d, 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f3960b), Integer.valueOf(this.f3961c))).intValue());
    }

    public float getInnerCircleRadiusProgress() {
        return this.f3968j;
    }

    public float getOuterCircleRadiusProgress() {
        return this.f3967i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f3966h.drawColor(ViewCompat.MEASURED_SIZE_MASK, PorterDuff.Mode.CLEAR);
        this.f3966h.drawCircle(getWidth() / 2, getHeight() / 2, this.f3967i * this.f3971m, this.f3963e);
        this.f3966h.drawCircle(getWidth() / 2, getHeight() / 2, this.f3968j * this.f3971m, this.f3964f);
        canvas.drawBitmap(this.f3965g, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f3969k;
        if (i4 != 0 && (i3 = this.f3970l) != 0) {
            setMeasuredDimension(i4, i3);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f3971m = i / 2;
        this.f3965g = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f3966h = new Canvas(this.f3965g);
    }

    public void setEndColor(@ColorInt int i) {
        this.f3961c = i;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f) {
        this.f3968j = f;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f) {
        this.f3967i = f;
        m18724b();
        postInvalidate();
    }

    public void setSize(int i, int i2) {
        this.f3969k = i;
        this.f3970l = i2;
        invalidate();
    }

    public void setStartColor(@ColorInt int i) {
        this.f3960b = i;
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18725a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m18725a();
    }
}
