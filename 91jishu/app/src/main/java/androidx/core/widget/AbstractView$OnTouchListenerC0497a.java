package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import p006b.p028g.p038l.C1150w;

/* renamed from: androidx.core.widget.a */
/* loaded from: classes.dex */
public abstract class AbstractView$OnTouchListenerC0497a implements View.OnTouchListener {

    /* renamed from: a */
    private static final int f2874a = ViewConfiguration.getTapTimeout();

    /* renamed from: d */
    final View f2877d;

    /* renamed from: e */
    private Runnable f2878e;

    /* renamed from: h */
    private int f2881h;

    /* renamed from: i */
    private int f2882i;

    /* renamed from: m */
    private boolean f2886m;

    /* renamed from: n */
    boolean f2887n;

    /* renamed from: o */
    boolean f2888o;

    /* renamed from: p */
    boolean f2889p;

    /* renamed from: q */
    private boolean f2890q;

    /* renamed from: r */
    private boolean f2891r;

    /* renamed from: b */
    final C0498a f2875b = new C0498a();

    /* renamed from: c */
    private final Interpolator f2876c = new AccelerateInterpolator();

    /* renamed from: f */
    private float[] f2879f = {0.0f, 0.0f};

    /* renamed from: g */
    private float[] f2880g = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: j */
    private float[] f2883j = {0.0f, 0.0f};

    /* renamed from: k */
    private float[] f2884k = {0.0f, 0.0f};

    /* renamed from: l */
    private float[] f2885l = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.core.widget.a$a */
    /* loaded from: classes.dex */
    public static class C0498a {

        /* renamed from: a */
        private int f2892a;

        /* renamed from: b */
        private int f2893b;

        /* renamed from: c */
        private float f2894c;

        /* renamed from: d */
        private float f2895d;

        /* renamed from: j */
        private float f2901j;

        /* renamed from: k */
        private int f2902k;

        /* renamed from: e */
        private long f2896e = Long.MIN_VALUE;

        /* renamed from: i */
        private long f2900i = -1;

        /* renamed from: f */
        private long f2897f = 0;

        /* renamed from: g */
        private int f2898g = 0;

        /* renamed from: h */
        private int f2899h = 0;

        C0498a() {
        }

        /* renamed from: e */
        private float m24464e(long j) {
            long j2 = this.f2896e;
            if (j < j2) {
                return 0.0f;
            }
            long j3 = this.f2900i;
            if (j3 < 0 || j < j3) {
                return AbstractView$OnTouchListenerC0497a.m24485e(((float) (j - j2)) / this.f2892a, 0.0f, 1.0f) * 0.5f;
            }
            float f = this.f2901j;
            return (1.0f - f) + (f * AbstractView$OnTouchListenerC0497a.m24485e(((float) (j - j3)) / this.f2902k, 0.0f, 1.0f));
        }

        /* renamed from: g */
        private float m24462g(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        /* renamed from: a */
        public void m24468a() {
            if (this.f2897f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float m24462g = m24462g(m24464e(currentAnimationTimeMillis));
                this.f2897f = currentAnimationTimeMillis;
                float f = ((float) (currentAnimationTimeMillis - this.f2897f)) * m24462g;
                this.f2898g = (int) (this.f2894c * f);
                this.f2899h = (int) (f * this.f2895d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        /* renamed from: b */
        public int m24467b() {
            return this.f2898g;
        }

        /* renamed from: c */
        public int m24466c() {
            return this.f2899h;
        }

        /* renamed from: d */
        public int m24465d() {
            float f = this.f2894c;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: f */
        public int m24463f() {
            float f = this.f2895d;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: h */
        public boolean m24461h() {
            return this.f2900i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f2900i + ((long) this.f2902k);
        }

        /* renamed from: i */
        public void m24460i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2902k = AbstractView$OnTouchListenerC0497a.m24484f((int) (currentAnimationTimeMillis - this.f2896e), 0, this.f2893b);
            this.f2901j = m24464e(currentAnimationTimeMillis);
            this.f2900i = currentAnimationTimeMillis;
        }

        /* renamed from: j */
        public void m24459j(int i) {
            this.f2893b = i;
        }

        /* renamed from: k */
        public void m24458k(int i) {
            this.f2892a = i;
        }

        /* renamed from: l */
        public void m24457l(float f, float f2) {
            this.f2894c = f;
            this.f2895d = f2;
        }

        /* renamed from: m */
        public void m24456m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2896e = currentAnimationTimeMillis;
            this.f2900i = -1L;
            this.f2897f = currentAnimationTimeMillis;
            this.f2901j = 0.5f;
            this.f2898g = 0;
            this.f2899h = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.core.widget.a$b */
    /* loaded from: classes.dex */
    public class RunnableC0499b implements Runnable {
        RunnableC0499b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractView$OnTouchListenerC0497a abstractView$OnTouchListenerC0497a = AbstractView$OnTouchListenerC0497a.this;
            if (!abstractView$OnTouchListenerC0497a.f2889p) {
                return;
            }
            if (abstractView$OnTouchListenerC0497a.f2887n) {
                abstractView$OnTouchListenerC0497a.f2887n = false;
                abstractView$OnTouchListenerC0497a.f2875b.m24456m();
            }
            C0498a c0498a = AbstractView$OnTouchListenerC0497a.this.f2875b;
            if (c0498a.m24461h() || !AbstractView$OnTouchListenerC0497a.this.m24470u()) {
                AbstractView$OnTouchListenerC0497a.this.f2889p = false;
                return;
            }
            AbstractView$OnTouchListenerC0497a abstractView$OnTouchListenerC0497a2 = AbstractView$OnTouchListenerC0497a.this;
            if (abstractView$OnTouchListenerC0497a2.f2888o) {
                abstractView$OnTouchListenerC0497a2.f2888o = false;
                abstractView$OnTouchListenerC0497a2.m24487c();
            }
            c0498a.m24468a();
            AbstractView$OnTouchListenerC0497a.this.mo24444j(c0498a.m24467b(), c0498a.m24466c());
            C1150w.m21545f0(AbstractView$OnTouchListenerC0497a.this.f2877d, this);
        }
    }

    public AbstractView$OnTouchListenerC0497a(View view) {
        this.f2877d = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = (int) ((1575.0f * f) + 0.5f);
        m24476o(f2, f2);
        float f3 = (int) ((f * 315.0f) + 0.5f);
        m24475p(f3, f3);
        m24479l(1);
        m24477n(Float.MAX_VALUE, Float.MAX_VALUE);
        m24472s(0.2f, 0.2f);
        m24471t(1.0f, 1.0f);
        m24480k(f2874a);
        m24473r(500);
        m24474q(500);
    }

    /* renamed from: d */
    private float m24486d(int i, float f, float f2, float f3) {
        float m24482h = m24482h(this.f2879f[i], f2, this.f2880g[i], f);
        int i2 = (m24482h > 0.0f ? 1 : (m24482h == 0.0f ? 0 : -1));
        if (i2 == 0) {
            return 0.0f;
        }
        float f4 = this.f2883j[i];
        float f5 = this.f2884k[i];
        float f6 = this.f2885l[i];
        float f7 = f4 * f3;
        return i2 > 0 ? m24485e(m24482h * f7, f5, f6) : -m24485e((-m24482h) * f7, f5, f6);
    }

    /* renamed from: e */
    static float m24485e(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* renamed from: f */
    static int m24484f(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    /* renamed from: g */
    private float m24483g(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.f2881h;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.f2889p && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    /* renamed from: h */
    private float m24482h(float f, float f2, float f3, float f4) {
        float interpolation;
        float m24485e = m24485e(f * f2, 0.0f, f3);
        float m24483g = m24483g(f2 - f4, m24485e) - m24483g(f4, m24485e);
        if (m24483g < 0.0f) {
            interpolation = -this.f2876c.getInterpolation(-m24483g);
        } else if (m24483g <= 0.0f) {
            return 0.0f;
        } else {
            interpolation = this.f2876c.getInterpolation(m24483g);
        }
        return m24485e(interpolation, -1.0f, 1.0f);
    }

    /* renamed from: i */
    private void m24481i() {
        if (this.f2887n) {
            this.f2889p = false;
        } else {
            this.f2875b.m24460i();
        }
    }

    /* renamed from: v */
    private void m24469v() {
        int i;
        if (this.f2878e == null) {
            this.f2878e = new RunnableC0499b();
        }
        this.f2889p = true;
        this.f2887n = true;
        if (this.f2886m || (i = this.f2882i) <= 0) {
            this.f2878e.run();
        } else {
            C1150w.m21543g0(this.f2877d, this.f2878e, i);
        }
        this.f2886m = true;
    }

    /* renamed from: a */
    public abstract boolean mo24446a(int i);

    /* renamed from: b */
    public abstract boolean mo24445b(int i);

    /* renamed from: c */
    void m24487c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f2877d.onTouchEvent(obtain);
        obtain.recycle();
    }

    /* renamed from: j */
    public abstract void mo24444j(int i, int i2);

    /* renamed from: k */
    public AbstractView$OnTouchListenerC0497a m24480k(int i) {
        this.f2882i = i;
        return this;
    }

    /* renamed from: l */
    public AbstractView$OnTouchListenerC0497a m24479l(int i) {
        this.f2881h = i;
        return this;
    }

    /* renamed from: m */
    public AbstractView$OnTouchListenerC0497a m24478m(boolean z) {
        if (this.f2890q && !z) {
            m24481i();
        }
        this.f2890q = z;
        return this;
    }

    /* renamed from: n */
    public AbstractView$OnTouchListenerC0497a m24477n(float f, float f2) {
        float[] fArr = this.f2880g;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    /* renamed from: o */
    public AbstractView$OnTouchListenerC0497a m24476o(float f, float f2) {
        float[] fArr = this.f2885l;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        if (r0 != 3) goto L12;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f2890q) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                }
            }
            m24481i();
            return this.f2891r && this.f2889p;
        }
        this.f2888o = true;
        this.f2886m = false;
        this.f2875b.m24457l(m24486d(0, motionEvent.getX(), view.getWidth(), this.f2877d.getWidth()), m24486d(1, motionEvent.getY(), view.getHeight(), this.f2877d.getHeight()));
        if (!this.f2889p && m24470u()) {
            m24469v();
        }
        if (this.f2891r) {
            return false;
        }
    }

    /* renamed from: p */
    public AbstractView$OnTouchListenerC0497a m24475p(float f, float f2) {
        float[] fArr = this.f2884k;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* renamed from: q */
    public AbstractView$OnTouchListenerC0497a m24474q(int i) {
        this.f2875b.m24459j(i);
        return this;
    }

    /* renamed from: r */
    public AbstractView$OnTouchListenerC0497a m24473r(int i) {
        this.f2875b.m24458k(i);
        return this;
    }

    /* renamed from: s */
    public AbstractView$OnTouchListenerC0497a m24472s(float f, float f2) {
        float[] fArr = this.f2879f;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    /* renamed from: t */
    public AbstractView$OnTouchListenerC0497a m24471t(float f, float f2) {
        float[] fArr = this.f2883j;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* renamed from: u */
    boolean m24470u() {
        C0498a c0498a = this.f2875b;
        int m24463f = c0498a.m24463f();
        int m24465d = c0498a.m24465d();
        return (m24463f != 0 && mo24445b(m24463f)) || (m24465d != 0 && mo24446a(m24465d));
    }
}
