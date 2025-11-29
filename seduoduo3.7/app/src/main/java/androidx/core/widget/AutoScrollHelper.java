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
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public abstract class AutoScrollHelper implements View.OnTouchListener {

    /* renamed from: a */
    public static final int f3766a = ViewConfiguration.getTapTimeout();

    /* renamed from: d */
    public final View f3769d;

    /* renamed from: e */
    public Runnable f3770e;

    /* renamed from: h */
    public int f3773h;

    /* renamed from: i */
    public int f3774i;

    /* renamed from: m */
    public boolean f3778m;

    /* renamed from: n */
    public boolean f3779n;

    /* renamed from: o */
    public boolean f3780o;

    /* renamed from: p */
    public boolean f3781p;

    /* renamed from: q */
    public boolean f3782q;

    /* renamed from: r */
    public boolean f3783r;

    /* renamed from: b */
    public final ClampedScroller f3767b = new ClampedScroller();

    /* renamed from: c */
    public final Interpolator f3768c = new AccelerateInterpolator();

    /* renamed from: f */
    public float[] f3771f = {0.0f, 0.0f};

    /* renamed from: g */
    public float[] f3772g = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: j */
    public float[] f3775j = {0.0f, 0.0f};

    /* renamed from: k */
    public float[] f3776k = {0.0f, 0.0f};

    /* renamed from: l */
    public float[] f3777l = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ClampedScroller {

        /* renamed from: a */
        public int f3784a;

        /* renamed from: b */
        public int f3785b;

        /* renamed from: c */
        public float f3786c;

        /* renamed from: d */
        public float f3787d;

        /* renamed from: j */
        public float f3793j;

        /* renamed from: k */
        public int f3794k;

        /* renamed from: e */
        public long f3788e = Long.MIN_VALUE;

        /* renamed from: i */
        public long f3792i = -1;

        /* renamed from: f */
        public long f3789f = 0;

        /* renamed from: g */
        public int f3790g = 0;

        /* renamed from: h */
        public int f3791h = 0;

        /* renamed from: a */
        public final float m39277a(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        /* renamed from: a */
        public void m39275a(int i) {
            this.f3785b = i;
        }

        /* renamed from: b */
        public void m39272b(int i) {
            this.f3784a = i;
        }

        /* renamed from: c */
        public int m39271c() {
            return this.f3791h;
        }

        /* renamed from: d */
        public int m39270d() {
            float f = this.f3786c;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: e */
        public int m39269e() {
            float f = this.f3787d;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: f */
        public boolean m39268f() {
            return this.f3792i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f3792i + ((long) this.f3794k);
        }

        /* renamed from: g */
        public void m39267g() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3794k = AutoScrollHelper.m39292a((int) (currentAnimationTimeMillis - this.f3788e), 0, this.f3785b);
            this.f3793j = m39274a(currentAnimationTimeMillis);
            this.f3792i = currentAnimationTimeMillis;
        }

        /* renamed from: h */
        public void m39266h() {
            this.f3788e = AnimationUtils.currentAnimationTimeMillis();
            this.f3792i = -1L;
            this.f3789f = this.f3788e;
            this.f3793j = 0.5f;
            this.f3790g = 0;
            this.f3791h = 0;
        }

        /* renamed from: a */
        public final float m39274a(long j) {
            if (j < this.f3788e) {
                return 0.0f;
            }
            long j2 = this.f3792i;
            if (j2 < 0 || j < j2) {
                return AutoScrollHelper.m39295a(((float) (j - this.f3788e)) / this.f3784a, 0.0f, 1.0f) * 0.5f;
            }
            long j3 = j - j2;
            float f = this.f3793j;
            return (1.0f - f) + (f * AutoScrollHelper.m39295a(((float) j3) / this.f3794k, 0.0f, 1.0f));
        }

        /* renamed from: b */
        public int m39273b() {
            return this.f3790g;
        }

        /* renamed from: a */
        public void m39278a() {
            if (this.f3789f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float a = m39277a(m39274a(currentAnimationTimeMillis));
                this.f3789f = currentAnimationTimeMillis;
                float f = ((float) (currentAnimationTimeMillis - this.f3789f)) * a;
                this.f3790g = (int) (this.f3786c * f);
                this.f3791h = (int) (f * this.f3787d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        /* renamed from: a */
        public void m39276a(float f, float f2) {
            this.f3786c = f;
            this.f3787d = f2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ScrollAnimationRunnable implements Runnable {
        public ScrollAnimationRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoScrollHelper autoScrollHelper = AutoScrollHelper.this;
            if (autoScrollHelper.f3781p) {
                if (autoScrollHelper.f3779n) {
                    autoScrollHelper.f3779n = false;
                    autoScrollHelper.f3767b.m39266h();
                }
                ClampedScroller clampedScroller = AutoScrollHelper.this.f3767b;
                if (clampedScroller.m39268f() || !AutoScrollHelper.this.m39288c()) {
                    AutoScrollHelper.this.f3781p = false;
                    return;
                }
                AutoScrollHelper autoScrollHelper2 = AutoScrollHelper.this;
                if (autoScrollHelper2.f3780o) {
                    autoScrollHelper2.f3780o = false;
                    autoScrollHelper2.m39297a();
                }
                clampedScroller.m39278a();
                AutoScrollHelper.this.mo39254a(clampedScroller.m39273b(), clampedScroller.m39271c());
                ViewCompat.m39631a(AutoScrollHelper.this.f3769d, this);
            }
        }
    }

    public AutoScrollHelper(@NonNull View view) {
        this.f3769d = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = (int) ((1575.0f * f) + 0.5f);
        m39287c(f2, f2);
        float f3 = (int) ((f * 315.0f) + 0.5f);
        m39284d(f3, f3);
        m39283d(1);
        m39289b(Float.MAX_VALUE, Float.MAX_VALUE);
        m39282e(0.2f, 0.2f);
        m39280f(1.0f, 1.0f);
        m39286c(f3766a);
        m39279f(TbsListener.ErrorCode.INFO_CODE_MINIQB);
        m39281e(TbsListener.ErrorCode.INFO_CODE_MINIQB);
    }

    /* renamed from: a */
    public static float m39295a(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* renamed from: a */
    public static int m39292a(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    /* renamed from: a */
    public AutoScrollHelper m39291a(boolean z) {
        if (this.f3782q && !z) {
            m39290b();
        }
        this.f3782q = z;
        return this;
    }

    /* renamed from: a */
    public abstract void mo39254a(int i, int i2);

    /* renamed from: a */
    public abstract boolean mo39255a(int i);

    @NonNull
    /* renamed from: b */
    public AutoScrollHelper m39289b(float f, float f2) {
        float[] fArr = this.f3772g;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    /* renamed from: b */
    public abstract boolean mo39253b(int i);

    @NonNull
    /* renamed from: c */
    public AutoScrollHelper m39287c(float f, float f2) {
        float[] fArr = this.f3777l;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public AutoScrollHelper m39284d(float f, float f2) {
        float[] fArr = this.f3776k;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @NonNull
    /* renamed from: e */
    public AutoScrollHelper m39282e(float f, float f2) {
        float[] fArr = this.f3771f;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @NonNull
    /* renamed from: f */
    public AutoScrollHelper m39280f(float f, float f2) {
        float[] fArr = this.f3775j;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        if (r0 != 3) goto L19;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f3782q
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.m39290b()
            goto L58
        L1a:
            r5.f3780o = r2
            r5.f3778m = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f3769d
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.m39293a(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f3769d
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.m39293a(r2, r7, r6, r3)
            androidx.core.widget.AutoScrollHelper$ClampedScroller r7 = r5.f3767b
            r7.m39276a(r0, r6)
            boolean r6 = r5.f3781p
            if (r6 != 0) goto L58
            boolean r6 = r5.m39288c()
            if (r6 == 0) goto L58
            r5.m39285d()
        L58:
            boolean r6 = r5.f3783r
            if (r6 == 0) goto L61
            boolean r6 = r5.f3781p
            if (r6 == 0) goto L61
            r1 = 1
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.AutoScrollHelper.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: b */
    public final void m39290b() {
        if (this.f3779n) {
            this.f3781p = false;
        } else {
            this.f3767b.m39267g();
        }
    }

    @NonNull
    /* renamed from: c */
    public AutoScrollHelper m39286c(int i) {
        this.f3774i = i;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public AutoScrollHelper m39283d(int i) {
        this.f3773h = i;
        return this;
    }

    @NonNull
    /* renamed from: e */
    public AutoScrollHelper m39281e(int i) {
        this.f3767b.m39275a(i);
        return this;
    }

    @NonNull
    /* renamed from: f */
    public AutoScrollHelper m39279f(int i) {
        this.f3767b.m39272b(i);
        return this;
    }

    /* renamed from: a */
    public final float m39293a(int i, float f, float f2, float f3) {
        float a = m39294a(this.f3771f[i], f2, this.f3772g[i], f);
        int i2 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
        if (i2 == 0) {
            return 0.0f;
        }
        float f4 = this.f3775j[i];
        float f5 = this.f3776k[i];
        float f6 = this.f3777l[i];
        float f7 = f4 * f3;
        if (i2 > 0) {
            return m39295a(a * f7, f5, f6);
        }
        return -m39295a((-a) * f7, f5, f6);
    }

    /* renamed from: c */
    public boolean m39288c() {
        ClampedScroller clampedScroller = this.f3767b;
        int e = clampedScroller.m39269e();
        int d = clampedScroller.m39270d();
        return (e != 0 && mo39253b(e)) || (d != 0 && mo39255a(d));
    }

    /* renamed from: d */
    public final void m39285d() {
        int i;
        if (this.f3770e == null) {
            this.f3770e = new ScrollAnimationRunnable();
        }
        this.f3781p = true;
        this.f3779n = true;
        if (this.f3778m || (i = this.f3774i) <= 0) {
            this.f3770e.run();
        } else {
            ViewCompat.m39630a(this.f3769d, this.f3770e, i);
        }
        this.f3778m = true;
    }

    /* renamed from: a */
    public final float m39294a(float f, float f2, float f3, float f4) {
        float f5;
        float a = m39295a(f * f2, 0.0f, f3);
        float a2 = m39296a(f2 - f4, a) - m39296a(f4, a);
        if (a2 < 0.0f) {
            f5 = -this.f3768c.getInterpolation(-a2);
        } else if (a2 <= 0.0f) {
            return 0.0f;
        } else {
            f5 = this.f3768c.getInterpolation(a2);
        }
        return m39295a(f5, -1.0f, 1.0f);
    }

    /* renamed from: a */
    public final float m39296a(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.f3773h;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.f3781p && this.f3773h == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    /* renamed from: a */
    public void m39297a() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f3769d.onTouchEvent(obtain);
        obtain.recycle();
    }
}
