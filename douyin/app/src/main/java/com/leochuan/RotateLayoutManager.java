package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public class RotateLayoutManager extends ViewPagerLayoutManager {
    private int F;
    private float G;
    private float H;
    private boolean I;

    /* loaded from: classes2.dex */
    public static class a {
        private static float j = 360.0f;
        private static final float k = 1.0f;

        /* renamed from: a  reason: collision with root package name */
        private int f7779a;
        private Context g;

        /* renamed from: b  reason: collision with root package name */
        private int f7780b = 0;

        /* renamed from: c  reason: collision with root package name */
        private float f7781c = j;

        /* renamed from: d  reason: collision with root package name */
        private float f7782d = 1.0f;
        private boolean e = false;
        private boolean f = false;
        private int i = Integer.MAX_VALUE;
        private int h = -1;

        public a(Context context, int i) {
            this.g = context;
            this.f7779a = i;
        }

        public a a(float f) {
            this.f7781c = f;
            return this;
        }

        public a b(float f) {
            this.f7782d = f;
            return this;
        }

        public a c(int i) {
            this.f7780b = i;
            return this;
        }

        public a a(boolean z) {
            this.f = z;
            return this;
        }

        public a b(boolean z) {
            this.e = z;
            return this;
        }

        public a a(int i) {
            this.i = i;
            return this;
        }

        public a b(int i) {
            this.h = i;
            return this;
        }

        public RotateLayoutManager a() {
            return new RotateLayoutManager(this);
        }
    }

    public RotateLayoutManager(Context context, int i) {
        this(new a(context, i));
    }

    public void a(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.G != f) {
            this.G = f;
            requestLayout();
        }
    }

    public void b(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.H != f) {
            this.H = f;
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    protected void c(View view, float f) {
        view.setRotation(c(f));
    }

    public void d(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.F != i) {
            this.F = i;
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
        return this.f7788b + this.F;
    }

    public float u() {
        return this.G;
    }

    public int v() {
        return this.F;
    }

    public float w() {
        return this.H;
    }

    public boolean x() {
        return this.I;
    }

    public RotateLayoutManager(Context context, int i, int i2) {
        this(new a(context, i).c(i2));
    }

    private float c(float f) {
        return ((this.I ? this.G : -this.G) / this.n) * f;
    }

    public RotateLayoutManager(Context context, int i, int i2, boolean z) {
        this(new a(context, i).c(i2).a(z));
    }

    public RotateLayoutManager(a aVar) {
        this(aVar.g, aVar.f7779a, aVar.f7781c, aVar.f7780b, aVar.f7782d, aVar.e, aVar.h, aVar.i, aVar.f);
    }

    public void d(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.I != z) {
            this.I = z;
            requestLayout();
        }
    }

    private RotateLayoutManager(Context context, int i, float f, int i2, float f2, boolean z, int i3, int i4, boolean z2) {
        super(context, i2, z2);
        b(i4);
        c(i3);
        this.F = i;
        this.G = f;
        this.H = f2;
        this.I = z;
    }
}
