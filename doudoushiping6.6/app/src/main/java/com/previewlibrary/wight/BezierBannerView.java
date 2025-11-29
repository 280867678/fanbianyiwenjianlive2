package com.previewlibrary.wight;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.previewlibrary.C11281R;

/* loaded from: classes4.dex */
public class BezierBannerView extends View implements ViewPager.OnPageChangeListener {

    /* renamed from: N */
    private static final String f38635N = "com.previewlibrary.wight.BezierBannerView";

    /* renamed from: o */
    public static int f38636o = 1;

    /* renamed from: p */
    public static int f38637p = 2;

    /* renamed from: A */
    private float f38638A;

    /* renamed from: B */
    private float f38639B;

    /* renamed from: C */
    private float f38640C;

    /* renamed from: D */
    private float f38641D;

    /* renamed from: E */
    private boolean f38642E;

    /* renamed from: F */
    private float f38643F;

    /* renamed from: G */
    private float f38644G;

    /* renamed from: H */
    private float f38645H;

    /* renamed from: I */
    private int f38646I;

    /* renamed from: J */
    private int f38647J;

    /* renamed from: K */
    private int f38648K;

    /* renamed from: L */
    private int f38649L;

    /* renamed from: M */
    private int f38650M;

    /* renamed from: a */
    float f38651a;

    /* renamed from: b */
    float f38652b;

    /* renamed from: c */
    float f38653c;

    /* renamed from: d */
    float f38654d;

    /* renamed from: e */
    float f38655e;

    /* renamed from: f */
    float f38656f;

    /* renamed from: g */
    float f38657g;

    /* renamed from: h */
    float f38658h;

    /* renamed from: i */
    float f38659i;

    /* renamed from: j */
    float f38660j;

    /* renamed from: k */
    float f38661k;

    /* renamed from: l */
    float f38662l;

    /* renamed from: m */
    float f38663m;

    /* renamed from: n */
    float f38664n;

    /* renamed from: q */
    Interpolator f38665q;

    /* renamed from: r */
    private Paint f38666r;

    /* renamed from: s */
    private Paint f38667s;

    /* renamed from: t */
    private Path f38668t;

    /* renamed from: u */
    private Path f38669u;

    /* renamed from: v */
    private int f38670v;

    /* renamed from: w */
    private int f38671w;

    /* renamed from: x */
    private float f38672x;

    /* renamed from: y */
    private float f38673y;

    /* renamed from: z */
    private float f38674z;

    /* renamed from: a */
    public float m33982a(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
    }

    public BezierBannerView(Context context) {
        this(context, null);
    }

    public BezierBannerView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BezierBannerView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f38668t = new Path();
        this.f38669u = new Path();
        this.f38672x = 80.0f;
        this.f38673y = 30.0f;
        this.f38638A = 20.0f;
        this.f38642E = false;
        this.f38643F = 0.0f;
        this.f38644G = 0.0f;
        this.f38646I = 0;
        this.f38648K = 1;
        this.f38649L = 2;
        this.f38665q = new AccelerateDecelerateInterpolator();
        m33978a(attributeSet);
        m33977b();
    }

    /* renamed from: b */
    private void m33977b() {
        Paint paint = new Paint(1);
        paint.setColor(this.f38670v);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.f38666r = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(this.f38671w);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.f38667s = paint2;
    }

    /* renamed from: a */
    private void m33978a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C11281R.styleable.BezierBannerView);
        this.f38670v = obtainStyledAttributes.getColor(C11281R.styleable.BezierBannerView_selectedColor, -1);
        this.f38671w = obtainStyledAttributes.getColor(C11281R.styleable.BezierBannerView_unSelectedColor, -5592406);
        this.f38673y = obtainStyledAttributes.getDimension(C11281R.styleable.BezierBannerView_selectedRaduis, this.f38673y);
        this.f38638A = obtainStyledAttributes.getDimension(C11281R.styleable.BezierBannerView_unSelectedRaduis, this.f38638A);
        this.f38672x = obtainStyledAttributes.getDimension(C11281R.styleable.BezierBannerView_spacing, this.f38672x);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        float f = this.f38638A;
        int i3 = this.f38647J;
        int paddingLeft = (int) ((f * 2.0f * i3) + ((this.f38673y - f) * 2.0f) + ((i3 - 1) * this.f38672x) + getPaddingLeft() + getPaddingRight());
        int paddingTop = (int) ((this.f38673y * 2.0f) + getPaddingTop() + getPaddingBottom());
        if (mode != 1073741824 && mode == Integer.MIN_VALUE) {
            size = Math.min(size, paddingLeft);
        }
        if (mode2 != 1073741824 && mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, paddingTop);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        for (int i2 = 0; i2 < this.f38647J; i2++) {
            int i3 = this.f38650M;
            if (i3 == f38637p) {
                int i4 = this.f38646I;
                if (!(i2 == i4 || i2 == i4 + 1)) {
                    canvas.drawCircle(m33980a(i2), this.f38673y, this.f38638A, this.f38667s);
                }
            } else if (!(i3 != f38636o || i2 == (i = this.f38646I) || i2 == i - 1)) {
                canvas.drawCircle(m33980a(i2), this.f38673y, this.f38638A, this.f38667s);
            }
        }
        canvas.drawCircle(this.f38655e, this.f38656f, this.f38641D, this.f38667s);
        canvas.drawCircle(this.f38657g, this.f38658h, this.f38639B, this.f38667s);
        canvas.drawPath(this.f38669u, this.f38667s);
        canvas.drawCircle(this.f38653c, this.f38654d, this.f38640C, this.f38666r);
        canvas.drawCircle(this.f38651a, this.f38652b, this.f38674z, this.f38666r);
        canvas.drawPath(this.f38668t, this.f38666r);
        canvas.restore();
    }

    public void setProgress(float f) {
        if (f != 0.0f) {
            this.f38645H = f;
            if (f <= 0.5d) {
                this.f38643F = f / 0.5f;
                this.f38644G = 0.0f;
            } else {
                this.f38644G = (f - 0.5f) / 0.5f;
                this.f38643F = 1.0f;
            }
            if (this.f38650M == f38637p) {
                m33976c();
            } else {
                m33975d();
            }
            invalidate();
        }
    }

    /* renamed from: c */
    private void m33976c() {
        this.f38668t.reset();
        this.f38669u.reset();
        float interpolation = this.f38665q.getInterpolation(this.f38645H);
        this.f38651a = m33981a(m33980a(this.f38646I), m33980a(this.f38646I + 1) - this.f38673y, this.f38649L);
        float f = this.f38673y;
        this.f38652b = f;
        this.f38674z = m33982a(f, 0.0f, interpolation);
        double radians = Math.toRadians(m33981a(45.0f, 0.0f, this.f38648K));
        double sin = Math.sin(radians);
        double d = this.f38674z;
        Double.isNaN(d);
        float f2 = (float) (sin * d);
        double cos = Math.cos(radians);
        double d2 = this.f38674z;
        Double.isNaN(d2);
        float f3 = (float) (cos * d2);
        this.f38653c = m33981a(m33980a(this.f38646I) + this.f38673y, m33980a(this.f38646I + 1), this.f38648K);
        float f4 = this.f38673y;
        this.f38654d = f4;
        this.f38640C = m33982a(0.0f, f4, interpolation);
        double radians2 = Math.toRadians(m33981a(0.0f, 45.0f, this.f38649L));
        double sin2 = Math.sin(radians2);
        double d3 = this.f38640C;
        Double.isNaN(d3);
        double cos2 = Math.cos(radians2);
        double d4 = this.f38640C;
        Double.isNaN(d4);
        float f5 = (float) (cos2 * d4);
        this.f38661k = this.f38651a + f2;
        this.f38662l = this.f38652b - f3;
        this.f38663m = this.f38653c - ((float) (sin2 * d3));
        this.f38664n = this.f38673y - f5;
        this.f38659i = m33983a(m33980a(this.f38646I) + this.f38673y, m33980a(this.f38646I + 1) - this.f38673y);
        this.f38660j = this.f38673y;
        this.f38668t.moveTo(this.f38661k, this.f38662l);
        this.f38668t.quadTo(this.f38659i, this.f38660j, this.f38663m, this.f38664n);
        this.f38668t.lineTo(this.f38663m, this.f38673y + f5);
        this.f38668t.quadTo(this.f38659i, this.f38673y, this.f38661k, this.f38662l + (f3 * 2.0f));
        this.f38668t.lineTo(this.f38661k, this.f38662l);
        this.f38657g = m33981a(m33980a(this.f38646I + 1), m33980a(this.f38646I) + this.f38638A, this.f38649L);
        this.f38658h = this.f38673y;
        this.f38639B = m33982a(this.f38638A, 0.0f, interpolation);
        double radians3 = Math.toRadians(m33981a(45.0f, 0.0f, this.f38648K));
        double sin3 = Math.sin(radians3);
        double d5 = this.f38639B;
        Double.isNaN(d5);
        float f6 = (float) (sin3 * d5);
        double cos3 = Math.cos(radians3);
        double d6 = this.f38639B;
        Double.isNaN(d6);
        float f7 = (float) (cos3 * d6);
        this.f38655e = m33981a(m33980a(this.f38646I + 1) - this.f38638A, m33980a(this.f38646I), this.f38648K);
        this.f38656f = this.f38673y;
        this.f38641D = m33982a(0.0f, this.f38638A, interpolation);
        double radians4 = Math.toRadians(m33981a(0.0f, 45.0f, this.f38649L));
        double sin4 = Math.sin(radians4);
        double d7 = this.f38641D;
        Double.isNaN(d7);
        float f8 = (float) (sin4 * d7);
        double cos4 = Math.cos(radians4);
        double d8 = this.f38641D;
        Double.isNaN(d8);
        float f9 = (float) (cos4 * d8);
        float f10 = this.f38657g - f6;
        float f11 = this.f38658h - f7;
        float f12 = this.f38655e + f8;
        float a = m33983a(m33980a(this.f38646I + 1) - this.f38638A, m33980a(this.f38646I) + this.f38638A);
        float f13 = this.f38673y;
        this.f38669u.moveTo(f10, f11);
        this.f38669u.quadTo(a, f13, f12, this.f38656f - f9);
        this.f38669u.lineTo(f12, this.f38673y + f9);
        this.f38669u.quadTo(a, f13, f10, (f7 * 2.0f) + f11);
        this.f38669u.lineTo(f10, f11);
    }

    /* renamed from: d */
    private void m33975d() {
        this.f38668t.reset();
        this.f38669u.reset();
        float interpolation = this.f38665q.getInterpolation(this.f38645H);
        this.f38651a = m33981a(m33980a(this.f38646I), m33980a(this.f38646I - 1) + this.f38673y, this.f38649L);
        float f = this.f38673y;
        this.f38652b = f;
        this.f38674z = m33982a(f, 0.0f, interpolation);
        double radians = Math.toRadians(m33981a(45.0f, 0.0f, this.f38648K));
        double sin = Math.sin(radians);
        double d = this.f38674z;
        Double.isNaN(d);
        float f2 = (float) (sin * d);
        double cos = Math.cos(radians);
        double d2 = this.f38674z;
        Double.isNaN(d2);
        float f3 = (float) (cos * d2);
        this.f38653c = m33981a(m33980a(this.f38646I) - this.f38673y, m33980a(this.f38646I - 1), this.f38648K);
        float f4 = this.f38673y;
        this.f38654d = f4;
        this.f38640C = m33982a(0.0f, f4, interpolation);
        double radians2 = Math.toRadians(m33981a(0.0f, 45.0f, this.f38649L));
        double sin2 = Math.sin(radians2);
        double d3 = this.f38640C;
        Double.isNaN(d3);
        double cos2 = Math.cos(radians2);
        double d4 = this.f38640C;
        Double.isNaN(d4);
        float f5 = (float) (cos2 * d4);
        this.f38661k = this.f38651a - f2;
        this.f38662l = this.f38652b - f3;
        this.f38663m = this.f38653c + ((float) (sin2 * d3));
        this.f38664n = this.f38673y - f5;
        this.f38659i = m33983a(m33980a(this.f38646I) - this.f38673y, m33980a(this.f38646I - 1) + this.f38673y);
        this.f38660j = this.f38673y;
        this.f38668t.moveTo(this.f38661k, this.f38662l);
        this.f38668t.quadTo(this.f38659i, this.f38660j, this.f38663m, this.f38664n);
        this.f38668t.lineTo(this.f38663m, this.f38673y + f5);
        this.f38668t.quadTo(this.f38659i, this.f38673y, this.f38661k, this.f38662l + (f3 * 2.0f));
        this.f38668t.lineTo(this.f38661k, this.f38662l);
        this.f38657g = m33981a(m33980a(this.f38646I - 1), m33980a(this.f38646I) - this.f38638A, this.f38649L);
        this.f38658h = this.f38673y;
        this.f38639B = m33982a(this.f38638A, 0.0f, interpolation);
        double radians3 = Math.toRadians(m33981a(45.0f, 0.0f, this.f38648K));
        double sin3 = Math.sin(radians3);
        double d5 = this.f38639B;
        Double.isNaN(d5);
        float f6 = (float) (sin3 * d5);
        double cos3 = Math.cos(radians3);
        double d6 = this.f38639B;
        Double.isNaN(d6);
        float f7 = (float) (cos3 * d6);
        this.f38655e = m33981a(m33980a(this.f38646I - 1) + this.f38638A, m33980a(this.f38646I), this.f38648K);
        this.f38656f = this.f38673y;
        this.f38641D = m33982a(0.0f, this.f38638A, interpolation);
        double radians4 = Math.toRadians(m33981a(0.0f, 45.0f, this.f38649L));
        double sin4 = Math.sin(radians4);
        double d7 = this.f38641D;
        Double.isNaN(d7);
        float f8 = (float) (sin4 * d7);
        double cos4 = Math.cos(radians4);
        double d8 = this.f38641D;
        Double.isNaN(d8);
        float f9 = (float) (cos4 * d8);
        float f10 = this.f38657g + f6;
        float f11 = this.f38658h - f7;
        float f12 = this.f38655e - f8;
        float a = m33983a(m33980a(this.f38646I - 1) + this.f38638A, m33980a(this.f38646I) - this.f38638A);
        float f13 = this.f38673y;
        this.f38669u.moveTo(f10, f11);
        this.f38669u.quadTo(a, f13, f12, this.f38656f - f9);
        this.f38669u.lineTo(f12, this.f38673y + f9);
        this.f38669u.quadTo(a, f13, f10, (f7 * 2.0f) + f11);
        this.f38669u.lineTo(f10, f11);
    }

    /* renamed from: a */
    public float m33981a(float f, float f2, int i) {
        float f3;
        float f4;
        if (i == this.f38648K) {
            f3 = f2 - f;
            f4 = this.f38643F;
        } else {
            f3 = f2 - f;
            f4 = this.f38644G;
        }
        return f + (f3 * f4);
    }

    /* renamed from: a */
    public float m33983a(float f, float f2) {
        return f + ((f2 - f) * this.f38645H);
    }

    /* renamed from: a */
    private float m33980a(int i) {
        if (i == 0) {
            return this.f38673y;
        }
        float f = this.f38672x;
        float f2 = this.f38638A;
        return (i * (f + (2.0f * f2))) + f2 + (this.f38673y - f2);
    }

    public void setDirection(int i) {
        this.f38650M = i;
    }

    /* renamed from: a */
    public void m33984a() {
        this.f38643F = 0.0f;
        this.f38644G = 0.0f;
        this.f38645H = 0.0f;
    }

    /* renamed from: a */
    public void m33979a(ViewPager viewPager) {
        viewPager.addOnPageChangeListener(this);
        this.f38647J = viewPager.getAdapter().getCount();
        this.f38646I = viewPager.getCurrentItem();
        m33976c();
        this.f38650M = f38637p;
        invalidate();
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        if (f == 0.0f) {
            this.f38646I = i;
            Log.d(f38635N, "到达");
            m33984a();
        }
        float f2 = i + f;
        int i3 = this.f38646I;
        if (f2 - i3 > 0.0f) {
            int i4 = f38637p;
            this.f38650M = i4;
            if (this.f38650M != i4 || f2 <= i3 + 1) {
                setProgress(f);
                return;
            }
            this.f38646I = i;
            Log.d(f38635N, "向左快速滑动");
        } else if (f2 - i3 < 0.0f) {
            int i5 = f38636o;
            this.f38650M = i5;
            if (this.f38650M != i5 || f2 >= i3 - 1) {
                setProgress(1.0f - f);
                return;
            }
            this.f38646I = i;
            Log.d(f38635N, "向右快速滑动");
        }
    }
}
