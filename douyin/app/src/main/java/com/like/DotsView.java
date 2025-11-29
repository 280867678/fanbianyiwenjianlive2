package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import androidx.annotation.ColorInt;

/* loaded from: classes2.dex */
public class DotsView extends View {
    private static final int G0 = 7;
    private static final int H0 = 51;
    public static final Property<DotsView, Float> I0 = new a(Float.class, "dotsProgress");
    private float A0;
    private float B0;
    private float C0;
    private float D0;
    private float E0;
    private ArgbEvaluator F0;
    private int o0;
    private int p0;
    private int q0;
    private int r0;
    private int s0;
    private int t0;
    private final Paint[] u0;
    private int v0;
    private int w0;
    private float x0;
    private float y0;
    private float z0;

    /* loaded from: classes2.dex */
    static class a extends Property<DotsView, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(DotsView dotsView) {
            return Float.valueOf(dotsView.getCurrentProgress());
        }

        /* renamed from: a */
        public void set(DotsView dotsView, Float f) {
            dotsView.setCurrentProgress(f.floatValue());
        }
    }

    public DotsView(Context context) {
        super(context);
        this.o0 = -16121;
        this.p0 = -26624;
        this.q0 = -43230;
        this.r0 = -769226;
        this.s0 = 0;
        this.t0 = 0;
        this.u0 = new Paint[4];
        this.A0 = 0.0f;
        this.B0 = 0.0f;
        this.C0 = 0.0f;
        this.D0 = 0.0f;
        this.E0 = 0.0f;
        this.F0 = new ArgbEvaluator();
        a();
    }

    private void a() {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.u0;
            if (i < paintArr.length) {
                paintArr[i] = new Paint();
                this.u0[i].setStyle(Paint.Style.FILL);
                i++;
            } else {
                return;
            }
        }
    }

    private void b(Canvas canvas) {
        for (int i = 0; i < 7; i++) {
            double d2 = ((i * 51) * 3.141592653589793d) / 180.0d;
            float f = this.C0;
            Paint[] paintArr = this.u0;
            canvas.drawCircle((int) (this.v0 + (this.B0 * Math.cos(d2))), (int) (this.w0 + (this.B0 * Math.sin(d2))), f, paintArr[i % paintArr.length]);
        }
    }

    private void c() {
        float f = this.A0;
        if (f < 0.5f) {
            float a2 = (float) d.a(f, 0.0d, 0.5d, 0.0d, 1.0d);
            this.u0[0].setColor(((Integer) this.F0.evaluate(a2, Integer.valueOf(this.o0), Integer.valueOf(this.p0))).intValue());
            this.u0[1].setColor(((Integer) this.F0.evaluate(a2, Integer.valueOf(this.p0), Integer.valueOf(this.q0))).intValue());
            this.u0[2].setColor(((Integer) this.F0.evaluate(a2, Integer.valueOf(this.q0), Integer.valueOf(this.r0))).intValue());
            this.u0[3].setColor(((Integer) this.F0.evaluate(a2, Integer.valueOf(this.r0), Integer.valueOf(this.o0))).intValue());
            return;
        }
        float a3 = (float) d.a(f, 0.5d, 1.0d, 0.0d, 1.0d);
        this.u0[0].setColor(((Integer) this.F0.evaluate(a3, Integer.valueOf(this.p0), Integer.valueOf(this.q0))).intValue());
        this.u0[1].setColor(((Integer) this.F0.evaluate(a3, Integer.valueOf(this.q0), Integer.valueOf(this.r0))).intValue());
        this.u0[2].setColor(((Integer) this.F0.evaluate(a3, Integer.valueOf(this.r0), Integer.valueOf(this.o0))).intValue());
        this.u0[3].setColor(((Integer) this.F0.evaluate(a3, Integer.valueOf(this.o0), Integer.valueOf(this.p0))).intValue());
    }

    private void d() {
        float f = this.A0;
        if (f < 0.3f) {
            this.E0 = (float) d.a(f, 0.0d, 0.30000001192092896d, 0.0d, this.y0);
        } else {
            this.E0 = this.y0;
        }
        float f2 = this.A0;
        if (f2 == 0.0f) {
            this.D0 = 0.0f;
        } else if (f2 < 0.2d) {
            this.D0 = this.z0;
        } else if (f2 < 0.5d) {
            double d2 = f2;
            float f3 = this.z0;
            this.D0 = (float) d.a(d2, 0.20000000298023224d, 0.5d, f3, f3 * 0.3d);
        } else {
            this.D0 = (float) d.a(f2, 0.5d, 1.0d, this.z0 * 0.3f, 0.0d);
        }
    }

    private void e() {
        float f;
        float f2 = this.A0;
        if (f2 < 0.3f) {
            this.B0 = (float) d.a(f2, 0.0d, 0.30000001192092896d, 0.0d, this.x0 * 0.8f);
        } else {
            this.B0 = (float) d.a(f2, 0.30000001192092896d, 1.0d, 0.8f * f, this.x0);
        }
        float f3 = this.A0;
        if (f3 == 0.0f) {
            this.C0 = 0.0f;
        } else if (f3 < 0.7d) {
            this.C0 = this.z0;
        } else {
            this.C0 = (float) d.a(f3, 0.699999988079071d, 1.0d, this.z0, 0.0d);
        }
    }

    public float getCurrentProgress() {
        return this.A0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        b(canvas);
        a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.s0;
        if (i4 != 0 && (i3 = this.t0) != 0) {
            setMeasuredDimension(i4, i3);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i / 2;
        this.v0 = i5;
        this.w0 = i2 / 2;
        this.z0 = 5.0f;
        this.x0 = i5 - (this.z0 * 2.0f);
        this.y0 = this.x0 * 0.8f;
    }

    public void setCurrentProgress(float f) {
        this.A0 = f;
        d();
        e();
        c();
        b();
        postInvalidate();
    }

    private void a(Canvas canvas) {
        int i = 0;
        while (i < 7) {
            double d2 = (((i * 51) - 10) * 3.141592653589793d) / 180.0d;
            float f = this.D0;
            Paint[] paintArr = this.u0;
            i++;
            canvas.drawCircle((int) (this.v0 + (this.E0 * Math.cos(d2))), (int) (this.w0 + (this.E0 * Math.sin(d2))), f, paintArr[i % paintArr.length]);
        }
    }

    private void b() {
        int a2 = (int) d.a((float) d.a(this.A0, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.u0[0].setAlpha(a2);
        this.u0[1].setAlpha(a2);
        this.u0[2].setAlpha(a2);
        this.u0[3].setAlpha(a2);
    }

    public void a(@ColorInt int i, @ColorInt int i2) {
        this.o0 = i;
        this.p0 = i2;
        this.q0 = i;
        this.r0 = i2;
        invalidate();
    }

    public void b(int i, int i2) {
        this.s0 = i;
        this.t0 = i2;
        invalidate();
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0 = -16121;
        this.p0 = -26624;
        this.q0 = -43230;
        this.r0 = -769226;
        this.s0 = 0;
        this.t0 = 0;
        this.u0 = new Paint[4];
        this.A0 = 0.0f;
        this.B0 = 0.0f;
        this.C0 = 0.0f;
        this.D0 = 0.0f;
        this.E0 = 0.0f;
        this.F0 = new ArgbEvaluator();
        a();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = -16121;
        this.p0 = -26624;
        this.q0 = -43230;
        this.r0 = -769226;
        this.s0 = 0;
        this.t0 = 0;
        this.u0 = new Paint[4];
        this.A0 = 0.0f;
        this.B0 = 0.0f;
        this.C0 = 0.0f;
        this.D0 = 0.0f;
        this.E0 = 0.0f;
        this.F0 = new ArgbEvaluator();
        a();
    }
}
