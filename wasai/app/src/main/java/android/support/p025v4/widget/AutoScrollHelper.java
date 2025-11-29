package android.support.p025v4.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.support.p025v4.view.ViewCompat;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* renamed from: android.support.v4.widget.a */
/* loaded from: classes.dex */
public abstract class AutoScrollHelper implements View.OnTouchListener {

    /* renamed from: r */
    private static final int f2504r = ViewConfiguration.getTapTimeout();

    /* renamed from: b */
    final View f2506b;

    /* renamed from: c */
    boolean f2507c;

    /* renamed from: d */
    boolean f2508d;

    /* renamed from: e */
    boolean f2509e;

    /* renamed from: g */
    private Runnable f2511g;

    /* renamed from: j */
    private int f2514j;

    /* renamed from: k */
    private int f2515k;

    /* renamed from: o */
    private boolean f2519o;

    /* renamed from: p */
    private boolean f2520p;

    /* renamed from: q */
    private boolean f2521q;

    /* renamed from: a */
    final C0496a f2505a = new C0496a();

    /* renamed from: f */
    private final Interpolator f2510f = new AccelerateInterpolator();

    /* renamed from: h */
    private float[] f2512h = {0.0f, 0.0f};

    /* renamed from: i */
    private float[] f2513i = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: l */
    private float[] f2516l = {0.0f, 0.0f};

    /* renamed from: m */
    private float[] f2517m = {0.0f, 0.0f};

    /* renamed from: n */
    private float[] f2518n = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: a */
    static float m23574a(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* renamed from: a */
    static int m23570a(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    /* renamed from: a */
    public abstract void mo23476a(int i, int i2);

    /* renamed from: e */
    public abstract boolean mo23475e(int i);

    /* renamed from: f */
    public abstract boolean mo23474f(int i);

    public AutoScrollHelper(View view) {
        this.f2506b = view;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        float f = (int) ((displayMetrics.density * 1575.0f) + 0.5f);
        m23575a(f, f);
        float f2 = (int) ((displayMetrics.density * 315.0f) + 0.5f);
        m23567b(f2, f2);
        m23572a(1);
        m23559e(Float.MAX_VALUE, Float.MAX_VALUE);
        m23561d(0.2f, 0.2f);
        m23564c(1.0f, 1.0f);
        m23566b(f2504r);
        m23563c(500);
        m23560d(500);
    }

    /* renamed from: a */
    public AutoScrollHelper m23569a(boolean z) {
        if (this.f2520p && !z) {
            m23562d();
        }
        this.f2520p = z;
        return this;
    }

    /* renamed from: a */
    public AutoScrollHelper m23575a(float f, float f2) {
        float[] fArr = this.f2518n;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* renamed from: b */
    public AutoScrollHelper m23567b(float f, float f2) {
        float[] fArr = this.f2517m;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* renamed from: c */
    public AutoScrollHelper m23564c(float f, float f2) {
        float[] fArr = this.f2516l;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* renamed from: a */
    public AutoScrollHelper m23572a(int i) {
        this.f2514j = i;
        return this;
    }

    /* renamed from: d */
    public AutoScrollHelper m23561d(float f, float f2) {
        float[] fArr = this.f2512h;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    /* renamed from: e */
    public AutoScrollHelper m23559e(float f, float f2) {
        float[] fArr = this.f2513i;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    /* renamed from: b */
    public AutoScrollHelper m23566b(int i) {
        this.f2515k = i;
        return this;
    }

    /* renamed from: c */
    public AutoScrollHelper m23563c(int i) {
        this.f2505a.m23554a(i);
        return this;
    }

    /* renamed from: d */
    public AutoScrollHelper m23560d(int i) {
        this.f2505a.m23551b(i);
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f2520p) {
            return false;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f2508d = true;
                this.f2519o = false;
                this.f2505a.m23555a(m23571a(0, motionEvent.getX(), view.getWidth(), this.f2506b.getWidth()), m23571a(1, motionEvent.getY(), view.getHeight(), this.f2506b.getHeight()));
                if (!this.f2509e && m23576a()) {
                    m23565c();
                    break;
                }
                break;
            case 1:
            case 3:
                m23562d();
                break;
            case 2:
                this.f2505a.m23555a(m23571a(0, motionEvent.getX(), view.getWidth(), this.f2506b.getWidth()), m23571a(1, motionEvent.getY(), view.getHeight(), this.f2506b.getHeight()));
                if (!this.f2509e) {
                    m23565c();
                    break;
                }
                break;
        }
        return this.f2521q && this.f2509e;
    }

    /* renamed from: a */
    boolean m23576a() {
        C0496a aVar = this.f2505a;
        int f = aVar.m23547f();
        int e = aVar.m23548e();
        return (f != 0 && mo23474f(f)) || (e != 0 && mo23475e(e));
    }

    /* renamed from: c */
    private void m23565c() {
        int i;
        if (this.f2511g == null) {
            this.f2511g = new RunnableC0497b();
        }
        this.f2509e = true;
        this.f2507c = true;
        if (this.f2519o || (i = this.f2515k) <= 0) {
            this.f2511g.run();
        } else {
            ViewCompat.m23685a(this.f2506b, this.f2511g, i);
        }
        this.f2519o = true;
    }

    /* renamed from: d */
    private void m23562d() {
        if (this.f2507c) {
            this.f2509e = false;
        } else {
            this.f2505a.m23552b();
        }
    }

    /* renamed from: a */
    private float m23571a(int i, float f, float f2, float f3) {
        float a = m23573a(this.f2512h[i], f2, this.f2513i[i], f);
        int i2 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
        if (i2 == 0) {
            return 0.0f;
        }
        float f4 = this.f2516l[i];
        float f5 = this.f2517m[i];
        float f6 = this.f2518n[i];
        float f7 = f4 * f3;
        if (i2 > 0) {
            return m23574a(a * f7, f5, f6);
        }
        return -m23574a((-a) * f7, f5, f6);
    }

    /* renamed from: a */
    private float m23573a(float f, float f2, float f3, float f4) {
        float f5;
        float a = m23574a(f * f2, 0.0f, f3);
        float f6 = m23558f(f2 - f4, a) - m23558f(f4, a);
        if (f6 < 0.0f) {
            f5 = -this.f2510f.getInterpolation(-f6);
        } else if (f6 <= 0.0f) {
            return 0.0f;
        } else {
            f5 = this.f2510f.getInterpolation(f6);
        }
        return m23574a(f5, -1.0f, 1.0f);
    }

    /* renamed from: f */
    private float m23558f(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.f2514j;
        switch (i) {
            case 0:
            case 1:
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.f2509e && i == 1) {
                        return 1.0f;
                    }
                }
                break;
            case 2:
                if (f < 0.0f) {
                    return f / (-f2);
                }
                break;
        }
        return 0.0f;
    }

    /* renamed from: b */
    void m23568b() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f2506b.onTouchEvent(obtain);
        obtain.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoScrollHelper.java */
    /* renamed from: android.support.v4.widget.a$b */
    /* loaded from: classes.dex */
    public class RunnableC0497b implements Runnable {
        RunnableC0497b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AutoScrollHelper.this.f2509e) {
                if (AutoScrollHelper.this.f2507c) {
                    AutoScrollHelper aVar = AutoScrollHelper.this;
                    aVar.f2507c = false;
                    aVar.f2505a.m23557a();
                }
                C0496a aVar2 = AutoScrollHelper.this.f2505a;
                if (aVar2.m23550c() || !AutoScrollHelper.this.m23576a()) {
                    AutoScrollHelper.this.f2509e = false;
                    return;
                }
                if (AutoScrollHelper.this.f2508d) {
                    AutoScrollHelper aVar3 = AutoScrollHelper.this;
                    aVar3.f2508d = false;
                    aVar3.m23568b();
                }
                aVar2.m23549d();
                AutoScrollHelper.this.mo23476a(aVar2.m23546g(), aVar2.m23545h());
                ViewCompat.m23686a(AutoScrollHelper.this.f2506b, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoScrollHelper.java */
    /* renamed from: android.support.v4.widget.a$a */
    /* loaded from: classes.dex */
    public static class C0496a {

        /* renamed from: a */
        private int f2522a;

        /* renamed from: b */
        private int f2523b;

        /* renamed from: c */
        private float f2524c;

        /* renamed from: d */
        private float f2525d;

        /* renamed from: j */
        private float f2531j;

        /* renamed from: k */
        private int f2532k;

        /* renamed from: e */
        private long f2526e = Long.MIN_VALUE;

        /* renamed from: i */
        private long f2530i = -1;

        /* renamed from: f */
        private long f2527f = 0;

        /* renamed from: g */
        private int f2528g = 0;

        /* renamed from: h */
        private int f2529h = 0;

        /* renamed from: a */
        private float m23556a(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        C0496a() {
        }

        /* renamed from: a */
        public void m23554a(int i) {
            this.f2522a = i;
        }

        /* renamed from: b */
        public void m23551b(int i) {
            this.f2523b = i;
        }

        /* renamed from: a */
        public void m23557a() {
            this.f2526e = AnimationUtils.currentAnimationTimeMillis();
            this.f2530i = -1L;
            this.f2527f = this.f2526e;
            this.f2531j = 0.5f;
            this.f2528g = 0;
            this.f2529h = 0;
        }

        /* renamed from: b */
        public void m23552b() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2532k = AutoScrollHelper.m23570a((int) (currentAnimationTimeMillis - this.f2526e), 0, this.f2523b);
            this.f2531j = m23553a(currentAnimationTimeMillis);
            this.f2530i = currentAnimationTimeMillis;
        }

        /* renamed from: c */
        public boolean m23550c() {
            return this.f2530i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f2530i + ((long) this.f2532k);
        }

        /* renamed from: a */
        private float m23553a(long j) {
            if (j < this.f2526e) {
                return 0.0f;
            }
            long j2 = this.f2530i;
            if (j2 < 0 || j < j2) {
                return AutoScrollHelper.m23574a(((float) (j - this.f2526e)) / this.f2522a, 0.0f, 1.0f) * 0.5f;
            }
            long j3 = j - j2;
            float f = this.f2531j;
            return (1.0f - f) + (f * AutoScrollHelper.m23574a(((float) j3) / this.f2532k, 0.0f, 1.0f));
        }

        /* renamed from: d */
        public void m23549d() {
            if (this.f2527f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float a = m23556a(m23553a(currentAnimationTimeMillis));
                this.f2527f = currentAnimationTimeMillis;
                float f = ((float) (currentAnimationTimeMillis - this.f2527f)) * a;
                this.f2528g = (int) (this.f2524c * f);
                this.f2529h = (int) (f * this.f2525d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        /* renamed from: a */
        public void m23555a(float f, float f2) {
            this.f2524c = f;
            this.f2525d = f2;
        }

        /* renamed from: e */
        public int m23548e() {
            float f = this.f2524c;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: f */
        public int m23547f() {
            float f = this.f2525d;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: g */
        public int m23546g() {
            return this.f2528g;
        }

        /* renamed from: h */
        public int m23545h() {
            return this.f2529h;
        }
    }
}
