package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import androidx.annotation.ColorInt;

/* loaded from: classes.dex */
public class DotsView extends View {

    /* renamed from: a */
    public static final Property<DotsView, Float> f24893a = new Property<DotsView, Float>(Float.class, "dotsProgress") { // from class: com.like.DotsView.1
        /* renamed from: a */
        public Float get(DotsView dotsView) {
            return Float.valueOf(dotsView.getCurrentProgress());
        }

        /* renamed from: a */
        public void set(DotsView dotsView, Float f) {
            dotsView.setCurrentProgress(f.floatValue());
        }
    };

    /* renamed from: b */
    private static final int f24894b = 7;

    /* renamed from: c */
    private static final int f24895c = 51;

    /* renamed from: d */
    private int f24896d;

    /* renamed from: e */
    private int f24897e;

    /* renamed from: f */
    private int f24898f;

    /* renamed from: g */
    private int f24899g;

    /* renamed from: h */
    private int f24900h;

    /* renamed from: i */
    private int f24901i;

    /* renamed from: j */
    private final Paint[] f24902j;

    /* renamed from: k */
    private int f24903k;

    /* renamed from: l */
    private int f24904l;

    /* renamed from: m */
    private float f24905m;

    /* renamed from: n */
    private float f24906n;

    /* renamed from: o */
    private float f24907o;

    /* renamed from: p */
    private float f24908p;

    /* renamed from: q */
    private float f24909q;

    /* renamed from: r */
    private float f24910r;

    /* renamed from: s */
    private float f24911s;

    /* renamed from: t */
    private float f24912t;

    /* renamed from: u */
    private ArgbEvaluator f24913u;

    public DotsView(Context context) {
        super(context);
        this.f24896d = -16121;
        this.f24897e = -26624;
        this.f24898f = -43230;
        this.f24899g = -769226;
        this.f24900h = 0;
        this.f24901i = 0;
        this.f24902j = new Paint[4];
        this.f24908p = 0.0f;
        this.f24909q = 0.0f;
        this.f24910r = 0.0f;
        this.f24911s = 0.0f;
        this.f24912t = 0.0f;
        this.f24913u = new ArgbEvaluator();
        m11787a();
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24896d = -16121;
        this.f24897e = -26624;
        this.f24898f = -43230;
        this.f24899g = -769226;
        this.f24900h = 0;
        this.f24901i = 0;
        this.f24902j = new Paint[4];
        this.f24908p = 0.0f;
        this.f24909q = 0.0f;
        this.f24910r = 0.0f;
        this.f24911s = 0.0f;
        this.f24912t = 0.0f;
        this.f24913u = new ArgbEvaluator();
        m11787a();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24896d = -16121;
        this.f24897e = -26624;
        this.f24898f = -43230;
        this.f24899g = -769226;
        this.f24900h = 0;
        this.f24901i = 0;
        this.f24902j = new Paint[4];
        this.f24908p = 0.0f;
        this.f24909q = 0.0f;
        this.f24910r = 0.0f;
        this.f24911s = 0.0f;
        this.f24912t = 0.0f;
        this.f24913u = new ArgbEvaluator();
        m11787a();
    }

    /* renamed from: a */
    private void m11787a() {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.f24902j;
            if (i < paintArr.length) {
                paintArr[i] = new Paint();
                this.f24902j[i].setStyle(Paint.Style.FILL);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i / 2;
        this.f24903k = i5;
        this.f24904l = i2 / 2;
        this.f24907o = 5.0f;
        this.f24905m = i5 - (this.f24907o * 2.0f);
        this.f24906n = this.f24905m * 0.8f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        m11785a(canvas);
        m11782b(canvas);
    }

    /* renamed from: a */
    private void m11785a(Canvas canvas) {
        for (int i = 0; i < 7; i++) {
            double d = ((i * 51) * 3.141592653589793d) / 180.0d;
            float f = this.f24910r;
            Paint[] paintArr = this.f24902j;
            canvas.drawCircle((int) (this.f24903k + (this.f24909q * Math.cos(d))), (int) (this.f24904l + (this.f24909q * Math.sin(d))), f, paintArr[i % paintArr.length]);
        }
    }

    /* renamed from: b */
    private void m11782b(Canvas canvas) {
        int i = 0;
        while (i < 7) {
            double d = (((i * 51) - 10) * 3.141592653589793d) / 180.0d;
            float f = this.f24911s;
            Paint[] paintArr = this.f24902j;
            i++;
            canvas.drawCircle((int) (this.f24903k + (this.f24912t * Math.cos(d))), (int) (this.f24904l + (this.f24912t * Math.sin(d))), f, paintArr[i % paintArr.length]);
        }
    }

    public void setCurrentProgress(float f) {
        this.f24908p = f;
        m11784b();
        m11781c();
        m11780d();
        m11779e();
        postInvalidate();
    }

    public float getCurrentProgress() {
        return this.f24908p;
    }

    /* renamed from: b */
    private void m11784b() {
        float f = this.f24908p;
        if (f < 0.3f) {
            this.f24912t = (float) C4370d.m11754a(f, 0.0d, 0.30000001192092896d, 0.0d, this.f24906n);
        } else {
            this.f24912t = this.f24906n;
        }
        float f2 = this.f24908p;
        if (f2 == 0.0f) {
            this.f24911s = 0.0f;
        } else if (f2 < 0.2d) {
            this.f24911s = this.f24907o;
        } else if (f2 < 0.5d) {
            double d = f2;
            float f3 = this.f24907o;
            this.f24911s = (float) C4370d.m11754a(d, 0.20000000298023224d, 0.5d, f3, f3 * 0.3d);
        } else {
            this.f24911s = (float) C4370d.m11754a(f2, 0.5d, 1.0d, this.f24907o * 0.3f, 0.0d);
        }
    }

    /* renamed from: c */
    private void m11781c() {
        float f;
        float f2 = this.f24908p;
        if (f2 < 0.3f) {
            this.f24909q = (float) C4370d.m11754a(f2, 0.0d, 0.30000001192092896d, 0.0d, this.f24905m * 0.8f);
        } else {
            this.f24909q = (float) C4370d.m11754a(f2, 0.30000001192092896d, 1.0d, 0.8f * f, this.f24905m);
        }
        float f3 = this.f24908p;
        if (f3 == 0.0f) {
            this.f24910r = 0.0f;
        } else if (f3 < 0.7d) {
            this.f24910r = this.f24907o;
        } else {
            this.f24910r = (float) C4370d.m11754a(f3, 0.699999988079071d, 1.0d, this.f24907o, 0.0d);
        }
    }

    /* renamed from: d */
    private void m11780d() {
        float f = this.f24908p;
        if (f < 0.5f) {
            float a = (float) C4370d.m11754a(f, 0.0d, 0.5d, 0.0d, 1.0d);
            this.f24902j[0].setColor(((Integer) this.f24913u.evaluate(a, Integer.valueOf(this.f24896d), Integer.valueOf(this.f24897e))).intValue());
            this.f24902j[1].setColor(((Integer) this.f24913u.evaluate(a, Integer.valueOf(this.f24897e), Integer.valueOf(this.f24898f))).intValue());
            this.f24902j[2].setColor(((Integer) this.f24913u.evaluate(a, Integer.valueOf(this.f24898f), Integer.valueOf(this.f24899g))).intValue());
            this.f24902j[3].setColor(((Integer) this.f24913u.evaluate(a, Integer.valueOf(this.f24899g), Integer.valueOf(this.f24896d))).intValue());
            return;
        }
        float a2 = (float) C4370d.m11754a(f, 0.5d, 1.0d, 0.0d, 1.0d);
        this.f24902j[0].setColor(((Integer) this.f24913u.evaluate(a2, Integer.valueOf(this.f24897e), Integer.valueOf(this.f24898f))).intValue());
        this.f24902j[1].setColor(((Integer) this.f24913u.evaluate(a2, Integer.valueOf(this.f24898f), Integer.valueOf(this.f24899g))).intValue());
        this.f24902j[2].setColor(((Integer) this.f24913u.evaluate(a2, Integer.valueOf(this.f24899g), Integer.valueOf(this.f24896d))).intValue());
        this.f24902j[3].setColor(((Integer) this.f24913u.evaluate(a2, Integer.valueOf(this.f24896d), Integer.valueOf(this.f24897e))).intValue());
    }

    /* renamed from: a */
    public void m11786a(@ColorInt int i, @ColorInt int i2) {
        this.f24896d = i;
        this.f24897e = i2;
        this.f24898f = i;
        this.f24899g = i2;
        invalidate();
    }

    /* renamed from: e */
    private void m11779e() {
        int a = (int) C4370d.m11754a((float) C4370d.m11755a(this.f24908p, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.f24902j[0].setAlpha(a);
        this.f24902j[1].setAlpha(a);
        this.f24902j[2].setAlpha(a);
        this.f24902j[3].setAlpha(a);
    }

    /* renamed from: b */
    public void m11783b(int i, int i2) {
        this.f24900h = i;
        this.f24901i = i2;
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f24900h;
        if (i4 != 0 && (i3 = this.f24901i) != 0) {
            setMeasuredDimension(i4, i3);
        }
    }
}
