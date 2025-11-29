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
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;

/* loaded from: classes2.dex */
public class CircleView extends View {
    public static final Property<CircleView, Float> A0 = new a(Float.class, "innerCircleRadiusProgress");
    public static final Property<CircleView, Float> B0 = new b(Float.class, "outerCircleRadiusProgress");
    private Bitmap t0;
    private Canvas u0;
    private int z0;
    private int o0 = -43230;
    private int p0 = -16121;
    private ArgbEvaluator q0 = new ArgbEvaluator();
    private Paint r0 = new Paint();
    private Paint s0 = new Paint();
    private float v0 = 0.0f;
    private float w0 = 0.0f;
    private int x0 = 0;
    private int y0 = 0;

    /* loaded from: classes2.dex */
    static class a extends Property<CircleView, Float> {
        a(Class cls, String str) {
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

    /* loaded from: classes2.dex */
    static class b extends Property<CircleView, Float> {
        b(Class cls, String str) {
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
        a();
    }

    private void a() {
        this.r0.setStyle(Paint.Style.FILL);
        this.s0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    private void b() {
        this.r0.setColor(((Integer) this.q0.evaluate((float) d.a((float) d.a(this.v0, 0.5d, 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.o0), Integer.valueOf(this.p0))).intValue());
    }

    public float getInnerCircleRadiusProgress() {
        return this.w0;
    }

    public float getOuterCircleRadiusProgress() {
        return this.v0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.u0.drawColor(ViewCompat.s, PorterDuff.Mode.CLEAR);
        this.u0.drawCircle(getWidth() / 2, getHeight() / 2, this.v0 * this.z0, this.r0);
        this.u0.drawCircle(getWidth() / 2, getHeight() / 2, this.w0 * this.z0, this.s0);
        canvas.drawBitmap(this.t0, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.x0;
        if (i4 != 0 && (i3 = this.y0) != 0) {
            setMeasuredDimension(i4, i3);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.z0 = i / 2;
        this.t0 = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.u0 = new Canvas(this.t0);
    }

    public void setEndColor(@ColorInt int i) {
        this.p0 = i;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f) {
        this.w0 = f;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f) {
        this.v0 = f;
        b();
        postInvalidate();
    }

    public void setStartColor(@ColorInt int i) {
        this.o0 = i;
        invalidate();
    }

    public void a(int i, int i2) {
        this.x0 = i;
        this.y0 = i2;
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
