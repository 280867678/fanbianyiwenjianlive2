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
    public static final Property<CircleView, Float> f20682a = new C5356a(Float.class, "innerCircleRadiusProgress");

    /* renamed from: b */
    public static final Property<CircleView, Float> f20683b = new C5357b(Float.class, "outerCircleRadiusProgress");

    /* renamed from: h */
    private Bitmap f20689h;

    /* renamed from: i */
    private Canvas f20690i;

    /* renamed from: n */
    private int f20695n;

    /* renamed from: c */
    private int f20684c = -43230;

    /* renamed from: d */
    private int f20685d = -16121;

    /* renamed from: e */
    private ArgbEvaluator f20686e = new ArgbEvaluator();

    /* renamed from: f */
    private Paint f20687f = new Paint();

    /* renamed from: g */
    private Paint f20688g = new Paint();

    /* renamed from: j */
    private float f20691j = 0.0f;

    /* renamed from: k */
    private float f20692k = 0.0f;

    /* renamed from: l */
    private int f20693l = 0;

    /* renamed from: m */
    private int f20694m = 0;

    /* renamed from: com.like.CircleView$a */
    /* loaded from: classes.dex */
    static class C5356a extends Property<CircleView, Float> {
        C5356a(Class cls, String str) {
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
    static class C5357b extends Property<CircleView, Float> {
        C5357b(Class cls, String str) {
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
        m8812a();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m8812a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m8812a();
    }

    /* renamed from: a */
    private void m8812a() {
        this.f20687f.setStyle(Paint.Style.FILL);
        this.f20688g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* renamed from: c */
    private void m8810c() {
        this.f20687f.setColor(((Integer) this.f20686e.evaluate((float) C5364e.m8774g((float) C5364e.m8780a(this.f20691j, 0.5d, 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f20684c), Integer.valueOf(this.f20685d))).intValue());
    }

    /* renamed from: b */
    public void m8811b(int i, int i2) {
        this.f20693l = i;
        this.f20694m = i2;
        invalidate();
    }

    public float getInnerCircleRadiusProgress() {
        return this.f20692k;
    }

    public float getOuterCircleRadiusProgress() {
        return this.f20691j;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f20690i.drawColor(16777215, PorterDuff.Mode.CLEAR);
        this.f20690i.drawCircle(getWidth() / 2, getHeight() / 2, this.f20691j * this.f20695n, this.f20687f);
        this.f20690i.drawCircle(getWidth() / 2, getHeight() / 2, this.f20692k * this.f20695n, this.f20688g);
        canvas.drawBitmap(this.f20689h, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f20693l;
        if (i4 == 0 || (i3 = this.f20694m) == 0) {
            return;
        }
        setMeasuredDimension(i4, i3);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f20695n = i / 2;
        this.f20689h = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f20690i = new Canvas(this.f20689h);
    }

    public void setEndColor(int i) {
        this.f20685d = i;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f) {
        this.f20692k = f;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f) {
        this.f20691j = f;
        m8810c();
        postInvalidate();
    }

    public void setStartColor(int i) {
        this.f20684c = i;
        invalidate();
    }
}
