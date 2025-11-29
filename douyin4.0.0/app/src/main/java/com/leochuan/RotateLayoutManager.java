package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public class RotateLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    private int f26935a;

    /* renamed from: b */
    private float f26936b;

    /* renamed from: c */
    private float f26937c;

    /* renamed from: d */
    private boolean f26938d;

    public RotateLayoutManager(Context context, int i) {
        this(new C4740a(context, i));
    }

    public RotateLayoutManager(Context context, int i, int i2) {
        this(new C4740a(context, i).m14332a(i2));
    }

    public RotateLayoutManager(Context context, int i, int i2, boolean z) {
        this(new C4740a(context, i).m14332a(i2).m14330a(z));
    }

    public RotateLayoutManager(C4740a aVar) {
        this(aVar.f26947i, aVar.f26941c, aVar.f26943e, aVar.f26942d, aVar.f26944f, aVar.f26945g, aVar.f26948j, aVar.f26949k, aVar.f26946h);
    }

    private RotateLayoutManager(Context context, int i, float f, int i2, float f2, boolean z, int i3, int i4, boolean z2) {
        super(context, i2, z2);
        m14259i(i4);
        m14262g(i3);
        this.f26935a = i;
        this.f26936b = f;
        this.f26937c = f2;
        this.f26938d = z;
    }

    /* renamed from: a */
    public int m14343a() {
        return this.f26935a;
    }

    /* renamed from: b */
    public float m14339b() {
        return this.f26936b;
    }

    /* renamed from: c */
    public float m14337c() {
        return this.f26937c;
    }

    /* renamed from: f */
    public boolean m14335f() {
        return this.f26938d;
    }

    /* renamed from: a */
    public void m14341a(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f26935a != i) {
            this.f26935a = i;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m14342a(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26936b != f) {
            this.f26936b = f;
            requestLayout();
        }
    }

    /* renamed from: b */
    public void m14338b(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26937c != f) {
            this.f26937c = f;
        }
    }

    /* renamed from: a */
    public void m14340a(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f26938d != z) {
            this.f26938d = z;
            requestLayout();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: d */
    protected float mo14269d() {
        return this.f26985l + this.f26935a;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo14281a(View view, float f) {
        view.setRotation(m14336c(f));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: e */
    public float mo14266e() {
        float f = this.f26937c;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* renamed from: c */
    private float m14336c(float f) {
        return ((this.f26938d ? this.f26936b : -this.f26936b) / this.f26992s) * f;
    }

    /* renamed from: com.leochuan.RotateLayoutManager$a */
    /* loaded from: classes2.dex */
    public static class C4740a {

        /* renamed from: a */
        private static float f26939a = 360.0f;

        /* renamed from: b */
        private static final float f26940b = 1.0f;

        /* renamed from: c */
        private int f26941c;

        /* renamed from: i */
        private Context f26947i;

        /* renamed from: d */
        private int f26942d = 0;

        /* renamed from: e */
        private float f26943e = f26939a;

        /* renamed from: f */
        private float f26944f = 1.0f;

        /* renamed from: g */
        private boolean f26945g = false;

        /* renamed from: h */
        private boolean f26946h = false;

        /* renamed from: k */
        private int f26949k = Integer.MAX_VALUE;

        /* renamed from: j */
        private int f26948j = -1;

        public C4740a(Context context, int i) {
            this.f26947i = context;
            this.f26941c = i;
        }

        /* renamed from: a */
        public C4740a m14332a(int i) {
            this.f26942d = i;
            return this;
        }

        /* renamed from: a */
        public C4740a m14333a(float f) {
            this.f26943e = f;
            return this;
        }

        /* renamed from: a */
        public C4740a m14330a(boolean z) {
            this.f26946h = z;
            return this;
        }

        /* renamed from: b */
        public C4740a m14329b(float f) {
            this.f26944f = f;
            return this;
        }

        /* renamed from: b */
        public C4740a m14326b(boolean z) {
            this.f26945g = z;
            return this;
        }

        /* renamed from: b */
        public C4740a m14328b(int i) {
            this.f26948j = i;
            return this;
        }

        /* renamed from: c */
        public C4740a m14325c(int i) {
            this.f26949k = i;
            return this;
        }

        /* renamed from: a */
        public RotateLayoutManager m14334a() {
            return new RotateLayoutManager(this);
        }
    }
}
