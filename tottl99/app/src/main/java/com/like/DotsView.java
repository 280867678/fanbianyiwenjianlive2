package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;

/* loaded from: classes.dex */
public class DotsView extends View {

    /* renamed from: a */
    public static final Property<DotsView, Float> f20242a = new C5260a(Float.class, "dotsProgress");

    /* renamed from: b */
    private int f20243b;

    /* renamed from: c */
    private int f20244c;

    /* renamed from: d */
    private int f20245d;

    /* renamed from: e */
    private int f20246e;

    /* renamed from: f */
    private int f20247f;

    /* renamed from: g */
    private int f20248g;

    /* renamed from: h */
    private final Paint[] f20249h;

    /* renamed from: i */
    private int f20250i;

    /* renamed from: j */
    private int f20251j;

    /* renamed from: k */
    private float f20252k;

    /* renamed from: l */
    private float f20253l;

    /* renamed from: m */
    private float f20254m;

    /* renamed from: n */
    private float f20255n;

    /* renamed from: o */
    private float f20256o;

    /* renamed from: p */
    private float f20257p;

    /* renamed from: q */
    private float f20258q;

    /* renamed from: r */
    private float f20259r;

    /* renamed from: s */
    private ArgbEvaluator f20260s;

    /* renamed from: com.like.DotsView$a */
    /* loaded from: classes.dex */
    static class C5260a extends Property<DotsView, Float> {
        C5260a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(DotsView dotsView) {
            return Float.valueOf(dotsView.getCurrentProgress());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(DotsView dotsView, Float f) {
            dotsView.setCurrentProgress(f.floatValue());
        }
    }

    public DotsView(Context context) {
        super(context);
        this.f20243b = -16121;
        this.f20244c = -26624;
        this.f20245d = -43230;
        this.f20246e = -769226;
        this.f20247f = 0;
        this.f20248g = 0;
        this.f20249h = new Paint[4];
        this.f20255n = 0.0f;
        this.f20256o = 0.0f;
        this.f20257p = 0.0f;
        this.f20258q = 0.0f;
        this.f20259r = 0.0f;
        this.f20260s = new ArgbEvaluator();
        m23338c();
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20243b = -16121;
        this.f20244c = -26624;
        this.f20245d = -43230;
        this.f20246e = -769226;
        this.f20247f = 0;
        this.f20248g = 0;
        this.f20249h = new Paint[4];
        this.f20255n = 0.0f;
        this.f20256o = 0.0f;
        this.f20257p = 0.0f;
        this.f20258q = 0.0f;
        this.f20259r = 0.0f;
        this.f20260s = new ArgbEvaluator();
        m23338c();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f20243b = -16121;
        this.f20244c = -26624;
        this.f20245d = -43230;
        this.f20246e = -769226;
        this.f20247f = 0;
        this.f20248g = 0;
        this.f20249h = new Paint[4];
        this.f20255n = 0.0f;
        this.f20256o = 0.0f;
        this.f20257p = 0.0f;
        this.f20258q = 0.0f;
        this.f20259r = 0.0f;
        this.f20260s = new ArgbEvaluator();
        m23338c();
    }

    /* renamed from: a */
    private void m23336a(Canvas canvas) {
        int i = 0;
        while (i < 7) {
            double d = (((i * 51) - 10) * 3.141592653589793d) / 180.0d;
            float f = this.f20258q;
            Paint[] paintArr = this.f20249h;
            i++;
            canvas.drawCircle((int) (this.f20250i + (this.f20259r * Math.cos(d))), (int) (this.f20251j + (this.f20259r * Math.sin(d))), f, paintArr[i % paintArr.length]);
        }
    }

    /* renamed from: b */
    private void m23337b(Canvas canvas) {
        for (int i = 0; i < 7; i++) {
            double d = ((i * 51) * 3.141592653589793d) / 180.0d;
            float f = this.f20257p;
            Paint[] paintArr = this.f20249h;
            canvas.drawCircle((int) (this.f20250i + (this.f20256o * Math.cos(d))), (int) (this.f20251j + (this.f20256o * Math.sin(d))), f, paintArr[i % paintArr.length]);
        }
    }

    /* renamed from: c */
    private void m23338c() {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.f20249h;
            if (i < paintArr.length) {
                paintArr[i] = new Paint();
                this.f20249h[i].setStyle(Paint.Style.FILL);
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: f */
    private void m23339f() {
        int m23369g = (int) C5266e.m23369g((float) C5266e.m23363a(this.f20255n, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.f20249h[0].setAlpha(m23369g);
        this.f20249h[1].setAlpha(m23369g);
        this.f20249h[2].setAlpha(m23369g);
        this.f20249h[3].setAlpha(m23369g);
    }

    /* renamed from: g */
    private void m23340g() {
        float m23369g;
        Paint paint;
        ArgbEvaluator argbEvaluator;
        Integer valueOf;
        int i;
        float f = this.f20255n;
        if (f < 0.5f) {
            m23369g = (float) C5266e.m23369g(f, 0.0d, 0.5d, 0.0d, 1.0d);
            this.f20249h[0].setColor(((Integer) this.f20260s.evaluate(m23369g, Integer.valueOf(this.f20243b), Integer.valueOf(this.f20244c))).intValue());
            this.f20249h[1].setColor(((Integer) this.f20260s.evaluate(m23369g, Integer.valueOf(this.f20244c), Integer.valueOf(this.f20245d))).intValue());
            this.f20249h[2].setColor(((Integer) this.f20260s.evaluate(m23369g, Integer.valueOf(this.f20245d), Integer.valueOf(this.f20246e))).intValue());
            paint = this.f20249h[3];
            argbEvaluator = this.f20260s;
            valueOf = Integer.valueOf(this.f20246e);
            i = this.f20243b;
        } else {
            m23369g = (float) C5266e.m23369g(f, 0.5d, 1.0d, 0.0d, 1.0d);
            this.f20249h[0].setColor(((Integer) this.f20260s.evaluate(m23369g, Integer.valueOf(this.f20244c), Integer.valueOf(this.f20245d))).intValue());
            this.f20249h[1].setColor(((Integer) this.f20260s.evaluate(m23369g, Integer.valueOf(this.f20245d), Integer.valueOf(this.f20246e))).intValue());
            this.f20249h[2].setColor(((Integer) this.f20260s.evaluate(m23369g, Integer.valueOf(this.f20246e), Integer.valueOf(this.f20243b))).intValue());
            paint = this.f20249h[3];
            argbEvaluator = this.f20260s;
            valueOf = Integer.valueOf(this.f20243b);
            i = this.f20244c;
        }
        paint.setColor(((Integer) argbEvaluator.evaluate(m23369g, valueOf, Integer.valueOf(i))).intValue());
    }

    /* renamed from: h */
    private void m23341h() {
        double m23369g;
        float f;
        float f2 = this.f20255n;
        this.f20259r = f2 < 0.3f ? (float) C5266e.m23369g(f2, 0.0d, 0.30000001192092896d, 0.0d, this.f20253l) : this.f20253l;
        float f3 = this.f20255n;
        if (f3 == 0.0f) {
            this.f20258q = 0.0f;
            return;
        }
        if (f3 < 0.2d) {
            f = this.f20254m;
        } else {
            if (f3 < 0.5d) {
                double d = f3;
                float f4 = this.f20254m;
                m23369g = C5266e.m23369g(d, 0.20000000298023224d, 0.5d, f4, f4 * 0.3d);
            } else {
                m23369g = C5266e.m23369g(f3, 0.5d, 1.0d, this.f20254m * 0.3f, 0.0d);
            }
            f = (float) m23369g;
        }
        this.f20258q = f;
    }

    /* renamed from: i */
    private void m23342i() {
        float f;
        double m23369g;
        float f2 = this.f20255n;
        if (f2 < 0.3f) {
            m23369g = C5266e.m23369g(f2, 0.0d, 0.30000001192092896d, 0.0d, this.f20252k * 0.8f);
        } else {
            m23369g = C5266e.m23369g(f2, 0.30000001192092896d, 1.0d, 0.8f * f, this.f20252k);
        }
        this.f20256o = (float) m23369g;
        float f3 = this.f20255n;
        if (f3 == 0.0f) {
            this.f20257p = 0.0f;
        } else {
            this.f20257p = ((double) f3) < 0.7d ? this.f20254m : (float) C5266e.m23369g(f3, 0.699999988079071d, 1.0d, this.f20254m, 0.0d);
        }
    }

    /* renamed from: d */
    public void mo19183d(int i, int i2) {
        this.f20243b = i;
        this.f20244c = i2;
        this.f20245d = i;
        this.f20246e = i2;
        invalidate();
    }

    /* renamed from: e */
    public void mo19184e(int i, int i2) {
        this.f20247f = i;
        this.f20248g = i2;
        invalidate();
    }

    public float getCurrentProgress() {
        return this.f20255n;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        m23337b(canvas);
        m23336a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f20247f;
        if (i4 == 0 || (i3 = this.f20248g) == 0) {
            return;
        }
        setMeasuredDimension(i4, i3);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i / 2;
        this.f20250i = i5;
        this.f20251j = i2 / 2;
        this.f20254m = 5.0f;
        float f = i5 - (5.0f * 2.0f);
        this.f20252k = f;
        this.f20253l = f * 0.8f;
    }

    public void setCurrentProgress(float f) {
        this.f20255n = f;
        m23341h();
        m23342i();
        m23340g();
        m23339f();
        postInvalidate();
    }
}
