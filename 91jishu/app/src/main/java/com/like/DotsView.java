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
    public static final Property<DotsView, Float> f20523a = new C5285a(Float.class, "dotsProgress");

    /* renamed from: b */
    private int f20524b;

    /* renamed from: c */
    private int f20525c;

    /* renamed from: d */
    private int f20526d;

    /* renamed from: e */
    private int f20527e;

    /* renamed from: f */
    private int f20528f;

    /* renamed from: g */
    private int f20529g;

    /* renamed from: h */
    private final Paint[] f20530h;

    /* renamed from: i */
    private int f20531i;

    /* renamed from: j */
    private int f20532j;

    /* renamed from: k */
    private float f20533k;

    /* renamed from: l */
    private float f20534l;

    /* renamed from: m */
    private float f20535m;

    /* renamed from: n */
    private float f20536n;

    /* renamed from: o */
    private float f20537o;

    /* renamed from: p */
    private float f20538p;

    /* renamed from: q */
    private float f20539q;

    /* renamed from: r */
    private float f20540r;

    /* renamed from: s */
    private ArgbEvaluator f20541s;

    /* renamed from: com.like.DotsView$a */
    /* loaded from: classes.dex */
    static class C5285a extends Property<DotsView, Float> {
        C5285a(Class cls, String str) {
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
        this.f20524b = -16121;
        this.f20525c = -26624;
        this.f20526d = -43230;
        this.f20527e = -769226;
        this.f20528f = 0;
        this.f20529g = 0;
        this.f20530h = new Paint[4];
        this.f20536n = 0.0f;
        this.f20537o = 0.0f;
        this.f20538p = 0.0f;
        this.f20539q = 0.0f;
        this.f20540r = 0.0f;
        this.f20541s = new ArgbEvaluator();
        m7893c();
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20524b = -16121;
        this.f20525c = -26624;
        this.f20526d = -43230;
        this.f20527e = -769226;
        this.f20528f = 0;
        this.f20529g = 0;
        this.f20530h = new Paint[4];
        this.f20536n = 0.0f;
        this.f20537o = 0.0f;
        this.f20538p = 0.0f;
        this.f20539q = 0.0f;
        this.f20540r = 0.0f;
        this.f20541s = new ArgbEvaluator();
        m7893c();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f20524b = -16121;
        this.f20525c = -26624;
        this.f20526d = -43230;
        this.f20527e = -769226;
        this.f20528f = 0;
        this.f20529g = 0;
        this.f20530h = new Paint[4];
        this.f20536n = 0.0f;
        this.f20537o = 0.0f;
        this.f20538p = 0.0f;
        this.f20539q = 0.0f;
        this.f20540r = 0.0f;
        this.f20541s = new ArgbEvaluator();
        m7893c();
    }

    /* renamed from: a */
    private void m7895a(Canvas canvas) {
        int i = 0;
        while (i < 7) {
            double d = (((i * 51) - 10) * 3.141592653589793d) / 180.0d;
            float f = this.f20539q;
            Paint[] paintArr = this.f20530h;
            i++;
            canvas.drawCircle((int) (this.f20531i + (this.f20540r * Math.cos(d))), (int) (this.f20532j + (this.f20540r * Math.sin(d))), f, paintArr[i % paintArr.length]);
        }
    }

    /* renamed from: b */
    private void m7894b(Canvas canvas) {
        for (int i = 0; i < 7; i++) {
            double d = ((i * 51) * 3.141592653589793d) / 180.0d;
            float f = this.f20538p;
            Paint[] paintArr = this.f20530h;
            canvas.drawCircle((int) (this.f20531i + (this.f20537o * Math.cos(d))), (int) (this.f20532j + (this.f20537o * Math.sin(d))), f, paintArr[i % paintArr.length]);
        }
    }

    /* renamed from: c */
    private void m7893c() {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.f20530h;
            if (i < paintArr.length) {
                paintArr[i] = new Paint();
                this.f20530h[i].setStyle(Paint.Style.FILL);
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: f */
    private void m7890f() {
        int m7864g = (int) C5291e.m7864g((float) C5291e.m7870a(this.f20536n, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.f20530h[0].setAlpha(m7864g);
        this.f20530h[1].setAlpha(m7864g);
        this.f20530h[2].setAlpha(m7864g);
        this.f20530h[3].setAlpha(m7864g);
    }

    /* renamed from: g */
    private void m7889g() {
        float m7864g;
        Paint paint;
        ArgbEvaluator argbEvaluator;
        Integer valueOf;
        int i;
        float f = this.f20536n;
        if (f < 0.5f) {
            m7864g = (float) C5291e.m7864g(f, 0.0d, 0.5d, 0.0d, 1.0d);
            this.f20530h[0].setColor(((Integer) this.f20541s.evaluate(m7864g, Integer.valueOf(this.f20524b), Integer.valueOf(this.f20525c))).intValue());
            this.f20530h[1].setColor(((Integer) this.f20541s.evaluate(m7864g, Integer.valueOf(this.f20525c), Integer.valueOf(this.f20526d))).intValue());
            this.f20530h[2].setColor(((Integer) this.f20541s.evaluate(m7864g, Integer.valueOf(this.f20526d), Integer.valueOf(this.f20527e))).intValue());
            paint = this.f20530h[3];
            argbEvaluator = this.f20541s;
            valueOf = Integer.valueOf(this.f20527e);
            i = this.f20524b;
        } else {
            m7864g = (float) C5291e.m7864g(f, 0.5d, 1.0d, 0.0d, 1.0d);
            this.f20530h[0].setColor(((Integer) this.f20541s.evaluate(m7864g, Integer.valueOf(this.f20525c), Integer.valueOf(this.f20526d))).intValue());
            this.f20530h[1].setColor(((Integer) this.f20541s.evaluate(m7864g, Integer.valueOf(this.f20526d), Integer.valueOf(this.f20527e))).intValue());
            this.f20530h[2].setColor(((Integer) this.f20541s.evaluate(m7864g, Integer.valueOf(this.f20527e), Integer.valueOf(this.f20524b))).intValue());
            paint = this.f20530h[3];
            argbEvaluator = this.f20541s;
            valueOf = Integer.valueOf(this.f20524b);
            i = this.f20525c;
        }
        paint.setColor(((Integer) argbEvaluator.evaluate(m7864g, valueOf, Integer.valueOf(i))).intValue());
    }

    /* renamed from: h */
    private void m7888h() {
        double m7864g;
        float f;
        float f2 = this.f20536n;
        this.f20540r = f2 < 0.3f ? (float) C5291e.m7864g(f2, 0.0d, 0.30000001192092896d, 0.0d, this.f20534l) : this.f20534l;
        float f3 = this.f20536n;
        if (f3 == 0.0f) {
            this.f20539q = 0.0f;
            return;
        }
        if (f3 < 0.2d) {
            f = this.f20535m;
        } else {
            if (f3 < 0.5d) {
                double d = f3;
                float f4 = this.f20535m;
                m7864g = C5291e.m7864g(d, 0.20000000298023224d, 0.5d, f4, f4 * 0.3d);
            } else {
                m7864g = C5291e.m7864g(f3, 0.5d, 1.0d, this.f20535m * 0.3f, 0.0d);
            }
            f = (float) m7864g;
        }
        this.f20539q = f;
    }

    /* renamed from: i */
    private void m7887i() {
        float f;
        double m7864g;
        float f2 = this.f20536n;
        if (f2 < 0.3f) {
            m7864g = C5291e.m7864g(f2, 0.0d, 0.30000001192092896d, 0.0d, this.f20533k * 0.8f);
        } else {
            m7864g = C5291e.m7864g(f2, 0.30000001192092896d, 1.0d, 0.8f * f, this.f20533k);
        }
        this.f20537o = (float) m7864g;
        float f3 = this.f20536n;
        if (f3 == 0.0f) {
            this.f20538p = 0.0f;
        } else {
            this.f20538p = ((double) f3) < 0.7d ? this.f20535m : (float) C5291e.m7864g(f3, 0.699999988079071d, 1.0d, this.f20535m, 0.0d);
        }
    }

    /* renamed from: d */
    public void m7892d(int i, int i2) {
        this.f20524b = i;
        this.f20525c = i2;
        this.f20526d = i;
        this.f20527e = i2;
        invalidate();
    }

    /* renamed from: e */
    public void m7891e(int i, int i2) {
        this.f20528f = i;
        this.f20529g = i2;
        invalidate();
    }

    public float getCurrentProgress() {
        return this.f20536n;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        m7894b(canvas);
        m7895a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f20528f;
        if (i4 == 0 || (i3 = this.f20529g) == 0) {
            return;
        }
        setMeasuredDimension(i4, i3);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i / 2;
        this.f20531i = i5;
        this.f20532j = i2 / 2;
        this.f20535m = 5.0f;
        float f = i5 - (5.0f * 2.0f);
        this.f20533k = f;
        this.f20534l = f * 0.8f;
    }

    public void setCurrentProgress(float f) {
        this.f20536n = f;
        m7888h();
        m7887i();
        m7889g();
        m7890f();
        postInvalidate();
    }
}
