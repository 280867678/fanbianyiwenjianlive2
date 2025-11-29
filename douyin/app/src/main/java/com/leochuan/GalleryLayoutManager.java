package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public class GalleryLayoutManager extends ViewPagerLayoutManager {
    private final float F;
    private int G;
    private float H;
    private float I;
    private float J;
    private float K;
    private boolean L;
    private boolean M;

    /* loaded from: classes2.dex */
    public static class a {
        private static float m = 30.0f;
        private static final float n = 1.0f;
        private static float o = 0.5f;
        private static float p = 1.0f;

        /* renamed from: a  reason: collision with root package name */
        private int f7775a;
        private Context i;

        /* renamed from: c  reason: collision with root package name */
        private int f7777c = 0;
        private float f = m;

        /* renamed from: d  reason: collision with root package name */
        private float f7778d = p;
        private float e = o;

        /* renamed from: b  reason: collision with root package name */
        private float f7776b = 1.0f;
        private boolean h = false;
        private boolean g = false;
        private boolean l = false;
        private int k = Integer.MAX_VALUE;
        private int j = -1;

        public a(Context context, int i) {
            this.f7775a = i;
            this.i = context;
        }

        public a a(float f) {
            this.f = f;
            return this;
        }

        public a b(int i) {
            this.f7775a = i;
            return this;
        }

        public a c(float f) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            this.e = f;
            return this;
        }

        public a d(float f) {
            this.f7776b = f;
            return this;
        }

        public a a(boolean z) {
            this.g = z;
            return this;
        }

        public a b(float f) {
            if (f > 1.0f) {
                f = 1.0f;
            }
            this.f7778d = f;
            return this;
        }

        public a c(int i) {
            this.j = i;
            return this;
        }

        public a d(int i) {
            this.f7777c = i;
            return this;
        }

        public a a(int i) {
            this.k = i;
            return this;
        }

        public a b(boolean z) {
            this.h = z;
            return this;
        }

        public a c(boolean z) {
            this.l = z;
            return this;
        }

        public GalleryLayoutManager a() {
            return new GalleryLayoutManager(this);
        }
    }

    public GalleryLayoutManager(Context context, int i) {
        this(new a(context, i));
    }

    private float f(float f) {
        return ((-this.K) / this.n) * f;
    }

    public boolean A() {
        return this.M;
    }

    public void a(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.K != f) {
            this.K = f;
            requestLayout();
        }
    }

    public void b(float f) {
        assertNotInLayoutOrScroll(null);
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (this.I != f) {
            this.I = f;
            requestLayout();
        }
    }

    public void c(float f) {
        assertNotInLayoutOrScroll(null);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.J != f) {
            this.J = f;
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

    public void e(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.M != z) {
            this.M = z;
            removeAllViews();
        }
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

    @Override // com.leochuan.ViewPagerLayoutManager
    protected float s() {
        return this.f7788b + this.G;
    }

    public float u() {
        return this.K;
    }

    public boolean v() {
        return this.L;
    }

    public int w() {
        return this.G;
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

    public GalleryLayoutManager(Context context, int i, int i2) {
        this(new a(context, i).d(i2));
    }

    public GalleryLayoutManager(Context context, int i, int i2, boolean z) {
        this(new a(context, i).d(i2).b(z));
    }

    public GalleryLayoutManager(a aVar) {
        this(aVar.i, aVar.f7775a, aVar.f, aVar.f7778d, aVar.e, aVar.f7777c, aVar.f7776b, aVar.g, aVar.l, aVar.j, aVar.k, aVar.h);
    }

    private float e(float f) {
        float abs = Math.abs(f);
        float f2 = this.J;
        float f3 = this.I;
        float f4 = this.n;
        return abs >= f4 ? f2 : f3 + (((f2 - f3) / f4) * abs);
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected void c(View view, float f) {
        float f2 = f(f);
        float f3 = 0.0f;
        if (getOrientation() == 0) {
            if (this.M) {
                if (f2 <= 0.0f) {
                    f3 = this.f7788b;
                }
                view.setPivotX(f3);
                view.setPivotY(this.f7789c * 0.5f);
            }
            if (this.L) {
                view.setRotationX(f2);
            } else {
                view.setRotationY(f2);
            }
        } else {
            if (this.M) {
                if (f2 <= 0.0f) {
                    f3 = this.f7788b;
                }
                view.setPivotY(f3);
                view.setPivotX(this.f7789c * 0.5f);
            }
            if (this.L) {
                view.setRotationY(-f2);
            } else {
                view.setRotationX(-f2);
            }
        }
        view.setAlpha(e(f));
    }

    public void d(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.H != f) {
            this.H = f;
        }
    }

    private GalleryLayoutManager(Context context, int i, float f, float f2, float f3, int i2, float f4, boolean z, boolean z2, int i3, int i4, boolean z3) {
        super(context, i2, z3);
        this.F = 5.0f;
        b(i4);
        c(i3);
        this.G = i;
        this.H = f4;
        this.K = f;
        this.I = f2;
        this.J = f3;
        this.L = z;
        this.M = z2;
    }

    public void d(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.L != z) {
            this.L = z;
            requestLayout();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected float d(View view, float f) {
        return 5.0f - ((Math.max(Math.abs(view.getRotationX()), Math.abs(view.getRotationY())) * 5.0f) / 360.0f);
    }
}
