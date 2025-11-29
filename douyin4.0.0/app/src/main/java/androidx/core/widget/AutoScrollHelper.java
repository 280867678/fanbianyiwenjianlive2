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
    private static final int f5664A = 315;

    /* renamed from: B */
    private static final int f5665B = 1575;

    /* renamed from: C */
    private static final float f5666C = Float.MAX_VALUE;

    /* renamed from: D */
    private static final float f5667D = 0.2f;

    /* renamed from: E */
    private static final float f5668E = 1.0f;

    /* renamed from: F */
    private static final int f5669F = ViewConfiguration.getTapTimeout();

    /* renamed from: G */
    private static final int f5670G = 500;

    /* renamed from: H */
    private static final int f5671H = 500;

    /* renamed from: a */
    public static final float f5672a = 0.0f;

    /* renamed from: b */
    public static final float f5673b = Float.MAX_VALUE;

    /* renamed from: c */
    public static final float f5674c = 0.0f;

    /* renamed from: d */
    public static final int f5675d = 0;

    /* renamed from: e */
    public static final int f5676e = 1;

    /* renamed from: f */
    public static final int f5677f = 2;

    /* renamed from: l */
    private static final int f5678l = 0;

    /* renamed from: m */
    private static final int f5679m = 1;

    /* renamed from: z */
    private static final int f5680z = 1;

    /* renamed from: h */
    final View f5682h;

    /* renamed from: i */
    boolean f5683i;

    /* renamed from: j */
    boolean f5684j;

    /* renamed from: k */
    boolean f5685k;

    /* renamed from: o */
    private Runnable f5687o;

    /* renamed from: r */
    private int f5690r;

    /* renamed from: s */
    private int f5691s;

    /* renamed from: w */
    private boolean f5695w;

    /* renamed from: x */
    private boolean f5696x;

    /* renamed from: y */
    private boolean f5697y;

    /* renamed from: g */
    final C0650a f5681g = new C0650a();

    /* renamed from: n */
    private final Interpolator f5686n = new AccelerateInterpolator();

    /* renamed from: p */
    private float[] f5688p = {0.0f, 0.0f};

    /* renamed from: q */
    private float[] f5689q = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: t */
    private float[] f5692t = {0.0f, 0.0f};

    /* renamed from: u */
    private float[] f5693u = {0.0f, 0.0f};

    /* renamed from: v */
    private float[] f5694v = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: a */
    static float m38226a(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* renamed from: a */
    static int m38222a(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    /* renamed from: a */
    public abstract void mo38173a(int i, int i2);

    /* renamed from: e */
    public abstract boolean mo38172e(int i);

    /* renamed from: f */
    public abstract boolean mo38171f(int i);

    public AutoScrollHelper(@NonNull View view) {
        this.f5682h = view;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        float f = (int) ((displayMetrics.density * 1575.0f) + 0.5f);
        m38227a(f, f);
        float f2 = (int) ((displayMetrics.density * 315.0f) + 0.5f);
        m38219b(f2, f2);
        m38224a(1);
        m38209e(Float.MAX_VALUE, Float.MAX_VALUE);
        m38212d(f5667D, f5667D);
        m38215c(1.0f, 1.0f);
        m38218b(f5669F);
        m38214c(CropImageView.f35066b);
        m38211d(CropImageView.f35066b);
    }

    /* renamed from: a */
    public AutoScrollHelper m38221a(boolean z) {
        if (this.f5696x && !z) {
            m38208f();
        }
        this.f5696x = z;
        return this;
    }

    /* renamed from: a */
    public boolean m38228a() {
        return this.f5696x;
    }

    /* renamed from: b */
    public AutoScrollHelper m38217b(boolean z) {
        this.f5697y = z;
        return this;
    }

    /* renamed from: b */
    public boolean m38220b() {
        return this.f5697y;
    }

    @NonNull
    /* renamed from: a */
    public AutoScrollHelper m38227a(float f, float f2) {
        float[] fArr = this.f5694v;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    /* renamed from: b */
    public AutoScrollHelper m38219b(float f, float f2) {
        float[] fArr = this.f5693u;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    /* renamed from: c */
    public AutoScrollHelper m38215c(float f, float f2) {
        float[] fArr = this.f5692t;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public AutoScrollHelper m38224a(int i) {
        this.f5690r = i;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public AutoScrollHelper m38212d(float f, float f2) {
        float[] fArr = this.f5688p;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @NonNull
    /* renamed from: e */
    public AutoScrollHelper m38209e(float f, float f2) {
        float[] fArr = this.f5689q;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @NonNull
    /* renamed from: b */
    public AutoScrollHelper m38218b(int i) {
        this.f5691s = i;
        return this;
    }

    @NonNull
    /* renamed from: c */
    public AutoScrollHelper m38214c(int i) {
        this.f5681g.m38203a(i);
        return this;
    }

    @NonNull
    /* renamed from: d */
    public AutoScrollHelper m38211d(int i) {
        this.f5681g.m38200b(i);
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f5696x) {
            return false;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f5684j = true;
                this.f5695w = false;
                this.f5681g.m38204a(m38223a(0, motionEvent.getX(), view.getWidth(), this.f5682h.getWidth()), m38223a(1, motionEvent.getY(), view.getHeight(), this.f5682h.getHeight()));
                if (!this.f5685k && m38216c()) {
                    m38210e();
                    break;
                }
                break;
            case 1:
            case 3:
                m38208f();
                break;
            case 2:
                this.f5681g.m38204a(m38223a(0, motionEvent.getX(), view.getWidth(), this.f5682h.getWidth()), m38223a(1, motionEvent.getY(), view.getHeight(), this.f5682h.getHeight()));
                if (!this.f5685k) {
                    m38210e();
                    break;
                }
                break;
        }
        return this.f5697y && this.f5685k;
    }

    /* renamed from: c */
    boolean m38216c() {
        C0650a aVar = this.f5681g;
        int f = aVar.m38196f();
        int e = aVar.m38197e();
        return (f != 0 && mo38171f(f)) || (e != 0 && mo38172e(e));
    }

    /* renamed from: e */
    private void m38210e() {
        int i;
        if (this.f5687o == null) {
            this.f5687o = new RunnableC0651b();
        }
        this.f5685k = true;
        this.f5683i = true;
        if (this.f5695w || (i = this.f5691s) <= 0) {
            this.f5687o.run();
        } else {
            ViewCompat.m39050a(this.f5682h, this.f5687o, i);
        }
        this.f5695w = true;
    }

    /* renamed from: f */
    private void m38208f() {
        if (this.f5683i) {
            this.f5685k = false;
        } else {
            this.f5681g.m38201b();
        }
    }

    /* renamed from: a */
    private float m38223a(int i, float f, float f2, float f3) {
        float a = m38225a(this.f5688p[i], f2, this.f5689q[i], f);
        int i2 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
        if (i2 == 0) {
            return 0.0f;
        }
        float f4 = this.f5692t[i];
        float f5 = this.f5693u[i];
        float f6 = this.f5694v[i];
        float f7 = f4 * f3;
        if (i2 > 0) {
            return m38226a(a * f7, f5, f6);
        }
        return -m38226a((-a) * f7, f5, f6);
    }

    /* renamed from: a */
    private float m38225a(float f, float f2, float f3, float f4) {
        float f5;
        float a = m38226a(f * f2, 0.0f, f3);
        float f6 = m38207f(f2 - f4, a) - m38207f(f4, a);
        if (f6 < 0.0f) {
            f5 = -this.f5686n.getInterpolation(-f6);
        } else if (f6 <= 0.0f) {
            return 0.0f;
        } else {
            f5 = this.f5686n.getInterpolation(f6);
        }
        return m38226a(f5, -1.0f, 1.0f);
    }

    /* renamed from: f */
    private float m38207f(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.f5690r;
        switch (i) {
            case 0:
            case 1:
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.f5685k && i == 1) {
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
    void m38213d() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f5682h.onTouchEvent(obtain);
        obtain.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoScrollHelper.java */
    /* renamed from: androidx.core.widget.a$b */
    /* loaded from: classes.dex */
    public class RunnableC0651b implements Runnable {
        RunnableC0651b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AutoScrollHelper.this.f5685k) {
                if (AutoScrollHelper.this.f5683i) {
                    AutoScrollHelper aVar = AutoScrollHelper.this;
                    aVar.f5683i = false;
                    aVar.f5681g.m38206a();
                }
                C0650a aVar2 = AutoScrollHelper.this.f5681g;
                if (aVar2.m38199c() || !AutoScrollHelper.this.m38216c()) {
                    AutoScrollHelper.this.f5685k = false;
                    return;
                }
                if (AutoScrollHelper.this.f5684j) {
                    AutoScrollHelper aVar3 = AutoScrollHelper.this;
                    aVar3.f5684j = false;
                    aVar3.m38213d();
                }
                aVar2.m38198d();
                AutoScrollHelper.this.mo38173a(aVar2.m38195g(), aVar2.m38194h());
                ViewCompat.m39051a(AutoScrollHelper.this.f5682h, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoScrollHelper.java */
    /* renamed from: androidx.core.widget.a$a */
    /* loaded from: classes.dex */
    public static class C0650a {

        /* renamed from: a */
        private int f5698a;

        /* renamed from: b */
        private int f5699b;

        /* renamed from: c */
        private float f5700c;

        /* renamed from: d */
        private float f5701d;

        /* renamed from: j */
        private float f5707j;

        /* renamed from: k */
        private int f5708k;

        /* renamed from: e */
        private long f5702e = Long.MIN_VALUE;

        /* renamed from: i */
        private long f5706i = -1;

        /* renamed from: f */
        private long f5703f = 0;

        /* renamed from: g */
        private int f5704g = 0;

        /* renamed from: h */
        private int f5705h = 0;

        /* renamed from: a */
        private float m38205a(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        C0650a() {
        }

        /* renamed from: a */
        public void m38203a(int i) {
            this.f5698a = i;
        }

        /* renamed from: b */
        public void m38200b(int i) {
            this.f5699b = i;
        }

        /* renamed from: a */
        public void m38206a() {
            this.f5702e = AnimationUtils.currentAnimationTimeMillis();
            this.f5706i = -1L;
            this.f5703f = this.f5702e;
            this.f5707j = 0.5f;
            this.f5704g = 0;
            this.f5705h = 0;
        }

        /* renamed from: b */
        public void m38201b() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f5708k = AutoScrollHelper.m38222a((int) (currentAnimationTimeMillis - this.f5702e), 0, this.f5699b);
            this.f5707j = m38202a(currentAnimationTimeMillis);
            this.f5706i = currentAnimationTimeMillis;
        }

        /* renamed from: c */
        public boolean m38199c() {
            return this.f5706i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f5706i + ((long) this.f5708k);
        }

        /* renamed from: a */
        private float m38202a(long j) {
            if (j < this.f5702e) {
                return 0.0f;
            }
            long j2 = this.f5706i;
            if (j2 < 0 || j < j2) {
                return AutoScrollHelper.m38226a(((float) (j - this.f5702e)) / this.f5698a, 0.0f, 1.0f) * 0.5f;
            }
            long j3 = j - j2;
            float f = this.f5707j;
            return (1.0f - f) + (f * AutoScrollHelper.m38226a(((float) j3) / this.f5708k, 0.0f, 1.0f));
        }

        /* renamed from: d */
        public void m38198d() {
            if (this.f5703f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float a = m38205a(m38202a(currentAnimationTimeMillis));
                this.f5703f = currentAnimationTimeMillis;
                float f = ((float) (currentAnimationTimeMillis - this.f5703f)) * a;
                this.f5704g = (int) (this.f5700c * f);
                this.f5705h = (int) (f * this.f5701d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        /* renamed from: a */
        public void m38204a(float f, float f2) {
            this.f5700c = f;
            this.f5701d = f2;
        }

        /* renamed from: e */
        public int m38197e() {
            float f = this.f5700c;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: f */
        public int m38196f() {
            float f = this.f5701d;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: g */
        public int m38195g() {
            return this.f5704g;
        }

        /* renamed from: h */
        public int m38194h() {
            return this.f5705h;
        }
    }
}
