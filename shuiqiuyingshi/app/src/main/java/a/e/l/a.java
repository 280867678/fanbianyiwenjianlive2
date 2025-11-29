package a.e.l;

import a.e.k.m;
import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.ListView;

/* compiled from: AutoScrollHelper.java */
/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {
    public static final int s = ViewConfiguration.getTapTimeout();
    public final View d;
    public Runnable e;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;

    /* renamed from: b */
    public final C0005a f832b = new C0005a();
    public final Interpolator c = new AccelerateInterpolator();
    public float[] f = {0.0f, 0.0f};
    public float[] g = {Float.MAX_VALUE, Float.MAX_VALUE};
    public float[] j = {0.0f, 0.0f};
    public float[] k = {0.0f, 0.0f};
    public float[] l = {Float.MAX_VALUE, Float.MAX_VALUE};
    public int h = 1;
    public int i = s;

    /* compiled from: AutoScrollHelper.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
            a.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            View childAt;
            a aVar = a.this;
            if (!aVar.p) {
                return;
            }
            if (aVar.n) {
                aVar.n = false;
                aVar.f832b.b();
            }
            C0005a c0005a = a.this.f832b;
            if (!(c0005a.i > 0 && AnimationUtils.currentAnimationTimeMillis() > c0005a.i + ((long) c0005a.k)) && a.this.b()) {
                a aVar2 = a.this;
                if (aVar2.o) {
                    aVar2.o = false;
                    aVar2.a();
                }
                if (c0005a.f != 0) {
                    long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    float a2 = c0005a.a(currentAnimationTimeMillis);
                    c0005a.f = currentAnimationTimeMillis;
                    float f = ((float) (currentAnimationTimeMillis - c0005a.f)) * ((a2 * 4.0f) + ((-4.0f) * a2 * a2));
                    c0005a.g = (int) (c0005a.c * f);
                    c0005a.h = (int) (f * c0005a.d);
                    int i = c0005a.g;
                    int i2 = c0005a.h;
                    ListView listView = ((c) a.this).t;
                    if (Build.VERSION.SDK_INT >= 19) {
                        listView.scrollListBy(i2);
                    } else {
                        int firstVisiblePosition = listView.getFirstVisiblePosition();
                        if (firstVisiblePosition != -1 && (childAt = listView.getChildAt(0)) != null) {
                            listView.setSelectionFromTop(firstVisiblePosition, childAt.getTop() - i2);
                        }
                    }
                    m.a(a.this.d, this);
                    return;
                }
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            a.this.p = false;
        }
    }

    public a(View view) {
        this.d = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float[] fArr = this.l;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr[0] = f2;
        fArr[1] = f2;
        float[] fArr2 = this.k;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr2[0] = f3;
        fArr2[1] = f3;
        float[] fArr3 = this.g;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.f;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this.j;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        C0005a c0005a = this.f832b;
        c0005a.f833a = 500;
        c0005a.f834b = 500;
    }

    public static float a(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    public static int a(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    public a a(boolean z) {
        if (this.q && !z) {
            if (this.n) {
                this.p = false;
            } else {
                this.f832b.a();
            }
        }
        this.q = z;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b() {
        boolean z;
        C0005a c0005a = this.f832b;
        float f = c0005a.d;
        int abs = (int) (f / Math.abs(f));
        float f2 = c0005a.c;
        int abs2 = (int) (f2 / Math.abs(f2));
        if (abs != 0) {
            ListView listView = ((c) this).t;
            int count = listView.getCount();
            if (count != 0) {
                int childCount = listView.getChildCount();
                int firstVisiblePosition = listView.getFirstVisiblePosition();
                int i = firstVisiblePosition + childCount;
                if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0)) : !(i >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight())) {
                    z = true;
                    if (z) {
                        return true;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
        if (abs2 != 0) {
            c cVar = (c) this;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        if (r0 != 3) goto L12;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        if (!this.q) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                }
            }
            if (this.n) {
                this.p = false;
            } else {
                this.f832b.a();
            }
            return this.r && this.p;
        }
        this.o = true;
        this.m = false;
        float a2 = a(0, motionEvent.getX(), view.getWidth(), this.d.getWidth());
        float a3 = a(1, motionEvent.getY(), view.getHeight(), this.d.getHeight());
        C0005a c0005a = this.f832b;
        c0005a.c = a2;
        c0005a.d = a3;
        if (!this.p && b()) {
            if (this.e == null) {
                this.e = new b();
            }
            this.p = true;
            this.n = true;
            if (!this.m && (i = this.i) > 0) {
                m.a(this.d, this.e, i);
            } else {
                this.e.run();
            }
            this.m = true;
        }
        if (this.r) {
            return false;
        }
    }

    /* compiled from: AutoScrollHelper.java */
    /* renamed from: a.e.l.a$a */
    /* loaded from: classes.dex */
    public static class C0005a {

        /* renamed from: a */
        public int f833a;

        /* renamed from: b */
        public int f834b;
        public float c;
        public float d;
        public float j;
        public int k;
        public long e = Long.MIN_VALUE;
        public long i = -1;
        public long f = 0;
        public int g = 0;
        public int h = 0;

        public void a() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.k = a.a((int) (currentAnimationTimeMillis - this.e), 0, this.f834b);
            this.j = a(currentAnimationTimeMillis);
            this.i = currentAnimationTimeMillis;
        }

        public void b() {
            this.e = AnimationUtils.currentAnimationTimeMillis();
            this.i = -1L;
            this.f = this.e;
            this.j = 0.5f;
            this.g = 0;
            this.h = 0;
        }

        public final float a(long j) {
            if (j < this.e) {
                return 0.0f;
            }
            long j2 = this.i;
            if (j2 >= 0 && j >= j2) {
                long j3 = j - j2;
                float f = this.j;
                return (a.a(((float) j3) / this.k, 0.0f, 1.0f) * f) + (1.0f - f);
            }
            return a.a(((float) (j - this.e)) / this.f833a, 0.0f, 1.0f) * 0.5f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(int i, float f, float f2, float f3) {
        float f4;
        float interpolation;
        float a2 = a(this.f[i] * f2, 0.0f, this.g[i]);
        float a3 = a(f2 - f, a2) - a(f, a2);
        if (a3 < 0.0f) {
            interpolation = -this.c.getInterpolation(-a3);
        } else if (a3 <= 0.0f) {
            f4 = 0.0f;
            if (f4 != 0.0f) {
                return 0.0f;
            }
            float f5 = this.j[i];
            float f6 = this.k[i];
            float f7 = this.l[i];
            float f8 = f5 * f3;
            if (f4 > 0.0f) {
                return a(f4 * f8, f6, f7);
            }
            return -a((-f4) * f8, f6, f7);
        } else {
            interpolation = this.c.getInterpolation(a3);
        }
        f4 = a(interpolation, -1.0f, 1.0f);
        if (f4 != 0.0f) {
        }
    }

    public final float a(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.h;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.p && this.h == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    public void a() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.d.onTouchEvent(obtain);
        obtain.recycle();
    }
}
