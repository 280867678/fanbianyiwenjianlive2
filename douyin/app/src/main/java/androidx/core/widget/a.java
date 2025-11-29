package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: AutoScrollHelper.java */
/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {
    public static final float F0 = 0.0f;
    public static final float G0 = Float.MAX_VALUE;
    public static final float H0 = 0.0f;
    public static final int I0 = 0;
    public static final int J0 = 1;
    public static final int K0 = 2;
    private static final int L0 = 0;
    private static final int M0 = 1;
    private static final int N0 = 1;
    private static final int O0 = 315;
    private static final int P0 = 1575;
    private static final float Q0 = Float.MAX_VALUE;
    private static final float R0 = 0.2f;
    private static final float S0 = 1.0f;
    private static final int T0 = ViewConfiguration.getTapTimeout();
    private static final int U0 = 500;
    private static final int V0 = 500;
    boolean A0;
    boolean B0;
    boolean C0;
    private boolean D0;
    private boolean E0;
    final View q0;
    private Runnable r0;
    private int u0;
    private int v0;
    private boolean z0;
    final C0036a o0 = new C0036a();
    private final Interpolator p0 = new AccelerateInterpolator();
    private float[] s0 = {0.0f, 0.0f};
    private float[] t0 = {Float.MAX_VALUE, Float.MAX_VALUE};
    private float[] w0 = {0.0f, 0.0f};
    private float[] x0 = {0.0f, 0.0f};
    private float[] y0 = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoScrollHelper.java */
    /* renamed from: androidx.core.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0036a {

        /* renamed from: a  reason: collision with root package name */
        private int f1217a;

        /* renamed from: b  reason: collision with root package name */
        private int f1218b;

        /* renamed from: c  reason: collision with root package name */
        private float f1219c;

        /* renamed from: d  reason: collision with root package name */
        private float f1220d;
        private float j;
        private int k;
        private long e = Long.MIN_VALUE;
        private long i = -1;
        private long f = 0;
        private int g = 0;
        private int h = 0;

        C0036a() {
        }

        private float a(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        public void a(int i) {
            this.f1218b = i;
        }

        public void b(int i) {
            this.f1217a = i;
        }

        public int c() {
            return this.h;
        }

        public int d() {
            float f = this.f1219c;
            return (int) (f / Math.abs(f));
        }

        public int e() {
            float f = this.f1220d;
            return (int) (f / Math.abs(f));
        }

        public boolean f() {
            return this.i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.i + ((long) this.k);
        }

        public void g() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.k = a.a((int) (currentAnimationTimeMillis - this.e), 0, this.f1218b);
            this.j = a(currentAnimationTimeMillis);
            this.i = currentAnimationTimeMillis;
        }

        public void h() {
            this.e = AnimationUtils.currentAnimationTimeMillis();
            this.i = -1L;
            this.f = this.e;
            this.j = 0.5f;
            this.g = 0;
            this.h = 0;
        }

        private float a(long j) {
            if (j < this.e) {
                return 0.0f;
            }
            long j2 = this.i;
            if (j2 < 0 || j < j2) {
                return a.a(((float) (j - this.e)) / this.f1217a, 0.0f, 1.0f) * 0.5f;
            }
            long j3 = j - j2;
            float f = this.j;
            return (1.0f - f) + (f * a.a(((float) j3) / this.k, 0.0f, 1.0f));
        }

        public int b() {
            return this.g;
        }

        public void a() {
            if (this.f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float a2 = a(a(currentAnimationTimeMillis));
                this.f = currentAnimationTimeMillis;
                float f = ((float) (currentAnimationTimeMillis - this.f)) * a2;
                this.g = (int) (this.f1219c * f);
                this.h = (int) (f * this.f1220d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        public void a(float f, float f2) {
            this.f1219c = f;
            this.f1220d = f2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoScrollHelper.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.C0) {
                if (aVar.A0) {
                    aVar.A0 = false;
                    aVar.o0.h();
                }
                C0036a aVar2 = a.this.o0;
                if (aVar2.f() || !a.this.d()) {
                    a.this.C0 = false;
                    return;
                }
                a aVar3 = a.this;
                if (aVar3.B0) {
                    aVar3.B0 = false;
                    aVar3.a();
                }
                aVar2.a();
                a.this.a(aVar2.b(), aVar2.c());
                ViewCompat.a(a.this.q0, this);
            }
        }
    }

    public a(@NonNull View view) {
        this.q0 = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = (int) ((1575.0f * f) + 0.5f);
        b(f2, f2);
        float f3 = (int) ((f * 315.0f) + 0.5f);
        c(f3, f3);
        d(1);
        a(Float.MAX_VALUE, Float.MAX_VALUE);
        d(R0, R0);
        e(1.0f, 1.0f);
        c(T0);
        f(CropImageView.U0);
        e(CropImageView.U0);
    }

    static float a(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    static int a(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    public a a(boolean z) {
        if (this.D0 && !z) {
            e();
        }
        this.D0 = z;
        return this;
    }

    public abstract void a(int i, int i2);

    public abstract boolean a(int i);

    public boolean b() {
        return this.D0;
    }

    public abstract boolean b(int i);

    public boolean c() {
        return this.E0;
    }

    @NonNull
    public a d(int i) {
        this.u0 = i;
        return this;
    }

    @NonNull
    public a e(float f, float f2) {
        float[] fArr = this.w0;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    public a f(int i) {
        this.o0.b(i);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        if (r0 != 3) goto L_0x0058;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.D0
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L_0x001a
            if (r0 == r2) goto L_0x0016
            r3 = 2
            if (r0 == r3) goto L_0x001e
            r6 = 3
            if (r0 == r6) goto L_0x0016
            goto L_0x0058
        L_0x0016:
            r5.e()
            goto L_0x0058
        L_0x001a:
            r5.B0 = r2
            r5.z0 = r1
        L_0x001e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.q0
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.a(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.q0
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.a(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.o0
            r7.a(r0, r6)
            boolean r6 = r5.C0
            if (r6 != 0) goto L_0x0058
            boolean r6 = r5.d()
            if (r6 == 0) goto L_0x0058
            r5.f()
        L_0x0058:
            boolean r6 = r5.E0
            if (r6 == 0) goto L_0x0061
            boolean r6 = r5.C0
            if (r6 == 0) goto L_0x0061
            r1 = 1
        L_0x0061:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    private void f() {
        int i;
        if (this.r0 == null) {
            this.r0 = new b();
        }
        this.C0 = true;
        this.A0 = true;
        if (this.z0 || (i = this.v0) <= 0) {
            this.r0.run();
        } else {
            ViewCompat.a(this.q0, this.r0, i);
        }
        this.z0 = true;
    }

    public a b(boolean z) {
        this.E0 = z;
        return this;
    }

    @NonNull
    public a c(float f, float f2) {
        float[] fArr = this.x0;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    public a d(float f, float f2) {
        float[] fArr = this.s0;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @NonNull
    public a b(float f, float f2) {
        float[] fArr = this.y0;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    public a e(int i) {
        this.o0.a(i);
        return this;
    }

    private void e() {
        if (this.A0) {
            this.C0 = false;
        } else {
            this.o0.g();
        }
    }

    @NonNull
    public a a(float f, float f2) {
        float[] fArr = this.t0;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @NonNull
    public a c(int i) {
        this.v0 = i;
        return this;
    }

    boolean d() {
        C0036a aVar = this.o0;
        int e = aVar.e();
        int d2 = aVar.d();
        return (e != 0 && b(e)) || (d2 != 0 && a(d2));
    }

    private float a(int i, float f, float f2, float f3) {
        float a2 = a(this.s0[i], f2, this.t0[i], f);
        int i2 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
        if (i2 == 0) {
            return 0.0f;
        }
        float f4 = this.w0[i];
        float f5 = this.x0[i];
        float f6 = this.y0[i];
        float f7 = f4 * f3;
        if (i2 > 0) {
            return a(a2 * f7, f5, f6);
        }
        return -a((-a2) * f7, f5, f6);
    }

    private float f(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.u0;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.C0 && this.u0 == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    private float a(float f, float f2, float f3, float f4) {
        float f5;
        float a2 = a(f * f2, 0.0f, f3);
        float f6 = f(f2 - f4, a2) - f(f4, a2);
        if (f6 < 0.0f) {
            f5 = -this.p0.getInterpolation(-f6);
        } else if (f6 <= 0.0f) {
            return 0.0f;
        } else {
            f5 = this.p0.getInterpolation(f6);
        }
        return a(f5, -1.0f, 1.0f);
    }

    void a() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.q0.onTouchEvent(obtain);
        obtain.recycle();
    }
}
