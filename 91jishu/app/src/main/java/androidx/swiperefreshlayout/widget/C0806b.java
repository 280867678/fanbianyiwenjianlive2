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
import p006b.p028g.p037k.C1081h;
import p006b.p050m.p051a.p052a.C1226b;

/* renamed from: androidx.swiperefreshlayout.widget.b */
/* loaded from: classes.dex */
public class C0806b extends Drawable implements Animatable {

    /* renamed from: a */
    private static final Interpolator f3982a = new LinearInterpolator();

    /* renamed from: b */
    private static final Interpolator f3983b = new C1226b();

    /* renamed from: c */
    private static final int[] f3984c = {-16777216};

    /* renamed from: d */
    private final C0809c f3985d;

    /* renamed from: e */
    private float f3986e;

    /* renamed from: f */
    private Resources f3987f;

    /* renamed from: g */
    private Animator f3988g;

    /* renamed from: h */
    float f3989h;

    /* renamed from: i */
    boolean f3990i;

    /* renamed from: androidx.swiperefreshlayout.widget.b$a */
    /* loaded from: classes.dex */
    public class C0807a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ C0809c f3991a;

        C0807a(C0809c c0809c) {
            C0806b.this = r1;
            this.f3991a = c0809c;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C0806b.this.m22968n(floatValue, this.f3991a);
            C0806b.this.m22980b(floatValue, this.f3991a, false);
            C0806b.this.invalidateSelf();
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.b$b */
    /* loaded from: classes.dex */
    public class C0808b implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ C0809c f3993a;

        C0808b(C0809c c0809c) {
            C0806b.this = r1;
            this.f3993a = c0809c;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            C0806b.this.m22980b(1.0f, this.f3993a, true);
            this.f3993a.m22967A();
            this.f3993a.m22955l();
            C0806b c0806b = C0806b.this;
            if (!c0806b.f3990i) {
                c0806b.f3989h += 1.0f;
                return;
            }
            c0806b.f3990i = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f3993a.m22943x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0806b.this.f3989h = 0.0f;
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.b$c */
    /* loaded from: classes.dex */
    public static class C0809c {

        /* renamed from: b */
        final Paint f3996b;

        /* renamed from: c */
        final Paint f3997c;

        /* renamed from: d */
        final Paint f3998d;

        /* renamed from: i */
        int[] f4003i;

        /* renamed from: j */
        int f4004j;

        /* renamed from: k */
        float f4005k;

        /* renamed from: l */
        float f4006l;

        /* renamed from: m */
        float f4007m;

        /* renamed from: n */
        boolean f4008n;

        /* renamed from: o */
        Path f4009o;

        /* renamed from: q */
        float f4011q;

        /* renamed from: r */
        int f4012r;

        /* renamed from: s */
        int f4013s;

        /* renamed from: u */
        int f4015u;

        /* renamed from: a */
        final RectF f3995a = new RectF();

        /* renamed from: e */
        float f3999e = 0.0f;

        /* renamed from: f */
        float f4000f = 0.0f;

        /* renamed from: g */
        float f4001g = 0.0f;

        /* renamed from: h */
        float f4002h = 5.0f;

        /* renamed from: p */
        float f4010p = 1.0f;

        /* renamed from: t */
        int f4014t = 255;

        C0809c() {
            Paint paint = new Paint();
            this.f3996b = paint;
            Paint paint2 = new Paint();
            this.f3997c = paint2;
            Paint paint3 = new Paint();
            this.f3998d = paint3;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* renamed from: A */
        void m22967A() {
            this.f4005k = this.f3999e;
            this.f4006l = this.f4000f;
            this.f4007m = this.f4001g;
        }

        /* renamed from: a */
        void m22966a(Canvas canvas, Rect rect) {
            RectF rectF = this.f3995a;
            float f = this.f4011q;
            float f2 = (this.f4002h / 2.0f) + f;
            if (f <= 0.0f) {
                f2 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f4012r * this.f4010p) / 2.0f, this.f4002h / 2.0f);
            }
            rectF.set(rect.centerX() - f2, rect.centerY() - f2, rect.centerX() + f2, rect.centerY() + f2);
            float f3 = this.f3999e;
            float f4 = this.f4001g;
            float f5 = (f3 + f4) * 360.0f;
            float f6 = ((this.f4000f + f4) * 360.0f) - f5;
            this.f3996b.setColor(this.f4015u);
            this.f3996b.setAlpha(this.f4014t);
            float f7 = this.f4002h / 2.0f;
            rectF.inset(f7, f7);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f3998d);
            float f8 = -f7;
            rectF.inset(f8, f8);
            canvas.drawArc(rectF, f5, f6, false, this.f3996b);
            m22965b(canvas, f5, f6, rectF);
        }

        /* renamed from: b */
        void m22965b(Canvas canvas, float f, float f2, RectF rectF) {
            if (this.f4008n) {
                Path path = this.f4009o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f4009o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f4009o.moveTo(0.0f, 0.0f);
                this.f4009o.lineTo(this.f4012r * this.f4010p, 0.0f);
                Path path3 = this.f4009o;
                float f3 = this.f4010p;
                path3.lineTo((this.f4012r * f3) / 2.0f, this.f4013s * f3);
                this.f4009o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((this.f4012r * this.f4010p) / 2.0f), rectF.centerY() + (this.f4002h / 2.0f));
                this.f4009o.close();
                this.f3997c.setColor(this.f4015u);
                this.f3997c.setAlpha(this.f4014t);
                canvas.save();
                canvas.rotate(f + f2, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f4009o, this.f3997c);
                canvas.restore();
            }
        }

        /* renamed from: c */
        int m22964c() {
            return this.f4014t;
        }

        /* renamed from: d */
        float m22963d() {
            return this.f4000f;
        }

        /* renamed from: e */
        int m22962e() {
            return this.f4003i[m22961f()];
        }

        /* renamed from: f */
        int m22961f() {
            return (this.f4004j + 1) % this.f4003i.length;
        }

        /* renamed from: g */
        float m22960g() {
            return this.f3999e;
        }

        /* renamed from: h */
        int m22959h() {
            return this.f4003i[this.f4004j];
        }

        /* renamed from: i */
        float m22958i() {
            return this.f4006l;
        }

        /* renamed from: j */
        float m22957j() {
            return this.f4007m;
        }

        /* renamed from: k */
        float m22956k() {
            return this.f4005k;
        }

        /* renamed from: l */
        void m22955l() {
            m22947t(m22961f());
        }

        /* renamed from: m */
        void m22954m() {
            this.f4005k = 0.0f;
            this.f4006l = 0.0f;
            this.f4007m = 0.0f;
            m22942y(0.0f);
            m22945v(0.0f);
            m22944w(0.0f);
        }

        /* renamed from: n */
        void m22953n(int i) {
            this.f4014t = i;
        }

        /* renamed from: o */
        void m22952o(float f, float f2) {
            this.f4012r = (int) f;
            this.f4013s = (int) f2;
        }

        /* renamed from: p */
        void m22951p(float f) {
            if (f != this.f4010p) {
                this.f4010p = f;
            }
        }

        /* renamed from: q */
        void m22950q(float f) {
            this.f4011q = f;
        }

        /* renamed from: r */
        void m22949r(int i) {
            this.f4015u = i;
        }

        /* renamed from: s */
        void m22948s(ColorFilter colorFilter) {
            this.f3996b.setColorFilter(colorFilter);
        }

        /* renamed from: t */
        void m22947t(int i) {
            this.f4004j = i;
            this.f4015u = this.f4003i[i];
        }

        /* renamed from: u */
        void m22946u(int[] iArr) {
            this.f4003i = iArr;
            m22947t(0);
        }

        /* renamed from: v */
        void m22945v(float f) {
            this.f4000f = f;
        }

        /* renamed from: w */
        void m22944w(float f) {
            this.f4001g = f;
        }

        /* renamed from: x */
        void m22943x(boolean z) {
            if (this.f4008n != z) {
                this.f4008n = z;
            }
        }

        /* renamed from: y */
        void m22942y(float f) {
            this.f3999e = f;
        }

        /* renamed from: z */
        void m22941z(float f) {
            this.f4002h = f;
            this.f3996b.setStrokeWidth(f);
        }
    }

    public C0806b(Context context) {
        this.f3987f = ((Context) C1081h.m21851c(context)).getResources();
        C0809c c0809c = new C0809c();
        this.f3985d = c0809c;
        c0809c.m22946u(f3984c);
        m22971k(2.5f);
        m22969m();
    }

    /* renamed from: a */
    private void m22981a(float f, C0809c c0809c) {
        m22968n(f, c0809c);
        c0809c.m22942y(c0809c.m22956k() + (((c0809c.m22958i() - 0.01f) - c0809c.m22956k()) * f));
        c0809c.m22945v(c0809c.m22958i());
        c0809c.m22944w(c0809c.m22957j() + ((((float) (Math.floor(c0809c.m22957j() / 0.8f) + 1.0d)) - c0809c.m22957j()) * f));
    }

    /* renamed from: c */
    private int m22979c(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    /* renamed from: h */
    private void m22974h(float f) {
        this.f3986e = f;
    }

    /* renamed from: i */
    private void m22973i(float f, float f2, float f3, float f4) {
        C0809c c0809c = this.f3985d;
        float f5 = this.f3987f.getDisplayMetrics().density;
        c0809c.m22941z(f2 * f5);
        c0809c.m22950q(f * f5);
        c0809c.m22947t(0);
        c0809c.m22952o(f3 * f5, f4 * f5);
    }

    /* renamed from: m */
    private void m22969m() {
        C0809c c0809c = this.f3985d;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new C0807a(c0809c));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f3982a);
        ofFloat.addListener(new C0808b(c0809c));
        this.f3988g = ofFloat;
    }

    /* renamed from: b */
    void m22980b(float f, C0809c c0809c, boolean z) {
        float interpolation;
        float f2;
        if (this.f3990i) {
            m22981a(f, c0809c);
        } else if (f == 1.0f && !z) {
        } else {
            float m22957j = c0809c.m22957j();
            if (f < 0.5f) {
                interpolation = c0809c.m22956k();
                f2 = (f3983b.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float m22956k = c0809c.m22956k() + 0.79f;
                interpolation = m22956k - (((1.0f - f3983b.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = m22956k;
            }
            c0809c.m22942y(interpolation);
            c0809c.m22945v(f2);
            c0809c.m22944w(m22957j + (0.20999998f * f));
            m22974h((f + this.f3989h) * 216.0f);
        }
    }

    /* renamed from: d */
    public void m22978d(boolean z) {
        this.f3985d.m22943x(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f3986e, bounds.exactCenterX(), bounds.exactCenterY());
        this.f3985d.m22966a(canvas, bounds);
        canvas.restore();
    }

    /* renamed from: e */
    public void m22977e(float f) {
        this.f3985d.m22951p(f);
        invalidateSelf();
    }

    /* renamed from: f */
    public void m22976f(int... iArr) {
        this.f3985d.m22946u(iArr);
        this.f3985d.m22947t(0);
        invalidateSelf();
    }

    /* renamed from: g */
    public void m22975g(float f) {
        this.f3985d.m22944w(f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3985d.m22964c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f3988g.isRunning();
    }

    /* renamed from: j */
    public void m22972j(float f, float f2) {
        this.f3985d.m22942y(f);
        this.f3985d.m22945v(f2);
        invalidateSelf();
    }

    /* renamed from: k */
    public void m22971k(float f) {
        this.f3985d.m22941z(f);
        invalidateSelf();
    }

    /* renamed from: l */
    public void m22970l(int i) {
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
        m22973i(f, f2, f3, f4);
        invalidateSelf();
    }

    /* renamed from: n */
    void m22968n(float f, C0809c c0809c) {
        c0809c.m22949r(f > 0.75f ? m22979c((f - 0.75f) / 0.25f, c0809c.m22959h(), c0809c.m22962e()) : c0809c.m22959h());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f3985d.m22953n(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3985d.m22948s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Animator animator;
        long j;
        this.f3988g.cancel();
        this.f3985d.m22967A();
        if (this.f3985d.m22963d() != this.f3985d.m22960g()) {
            this.f3990i = true;
            animator = this.f3988g;
            j = 666;
        } else {
            this.f3985d.m22947t(0);
            this.f3985d.m22954m();
            animator = this.f3988g;
            j = 1332;
        }
        animator.setDuration(j);
        this.f3988g.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f3988g.cancel();
        m22974h(0.0f);
        this.f3985d.m22943x(false);
        this.f3985d.m22947t(0);
        this.f3985d.m22954m();
        invalidateSelf();
    }
}
