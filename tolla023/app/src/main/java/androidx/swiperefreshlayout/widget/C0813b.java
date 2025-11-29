package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import p006b.p028g.p037k.C1089h;
import p006b.p050m.p051a.p052a.C1234b;

/* renamed from: androidx.swiperefreshlayout.widget.b */
/* loaded from: classes.dex */
public class C0813b extends Drawable implements Animatable {

    /* renamed from: a */
    private static final Interpolator f4027a = new LinearInterpolator();

    /* renamed from: b */
    private static final Interpolator f4028b = new C1234b();

    /* renamed from: c */
    private static final int[] f4029c = {-16777216};

    /* renamed from: d */
    private final C0816c f4030d;

    /* renamed from: e */
    private float f4031e;

    /* renamed from: f */
    private Resources f4032f;

    /* renamed from: g */
    private Animator f4033g;

    /* renamed from: h */
    float f4034h;

    /* renamed from: i */
    boolean f4035i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.b$a */
    /* loaded from: classes.dex */
    public class C0814a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ C0816c f4036a;

        C0814a(C0816c c0816c) {
            this.f4036a = c0816c;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C0813b.this.m23971n(floatValue, this.f4036a);
            C0813b.this.m23983b(floatValue, this.f4036a, false);
            C0813b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.b$b */
    /* loaded from: classes.dex */
    public class C0815b implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ C0816c f4038a;

        C0815b(C0816c c0816c) {
            this.f4038a = c0816c;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            C0813b.this.m23983b(1.0f, this.f4038a, true);
            this.f4038a.m23970A();
            this.f4038a.m23958l();
            C0813b c0813b = C0813b.this;
            if (!c0813b.f4035i) {
                c0813b.f4034h += 1.0f;
                return;
            }
            c0813b.f4035i = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f4038a.m23946x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0813b.this.f4034h = 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.swiperefreshlayout.widget.b$c */
    /* loaded from: classes.dex */
    public static class C0816c {

        /* renamed from: b */
        final Paint f4041b;

        /* renamed from: c */
        final Paint f4042c;

        /* renamed from: d */
        final Paint f4043d;

        /* renamed from: i */
        int[] f4048i;

        /* renamed from: j */
        int f4049j;

        /* renamed from: k */
        float f4050k;

        /* renamed from: l */
        float f4051l;

        /* renamed from: m */
        float f4052m;

        /* renamed from: n */
        boolean f4053n;

        /* renamed from: o */
        Path f4054o;

        /* renamed from: q */
        float f4056q;

        /* renamed from: r */
        int f4057r;

        /* renamed from: s */
        int f4058s;

        /* renamed from: u */
        int f4060u;

        /* renamed from: a */
        final RectF f4040a = new RectF();

        /* renamed from: e */
        float f4044e = 0.0f;

        /* renamed from: f */
        float f4045f = 0.0f;

        /* renamed from: g */
        float f4046g = 0.0f;

        /* renamed from: h */
        float f4047h = 5.0f;

        /* renamed from: p */
        float f4055p = 1.0f;

        /* renamed from: t */
        int f4059t = 255;

        C0816c() {
            Paint paint = new Paint();
            this.f4041b = paint;
            Paint paint2 = new Paint();
            this.f4042c = paint2;
            Paint paint3 = new Paint();
            this.f4043d = paint3;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* renamed from: A */
        void m23970A() {
            this.f4050k = this.f4044e;
            this.f4051l = this.f4045f;
            this.f4052m = this.f4046g;
        }

        /* renamed from: a */
        void m23969a(Canvas canvas, Rect rect) {
            RectF rectF = this.f4040a;
            float f = this.f4056q;
            float f2 = (this.f4047h / 2.0f) + f;
            if (f <= 0.0f) {
                f2 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f4057r * this.f4055p) / 2.0f, this.f4047h / 2.0f);
            }
            rectF.set(rect.centerX() - f2, rect.centerY() - f2, rect.centerX() + f2, rect.centerY() + f2);
            float f3 = this.f4044e;
            float f4 = this.f4046g;
            float f5 = (f3 + f4) * 360.0f;
            float f6 = ((this.f4045f + f4) * 360.0f) - f5;
            this.f4041b.setColor(this.f4060u);
            this.f4041b.setAlpha(this.f4059t);
            float f7 = this.f4047h / 2.0f;
            rectF.inset(f7, f7);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f4043d);
            float f8 = -f7;
            rectF.inset(f8, f8);
            canvas.drawArc(rectF, f5, f6, false, this.f4041b);
            m23968b(canvas, f5, f6, rectF);
        }

        /* renamed from: b */
        void m23968b(Canvas canvas, float f, float f2, RectF rectF) {
            if (this.f4053n) {
                Path path = this.f4054o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f4054o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f4054o.moveTo(0.0f, 0.0f);
                this.f4054o.lineTo(this.f4057r * this.f4055p, 0.0f);
                Path path3 = this.f4054o;
                float f3 = this.f4055p;
                path3.lineTo((this.f4057r * f3) / 2.0f, this.f4058s * f3);
                this.f4054o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((this.f4057r * this.f4055p) / 2.0f), rectF.centerY() + (this.f4047h / 2.0f));
                this.f4054o.close();
                this.f4042c.setColor(this.f4060u);
                this.f4042c.setAlpha(this.f4059t);
                canvas.save();
                canvas.rotate(f + f2, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f4054o, this.f4042c);
                canvas.restore();
            }
        }

        /* renamed from: c */
        int m23967c() {
            return this.f4059t;
        }

        /* renamed from: d */
        float m23966d() {
            return this.f4045f;
        }

        /* renamed from: e */
        int m23965e() {
            return this.f4048i[m23964f()];
        }

        /* renamed from: f */
        int m23964f() {
            return (this.f4049j + 1) % this.f4048i.length;
        }

        /* renamed from: g */
        float m23963g() {
            return this.f4044e;
        }

        /* renamed from: h */
        int m23962h() {
            return this.f4048i[this.f4049j];
        }

        /* renamed from: i */
        float m23961i() {
            return this.f4051l;
        }

        /* renamed from: j */
        float m23960j() {
            return this.f4052m;
        }

        /* renamed from: k */
        float m23959k() {
            return this.f4050k;
        }

        /* renamed from: l */
        void m23958l() {
            m23950t(m23964f());
        }

        /* renamed from: m */
        void m23957m() {
            this.f4050k = 0.0f;
            this.f4051l = 0.0f;
            this.f4052m = 0.0f;
            m23945y(0.0f);
            m23948v(0.0f);
            m23947w(0.0f);
        }

        /* renamed from: n */
        void m23956n(int i) {
            this.f4059t = i;
        }

        /* renamed from: o */
        void m23955o(float f, float f2) {
            this.f4057r = (int) f;
            this.f4058s = (int) f2;
        }

        /* renamed from: p */
        void m23954p(float f) {
            if (f != this.f4055p) {
                this.f4055p = f;
            }
        }

        /* renamed from: q */
        void m23953q(float f) {
            this.f4056q = f;
        }

        /* renamed from: r */
        void m23952r(int i) {
            this.f4060u = i;
        }

        /* renamed from: s */
        void m23951s(ColorFilter colorFilter) {
            this.f4041b.setColorFilter(colorFilter);
        }

        /* renamed from: t */
        void m23950t(int i) {
            this.f4049j = i;
            this.f4060u = this.f4048i[i];
        }

        /* renamed from: u */
        void m23949u(int[] iArr) {
            this.f4048i = iArr;
            m23950t(0);
        }

        /* renamed from: v */
        void m23948v(float f) {
            this.f4045f = f;
        }

        /* renamed from: w */
        void m23947w(float f) {
            this.f4046g = f;
        }

        /* renamed from: x */
        void m23946x(boolean z) {
            if (this.f4053n != z) {
                this.f4053n = z;
            }
        }

        /* renamed from: y */
        void m23945y(float f) {
            this.f4044e = f;
        }

        /* renamed from: z */
        void m23944z(float f) {
            this.f4047h = f;
            this.f4041b.setStrokeWidth(f);
        }
    }

    public C0813b(Context context) {
        this.f4032f = ((Context) C1089h.m22896c(context)).getResources();
        C0816c c0816c = new C0816c();
        this.f4030d = c0816c;
        c0816c.m23949u(f4029c);
        m23974k(2.5f);
        m23972m();
    }

    /* renamed from: a */
    private void m23984a(float f, C0816c c0816c) {
        m23971n(f, c0816c);
        c0816c.m23945y(c0816c.m23959k() + (((c0816c.m23961i() - 0.01f) - c0816c.m23959k()) * f));
        c0816c.m23948v(c0816c.m23961i());
        c0816c.m23947w(c0816c.m23960j() + ((((float) (Math.floor(c0816c.m23960j() / 0.8f) + 1.0d)) - c0816c.m23960j()) * f));
    }

    /* renamed from: c */
    private int m23982c(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    /* renamed from: h */
    private void m23977h(float f) {
        this.f4031e = f;
    }

    /* renamed from: i */
    private void m23976i(float f, float f2, float f3, float f4) {
        C0816c c0816c = this.f4030d;
        float f5 = this.f4032f.getDisplayMetrics().density;
        c0816c.m23944z(f2 * f5);
        c0816c.m23953q(f * f5);
        c0816c.m23950t(0);
        c0816c.m23955o(f3 * f5, f4 * f5);
    }

    /* renamed from: m */
    private void m23972m() {
        C0816c c0816c = this.f4030d;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new C0814a(c0816c));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f4027a);
        ofFloat.addListener(new C0815b(c0816c));
        this.f4033g = ofFloat;
    }

    /* renamed from: b */
    void m23983b(float f, C0816c c0816c, boolean z) {
        float interpolation;
        float f2;
        if (this.f4035i) {
            m23984a(f, c0816c);
        } else if (f == 1.0f && !z) {
        } else {
            float m23960j = c0816c.m23960j();
            if (f < 0.5f) {
                interpolation = c0816c.m23959k();
                f2 = (f4028b.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float m23959k = c0816c.m23959k() + 0.79f;
                interpolation = m23959k - (((1.0f - f4028b.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = m23959k;
            }
            c0816c.m23945y(interpolation);
            c0816c.m23948v(f2);
            c0816c.m23947w(m23960j + (0.20999998f * f));
            m23977h((f + this.f4034h) * 216.0f);
        }
    }

    /* renamed from: d */
    public void m23981d(boolean z) {
        this.f4030d.m23946x(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f4031e, bounds.exactCenterX(), bounds.exactCenterY());
        this.f4030d.m23969a(canvas, bounds);
        canvas.restore();
    }

    /* renamed from: e */
    public void m23980e(float f) {
        this.f4030d.m23954p(f);
        invalidateSelf();
    }

    /* renamed from: f */
    public void m23979f(int... iArr) {
        this.f4030d.m23949u(iArr);
        this.f4030d.m23950t(0);
        invalidateSelf();
    }

    /* renamed from: g */
    public void m23978g(float f) {
        this.f4030d.m23947w(f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4030d.m23967c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f4033g.isRunning();
    }

    /* renamed from: j */
    public void m23975j(float f, float f2) {
        this.f4030d.m23945y(f);
        this.f4030d.m23948v(f2);
        invalidateSelf();
    }

    /* renamed from: k */
    public void m23974k(float f) {
        this.f4030d.m23944z(f);
        invalidateSelf();
    }

    /* renamed from: l */
    public void m23973l(int i) {
        float f;
        float f2;
        float f3;
        float f4;
        if (i == 0) {
            f = 11.0f;
            f2 = 3.0f;
            f3 = 12.0f;
            f4 = 6.0f;
        } else {
            f = 7.5f;
            f2 = 2.5f;
            f3 = 10.0f;
            f4 = 5.0f;
        }
        m23976i(f, f2, f3, f4);
        invalidateSelf();
    }

    /* renamed from: n */
    void m23971n(float f, C0816c c0816c) {
        c0816c.m23952r(f > 0.75f ? m23982c((f - 0.75f) / 0.25f, c0816c.m23962h(), c0816c.m23965e()) : c0816c.m23962h());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f4030d.m23956n(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4030d.m23951s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Animator animator;
        long j;
        this.f4033g.cancel();
        this.f4030d.m23970A();
        if (this.f4030d.m23966d() != this.f4030d.m23963g()) {
            this.f4035i = true;
            animator = this.f4033g;
            j = 666;
        } else {
            this.f4030d.m23950t(0);
            this.f4030d.m23957m();
            animator = this.f4033g;
            j = 1332;
        }
        animator.setDuration(j);
        this.f4033g.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f4033g.cancel();
        m23977h(0.0f);
        this.f4030d.m23946x(false);
        this.f4030d.m23950t(0);
        this.f4030d.m23957m();
        invalidateSelf();
    }
}
