package tencent.p551r0;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;

/* renamed from: tencent.r0.a */
/* loaded from: classes.dex */
public abstract class AutoScrollHelper implements View.OnTouchListener {

    /* renamed from: q */
    public static final int f18446q = ViewConfiguration.getTapTimeout();

    /* renamed from: a */
    public final C4724a f18447a;

    /* renamed from: c */
    public final View f18449c;

    /* renamed from: d */
    public Runnable f18450d;

    /* renamed from: l */
    public boolean f18458l;

    /* renamed from: m */
    public boolean f18459m;

    /* renamed from: n */
    public boolean f18460n;

    /* renamed from: o */
    public boolean f18461o;

    /* renamed from: p */
    public boolean f18462p;

    /* renamed from: b */
    public final Interpolator f18448b = new AccelerateInterpolator();

    /* renamed from: e */
    public float[] f18451e = {0.0f, 0.0f};

    /* renamed from: f */
    public float[] f18452f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: i */
    public float[] f18455i = {0.0f, 0.0f};

    /* renamed from: j */
    public float[] f18456j = {0.0f, 0.0f};

    /* renamed from: k */
    public float[] f18457k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: g */
    public int f18453g = 1;

    /* renamed from: h */
    public int f18454h = f18446q;

    /* compiled from: AutoScrollHelper.java */
    /* renamed from: tencent.r0.a$a */
    /* loaded from: classes.dex */
    public static class C4724a {

        /* renamed from: a */
        public int f18463a;

        /* renamed from: b */
        public int f18464b;

        /* renamed from: c */
        public float f18465c;

        /* renamed from: d */
        public float f18466d;

        /* renamed from: j */
        public float f18472j;

        /* renamed from: k */
        public int f18473k;

        /* renamed from: e */
        public long f18467e = Long.MIN_VALUE;

        /* renamed from: i */
        public long f18471i = -1;

        /* renamed from: f */
        public long f18468f = 0;

        /* renamed from: g */
        public int f18469g = 0;

        /* renamed from: h */
        public int f18470h = 0;

        /* renamed from: a */
        public final float m4454a(long j) {
            long j2 = this.f18467e;
            if (j < j2) {
                return 0.0f;
            }
            long j3 = this.f18471i;
            if (j3 < 0 || j < j3) {
                return AutoScrollHelper.m4458b(((float) (j - j2)) / this.f18463a, 0.0f, 1.0f) * 0.5f;
            }
            float f = this.f18472j;
            return (AutoScrollHelper.m4458b(((float) (j - j3)) / this.f18473k, 0.0f, 1.0f) * f) + (1.0f - f);
        }
    }

    /* compiled from: AutoScrollHelper.java */
    /* renamed from: tencent.r0.a$b */
    /* loaded from: classes.dex */
    public class RunnableC4725b implements Runnable {
        public RunnableC4725b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoScrollHelper aVar = AutoScrollHelper.this;
            if (aVar.f18461o) {
                if (aVar.f18459m) {
                    aVar.f18459m = false;
                    C4724a aVar2 = aVar.f18447a;
                    Objects.requireNonNull(aVar2);
                    long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    aVar2.f18467e = currentAnimationTimeMillis;
                    aVar2.f18471i = -1L;
                    aVar2.f18468f = currentAnimationTimeMillis;
                    aVar2.f18472j = 0.5f;
                    aVar2.f18469g = 0;
                    aVar2.f18470h = 0;
                }
                C4724a aVar3 = AutoScrollHelper.this.f18447a;
                if ((aVar3.f18471i > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar3.f18471i + ((long) aVar3.f18473k)) || !AutoScrollHelper.this.m4455e()) {
                    AutoScrollHelper.this.f18461o = false;
                    return;
                }
                AutoScrollHelper aVar4 = AutoScrollHelper.this;
                if (aVar4.f18460n) {
                    aVar4.f18460n = false;
                    Objects.requireNonNull(aVar4);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    aVar4.f18449c.onTouchEvent(obtain);
                    obtain.recycle();
                }
                if (aVar3.f18468f != 0) {
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = aVar3.m4454a(currentAnimationTimeMillis2);
                    aVar3.f18468f = currentAnimationTimeMillis2;
                    float f = ((float) (currentAnimationTimeMillis2 - aVar3.f18468f)) * ((a * 4.0f) + ((-4.0f) * a * a));
                    aVar3.f18469g = (int) (aVar3.f18465c * f);
                    int i = (int) (f * aVar3.f18466d);
                    aVar3.f18470h = i;
                    ((ListViewAutoScrollHelper) AutoScrollHelper.this).f18475r.scrollListBy(i);
                    View view = AutoScrollHelper.this.f18449c;
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    view.postOnAnimation(this);
                    return;
                }
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
        }
    }

    public AutoScrollHelper(View view) {
        C4724a aVar = new C4724a();
        this.f18447a = aVar;
        this.f18449c = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float[] fArr = this.f18457k;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr[0] = f2;
        fArr[1] = f2;
        float[] fArr2 = this.f18456j;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr2[0] = f3;
        fArr2[1] = f3;
        float[] fArr3 = this.f18452f;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.f18451e;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this.f18455i;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        aVar.f18463a = 500;
        aVar.f18464b = 500;
    }

    /* renamed from: b */
    public static float m4458b(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float m4459a(int r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            float[] r0 = r3.f18451e
            r0 = r0[r4]
            float[] r1 = r3.f18452f
            r1 = r1[r4]
            float r0 = r0 * r6
            r2 = 0
            float r0 = m4458b(r0, r2, r1)
            float r1 = r3.m4457c(r5, r0)
            float r6 = r6 - r5
            float r5 = r3.m4457c(r6, r0)
            float r5 = r5 - r1
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 >= 0) goto L25
            android.view.animation.Interpolator r6 = r3.f18448b
            float r5 = -r5
            float r5 = r6.getInterpolation(r5)
            float r5 = -r5
            goto L2f
        L25:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 <= 0) goto L38
            android.view.animation.Interpolator r6 = r3.f18448b
            float r5 = r6.getInterpolation(r5)
        L2f:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = m4458b(r5, r6, r0)
            goto L39
        L38:
            r5 = r2
        L39:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L3e
            return r2
        L3e:
            float[] r0 = r3.f18455i
            r0 = r0[r4]
            float[] r1 = r3.f18456j
            r1 = r1[r4]
            float[] r2 = r3.f18457k
            r4 = r2[r4]
            float r0 = r0 * r7
            if (r6 <= 0) goto L53
            float r5 = r5 * r0
            float r4 = m4458b(r5, r1, r4)
            return r4
        L53:
            float r5 = -r5
            float r5 = r5 * r0
            float r4 = m4458b(r5, r1, r4)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p551r0.AutoScrollHelper.m4459a(int, float, float, float):float");
    }

    /* renamed from: c */
    public final float m4457c(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.f18453g;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.f18461o && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    /* renamed from: d */
    public final void m4456d() {
        int i = 0;
        if (this.f18459m) {
            this.f18461o = false;
            return;
        }
        C4724a aVar = this.f18447a;
        Objects.requireNonNull(aVar);
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (currentAnimationTimeMillis - aVar.f18467e);
        int i3 = aVar.f18464b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        aVar.f18473k = i;
        aVar.f18472j = aVar.m4454a(currentAnimationTimeMillis);
        aVar.f18471i = currentAnimationTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m4455e() {
        /*
            r9 = this;
            tencent.r0.a$a r0 = r9.f18447a
            float r1 = r0.f18466d
            float r2 = java.lang.Math.abs(r1)
            float r1 = r1 / r2
            int r1 = (int) r1
            float r0 = r0.f18465c
            float r2 = java.lang.Math.abs(r0)
            float r0 = r0 / r2
            int r0 = (int) r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L53
            r4 = r9
            tencent.r0.c r4 = (tencent.p551r0.ListViewAutoScrollHelper) r4
            android.widget.ListView r4 = r4.f18475r
            int r5 = r4.getCount()
            if (r5 != 0) goto L23
        L21:
            r1 = r3
            goto L51
        L23:
            int r6 = r4.getChildCount()
            int r7 = r4.getFirstVisiblePosition()
            int r8 = r7 + r6
            if (r1 <= 0) goto L41
            if (r8 < r5) goto L50
            int r6 = r6 - r2
            android.view.View r1 = r4.getChildAt(r6)
            int r1 = r1.getBottom()
            int r4 = r4.getHeight()
            if (r1 > r4) goto L50
            goto L21
        L41:
            if (r1 >= 0) goto L21
            if (r7 > 0) goto L50
            android.view.View r1 = r4.getChildAt(r3)
            int r1 = r1.getTop()
            if (r1 < 0) goto L50
            goto L21
        L50:
            r1 = r2
        L51:
            if (r1 != 0) goto L54
        L53:
            r2 = r3
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p551r0.AutoScrollHelper.m4455e():boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        if (r0 != 3) goto L28;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f18462p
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
            goto L7f
        L16:
            r5.m4456d()
            goto L7f
        L1a:
            r5.f18460n = r2
            r5.f18458l = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f18449c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.m4459a(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f18449c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.m4459a(r2, r7, r6, r3)
            tencent.r0.a$a r7 = r5.f18447a
            r7.f18465c = r0
            r7.f18466d = r6
            boolean r6 = r5.f18461o
            if (r6 != 0) goto L7f
            boolean r6 = r5.m4455e()
            if (r6 == 0) goto L7f
            java.lang.Runnable r6 = r5.f18450d
            if (r6 != 0) goto L61
            tencent.r0.a$b r6 = new tencent.r0.a$b
            r6.<init>()
            r5.f18450d = r6
        L61:
            r5.f18461o = r2
            r5.f18459m = r2
            boolean r6 = r5.f18458l
            if (r6 != 0) goto L78
            int r6 = r5.f18454h
            if (r6 <= 0) goto L78
            android.view.View r7 = r5.f18449c
            java.lang.Runnable r0 = r5.f18450d
            long r3 = (long) r6
            java.util.concurrent.atomic.AtomicInteger r6 = tencent.p458o0.ViewCompat.f15283a
            r7.postOnAnimationDelayed(r0, r3)
            goto L7d
        L78:
            java.lang.Runnable r6 = r5.f18450d
            r6.run()
        L7d:
            r5.f18458l = r2
        L7f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p551r0.AutoScrollHelper.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
