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
import p006b.p028g.p037k.C1063h;
import p006b.p050m.p051a.p052a.C1208b;

/* renamed from: androidx.swiperefreshlayout.widget.b */
/* loaded from: classes.dex */
public class C0789b extends Drawable implements Animatable {

    /* renamed from: a */
    private static final Interpolator f3976a = new LinearInterpolator();

    /* renamed from: b */
    private static final Interpolator f3977b = new C1208b();

    /* renamed from: c */
    private static final int[] f3978c = {-16777216};

    /* renamed from: d */
    private final C0792c f3979d;

    /* renamed from: e */
    private float f3980e;

    /* renamed from: f */
    private Resources f3981f;

    /* renamed from: g */
    private Animator f3982g;

    /* renamed from: h */
    float f3983h;

    /* renamed from: i */
    boolean f3984i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.b$a */
    /* loaded from: classes.dex */
    public class C0790a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ C0792c f3985a;

        C0790a(C0792c c0792c) {
            this.f3985a = c0792c;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C0789b.this.mo4736n(floatValue, this.f3985a);
            C0789b.this.mo4724b(floatValue, this.f3985a, false);
            C0789b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.b$b */
    /* loaded from: classes.dex */
    public class C0791b implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ C0792c f3987a;

        C0791b(C0792c c0792c) {
            this.f3987a = c0792c;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            C0789b.this.mo4724b(1.0f, this.f3987a, true);
            this.f3987a.mo4746A();
            this.f3987a.mo4758l();
            C0789b c0789b = C0789b.this;
            if (!c0789b.f3984i) {
                c0789b.f3983h += 1.0f;
                return;
            }
            c0789b.f3984i = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f3987a.mo4770x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0789b.this.f3983h = 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.swiperefreshlayout.widget.b$c */
    /* loaded from: classes.dex */
    public static class C0792c {

        /* renamed from: b */
        final Paint f3990b;

        /* renamed from: c */
        final Paint f3991c;

        /* renamed from: d */
        final Paint f3992d;

        /* renamed from: i */
        int[] f3997i;

        /* renamed from: j */
        int f3998j;

        /* renamed from: k */
        float f3999k;

        /* renamed from: l */
        float f4000l;

        /* renamed from: m */
        float f4001m;

        /* renamed from: n */
        boolean f4002n;

        /* renamed from: o */
        Path f4003o;

        /* renamed from: q */
        float f4005q;

        /* renamed from: r */
        int f4006r;

        /* renamed from: s */
        int f4007s;

        /* renamed from: u */
        int f4009u;

        /* renamed from: a */
        final RectF f3989a = new RectF();

        /* renamed from: e */
        float f3993e = 0.0f;

        /* renamed from: f */
        float f3994f = 0.0f;

        /* renamed from: g */
        float f3995g = 0.0f;

        /* renamed from: h */
        float f3996h = 5.0f;

        /* renamed from: p */
        float f4004p = 1.0f;

        /* renamed from: t */
        int f4008t = 255;

        C0792c() {
            Paint paint = new Paint();
            this.f3990b = paint;
            Paint paint2 = new Paint();
            this.f3991c = paint2;
            Paint paint3 = new Paint();
            this.f3992d = paint3;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* renamed from: A */
        void mo4746A() {
            this.f3999k = this.f3993e;
            this.f4000l = this.f3994f;
            this.f4001m = this.f3995g;
        }

        /* renamed from: a */
        void mo4747a(Canvas canvas, Rect rect) {
            RectF rectF = this.f3989a;
            float f = this.f4005q;
            float f2 = (this.f3996h / 2.0f) + f;
            if (f <= 0.0f) {
                f2 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f4006r * this.f4004p) / 2.0f, this.f3996h / 2.0f);
            }
            rectF.set(rect.centerX() - f2, rect.centerY() - f2, rect.centerX() + f2, rect.centerY() + f2);
            float f3 = this.f3993e;
            float f4 = this.f3995g;
            float f5 = (f3 + f4) * 360.0f;
            float f6 = ((this.f3994f + f4) * 360.0f) - f5;
            this.f3990b.setColor(this.f4009u);
            this.f3990b.setAlpha(this.f4008t);
            float f7 = this.f3996h / 2.0f;
            rectF.inset(f7, f7);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f3992d);
            float f8 = -f7;
            rectF.inset(f8, f8);
            canvas.drawArc(rectF, f5, f6, false, this.f3990b);
            mo4748b(canvas, f5, f6, rectF);
        }

        /* renamed from: b */
        void mo4748b(Canvas canvas, float f, float f2, RectF rectF) {
            if (this.f4002n) {
                Path path = this.f4003o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f4003o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f4003o.moveTo(0.0f, 0.0f);
                this.f4003o.lineTo(this.f4006r * this.f4004p, 0.0f);
                Path path3 = this.f4003o;
                float f3 = this.f4004p;
                path3.lineTo((this.f4006r * f3) / 2.0f, this.f4007s * f3);
                this.f4003o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((this.f4006r * this.f4004p) / 2.0f), rectF.centerY() + (this.f3996h / 2.0f));
                this.f4003o.close();
                this.f3991c.setColor(this.f4009u);
                this.f3991c.setAlpha(this.f4008t);
                canvas.save();
                canvas.rotate(f + f2, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f4003o, this.f3991c);
                canvas.restore();
            }
        }

        /* renamed from: c */
        int mo4749c() {
            return this.f4008t;
        }

        /* renamed from: d */
        float mo4750d() {
            return this.f3994f;
        }

        /* renamed from: e */
        int mo4751e() {
            return this.f3997i[mo4752f()];
        }

        /* renamed from: f */
        int mo4752f() {
            return (this.f3998j + 1) % this.f3997i.length;
        }

        /* renamed from: g */
        float mo4753g() {
            return this.f3993e;
        }

        /* renamed from: h */
        int mo4754h() {
            return this.f3997i[this.f3998j];
        }

        /* renamed from: i */
        float mo4755i() {
            return this.f4000l;
        }

        /* renamed from: j */
        float mo4756j() {
            return this.f4001m;
        }

        /* renamed from: k */
        float mo4757k() {
            return this.f3999k;
        }

        /* renamed from: l */
        void mo4758l() {
            mo4766t(mo4752f());
        }

        /* renamed from: m */
        void mo4759m() {
            this.f3999k = 0.0f;
            this.f4000l = 0.0f;
            this.f4001m = 0.0f;
            mo4771y(0.0f);
            mo4768v(0.0f);
            mo4769w(0.0f);
        }

        /* renamed from: n */
        void mo4760n(int i) {
            this.f4008t = i;
        }

        /* renamed from: o */
        void mo4761o(float f, float f2) {
            this.f4006r = (int) f;
            this.f4007s = (int) f2;
        }

        /* renamed from: p */
        void mo4762p(float f) {
            if (f != this.f4004p) {
                this.f4004p = f;
            }
        }

        /* renamed from: q */
        void mo4763q(float f) {
            this.f4005q = f;
        }

        /* renamed from: r */
        void mo4764r(int i) {
            this.f4009u = i;
        }

        /* renamed from: s */
        void mo4765s(ColorFilter colorFilter) {
            this.f3990b.setColorFilter(colorFilter);
        }

        /* renamed from: t */
        void mo4766t(int i) {
            this.f3998j = i;
            this.f4009u = this.f3997i[i];
        }

        /* renamed from: u */
        void mo4767u(int[] iArr) {
            this.f3997i = iArr;
            mo4766t(0);
        }

        /* renamed from: v */
        void mo4768v(float f) {
            this.f3994f = f;
        }

        /* renamed from: w */
        void mo4769w(float f) {
            this.f3995g = f;
        }

        /* renamed from: x */
        void mo4770x(boolean z) {
            if (this.f4002n != z) {
                this.f4002n = z;
            }
        }

        /* renamed from: y */
        void mo4771y(float f) {
            this.f3993e = f;
        }

        /* renamed from: z */
        void mo4772z(float f) {
            this.f3996h = f;
            this.f3990b.setStrokeWidth(f);
        }
    }

    public C0789b(Context context) {
        this.f3981f = ((Context) C1063h.m5965c(context)).getResources();
        C0792c c0792c = new C0792c();
        this.f3979d = c0792c;
        c0792c.mo4767u(f3978c);
        mo4734k(2.5f);
        m4548m();
    }

    /* renamed from: a */
    private void m4544a(float f, C0792c c0792c) {
        mo4736n(f, c0792c);
        c0792c.mo4771y(c0792c.mo4757k() + (((c0792c.mo4755i() - 0.01f) - c0792c.mo4757k()) * f));
        c0792c.mo4768v(c0792c.mo4755i());
        c0792c.mo4769w(c0792c.mo4756j() + ((((float) (Math.floor(c0792c.mo4756j() / 0.8f) + 1.0d)) - c0792c.mo4756j()) * f));
    }

    /* renamed from: c */
    private int m4545c(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    /* renamed from: h */
    private void m4546h(float f) {
        this.f3980e = f;
    }

    /* renamed from: i */
    private void m4547i(float f, float f2, float f3, float f4) {
        C0792c c0792c = this.f3979d;
        float f5 = this.f3981f.getDisplayMetrics().density;
        c0792c.mo4772z(f2 * f5);
        c0792c.mo4763q(f * f5);
        c0792c.mo4766t(0);
        c0792c.mo4761o(f3 * f5, f4 * f5);
    }

    /* renamed from: m */
    private void m4548m() {
        C0792c c0792c = this.f3979d;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new C0790a(c0792c));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f3976a);
        ofFloat.addListener(new C0791b(c0792c));
        this.f3982g = ofFloat;
    }

    /* renamed from: b */
    void mo4724b(float f, C0792c c0792c, boolean z) {
        float interpolation;
        float f2;
        if (this.f3984i) {
            m4544a(f, c0792c);
        } else if (f == 1.0f && !z) {
        } else {
            float mo4756j = c0792c.mo4756j();
            if (f < 0.5f) {
                interpolation = c0792c.mo4757k();
                f2 = (f3977b.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float mo4757k = c0792c.mo4757k() + 0.79f;
                interpolation = mo4757k - (((1.0f - f3977b.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = mo4757k;
            }
            c0792c.mo4771y(interpolation);
            c0792c.mo4768v(f2);
            c0792c.mo4769w(mo4756j + (0.20999998f * f));
            m4546h((f + this.f3983h) * 216.0f);
        }
    }

    /* renamed from: d */
    public void mo4725d(boolean z) {
        this.f3979d.mo4770x(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f3980e, bounds.exactCenterX(), bounds.exactCenterY());
        this.f3979d.mo4747a(canvas, bounds);
        canvas.restore();
    }

    /* renamed from: e */
    public void mo4727e(float f) {
        this.f3979d.mo4762p(f);
        invalidateSelf();
    }

    /* renamed from: f */
    public void mo4728f(int... iArr) {
        this.f3979d.mo4767u(iArr);
        this.f3979d.mo4766t(0);
        invalidateSelf();
    }

    /* renamed from: g */
    public void mo4729g(float f) {
        this.f3979d.mo4769w(f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3979d.mo4749c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f3982g.isRunning();
    }

    /* renamed from: j */
    public void mo4733j(float f, float f2) {
        this.f3979d.mo4771y(f);
        this.f3979d.mo4768v(f2);
        invalidateSelf();
    }

    /* renamed from: k */
    public void mo4734k(float f) {
        this.f3979d.mo4772z(f);
        invalidateSelf();
    }

    /* renamed from: l */
    public void mo4735l(int i) {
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
        m4547i(f, f2, f3, f4);
        invalidateSelf();
    }

    /* renamed from: n */
    void mo4736n(float f, C0792c c0792c) {
        c0792c.mo4764r(f > 0.75f ? m4545c((f - 0.75f) / 0.25f, c0792c.mo4754h(), c0792c.mo4751e()) : c0792c.mo4754h());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f3979d.mo4760n(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3979d.mo4765s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Animator animator;
        long j;
        this.f3982g.cancel();
        this.f3979d.mo4746A();
        if (this.f3979d.mo4750d() != this.f3979d.mo4753g()) {
            this.f3984i = true;
            animator = this.f3982g;
            j = 666;
        } else {
            this.f3979d.mo4766t(0);
            this.f3979d.mo4759m();
            animator = this.f3982g;
            j = 1332;
        }
        animator.setDuration(j);
        this.f3982g.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f3982g.cancel();
        m4546h(0.0f);
        this.f3979d.mo4770x(false);
        this.f3979d.mo4766t(0);
        this.f3979d.mo4759m();
        invalidateSelf();
    }
}
