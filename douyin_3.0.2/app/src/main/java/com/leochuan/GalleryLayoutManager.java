package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes.dex */
public class GalleryLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: P */
    private boolean f24727P;

    /* renamed from: a */
    private final float f24728a;

    /* renamed from: b */
    private int f24729b;

    /* renamed from: c */
    private float f24730c;

    /* renamed from: d */
    private float f24731d;

    /* renamed from: e */
    private float f24732e;

    /* renamed from: f */
    private float f24733f;

    /* renamed from: g */
    private boolean f24734g;

    public GalleryLayoutManager(Context context, int i) {
        this(new C4348a(context, i));
    }

    public GalleryLayoutManager(Context context, int i, int i2) {
        this(new C4348a(context, i).m11985b(i2));
    }

    public GalleryLayoutManager(Context context, int i, int i2, boolean z) {
        this(new C4348a(context, i).m11985b(i2).m11983b(z));
    }

    public GalleryLayoutManager(C4348a aVar) {
        this(aVar.f24747m, aVar.f24739e, aVar.f24744j, aVar.f24742h, aVar.f24743i, aVar.f24741g, aVar.f24740f, aVar.f24745k, aVar.f24750p, aVar.f24748n, aVar.f24749o, aVar.f24746l);
    }

    private GalleryLayoutManager(Context context, int i, float f, float f2, float f3, int i2, float f4, boolean z, boolean z2, int i3, int i4, boolean z3) {
        super(context, i2, z3);
        this.f24728a = 5.0f;
        m11847u(i4);
        m11849s(i3);
        this.f24729b = i;
        this.f24730c = f4;
        this.f24733f = f;
        this.f24731d = f2;
        this.f24732e = f3;
        this.f24734g = z;
        this.f24727P = z2;
    }

    /* renamed from: b */
    public int m12000b() {
        return this.f24729b;
    }

    /* renamed from: c */
    public float m11998c() {
        return this.f24731d;
    }

    /* renamed from: ab */
    public float m12005ab() {
        return this.f24732e;
    }

    /* renamed from: ae */
    public float m12004ae() {
        return this.f24733f;
    }

    /* renamed from: af */
    public float m12003af() {
        return this.f24730c;
    }

    /* renamed from: ag */
    public boolean m12002ag() {
        return this.f24734g;
    }

    /* renamed from: ah */
    public boolean m12001ah() {
        return this.f24727P;
    }

    /* renamed from: a */
    public void m12006a(int i) {
        mo32535a((String) null);
        if (this.f24729b != i) {
            this.f24729b = i;
            m32827E();
        }
    }

    /* renamed from: a */
    public void m12007a(float f) {
        mo32535a((String) null);
        if (this.f24730c != f) {
            this.f24730c = f;
        }
    }

    /* renamed from: b */
    public void m11999b(float f) {
        mo32535a((String) null);
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (this.f24731d != f) {
            this.f24731d = f;
            m32717y();
        }
    }

    /* renamed from: c */
    public void m11997c(float f) {
        mo32535a((String) null);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.f24732e != f) {
            this.f24732e = f;
            m32717y();
        }
    }

    /* renamed from: d */
    public void m11996d(float f) {
        mo32535a((String) null);
        if (this.f24733f != f) {
            this.f24733f = f;
            m32717y();
        }
    }

    /* renamed from: h */
    public void m11993h(boolean z) {
        mo32535a((String) null);
        if (this.f24734g != z) {
            this.f24734g = z;
            m32717y();
        }
    }

    /* renamed from: i */
    public void m11992i(boolean z) {
        mo32535a((String) null);
        if (this.f24727P != z) {
            this.f24727P = z;
            m32827E();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ac */
    protected float mo11896ac() {
        return this.f24792G + this.f24729b;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo11907a(View view, float f) {
        float e = m11995e(f);
        float f2 = 0.0f;
        if (mo11854k() == 0) {
            if (this.f24727P) {
                if (e <= 0.0f) {
                    f2 = this.f24792G;
                }
                view.setPivotX(f2);
                view.setPivotY(this.f24793H * 0.5f);
            }
            if (this.f24734g) {
                view.setRotationX(e);
            } else {
                view.setRotationY(e);
            }
        } else {
            if (this.f24727P) {
                if (e <= 0.0f) {
                    f2 = this.f24792G;
                }
                view.setPivotY(f2);
                view.setPivotX(this.f24793H * 0.5f);
            }
            if (this.f24734g) {
                view.setRotationY(-e);
            } else {
                view.setRotationX(-e);
            }
        }
        view.setAlpha(m11994f(f));
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: b */
    protected float mo11876b(View view, float f) {
        return 5.0f - ((Math.max(Math.abs(view.getRotationX()), Math.abs(view.getRotationY())) * 5.0f) / 360.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ad */
    public float mo11895ad() {
        float f = this.f24730c;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* renamed from: e */
    private float m11995e(float f) {
        return ((-this.f24733f) / this.f24799N) * f;
    }

    /* renamed from: f */
    private float m11994f(float f) {
        float abs = Math.abs(f);
        return abs >= this.f24799N ? this.f24732e : (((this.f24732e - this.f24731d) / this.f24799N) * abs) + this.f24731d;
    }

    /* renamed from: com.leochuan.GalleryLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C4348a {

        /* renamed from: a */
        private static float f24735a = 30.0f;

        /* renamed from: b */
        private static final float f24736b = 1.0f;

        /* renamed from: c */
        private static float f24737c = 0.5f;

        /* renamed from: d */
        private static float f24738d = 1.0f;

        /* renamed from: e */
        private int f24739e;

        /* renamed from: m */
        private Context f24747m;

        /* renamed from: g */
        private int f24741g = 0;

        /* renamed from: j */
        private float f24744j = f24735a;

        /* renamed from: h */
        private float f24742h = f24738d;

        /* renamed from: i */
        private float f24743i = f24737c;

        /* renamed from: f */
        private float f24740f = 1.0f;

        /* renamed from: l */
        private boolean f24746l = false;

        /* renamed from: k */
        private boolean f24745k = false;

        /* renamed from: p */
        private boolean f24750p = false;

        /* renamed from: o */
        private int f24749o = Integer.MAX_VALUE;

        /* renamed from: n */
        private int f24748n = -1;

        public C4348a(Context context, int i) {
            this.f24739e = i;
            this.f24747m = context;
        }

        /* renamed from: a */
        public C4348a m11989a(int i) {
            this.f24739e = i;
            return this;
        }

        /* renamed from: a */
        public C4348a m11990a(float f) {
            this.f24740f = f;
            return this;
        }

        /* renamed from: b */
        public C4348a m11985b(int i) {
            this.f24741g = i;
            return this;
        }

        /* renamed from: b */
        public C4348a m11986b(float f) {
            if (f > 1.0f) {
                f = 1.0f;
            }
            this.f24742h = f;
            return this;
        }

        /* renamed from: c */
        public C4348a m11982c(float f) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            this.f24743i = f;
            return this;
        }

        /* renamed from: d */
        public C4348a m11978d(float f) {
            this.f24744j = f;
            return this;
        }

        /* renamed from: a */
        public C4348a m11987a(boolean z) {
            this.f24745k = z;
            return this;
        }

        /* renamed from: b */
        public C4348a m11983b(boolean z) {
            this.f24746l = z;
            return this;
        }

        /* renamed from: c */
        public C4348a m11981c(int i) {
            this.f24748n = i;
            return this;
        }

        /* renamed from: d */
        public C4348a m11977d(int i) {
            this.f24749o = i;
            return this;
        }

        /* renamed from: c */
        public C4348a m11979c(boolean z) {
            this.f24750p = z;
            return this;
        }

        /* renamed from: a */
        public GalleryLayoutManager m11991a() {
            return new GalleryLayoutManager(this);
        }
    }
}
