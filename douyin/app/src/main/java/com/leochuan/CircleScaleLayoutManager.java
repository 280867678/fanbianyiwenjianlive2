package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public class CircleScaleLayoutManager extends ViewPagerLayoutManager {
    public static final int O = 10;
    public static final int P = 11;
    public static final int Q = 12;
    public static final int R = 13;
    public static final int S = 4;
    public static final int T = 5;
    public static final int U = 6;
    private int F;
    private int G;
    private float H;
    private float I;
    private float J;
    private float K;
    private int L;
    private boolean M;
    private int N;

    /* loaded from: classes2.dex */
    public static class a {
        private static int n = 30;
        private static float o = 10.0f;
        private static final float p = 1.2f;
        private static int q = Integer.MIN_VALUE;
        private Context h;

        /* renamed from: a  reason: collision with root package name */
        private int f7771a = q;

        /* renamed from: b  reason: collision with root package name */
        private int f7772b = n;

        /* renamed from: c  reason: collision with root package name */
        private float f7773c = p;

        /* renamed from: d  reason: collision with root package name */
        private float f7774d = 1.0f / o;
        private float e = 90.0f;
        private float f = -90.0f;
        private boolean g = false;
        private boolean j = false;
        private int i = 13;
        private int k = 6;
        private int m = Integer.MAX_VALUE;
        private int l = -1;

        public a(Context context) {
            this.h = context;
        }

        public a a(int i) {
            this.f7772b = i;
            return this;
        }

        public a c(float f) {
            this.f = f;
            return this;
        }

        public a d(int i) {
            this.l = i;
            return this;
        }

        public a e(int i) {
            this.f7774d = i;
            return this;
        }

        public a f(int i) {
            this.f7771a = i;
            return this;
        }

        public a g(int i) {
            CircleScaleLayoutManager.k(i);
            this.k = i;
            return this;
        }

        public a a(float f) {
            this.f7773c = f;
            return this;
        }

        public a b(float f) {
            this.e = f;
            return this;
        }

        public a c(int i) {
            CircleScaleLayoutManager.j(i);
            this.i = i;
            return this;
        }

        public a a(boolean z) {
            this.j = z;
            return this;
        }

        public a b(boolean z) {
            this.g = z;
            return this;
        }

        public CircleScaleLayoutManager a() {
            return new CircleScaleLayoutManager(this);
        }

        public a b(int i) {
            this.m = i;
            return this;
        }
    }

    public CircleScaleLayoutManager(Context context) {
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

    public float A() {
        return this.H;
    }

    public int B() {
        return this.F;
    }

    public int C() {
        return this.N;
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
        if (this.K != f) {
            this.K = f;
            requestLayout();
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
        if (this.L != i) {
            this.L = i;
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
        if (this.N != i) {
            this.N = i;
            requestLayout();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected float q() {
        return this.J;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected float r() {
        return this.K;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected float s() {
        return this.G;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected void t() {
        this.F = this.F == a.q ? this.f7789c : this.F;
    }

    public int u() {
        return this.G;
    }

    public float v() {
        return this.I;
    }

    public boolean w() {
        return this.M;
    }

    public int x() {
        return this.L;
    }

    public float y() {
        return this.J;
    }

    public float z() {
        return this.K;
    }

    public CircleScaleLayoutManager(Context context, int i, boolean z) {
        this(new a(context).c(i).b(z));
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

    public CircleScaleLayoutManager(Context context, boolean z) {
        this(new a(context).b(z));
    }

    public CircleScaleLayoutManager(a aVar) {
        this(aVar.h, aVar.f7771a, aVar.f7772b, aVar.f7773c, aVar.f7774d, aVar.e, aVar.f, aVar.i, aVar.k, aVar.j, aVar.l, aVar.m, aVar.g);
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected int a(View view, float f) {
        double sin;
        int i = this.L;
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
        switch (this.L) {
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

    @Override // com.leochuan.ViewPagerLayoutManager
    protected void c(View view, float f) {
        float abs;
        float f2;
        float f3;
        int i;
        int i2 = this.L;
        float f4 = 1.0f;
        if (i2 == 11 || i2 == 12) {
            if (this.M) {
                view.setRotation(f);
                int i3 = this.G;
                if (f < i3 && f > (-i3)) {
                    abs = Math.abs(Math.abs(view.getRotation() - this.G) - this.G);
                    f2 = this.I;
                    f3 = f2 - 1.0f;
                    i = this.G;
                    f4 = ((f3 / (-i)) * abs) + f2;
                }
            } else {
                view.setRotation(360.0f - f);
                int i4 = this.G;
                if (f < i4 && f > (-i4)) {
                    abs = Math.abs(Math.abs((360.0f - view.getRotation()) - this.G) - this.G);
                    f2 = this.I;
                    f3 = f2 - 1.0f;
                    i = this.G;
                    f4 = ((f3 / (-i)) * abs) + f2;
                }
            }
        } else if (this.M) {
            view.setRotation(360.0f - f);
            int i5 = this.G;
            if (f < i5 && f > (-i5)) {
                abs = Math.abs(Math.abs((360.0f - view.getRotation()) - this.G) - this.G);
                f2 = this.I;
                f3 = f2 - 1.0f;
                i = this.G;
                f4 = ((f3 / (-i)) * abs) + f2;
            }
        } else {
            view.setRotation(f);
            int i6 = this.G;
            if (f < i6 && f > (-i6)) {
                abs = Math.abs(Math.abs(view.getRotation() - this.G) - this.G);
                f2 = this.I;
                f3 = f2 - 1.0f;
                i = this.G;
                f4 = ((f3 / (-i)) * abs) + f2;
            }
        }
        view.setScaleX(f4);
        view.setScaleY(f4);
    }

    public void d(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.H != f) {
            this.H = f;
        }
    }

    private CircleScaleLayoutManager(Context context, int i, int i2, float f, float f2, float f3, float f4, int i3, int i4, boolean z, int i5, int i6, boolean z2) {
        super(context, 0, z2);
        b(true);
        c(i5);
        b(i6);
        this.F = i;
        this.G = i2;
        this.I = f;
        this.H = f2;
        this.J = f3;
        this.K = f4;
        this.L = i3;
        this.M = z;
        this.N = i4;
    }

    public void d(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.M != z) {
            this.M = z;
            requestLayout();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected float d(View view, float f) {
        int i = this.N;
        return i == 4 ? (540.0f - f) / 72.0f : i == 5 ? (f - 540.0f) / 72.0f : (360.0f - Math.abs(f)) / 72.0f;
    }
}
