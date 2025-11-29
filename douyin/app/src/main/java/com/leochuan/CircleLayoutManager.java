package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public class CircleLayoutManager extends ViewPagerLayoutManager {
    public static final int N = 10;
    public static final int O = 11;
    public static final int P = 12;
    public static final int Q = 13;
    public static final int R = 4;
    public static final int S = 5;
    public static final int T = 6;
    private int F;
    private int G;
    private float H;
    private float I;
    private float J;
    private int K;
    private boolean L;
    private int M;

    /* loaded from: classes2.dex */
    public static class a {
        private static int m = 30;
        private static float n = 10.0f;
        private static int o = Integer.MIN_VALUE;
        private static int p = 90;
        private static int q = -90;
        private Context g;

        /* renamed from: a  reason: collision with root package name */
        private int f7767a = o;

        /* renamed from: b  reason: collision with root package name */
        private int f7768b = m;

        /* renamed from: c  reason: collision with root package name */
        private float f7769c = 1.0f / n;

        /* renamed from: d  reason: collision with root package name */
        private float f7770d = p;
        private float e = q;
        private boolean f = false;
        private boolean i = false;
        private int h = 13;
        private int j = 4;
        private int k = -1;
        private int l = Integer.MAX_VALUE;

        public a(Context context) {
            this.g = context;
        }

        public a a(int i) {
            this.f7768b = i;
            return this;
        }

        public a c(int i) {
            CircleLayoutManager.j(i);
            this.h = i;
            return this;
        }

        public a d(int i) {
            this.k = i;
            return this;
        }

        public a e(int i) {
            this.f7769c = i;
            return this;
        }

        public a f(int i) {
            this.f7767a = i;
            return this;
        }

        public a g(int i) {
            CircleLayoutManager.k(i);
            this.j = i;
            return this;
        }

        public a a(float f) {
            this.f7770d = f;
            return this;
        }

        public a b(float f) {
            this.e = f;
            return this;
        }

        public a a(boolean z) {
            this.i = z;
            return this;
        }

        public a b(boolean z) {
            this.f = z;
            return this;
        }

        public CircleLayoutManager a() {
            return new CircleLayoutManager(this);
        }

        public a b(int i) {
            this.l = i;
            return this;
        }
    }

    public CircleLayoutManager(Context context) {
        this(new a(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(int i) {
        if (i != 10 && i != 11 && i != 12 && i != 13) {
            throw new IllegalArgumentException("gravity must be one of LEFT RIGHT TOP and BOTTOM");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(int i) {
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException("zAlignment must be one of LEFT_ON_TOP RIGHT_ON_TOP and CENTER_ON_TOP");
        }
    }

    public int A() {
        return this.F;
    }

    public int B() {
        return this.M;
    }

    public void a(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.I != f) {
            this.I = f;
            requestLayout();
        }
    }

    public void b(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.J != f) {
            this.J = f;
            requestLayout();
        }
    }

    public void c(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.H != f) {
            this.H = f;
        }
    }

    public void d(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.G != i) {
            this.G = i;
            removeAllViews();
        }
    }

    public void e(int i) {
        assertNotInLayoutOrScroll(null);
        j(i);
        if (this.K != i) {
            this.K = i;
            if (i == 10 || i == 11) {
                setOrientation(1);
            } else {
                setOrientation(0);
            }
            requestLayout();
        }
    }

    public void f(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.F != i) {
            this.F = i;
            removeAllViews();
        }
    }

    public void g(int i) {
        assertNotInLayoutOrScroll(null);
        k(i);
        if (this.M != i) {
            this.M = i;
            requestLayout();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected float q() {
        return this.I;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected float r() {
        return this.J;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected float s() {
        return this.G;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected void t() {
        this.F = this.F == a.o ? this.f7789c : this.F;
    }

    public int u() {
        return this.G;
    }

    public boolean v() {
        return this.L;
    }

    public int w() {
        return this.K;
    }

    public float x() {
        return this.I;
    }

    public float y() {
        return this.J;
    }

    public float z() {
        return this.H;
    }

    public CircleLayoutManager(Context context, boolean z) {
        this(new a(context).b(z));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    public float h() {
        float f = this.H;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    public CircleLayoutManager(Context context, int i, boolean z) {
        this(new a(context).c(i).b(z));
    }

    public CircleLayoutManager(a aVar) {
        this(aVar.g, aVar.f7767a, aVar.f7768b, aVar.f7769c, aVar.f7770d, aVar.e, aVar.h, aVar.j, aVar.i, aVar.k, aVar.l, aVar.f);
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected void c(View view, float f) {
        int i = this.K;
        if (i == 11 || i == 12) {
            if (this.L) {
                view.setRotation(f);
            } else {
                view.setRotation(360.0f - f);
            }
        } else if (this.L) {
            view.setRotation(360.0f - f);
        } else {
            view.setRotation(f);
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected int a(View view, float f) {
        double sin;
        int i = this.K;
        if (i == 10) {
            sin = (this.F * Math.sin(Math.toRadians(90.0f - f))) - this.F;
        } else if (i != 11) {
            sin = this.F * Math.cos(Math.toRadians(90.0f - f));
        } else {
            int i2 = this.F;
            sin = i2 - (i2 * Math.sin(Math.toRadians(90.0f - f)));
        }
        return (int) sin;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected int b(View view, float f) {
        double cos;
        switch (this.K) {
            case 10:
            case 11:
                cos = this.F * Math.cos(Math.toRadians(90.0f - f));
                break;
            case 12:
                cos = (this.F * Math.sin(Math.toRadians(90.0f - f))) - this.F;
                break;
            default:
                int i = this.F;
                cos = i - (i * Math.sin(Math.toRadians(90.0f - f)));
                break;
        }
        return (int) cos;
    }

    public void d(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.L != z) {
            this.L = z;
            requestLayout();
        }
    }

    private CircleLayoutManager(Context context, int i, int i2, float f, float f2, float f3, int i3, int i4, boolean z, int i5, int i6, boolean z2) {
        super(context, (i3 == 10 || i3 == 11) ? 1 : 0, z2);
        b(true);
        c(i5);
        b(i6);
        this.F = i;
        this.G = i2;
        this.H = f;
        this.I = f2;
        this.J = f3;
        this.K = i3;
        this.L = z;
        this.M = i4;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected float d(View view, float f) {
        int i = this.M;
        return i == 4 ? (540.0f - f) / 72.0f : i == 5 ? (f - 540.0f) / 72.0f : (360.0f - Math.abs(f)) / 72.0f;
    }
}
