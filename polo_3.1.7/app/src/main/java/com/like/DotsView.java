package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.ColorInt;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import e.o.d;

/* loaded from: classes.dex */
public class DotsView extends View {
    public static final Property<DotsView, Float> t = new a(Float.class, "dotsProgress");

    /* renamed from: b  reason: collision with root package name */
    public int f2801b;

    /* renamed from: c  reason: collision with root package name */
    public int f2802c;

    /* renamed from: d  reason: collision with root package name */
    public int f2803d;

    /* renamed from: e  reason: collision with root package name */
    public int f2804e;

    /* renamed from: f  reason: collision with root package name */
    public int f2805f;

    /* renamed from: g  reason: collision with root package name */
    public int f2806g;

    /* renamed from: h  reason: collision with root package name */
    public final Paint[] f2807h;

    /* renamed from: i  reason: collision with root package name */
    public int f2808i;
    public int j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public ArgbEvaluator s;

    /* loaded from: classes.dex */
    public static class a extends Property<DotsView, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(DotsView dotsView) {
            return Float.valueOf(dotsView.getCurrentProgress());
        }

        /* renamed from: a */
        public void set(DotsView dotsView, Float f2) {
            dotsView.setCurrentProgress(f2.floatValue());
        }
    }

    public DotsView(Context context) {
        super(context);
        this.f2801b = -16121;
        this.f2802c = -26624;
        this.f2803d = -43230;
        this.f2804e = -769226;
        this.f2805f = 0;
        this.f2806g = 0;
        this.f2807h = new Paint[4];
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = new ArgbEvaluator();
        a();
    }

    public final void a() {
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.f2807h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint();
                this.f2807h[i2].setStyle(Paint.Style.FILL);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void b(Canvas canvas) {
        for (int i2 = 0; i2 < 7; i2++) {
            double d2 = this.f2808i;
            double d3 = this.o;
            double d4 = i2 * 51;
            Double.isNaN(d4);
            double d5 = (d4 * 3.141592653589793d) / 180.0d;
            double cos = Math.cos(d5);
            Double.isNaN(d3);
            Double.isNaN(d2);
            double d6 = this.j;
            double d7 = this.o;
            double sin = Math.sin(d5);
            Double.isNaN(d7);
            Double.isNaN(d6);
            float f2 = this.p;
            Paint[] paintArr = this.f2807h;
            canvas.drawCircle((int) (d2 + (d3 * cos)), (int) (d6 + (d7 * sin)), f2, paintArr[i2 % paintArr.length]);
        }
    }

    public final void c() {
        float f2 = this.n;
        if (f2 < 0.5f) {
            float a2 = (float) d.a(f2, 0.0d, 0.5d, 0.0d, 1.0d);
            this.f2807h[0].setColor(((Integer) this.s.evaluate(a2, Integer.valueOf(this.f2801b), Integer.valueOf(this.f2802c))).intValue());
            this.f2807h[1].setColor(((Integer) this.s.evaluate(a2, Integer.valueOf(this.f2802c), Integer.valueOf(this.f2803d))).intValue());
            this.f2807h[2].setColor(((Integer) this.s.evaluate(a2, Integer.valueOf(this.f2803d), Integer.valueOf(this.f2804e))).intValue());
            this.f2807h[3].setColor(((Integer) this.s.evaluate(a2, Integer.valueOf(this.f2804e), Integer.valueOf(this.f2801b))).intValue());
            return;
        }
        float a3 = (float) d.a(f2, 0.5d, 1.0d, 0.0d, 1.0d);
        this.f2807h[0].setColor(((Integer) this.s.evaluate(a3, Integer.valueOf(this.f2802c), Integer.valueOf(this.f2803d))).intValue());
        this.f2807h[1].setColor(((Integer) this.s.evaluate(a3, Integer.valueOf(this.f2803d), Integer.valueOf(this.f2804e))).intValue());
        this.f2807h[2].setColor(((Integer) this.s.evaluate(a3, Integer.valueOf(this.f2804e), Integer.valueOf(this.f2801b))).intValue());
        this.f2807h[3].setColor(((Integer) this.s.evaluate(a3, Integer.valueOf(this.f2801b), Integer.valueOf(this.f2802c))).intValue());
    }

    public final void d() {
        float f2 = this.n;
        if (f2 < 0.3f) {
            this.r = (float) d.a(f2, 0.0d, 0.30000001192092896d, 0.0d, this.l);
        } else {
            this.r = this.l;
        }
        float f3 = this.n;
        if (f3 == 0.0f) {
            this.q = 0.0f;
        } else if (f3 < 0.2d) {
            this.q = this.m;
        } else if (f3 < 0.5d) {
            double d2 = f3;
            float f4 = this.m;
            double d3 = f4;
            Double.isNaN(d3);
            this.q = (float) d.a(d2, 0.20000000298023224d, 0.5d, f4, d3 * 0.3d);
        } else {
            this.q = (float) d.a(f3, 0.5d, 1.0d, this.m * 0.3f, 0.0d);
        }
    }

    public final void e() {
        float f2;
        float f3 = this.n;
        if (f3 < 0.3f) {
            this.o = (float) d.a(f3, 0.0d, 0.30000001192092896d, 0.0d, this.k * 0.8f);
        } else {
            this.o = (float) d.a(f3, 0.30000001192092896d, 1.0d, 0.8f * f2, this.k);
        }
        float f4 = this.n;
        if (f4 == 0.0f) {
            this.p = 0.0f;
        } else if (f4 < 0.7d) {
            this.p = this.m;
        } else {
            this.p = (float) d.a(f4, 0.699999988079071d, 1.0d, this.m, 0.0d);
        }
    }

    public float getCurrentProgress() {
        return this.n;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        b(canvas);
        a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        super.onMeasure(i2, i3);
        int i5 = this.f2805f;
        if (i5 != 0 && (i4 = this.f2806g) != 0) {
            setMeasuredDimension(i5, i4);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        int i6 = i2 / 2;
        this.f2808i = i6;
        this.j = i3 / 2;
        this.m = 5.0f;
        this.k = i6 - (this.m * 2.0f);
        this.l = this.k * 0.8f;
    }

    public void setColors(@ColorInt int i2, @ColorInt int i3) {
        this.f2801b = i2;
        this.f2802c = i3;
        this.f2803d = i2;
        this.f2804e = i3;
        invalidate();
    }

    public void setCurrentProgress(float f2) {
        this.n = f2;
        d();
        e();
        c();
        b();
        postInvalidate();
    }

    public void setSize(int i2, int i3) {
        this.f2805f = i2;
        this.f2806g = i3;
        invalidate();
    }

    public final void a(Canvas canvas) {
        int i2 = 0;
        while (i2 < 7) {
            double d2 = this.f2808i;
            double d3 = this.r;
            double d4 = (i2 * 51) - 10;
            Double.isNaN(d4);
            double d5 = (d4 * 3.141592653589793d) / 180.0d;
            double cos = Math.cos(d5);
            Double.isNaN(d3);
            Double.isNaN(d2);
            double d6 = this.j;
            double d7 = this.r;
            double sin = Math.sin(d5);
            Double.isNaN(d7);
            Double.isNaN(d6);
            float f2 = this.q;
            Paint[] paintArr = this.f2807h;
            i2++;
            canvas.drawCircle((int) (d2 + (d3 * cos)), (int) (d6 + (d7 * sin)), f2, paintArr[i2 % paintArr.length]);
        }
    }

    public final void b() {
        int a2 = (int) d.a((float) d.a(this.n, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.f2807h[0].setAlpha(a2);
        this.f2807h[1].setAlpha(a2);
        this.f2807h[2].setAlpha(a2);
        this.f2807h[3].setAlpha(a2);
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2801b = -16121;
        this.f2802c = -26624;
        this.f2803d = -43230;
        this.f2804e = -769226;
        this.f2805f = 0;
        this.f2806g = 0;
        this.f2807h = new Paint[4];
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = new ArgbEvaluator();
        a();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2801b = -16121;
        this.f2802c = -26624;
        this.f2803d = -43230;
        this.f2804e = -769226;
        this.f2805f = 0;
        this.f2806g = 0;
        this.f2807h = new Paint[4];
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = new ArgbEvaluator();
        a();
    }
}
