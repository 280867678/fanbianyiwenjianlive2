package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public class GalleryLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    private final float f26911a;

    /* renamed from: b */
    private int f26912b;

    /* renamed from: c */
    private float f26913c;

    /* renamed from: d */
    private float f26914d;

    /* renamed from: e */
    private float f26915e;

    /* renamed from: f */
    private float f26916f;

    /* renamed from: g */
    private boolean f26917g;

    /* renamed from: u */
    private boolean f26918u;

    public GalleryLayoutManager(Context context, int i) {
        this(new C4737a(context, i));
    }

    public GalleryLayoutManager(Context context, int i, int i2) {
        this(new C4737a(context, i).m14361b(i2));
    }

    public GalleryLayoutManager(Context context, int i, int i2, boolean z) {
        this(new C4737a(context, i).m14361b(i2).m14359b(z));
    }

    public GalleryLayoutManager(C4737a aVar) {
        this(aVar.f26931m, aVar.f26923e, aVar.f26928j, aVar.f26926h, aVar.f26927i, aVar.f26925g, aVar.f26924f, aVar.f26929k, aVar.f26934p, aVar.f26932n, aVar.f26933o, aVar.f26930l);
    }

    private GalleryLayoutManager(Context context, int i, float f, float f2, float f3, int i2, float f4, boolean z, boolean z2, int i3, int i4, boolean z3) {
        super(context, i2, z3);
        this.f26911a = 5.0f;
        m14259i(i4);
        m14262g(i3);
        this.f26912b = i;
        this.f26913c = f4;
        this.f26916f = f;
        this.f26914d = f2;
        this.f26915e = f3;
        this.f26917g = z;
        this.f26918u = z2;
    }

    /* renamed from: a */
    public int m14383a() {
        return this.f26912b;
    }

    /* renamed from: b */
    public float m14379b() {
        return this.f26914d;
    }

    /* renamed from: c */
    public float m14376c() {
        return this.f26915e;
    }

    /* renamed from: f */
    public float m14372f() {
        return this.f26916f;
    }

    /* renamed from: g */
    public float m14370g() {
        return this.f26913c;
    }

    /* renamed from: h */
    public boolean m14369h() {
        return this.f26917g;
    }

    /* renamed from: i */
    public boolean m14368i() {
        return this.f26918u;
    }

    /* renamed from: a */
    public void m14381a(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f26912b != i) {
            this.f26912b = i;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m14382a(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26913c != f) {
            this.f26913c = f;
        }
    }

    /* renamed from: b */
    public void m14378b(float f) {
        assertNotInLayoutOrScroll(null);
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (this.f26914d != f) {
            this.f26914d = f;
            requestLayout();
        }
    }

    /* renamed from: c */
    public void m14375c(float f) {
        assertNotInLayoutOrScroll(null);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.f26915e != f) {
            this.f26915e = f;
            requestLayout();
        }
    }

    /* renamed from: d */
    public void m14374d(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f26916f != f) {
            this.f26916f = f;
            requestLayout();
        }
    }

    /* renamed from: a */
    public void m14380a(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f26917g != z) {
            this.f26917g = z;
            requestLayout();
        }
    }

    /* renamed from: b */
    public void m14377b(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f26918u != z) {
            this.f26918u = z;
            removeAllViews();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: d */
    protected float mo14269d() {
        return this.f26985l + this.f26912b;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo14281a(View view, float f) {
        float e = m14373e(f);
        float f2 = 0.0f;
        if (getOrientation() == 0) {
            if (this.f26918u) {
                if (e <= 0.0f) {
                    f2 = this.f26985l;
                }
                view.setPivotX(f2);
                view.setPivotY(this.f26986m * 0.5f);
            }
            if (this.f26917g) {
                view.setRotationX(e);
            } else {
                view.setRotationY(e);
            }
        } else {
            if (this.f26918u) {
                if (e <= 0.0f) {
                    f2 = this.f26985l;
                }
                view.setPivotY(f2);
                view.setPivotX(this.f26986m * 0.5f);
            }
            if (this.f26917g) {
                view.setRotationY(-e);
            } else {
                view.setRotationX(-e);
            }
        }
        view.setAlpha(m14371f(f));
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: b */
    protected float mo14273b(View view, float f) {
        return 5.0f - ((Math.max(Math.abs(view.getRotationX()), Math.abs(view.getRotationY())) * 5.0f) / 360.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: e */
    public float mo14266e() {
        float f = this.f26913c;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* renamed from: e */
    private float m14373e(float f) {
        return ((-this.f26916f) / this.f26992s) * f;
    }

    /* renamed from: f */
    private float m14371f(float f) {
        float abs = Math.abs(f);
        return abs >= this.f26992s ? this.f26915e : (((this.f26915e - this.f26914d) / this.f26992s) * abs) + this.f26914d;
    }

    /* renamed from: com.leochuan.GalleryLayoutManager$a */
    /* loaded from: classes2.dex */
    public static class C4737a {

        /* renamed from: a */
        private static float f26919a = 30.0f;

        /* renamed from: b */
        private static final float f26920b = 1.0f;

        /* renamed from: c */
        private static float f26921c = 0.5f;

        /* renamed from: d */
        private static float f26922d = 1.0f;

        /* renamed from: e */
        private int f26923e;

        /* renamed from: m */
        private Context f26931m;

        /* renamed from: g */
        private int f26925g = 0;

        /* renamed from: j */
        private float f26928j = f26919a;

        /* renamed from: h */
        private float f26926h = f26922d;

        /* renamed from: i */
        private float f26927i = f26921c;

        /* renamed from: f */
        private float f26924f = 1.0f;

        /* renamed from: l */
        private boolean f26930l = false;

        /* renamed from: k */
        private boolean f26929k = false;

        /* renamed from: p */
        private boolean f26934p = false;

        /* renamed from: o */
        private int f26933o = Integer.MAX_VALUE;

        /* renamed from: n */
        private int f26932n = -1;

        public C4737a(Context context, int i) {
            this.f26923e = i;
            this.f26931m = context;
        }

        /* renamed from: a */
        public C4737a m14365a(int i) {
            this.f26923e = i;
            return this;
        }

        /* renamed from: a */
        public C4737a m14366a(float f) {
            this.f26924f = f;
            return this;
        }

        /* renamed from: b */
        public C4737a m14361b(int i) {
            this.f26925g = i;
            return this;
        }

        /* renamed from: b */
        public C4737a m14362b(float f) {
            if (f > 1.0f) {
                f = 1.0f;
            }
            this.f26926h = f;
            return this;
        }

        /* renamed from: c */
        public C4737a m14358c(float f) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            this.f26927i = f;
            return this;
        }

        /* renamed from: d */
        public C4737a m14354d(float f) {
            this.f26928j = f;
            return this;
        }

        /* renamed from: a */
        public C4737a m14363a(boolean z) {
            this.f26929k = z;
            return this;
        }

        /* renamed from: b */
        public C4737a m14359b(boolean z) {
            this.f26930l = z;
            return this;
        }

        /* renamed from: c */
        public C4737a m14357c(int i) {
            this.f26932n = i;
            return this;
        }

        /* renamed from: d */
        public C4737a m14353d(int i) {
            this.f26933o = i;
            return this;
        }

        /* renamed from: c */
        public C4737a m14355c(boolean z) {
            this.f26934p = z;
            return this;
        }

        /* renamed from: a */
        public GalleryLayoutManager m14367a() {
            return new GalleryLayoutManager(this);
        }
    }
}
