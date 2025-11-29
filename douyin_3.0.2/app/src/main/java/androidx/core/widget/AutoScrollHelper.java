package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.yalantis.ucrop.view.CropImageView;

/* renamed from: androidx.core.widget.a */
/* loaded from: classes.dex */
public abstract class AutoScrollHelper implements View.OnTouchListener {

    /* renamed from: A */
    private static final int f4259A = 315;

    /* renamed from: B */
    private static final int f4260B = 1575;

    /* renamed from: C */
    private static final float f4261C = Float.MAX_VALUE;

    /* renamed from: D */
    private static final float f4262D = 0.2f;

    /* renamed from: E */
    private static final float f4263E = 1.0f;

    /* renamed from: F */
    private static final int f4264F = ViewConfiguration.getTapTimeout();

    /* renamed from: G */
    private static final int f4265G = 500;

    /* renamed from: H */
    private static final int f4266H = 500;

    /* renamed from: a */
    public static final float f4267a = 0.0f;

    /* renamed from: b */
    public static final float f4268b = Float.MAX_VALUE;

    /* renamed from: c */
    public static final float f4269c = 0.0f;

    /* renamed from: d */
    public static final int f4270d = 0;

    /* renamed from: e */
    public static final int f4271e = 1;

    /* renamed from: f */
    public static final int f4272f = 2;

    /* renamed from: l */
    private static final int f4273l = 0;

    /* renamed from: m */
    private static final int f4274m = 1;

    /* renamed from: z */
    private static final int f4275z = 1;

    /* renamed from: h */
    final View f4277h;

    /* renamed from: i */
    boolean f4278i;

    /* renamed from: j */
    boolean f4279j;

    /* renamed from: k */
    boolean f4280k;

    /* renamed from: o */
    private Runnable f4282o;

    /* renamed from: r */
    private int f4285r;

    /* renamed from: s */
    private int f4286s;

    /* renamed from: w */
    private boolean f4290w;

    /* renamed from: x */
    private boolean f4291x;

    /* renamed from: y */
    private boolean f4292y;

    /* renamed from: g */
    final C0516a f4276g = new C0516a();

    /* renamed from: n */
    private final Interpolator f4281n = new AccelerateInterpolator();

    /* renamed from: p */
    private float[] f4283p = {0.0f, 0.0f};

    /* renamed from: q */
    private float[] f4284q = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: t */
    private float[] f4287t = {0.0f, 0.0f};

    /* renamed from: u */
    private float[] f4288u = {0.0f, 0.0f};

    /* renamed from: v */
    private float[] f4289v = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: a */
    static float m34522a(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* renamed from: a */
    static int m34518a(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    /* renamed from: a */
    public abstract void mo34469a(int i, int i2);

    /* renamed from: e */
    public abstract boolean mo34468e(int i);

    /* renamed from: f */
    public abstract boolean mo34467f(int i);

    public AutoScrollHelper(@NonNull View view) {
        this.f4277h = view;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        float f = (int) ((displayMetrics.density * 1575.0f) + 0.5f);
        m34523a(f, f);
        float f2 = (int) ((displayMetrics.density * 315.0f) + 0.5f);
        m34515b(f2, f2);
        m34520a(1);
        m34505e(Float.MAX_VALUE, Float.MAX_VALUE);
        m34508d(f4262D, f4262D);
        m34511c(1.0f, 1.0f);
        m34514b(f4264F);
        m34510c(CropImageView.f31440b);
        m34507d(CropImageView.f31440b);
    }

    /* renamed from: a */
    public AutoScrollHelper m34517a(boolean z) {
        if (this.f4291x && !z) {
            m34504f();
        }
        this.f4291x = z;
        return this;
    }

    /* renamed from: a */
    public boolean m34524a() {
        return this.f4291x;
    }

    /* renamed from: b */
    public AutoScrollHelper m34513b(boolean z) {
        this.f4292y = z;
        return this;
    }

    /* renamed from: b */
    public boolean m34516b() {
        return this.f4292y;
    }

    @NonNull
    /* renamed from: a */
    public AutoScrollHelper m34523a(float f, float f2) {
        float[] fArr = this.f4289v;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    /* renamed from: b */
    public AutoScrollHelper m34515b(float f, float f2) {
        float[] fArr = this.f4288u;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    /* renamed from: c */
    public AutoScrollHelper m34511c(float f, float f2) {
        float[] fArr = this.f4287t;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public AutoScrollHelper m34520a(int i) {
        this.f4285r = i;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public AutoScrollHelper m34508d(float f, float f2) {
        float[] fArr = this.f4283p;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @NonNull
    /* renamed from: e */
    public AutoScrollHelper m34505e(float f, float f2) {
        float[] fArr = this.f4284q;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @NonNull
    /* renamed from: b */
    public AutoScrollHelper m34514b(int i) {
        this.f4286s = i;
        return this;
    }

    @NonNull
    /* renamed from: c */
    public AutoScrollHelper m34510c(int i) {
        this.f4276g.m34499a(i);
        return this;
    }

    @NonNull
    /* renamed from: d */
    public AutoScrollHelper m34507d(int i) {
        this.f4276g.m34496b(i);
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f4291x) {
            return false;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f4279j = true;
                this.f4290w = false;
                this.f4276g.m34500a(m34519a(0, motionEvent.getX(), view.getWidth(), this.f4277h.getWidth()), m34519a(1, motionEvent.getY(), view.getHeight(), this.f4277h.getHeight()));
                if (!this.f4280k && m34512c()) {
                    m34506e();
                    break;
                }
                break;
            case 1:
            case 3:
                m34504f();
                break;
            case 2:
                this.f4276g.m34500a(m34519a(0, motionEvent.getX(), view.getWidth(), this.f4277h.getWidth()), m34519a(1, motionEvent.getY(), view.getHeight(), this.f4277h.getHeight()));
                if (!this.f4280k) {
                    m34506e();
                    break;
                }
                break;
        }
        return this.f4292y && this.f4280k;
    }

    /* renamed from: c */
    boolean m34512c() {
        C0516a aVar = this.f4276g;
        int f = aVar.m34492f();
        int e = aVar.m34493e();
        return (f != 0 && mo34467f(f)) || (e != 0 && mo34468e(e));
    }

    /* renamed from: e */
    private void m34506e() {
        int i;
        if (this.f4282o == null) {
            this.f4282o = new RunnableC0517b();
        }
        this.f4280k = true;
        this.f4278i = true;
        if (this.f4290w || (i = this.f4286s) <= 0) {
            this.f4282o.run();
        } else {
            ViewCompat.m35284a(this.f4277h, this.f4282o, i);
        }
        this.f4290w = true;
    }

    /* renamed from: f */
    private void m34504f() {
        if (this.f4278i) {
            this.f4280k = false;
        } else {
            this.f4276g.m34497b();
        }
    }

    /* renamed from: a */
    private float m34519a(int i, float f, float f2, float f3) {
        float a = m34521a(this.f4283p[i], f2, this.f4284q[i], f);
        int i2 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
        if (i2 == 0) {
            return 0.0f;
        }
        float f4 = this.f4287t[i];
        float f5 = this.f4288u[i];
        float f6 = this.f4289v[i];
        float f7 = f4 * f3;
        if (i2 > 0) {
            return m34522a(a * f7, f5, f6);
        }
        return -m34522a((-a) * f7, f5, f6);
    }

    /* renamed from: a */
    private float m34521a(float f, float f2, float f3, float f4) {
        float f5;
        float a = m34522a(f * f2, 0.0f, f3);
        float f6 = m34503f(f2 - f4, a) - m34503f(f4, a);
        if (f6 < 0.0f) {
            f5 = -this.f4281n.getInterpolation(-f6);
        } else if (f6 <= 0.0f) {
            return 0.0f;
        } else {
            f5 = this.f4281n.getInterpolation(f6);
        }
        return m34522a(f5, -1.0f, 1.0f);
    }

    /* renamed from: f */
    private float m34503f(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.f4285r;
        switch (i) {
            case 0:
            case 1:
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.f4280k && i == 1) {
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

    /* renamed from: d */
    void m34509d() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f4277h.onTouchEvent(obtain);
        obtain.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoScrollHelper.java */
    /* renamed from: androidx.core.widget.a$b */
    /* loaded from: classes.dex */
    public class RunnableC0517b implements Runnable {
        RunnableC0517b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AutoScrollHelper.this.f4280k) {
                if (AutoScrollHelper.this.f4278i) {
                    AutoScrollHelper aVar = AutoScrollHelper.this;
                    aVar.f4278i = false;
                    aVar.f4276g.m34502a();
                }
                C0516a aVar2 = AutoScrollHelper.this.f4276g;
                if (aVar2.m34495c() || !AutoScrollHelper.this.m34512c()) {
                    AutoScrollHelper.this.f4280k = false;
                    return;
                }
                if (AutoScrollHelper.this.f4279j) {
                    AutoScrollHelper aVar3 = AutoScrollHelper.this;
                    aVar3.f4279j = false;
                    aVar3.m34509d();
                }
                aVar2.m34494d();
                AutoScrollHelper.this.mo34469a(aVar2.m34491g(), aVar2.m34490h());
                ViewCompat.m35285a(AutoScrollHelper.this.f4277h, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoScrollHelper.java */
    /* renamed from: androidx.core.widget.a$a */
    /* loaded from: classes.dex */
    public static class C0516a {

        /* renamed from: a */
        private int f4293a;

        /* renamed from: b */
        private int f4294b;

        /* renamed from: c */
        private float f4295c;

        /* renamed from: d */
        private float f4296d;

        /* renamed from: j */
        private float f4302j;

        /* renamed from: k */
        private int f4303k;

        /* renamed from: e */
        private long f4297e = Long.MIN_VALUE;

        /* renamed from: i */
        private long f4301i = -1;

        /* renamed from: f */
        private long f4298f = 0;

        /* renamed from: g */
        private int f4299g = 0;

        /* renamed from: h */
        private int f4300h = 0;

        /* renamed from: a */
        private float m34501a(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        C0516a() {
        }

        /* renamed from: a */
        public void m34499a(int i) {
            this.f4293a = i;
        }

        /* renamed from: b */
        public void m34496b(int i) {
            this.f4294b = i;
        }

        /* renamed from: a */
        public void m34502a() {
            this.f4297e = AnimationUtils.currentAnimationTimeMillis();
            this.f4301i = -1L;
            this.f4298f = this.f4297e;
            this.f4302j = 0.5f;
            this.f4299g = 0;
            this.f4300h = 0;
        }

        /* renamed from: b */
        public void m34497b() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f4303k = AutoScrollHelper.m34518a((int) (currentAnimationTimeMillis - this.f4297e), 0, this.f4294b);
            this.f4302j = m34498a(currentAnimationTimeMillis);
            this.f4301i = currentAnimationTimeMillis;
        }

        /* renamed from: c */
        public boolean m34495c() {
            return this.f4301i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f4301i + ((long) this.f4303k);
        }

        /* renamed from: a */
        private float m34498a(long j) {
            if (j < this.f4297e) {
                return 0.0f;
            }
            long j2 = this.f4301i;
            if (j2 < 0 || j < j2) {
                return AutoScrollHelper.m34522a(((float) (j - this.f4297e)) / this.f4293a, 0.0f, 1.0f) * 0.5f;
            }
            long j3 = j - j2;
            float f = this.f4302j;
            return (1.0f - f) + (f * AutoScrollHelper.m34522a(((float) j3) / this.f4303k, 0.0f, 1.0f));
        }

        /* renamed from: d */
        public void m34494d() {
            if (this.f4298f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float a = m34501a(m34498a(currentAnimationTimeMillis));
                this.f4298f = currentAnimationTimeMillis;
                float f = ((float) (currentAnimationTimeMillis - this.f4298f)) * a;
                this.f4299g = (int) (this.f4295c * f);
                this.f4300h = (int) (f * this.f4296d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        /* renamed from: a */
        public void m34500a(float f, float f2) {
            this.f4295c = f;
            this.f4296d = f2;
        }

        /* renamed from: e */
        public int m34493e() {
            float f = this.f4295c;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: f */
        public int m34492f() {
            float f = this.f4296d;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: g */
        public int m34491g() {
            return this.f4299g;
        }

        /* renamed from: h */
        public int m34490h() {
            return this.f4300h;
        }
    }
}
