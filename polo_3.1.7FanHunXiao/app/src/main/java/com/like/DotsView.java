package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.ColorInt;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import p067e.p265o.C4723d;

/* loaded from: classes.dex */
public class DotsView extends View {

    /* renamed from: t */
    public static final Property<DotsView, Float> f3972t = new C1636a(Float.class, "dotsProgress");

    /* renamed from: b */
    public int f3973b;

    /* renamed from: c */
    public int f3974c;

    /* renamed from: d */
    public int f3975d;

    /* renamed from: e */
    public int f3976e;

    /* renamed from: f */
    public int f3977f;

    /* renamed from: g */
    public int f3978g;

    /* renamed from: h */
    public final Paint[] f3979h;

    /* renamed from: i */
    public int f3980i;

    /* renamed from: j */
    public int f3981j;

    /* renamed from: k */
    public float f3982k;

    /* renamed from: l */
    public float f3983l;

    /* renamed from: m */
    public float f3984m;

    /* renamed from: n */
    public float f3985n;

    /* renamed from: o */
    public float f3986o;

    /* renamed from: p */
    public float f3987p;

    /* renamed from: q */
    public float f3988q;

    /* renamed from: r */
    public float f3989r;

    /* renamed from: s */
    public ArgbEvaluator f3990s;

    /* renamed from: com.like.DotsView$a */
    /* loaded from: classes.dex */
    public static class C1636a extends Property<DotsView, Float> {
        public C1636a(Class cls, String str) {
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
        this.f3973b = -16121;
        this.f3974c = -26624;
        this.f3975d = -43230;
        this.f3976e = -769226;
        this.f3977f = 0;
        this.f3978g = 0;
        this.f3979h = new Paint[4];
        this.f3985n = 0.0f;
        this.f3986o = 0.0f;
        this.f3987p = 0.0f;
        this.f3988q = 0.0f;
        this.f3989r = 0.0f;
        this.f3990s = new ArgbEvaluator();
        m18719a();
    }

    /* renamed from: a */
    public final void m18719a() {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.f3979h;
            if (i < paintArr.length) {
                paintArr[i] = new Paint();
                this.f3979h[i].setStyle(Paint.Style.FILL);
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public final void m18716b(Canvas canvas) {
        for (int i = 0; i < 7; i++) {
            double d = this.f3980i;
            double d2 = this.f3986o;
            double d3 = i * 51;
            Double.isNaN(d3);
            double d4 = (d3 * 3.141592653589793d) / 180.0d;
            double cos = Math.cos(d4);
            Double.isNaN(d2);
            Double.isNaN(d);
            double d5 = this.f3981j;
            double d6 = this.f3986o;
            double sin = Math.sin(d4);
            Double.isNaN(d6);
            Double.isNaN(d5);
            float f = this.f3987p;
            Paint[] paintArr = this.f3979h;
            canvas.drawCircle((int) (d + (d2 * cos)), (int) (d5 + (d6 * sin)), f, paintArr[i % paintArr.length]);
        }
    }

    /* renamed from: c */
    public final void m18715c() {
        float f = this.f3985n;
        if (f < 0.5f) {
            float a = (float) C4723d.m4913a(f, 0.0d, 0.5d, 0.0d, 1.0d);
            this.f3979h[0].setColor(((Integer) this.f3990s.evaluate(a, Integer.valueOf(this.f3973b), Integer.valueOf(this.f3974c))).intValue());
            this.f3979h[1].setColor(((Integer) this.f3990s.evaluate(a, Integer.valueOf(this.f3974c), Integer.valueOf(this.f3975d))).intValue());
            this.f3979h[2].setColor(((Integer) this.f3990s.evaluate(a, Integer.valueOf(this.f3975d), Integer.valueOf(this.f3976e))).intValue());
            this.f3979h[3].setColor(((Integer) this.f3990s.evaluate(a, Integer.valueOf(this.f3976e), Integer.valueOf(this.f3973b))).intValue());
            return;
        }
        float a2 = (float) C4723d.m4913a(f, 0.5d, 1.0d, 0.0d, 1.0d);
        this.f3979h[0].setColor(((Integer) this.f3990s.evaluate(a2, Integer.valueOf(this.f3974c), Integer.valueOf(this.f3975d))).intValue());
        this.f3979h[1].setColor(((Integer) this.f3990s.evaluate(a2, Integer.valueOf(this.f3975d), Integer.valueOf(this.f3976e))).intValue());
        this.f3979h[2].setColor(((Integer) this.f3990s.evaluate(a2, Integer.valueOf(this.f3976e), Integer.valueOf(this.f3973b))).intValue());
        this.f3979h[3].setColor(((Integer) this.f3990s.evaluate(a2, Integer.valueOf(this.f3973b), Integer.valueOf(this.f3974c))).intValue());
    }

    /* renamed from: d */
    public final void m18714d() {
        float f = this.f3985n;
        if (f < 0.3f) {
            this.f3989r = (float) C4723d.m4913a(f, 0.0d, 0.30000001192092896d, 0.0d, this.f3983l);
        } else {
            this.f3989r = this.f3983l;
        }
        float f2 = this.f3985n;
        if (f2 == 0.0f) {
            this.f3988q = 0.0f;
        } else if (f2 < 0.2d) {
            this.f3988q = this.f3984m;
        } else if (f2 < 0.5d) {
            double d = f2;
            float f3 = this.f3984m;
            double d2 = f3;
            Double.isNaN(d2);
            this.f3988q = (float) C4723d.m4913a(d, 0.20000000298023224d, 0.5d, f3, d2 * 0.3d);
        } else {
            this.f3988q = (float) C4723d.m4913a(f2, 0.5d, 1.0d, this.f3984m * 0.3f, 0.0d);
        }
    }

    /* renamed from: e */
    public final void m18713e() {
        float f;
        float f2 = this.f3985n;
        if (f2 < 0.3f) {
            this.f3986o = (float) C4723d.m4913a(f2, 0.0d, 0.30000001192092896d, 0.0d, this.f3982k * 0.8f);
        } else {
            this.f3986o = (float) C4723d.m4913a(f2, 0.30000001192092896d, 1.0d, 0.8f * f, this.f3982k);
        }
        float f3 = this.f3985n;
        if (f3 == 0.0f) {
            this.f3987p = 0.0f;
        } else if (f3 < 0.7d) {
            this.f3987p = this.f3984m;
        } else {
            this.f3987p = (float) C4723d.m4913a(f3, 0.699999988079071d, 1.0d, this.f3984m, 0.0d);
        }
    }

    public float getCurrentProgress() {
        return this.f3985n;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        m18716b(canvas);
        m18718a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f3977f;
        if (i4 != 0 && (i3 = this.f3978g) != 0) {
            setMeasuredDimension(i4, i3);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i / 2;
        this.f3980i = i5;
        this.f3981j = i2 / 2;
        this.f3984m = 5.0f;
        this.f3982k = i5 - (this.f3984m * 2.0f);
        this.f3983l = this.f3982k * 0.8f;
    }

    public void setColors(@ColorInt int i, @ColorInt int i2) {
        this.f3973b = i;
        this.f3974c = i2;
        this.f3975d = i;
        this.f3976e = i2;
        invalidate();
    }

    public void setCurrentProgress(float f) {
        this.f3985n = f;
        m18714d();
        m18713e();
        m18715c();
        m18717b();
        postInvalidate();
    }

    public void setSize(int i, int i2) {
        this.f3977f = i;
        this.f3978g = i2;
        invalidate();
    }

    /* renamed from: a */
    public final void m18718a(Canvas canvas) {
        int i = 0;
        while (i < 7) {
            double d = this.f3980i;
            double d2 = this.f3989r;
            double d3 = (i * 51) - 10;
            Double.isNaN(d3);
            double d4 = (d3 * 3.141592653589793d) / 180.0d;
            double cos = Math.cos(d4);
            Double.isNaN(d2);
            Double.isNaN(d);
            double d5 = this.f3981j;
            double d6 = this.f3989r;
            double sin = Math.sin(d4);
            Double.isNaN(d6);
            Double.isNaN(d5);
            float f = this.f3988q;
            Paint[] paintArr = this.f3979h;
            i++;
            canvas.drawCircle((int) (d + (d2 * cos)), (int) (d5 + (d6 * sin)), f, paintArr[i % paintArr.length]);
        }
    }

    /* renamed from: b */
    public final void m18717b() {
        int a = (int) C4723d.m4913a((float) C4723d.m4914a(this.f3985n, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.f3979h[0].setAlpha(a);
        this.f3979h[1].setAlpha(a);
        this.f3979h[2].setAlpha(a);
        this.f3979h[3].setAlpha(a);
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3973b = -16121;
        this.f3974c = -26624;
        this.f3975d = -43230;
        this.f3976e = -769226;
        this.f3977f = 0;
        this.f3978g = 0;
        this.f3979h = new Paint[4];
        this.f3985n = 0.0f;
        this.f3986o = 0.0f;
        this.f3987p = 0.0f;
        this.f3988q = 0.0f;
        this.f3989r = 0.0f;
        this.f3990s = new ArgbEvaluator();
        m18719a();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3973b = -16121;
        this.f3974c = -26624;
        this.f3975d = -43230;
        this.f3976e = -769226;
        this.f3977f = 0;
        this.f3978g = 0;
        this.f3979h = new Paint[4];
        this.f3985n = 0.0f;
        this.f3986o = 0.0f;
        this.f3987p = 0.0f;
        this.f3988q = 0.0f;
        this.f3989r = 0.0f;
        this.f3990s = new ArgbEvaluator();
        m18719a();
    }
}
