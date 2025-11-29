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
    public static final Property<DotsView, Float> f20696a = new C5358a(Float.class, "dotsProgress");

    /* renamed from: b */
    private int f20697b;

    /* renamed from: c */
    private int f20698c;

    /* renamed from: d */
    private int f20699d;

    /* renamed from: e */
    private int f20700e;

    /* renamed from: f */
    private int f20701f;

    /* renamed from: g */
    private int f20702g;

    /* renamed from: h */
    private final Paint[] f20703h;

    /* renamed from: i */
    private int f20704i;

    /* renamed from: j */
    private int f20705j;

    /* renamed from: k */
    private float f20706k;

    /* renamed from: l */
    private float f20707l;

    /* renamed from: m */
    private float f20708m;

    /* renamed from: n */
    private float f20709n;

    /* renamed from: o */
    private float f20710o;

    /* renamed from: p */
    private float f20711p;

    /* renamed from: q */
    private float f20712q;

    /* renamed from: r */
    private float f20713r;

    /* renamed from: s */
    private ArgbEvaluator f20714s;

    /* renamed from: com.like.DotsView$a */
    /* loaded from: classes.dex */
    static class C5358a extends Property<DotsView, Float> {
        C5358a(Class cls, String str) {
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
        this.f20697b = -16121;
        this.f20698c = -26624;
        this.f20699d = -43230;
        this.f20700e = -769226;
        this.f20701f = 0;
        this.f20702g = 0;
        this.f20703h = new Paint[4];
        this.f20709n = 0.0f;
        this.f20710o = 0.0f;
        this.f20711p = 0.0f;
        this.f20712q = 0.0f;
        this.f20713r = 0.0f;
        this.f20714s = new ArgbEvaluator();
        m8803c();
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20697b = -16121;
        this.f20698c = -26624;
        this.f20699d = -43230;
        this.f20700e = -769226;
        this.f20701f = 0;
        this.f20702g = 0;
        this.f20703h = new Paint[4];
        this.f20709n = 0.0f;
        this.f20710o = 0.0f;
        this.f20711p = 0.0f;
        this.f20712q = 0.0f;
        this.f20713r = 0.0f;
        this.f20714s = new ArgbEvaluator();
        m8803c();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f20697b = -16121;
        this.f20698c = -26624;
        this.f20699d = -43230;
        this.f20700e = -769226;
        this.f20701f = 0;
        this.f20702g = 0;
        this.f20703h = new Paint[4];
        this.f20709n = 0.0f;
        this.f20710o = 0.0f;
        this.f20711p = 0.0f;
        this.f20712q = 0.0f;
        this.f20713r = 0.0f;
        this.f20714s = new ArgbEvaluator();
        m8803c();
    }

    /* renamed from: a */
    private void m8805a(Canvas canvas) {
        int i = 0;
        while (i < 7) {
            double d = (((i * 51) - 10) * 3.141592653589793d) / 180.0d;
            float f = this.f20712q;
            Paint[] paintArr = this.f20703h;
            i++;
            canvas.drawCircle((int) (this.f20704i + (this.f20713r * Math.cos(d))), (int) (this.f20705j + (this.f20713r * Math.sin(d))), f, paintArr[i % paintArr.length]);
        }
    }

    /* renamed from: b */
    private void m8804b(Canvas canvas) {
        for (int i = 0; i < 7; i++) {
            double d = ((i * 51) * 3.141592653589793d) / 180.0d;
            float f = this.f20711p;
            Paint[] paintArr = this.f20703h;
            canvas.drawCircle((int) (this.f20704i + (this.f20710o * Math.cos(d))), (int) (this.f20705j + (this.f20710o * Math.sin(d))), f, paintArr[i % paintArr.length]);
        }
    }

    /* renamed from: c */
    private void m8803c() {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.f20703h;
            if (i < paintArr.length) {
                paintArr[i] = new Paint();
                this.f20703h[i].setStyle(Paint.Style.FILL);
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: f */
    private void m8800f() {
        int m8774g = (int) C5364e.m8774g((float) C5364e.m8780a(this.f20709n, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.f20703h[0].setAlpha(m8774g);
        this.f20703h[1].setAlpha(m8774g);
        this.f20703h[2].setAlpha(m8774g);
        this.f20703h[3].setAlpha(m8774g);
    }

    /* renamed from: g */
    private void m8799g() {
        float m8774g;
        Paint paint;
        ArgbEvaluator argbEvaluator;
        Integer valueOf;
        int i;
        float f = this.f20709n;
        if (f < 0.5f) {
            m8774g = (float) C5364e.m8774g(f, 0.0d, 0.5d, 0.0d, 1.0d);
            this.f20703h[0].setColor(((Integer) this.f20714s.evaluate(m8774g, Integer.valueOf(this.f20697b), Integer.valueOf(this.f20698c))).intValue());
            this.f20703h[1].setColor(((Integer) this.f20714s.evaluate(m8774g, Integer.valueOf(this.f20698c), Integer.valueOf(this.f20699d))).intValue());
            this.f20703h[2].setColor(((Integer) this.f20714s.evaluate(m8774g, Integer.valueOf(this.f20699d), Integer.valueOf(this.f20700e))).intValue());
            paint = this.f20703h[3];
            argbEvaluator = this.f20714s;
            valueOf = Integer.valueOf(this.f20700e);
            i = this.f20697b;
        } else {
            m8774g = (float) C5364e.m8774g(f, 0.5d, 1.0d, 0.0d, 1.0d);
            this.f20703h[0].setColor(((Integer) this.f20714s.evaluate(m8774g, Integer.valueOf(this.f20698c), Integer.valueOf(this.f20699d))).intValue());
            this.f20703h[1].setColor(((Integer) this.f20714s.evaluate(m8774g, Integer.valueOf(this.f20699d), Integer.valueOf(this.f20700e))).intValue());
            this.f20703h[2].setColor(((Integer) this.f20714s.evaluate(m8774g, Integer.valueOf(this.f20700e), Integer.valueOf(this.f20697b))).intValue());
            paint = this.f20703h[3];
            argbEvaluator = this.f20714s;
            valueOf = Integer.valueOf(this.f20697b);
            i = this.f20698c;
        }
        paint.setColor(((Integer) argbEvaluator.evaluate(m8774g, valueOf, Integer.valueOf(i))).intValue());
    }

    /* renamed from: h */
    private void m8798h() {
        double m8774g;
        float f;
        float f2 = this.f20709n;
        this.f20713r = f2 < 0.3f ? (float) C5364e.m8774g(f2, 0.0d, 0.30000001192092896d, 0.0d, this.f20707l) : this.f20707l;
        float f3 = this.f20709n;
        if (f3 == 0.0f) {
            this.f20712q = 0.0f;
            return;
        }
        if (f3 < 0.2d) {
            f = this.f20708m;
        } else {
            if (f3 < 0.5d) {
                double d = f3;
                float f4 = this.f20708m;
                m8774g = C5364e.m8774g(d, 0.20000000298023224d, 0.5d, f4, f4 * 0.3d);
            } else {
                m8774g = C5364e.m8774g(f3, 0.5d, 1.0d, this.f20708m * 0.3f, 0.0d);
            }
            f = (float) m8774g;
        }
        this.f20712q = f;
    }

    /* renamed from: i */
    private void m8797i() {
        float f;
        double m8774g;
        float f2 = this.f20709n;
        if (f2 < 0.3f) {
            m8774g = C5364e.m8774g(f2, 0.0d, 0.30000001192092896d, 0.0d, this.f20706k * 0.8f);
        } else {
            m8774g = C5364e.m8774g(f2, 0.30000001192092896d, 1.0d, 0.8f * f, this.f20706k);
        }
        this.f20710o = (float) m8774g;
        float f3 = this.f20709n;
        if (f3 == 0.0f) {
            this.f20711p = 0.0f;
        } else {
            this.f20711p = ((double) f3) < 0.7d ? this.f20708m : (float) C5364e.m8774g(f3, 0.699999988079071d, 1.0d, this.f20708m, 0.0d);
        }
    }

    /* renamed from: d */
    public void m8802d(int i, int i2) {
        this.f20697b = i;
        this.f20698c = i2;
        this.f20699d = i;
        this.f20700e = i2;
        invalidate();
    }

    /* renamed from: e */
    public void m8801e(int i, int i2) {
        this.f20701f = i;
        this.f20702g = i2;
        invalidate();
    }

    public float getCurrentProgress() {
        return this.f20709n;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        m8804b(canvas);
        m8805a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f20701f;
        if (i4 == 0 || (i3 = this.f20702g) == 0) {
            return;
        }
        setMeasuredDimension(i4, i3);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i / 2;
        this.f20704i = i5;
        this.f20705j = i2 / 2;
        this.f20708m = 5.0f;
        float f = i5 - (5.0f * 2.0f);
        this.f20706k = f;
        this.f20707l = f * 0.8f;
    }

    public void setCurrentProgress(float f) {
        this.f20709n = f;
        m8798h();
        m8797i();
        m8799g();
        m8800f();
        postInvalidate();
    }
}
