package com.one.cucumber.widget.rank;

import android.content.Context;
import android.view.View;

/* loaded from: classes4.dex */
public class GalleryLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: o */
    private final float f37947o;

    /* renamed from: p */
    private int f37948p;

    /* renamed from: q */
    private float f37949q;

    /* renamed from: r */
    private float f37950r;

    /* renamed from: s */
    private float f37951s;

    /* renamed from: t */
    private float f37952t;

    /* renamed from: u */
    private boolean f37953u;

    /* renamed from: v */
    private boolean f37954v;

    public GalleryLayoutManager(Context context, int i) {
        this(new C11099a(context, i));
    }

    public GalleryLayoutManager(Context context, int i, int i2) {
        this(new C11099a(context, i).m34704b(i2));
    }

    public GalleryLayoutManager(Context context, int i, int i2, boolean z) {
        this(new C11099a(context, i).m34704b(i2).m34702b(z));
    }

    public GalleryLayoutManager(C11099a aVar) {
        this(aVar.f37967m, aVar.f37959e, aVar.f37964j, aVar.f37962h, aVar.f37963i, aVar.f37961g, aVar.f37960f, aVar.f37965k, aVar.f37970p, aVar.f37968n, aVar.f37969o, aVar.f37966l);
    }

    private GalleryLayoutManager(Context context, int i, float f, float f2, float f3, int i2, float f4, boolean z, boolean z2, int i3, int i4, boolean z3) {
        super(context, i2, z3);
        this.f37947o = 5.0f;
        m34666d(i4);
        m34674b(i3);
        this.f37948p = i;
        this.f37949q = f4;
        this.f37952t = f;
        this.f37950r = f2;
        this.f37951s = f3;
        this.f37953u = z;
        this.f37954v = z2;
    }

    /* renamed from: a */
    public int m34726a() {
        return this.f37948p;
    }

    /* renamed from: b */
    public float m34722b() {
        return this.f37950r;
    }

    /* renamed from: c */
    public float m34719c() {
        return this.f37951s;
    }

    /* renamed from: f */
    public float m34715f() {
        return this.f37952t;
    }

    /* renamed from: g */
    public float m34713g() {
        return this.f37949q;
    }

    /* renamed from: h */
    public boolean m34712h() {
        return this.f37953u;
    }

    /* renamed from: i */
    public boolean m34711i() {
        return this.f37954v;
    }

    /* renamed from: a */
    public void m34724a(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f37948p != i) {
            this.f37948p = i;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m34725a(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f37949q != f) {
            this.f37949q = f;
        }
    }

    /* renamed from: b */
    public void m34721b(float f) {
        assertNotInLayoutOrScroll(null);
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (this.f37950r != f) {
            this.f37950r = f;
            requestLayout();
        }
    }

    /* renamed from: c */
    public void m34718c(float f) {
        assertNotInLayoutOrScroll(null);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.f37951s != f) {
            this.f37951s = f;
            requestLayout();
        }
    }

    /* renamed from: d */
    public void m34717d(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f37952t != f) {
            this.f37952t = f;
            requestLayout();
        }
    }

    /* renamed from: a */
    public void m34723a(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f37953u != z) {
            this.f37953u = z;
            requestLayout();
        }
    }

    /* renamed from: b */
    public void m34720b(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f37954v != z) {
            this.f37954v = z;
            removeAllViews();
        }
    }

    @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager
    /* renamed from: d */
    protected float mo34667d() {
        return this.f37985e + this.f37948p;
    }

    @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo34679a(View view, float f) {
        float e = m34716e(f);
        float f2 = 0.0f;
        if (getOrientation() == 0) {
            if (this.f37954v) {
                if (e <= 0.0f) {
                    f2 = this.f37985e;
                }
                view.setPivotX(f2);
                view.setPivotY(this.f37986f * 0.5f);
            }
            if (this.f37953u) {
                view.setRotationX(e);
            } else {
                view.setRotationY(e);
            }
        } else {
            if (this.f37954v) {
                if (e <= 0.0f) {
                    f2 = this.f37985e;
                }
                view.setPivotY(f2);
                view.setPivotX(this.f37986f * 0.5f);
            }
            if (this.f37953u) {
                view.setRotationY(-e);
            } else {
                view.setRotationX(-e);
            }
        }
        view.setAlpha(m34714f(f));
    }

    @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager
    /* renamed from: b */
    protected float mo34672b(View view, float f) {
        return 5.0f - ((Math.max(Math.abs(view.getRotationX()), Math.abs(view.getRotationY())) * 5.0f) / 360.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager
    /* renamed from: e */
    public float mo34663e() {
        float f = this.f37949q;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* renamed from: e */
    private float m34716e(float f) {
        return ((-this.f37952t) / this.f37992l) * f;
    }

    /* renamed from: f */
    private float m34714f(float f) {
        float abs = Math.abs(f);
        return abs >= this.f37992l ? this.f37951s : (((this.f37951s - this.f37950r) / this.f37992l) * abs) + this.f37950r;
    }

    /* renamed from: com.one.cucumber.widget.rank.GalleryLayoutManager$a */
    /* loaded from: classes4.dex */
    public static class C11099a {

        /* renamed from: a */
        private static float f37955a = 0.0f;

        /* renamed from: b */
        private static final float f37956b = 1.0f;

        /* renamed from: c */
        private static float f37957c = 1.0f;

        /* renamed from: d */
        private static float f37958d = 1.0f;

        /* renamed from: e */
        private int f37959e;

        /* renamed from: m */
        private Context f37967m;

        /* renamed from: g */
        private int f37961g = 0;

        /* renamed from: j */
        private float f37964j = f37955a;

        /* renamed from: h */
        private float f37962h = f37958d;

        /* renamed from: i */
        private float f37963i = f37957c;

        /* renamed from: f */
        private float f37960f = 1.0f;

        /* renamed from: l */
        private boolean f37966l = false;

        /* renamed from: k */
        private boolean f37965k = false;

        /* renamed from: p */
        private boolean f37970p = false;

        /* renamed from: o */
        private int f37969o = Integer.MAX_VALUE;

        /* renamed from: n */
        private int f37968n = -1;

        public C11099a(Context context, int i) {
            this.f37959e = i;
            this.f37967m = context;
        }

        /* renamed from: a */
        public C11099a m34708a(int i) {
            this.f37959e = i;
            return this;
        }

        /* renamed from: a */
        public C11099a m34709a(float f) {
            this.f37960f = f;
            return this;
        }

        /* renamed from: b */
        public C11099a m34704b(int i) {
            this.f37961g = i;
            return this;
        }

        /* renamed from: b */
        public C11099a m34705b(float f) {
            if (f > 1.0f) {
                f = 1.0f;
            }
            this.f37962h = f;
            return this;
        }

        /* renamed from: c */
        public C11099a m34701c(float f) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            this.f37963i = f;
            return this;
        }

        /* renamed from: d */
        public C11099a m34697d(float f) {
            this.f37964j = f;
            return this;
        }

        /* renamed from: a */
        public C11099a m34706a(boolean z) {
            this.f37965k = z;
            return this;
        }

        /* renamed from: b */
        public C11099a m34702b(boolean z) {
            this.f37966l = z;
            return this;
        }

        /* renamed from: c */
        public C11099a m34700c(int i) {
            this.f37968n = i;
            return this;
        }

        /* renamed from: d */
        public C11099a m34696d(int i) {
            this.f37969o = i;
            return this;
        }

        /* renamed from: c */
        public C11099a m34698c(boolean z) {
            this.f37970p = z;
            return this;
        }

        /* renamed from: a */
        public GalleryLayoutManager m34710a() {
            return new GalleryLayoutManager(this);
        }
    }
}
