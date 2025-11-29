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
    public static final Property<CircleView, Float> f20228a = new C5258a(Float.class, "innerCircleRadiusProgress");

    /* renamed from: b */
    public static final Property<CircleView, Float> f20229b = new C5259b(Float.class, "outerCircleRadiusProgress");

    /* renamed from: h */
    private Bitmap f20235h;

    /* renamed from: i */
    private Canvas f20236i;

    /* renamed from: n */
    private int f20241n;

    /* renamed from: c */
    private int f20230c = -43230;

    /* renamed from: d */
    private int f20231d = -16121;

    /* renamed from: e */
    private ArgbEvaluator f20232e = new ArgbEvaluator();

    /* renamed from: f */
    private Paint f20233f = new Paint();

    /* renamed from: g */
    private Paint f20234g = new Paint();

    /* renamed from: j */
    private float f20237j = 0.0f;

    /* renamed from: k */
    private float f20238k = 0.0f;

    /* renamed from: l */
    private int f20239l = 0;

    /* renamed from: m */
    private int f20240m = 0;

    /* renamed from: com.like.CircleView$a */
    /* loaded from: classes.dex */
    static class C5258a extends Property<CircleView, Float> {
        C5258a(Class cls, String str) {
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
    static class C5259b extends Property<CircleView, Float> {
        C5259b(Class cls, String str) {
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
        m23329a();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m23329a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m23329a();
    }

    /* renamed from: a */
    private void m23329a() {
        this.f20233f.setStyle(Paint.Style.FILL);
        this.f20234g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* renamed from: c */
    private void m23330c() {
        this.f20233f.setColor(((Integer) this.f20232e.evaluate((float) C5266e.m23369g((float) C5266e.m23363a(this.f20237j, 0.5d, 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f20230c), Integer.valueOf(this.f20231d))).intValue());
    }

    /* renamed from: b */
    public void mo19165b(int i, int i2) {
        this.f20239l = i;
        this.f20240m = i2;
        invalidate();
    }

    public float getInnerCircleRadiusProgress() {
        return this.f20238k;
    }

    public float getOuterCircleRadiusProgress() {
        return this.f20237j;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f20236i.drawColor(16777215, PorterDuff.Mode.CLEAR);
        this.f20236i.drawCircle(getWidth() / 2, getHeight() / 2, this.f20237j * this.f20241n, this.f20233f);
        this.f20236i.drawCircle(getWidth() / 2, getHeight() / 2, this.f20238k * this.f20241n, this.f20234g);
        canvas.drawBitmap(this.f20235h, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f20239l;
        if (i4 == 0 || (i3 = this.f20240m) == 0) {
            return;
        }
        setMeasuredDimension(i4, i3);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f20241n = i / 2;
        this.f20235h = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f20236i = new Canvas(this.f20235h);
    }

    public void setEndColor(int i) {
        this.f20231d = i;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f) {
        this.f20238k = f;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f) {
        this.f20237j = f;
        m23330c();
        postInvalidate();
    }

    public void setStartColor(int i) {
        this.f20230c = i;
        invalidate();
    }
}
