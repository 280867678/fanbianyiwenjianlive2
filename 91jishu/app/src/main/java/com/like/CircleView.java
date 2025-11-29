package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;

/* loaded from: classes.dex */
public class CircleView extends View {

    /* renamed from: a */
    public static final Property<CircleView, Float> f20509a = new C5283a(Float.class, "innerCircleRadiusProgress");

    /* renamed from: b */
    public static final Property<CircleView, Float> f20510b = new C5284b(Float.class, "outerCircleRadiusProgress");

    /* renamed from: h */
    private Bitmap f20516h;

    /* renamed from: i */
    private Canvas f20517i;

    /* renamed from: n */
    private int f20522n;

    /* renamed from: c */
    private int f20511c = -43230;

    /* renamed from: d */
    private int f20512d = -16121;

    /* renamed from: e */
    private ArgbEvaluator f20513e = new ArgbEvaluator();

    /* renamed from: f */
    private Paint f20514f = new Paint();

    /* renamed from: g */
    private Paint f20515g = new Paint();

    /* renamed from: j */
    private float f20518j = 0.0f;

    /* renamed from: k */
    private float f20519k = 0.0f;

    /* renamed from: l */
    private int f20520l = 0;

    /* renamed from: m */
    private int f20521m = 0;

    /* renamed from: com.like.CircleView$a */
    /* loaded from: classes.dex */
    static class C5283a extends Property<CircleView, Float> {
        C5283a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getInnerCircleRadiusProgress());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(CircleView circleView, Float f) {
            circleView.setInnerCircleRadiusProgress(f.floatValue());
        }
    }

    /* renamed from: com.like.CircleView$b */
    /* loaded from: classes.dex */
    static class C5284b extends Property<CircleView, Float> {
        C5284b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getOuterCircleRadiusProgress());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(CircleView circleView, Float f) {
            circleView.setOuterCircleRadiusProgress(f.floatValue());
        }
    }

    public CircleView(Context context) {
        super(context);
        m7902a();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m7902a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m7902a();
    }

    /* renamed from: a */
    private void m7902a() {
        this.f20514f.setStyle(Paint.Style.FILL);
        this.f20515g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* renamed from: c */
    private void m7900c() {
        this.f20514f.setColor(((Integer) this.f20513e.evaluate((float) C5291e.m7864g((float) C5291e.m7870a(this.f20518j, 0.5d, 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f20511c), Integer.valueOf(this.f20512d))).intValue());
    }

    /* renamed from: b */
    public void m7901b(int i, int i2) {
        this.f20520l = i;
        this.f20521m = i2;
        invalidate();
    }

    public float getInnerCircleRadiusProgress() {
        return this.f20519k;
    }

    public float getOuterCircleRadiusProgress() {
        return this.f20518j;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f20517i.drawColor(16777215, PorterDuff.Mode.CLEAR);
        this.f20517i.drawCircle(getWidth() / 2, getHeight() / 2, this.f20518j * this.f20522n, this.f20514f);
        this.f20517i.drawCircle(getWidth() / 2, getHeight() / 2, this.f20519k * this.f20522n, this.f20515g);
        canvas.drawBitmap(this.f20516h, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f20520l;
        if (i4 == 0 || (i3 = this.f20521m) == 0) {
            return;
        }
        setMeasuredDimension(i4, i3);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f20522n = i / 2;
        this.f20516h = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f20517i = new Canvas(this.f20516h);
    }

    public void setEndColor(int i) {
        this.f20512d = i;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f) {
        this.f20519k = f;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f) {
        this.f20518j = f;
        m7900c();
        postInvalidate();
    }

    public void setStartColor(int i) {
        this.f20511c = i;
        invalidate();
    }
}
