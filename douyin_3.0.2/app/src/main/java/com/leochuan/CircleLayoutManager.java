package com.leochuan;

import android.content.Context;
import android.view.View;

/* loaded from: classes.dex */
public class CircleLayoutManager extends ViewPagerLayoutManager {

    /* renamed from: a */
    public static final int f24662a = 10;

    /* renamed from: b */
    public static final int f24663b = 11;

    /* renamed from: c */
    public static final int f24664c = 12;

    /* renamed from: d */
    public static final int f24665d = 13;

    /* renamed from: e */
    public static final int f24666e = 4;

    /* renamed from: f */
    public static final int f24667f = 5;

    /* renamed from: g */
    public static final int f24668g = 6;

    /* renamed from: P */
    private int f24669P;

    /* renamed from: Q */
    private int f24670Q;

    /* renamed from: R */
    private float f24671R;

    /* renamed from: S */
    private float f24672S;

    /* renamed from: T */
    private float f24673T;

    /* renamed from: U */
    private int f24674U;

    /* renamed from: V */
    private boolean f24675V;

    /* renamed from: W */
    private int f24676W;

    public CircleLayoutManager(Context context) {
        this(new C4346a(context));
    }

    public CircleLayoutManager(Context context, boolean z) {
        this(new C4346a(context).m12077a(z));
    }

    public CircleLayoutManager(Context context, int i, boolean z) {
        this(new C4346a(context).m12069d(i).m12077a(z));
    }

    public CircleLayoutManager(C4346a aVar) {
        this(aVar.f24688l, aVar.f24682f, aVar.f24683g, aVar.f24684h, aVar.f24685i, aVar.f24686j, aVar.f24689m, aVar.f24691o, aVar.f24690n, aVar.f24692p, aVar.f24693q, aVar.f24687k);
    }

    private CircleLayoutManager(Context context, int i, int i2, float f, float f2, float f3, int i3, int i4, boolean z, int i5, int i6, boolean z2) {
        super(context, (i3 == 10 || i3 == 11) ? 1 : 0, z2);
        m11853k(true);
        m11849s(i5);
        m11847u(i6);
        this.f24669P = i;
        this.f24670Q = i2;
        this.f24671R = f;
        this.f24672S = f2;
        this.f24673T = f3;
        this.f24674U = i3;
        this.f24675V = z;
        this.f24676W = i4;
    }

    /* renamed from: b */
    public int m12093b() {
        return this.f24669P;
    }

    /* renamed from: c */
    public int m12091c() {
        return this.f24670Q;
    }

    /* renamed from: ab */
    public float m12099ab() {
        return this.f24671R;
    }

    /* renamed from: ae */
    public float m12098ae() {
        return this.f24672S;
    }

    /* renamed from: af */
    public float m12097af() {
        return this.f24673T;
    }

    /* renamed from: ag */
    public int m12096ag() {
        return this.f24674U;
    }

    /* renamed from: ah */
    public boolean m12095ah() {
        return this.f24675V;
    }

    /* renamed from: ai */
    public int m12094ai() {
        return this.f24676W;
    }

    /* renamed from: a */
    public void m12100a(int i) {
        mo32535a((String) null);
        if (this.f24669P != i) {
            this.f24669P = i;
            m32827E();
        }
    }

    /* renamed from: n */
    public void m12088n(int i) {
        mo32535a((String) null);
        if (this.f24670Q != i) {
            this.f24670Q = i;
            m32827E();
        }
    }

    /* renamed from: a */
    public void m12101a(float f) {
        mo32535a((String) null);
        if (this.f24671R != f) {
            this.f24671R = f;
        }
    }

    /* renamed from: b */
    public void m12092b(float f) {
        mo32535a((String) null);
        if (this.f24672S != f) {
            this.f24672S = f;
            m32717y();
        }
    }

    /* renamed from: c */
    public void m12090c(float f) {
        mo32535a((String) null);
        if (this.f24673T != f) {
            this.f24673T = f;
            m32717y();
        }
    }

    /* renamed from: o */
    public void m12087o(int i) {
        mo32535a((String) null);
        m12083v(i);
        if (this.f24674U != i) {
            this.f24674U = i;
            if (i == 10 || i == 11) {
                mo11877b(1);
            } else {
                mo11877b(0);
            }
            m32717y();
        }
    }

    /* renamed from: h */
    public void m12089h(boolean z) {
        mo32535a((String) null);
        if (this.f24675V != z) {
            this.f24675V = z;
            m32717y();
        }
    }

    /* renamed from: p */
    public void m12086p(int i) {
        mo32535a((String) null);
        m12082w(i);
        if (this.f24676W != i) {
            this.f24676W = i;
            m32717y();
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ac */
    protected float mo11896ac() {
        return this.f24670Q;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: aj */
    protected void mo11891aj() {
        this.f24669P = this.f24669P == C4346a.f24679c ? this.f24793H : this.f24669P;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ak */
    protected float mo11890ak() {
        return this.f24672S;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: al */
    protected float mo11889al() {
        return this.f24673T;
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: c */
    protected int mo11872c(View view, float f) {
        switch (this.f24674U) {
            case 10:
                return (int) ((this.f24669P * Math.sin(Math.toRadians(90.0f - f))) - this.f24669P);
            case 11:
                int i = this.f24669P;
                return (int) (i - (i * Math.sin(Math.toRadians(90.0f - f))));
            default:
                return (int) (this.f24669P * Math.cos(Math.toRadians(90.0f - f)));
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: d */
    protected int mo11868d(View view, float f) {
        switch (this.f24674U) {
            case 10:
            case 11:
                return (int) (this.f24669P * Math.cos(Math.toRadians(90.0f - f)));
            case 12:
                return (int) ((this.f24669P * Math.sin(Math.toRadians(90.0f - f))) - this.f24669P);
            default:
                int i = this.f24669P;
                return (int) (i - (i * Math.sin(Math.toRadians(90.0f - f))));
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: a */
    protected void mo11907a(View view, float f) {
        switch (this.f24674U) {
            case 11:
            case 12:
                if (this.f24675V) {
                    view.setRotation(f);
                    return;
                } else {
                    view.setRotation(360.0f - f);
                    return;
                }
            default:
                if (this.f24675V) {
                    view.setRotation(360.0f - f);
                    return;
                } else {
                    view.setRotation(f);
                    return;
                }
        }
    }

    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: b */
    protected float mo11876b(View view, float f) {
        int i = this.f24676W;
        return i == 4 ? (540.0f - f) / 72.0f : i == 5 ? (f - 540.0f) / 72.0f : (360.0f - Math.abs(f)) / 72.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.leochuan.ViewPagerLayoutManager
    /* renamed from: ad */
    public float mo11895ad() {
        float f = this.f24671R;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public static void m12083v(int i) {
        if (i != 10 && i != 11 && i != 12 && i != 13) {
            throw new IllegalArgumentException("gravity must be one of LEFT RIGHT TOP and BOTTOM");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public static void m12082w(int i) {
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException("zAlignment must be one of LEFT_ON_TOP RIGHT_ON_TOP and CENTER_ON_TOP");
        }
    }

    /* renamed from: com.leochuan.CircleLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C4346a {

        /* renamed from: a */
        private static int f24677a = 30;

        /* renamed from: b */
        private static float f24678b = 10.0f;

        /* renamed from: c */
        private static int f24679c = Integer.MIN_VALUE;

        /* renamed from: d */
        private static int f24680d = 90;

        /* renamed from: e */
        private static int f24681e = -90;

        /* renamed from: l */
        private Context f24688l;

        /* renamed from: f */
        private int f24682f = f24679c;

        /* renamed from: g */
        private int f24683g = f24677a;

        /* renamed from: h */
        private float f24684h = 1.0f / f24678b;

        /* renamed from: i */
        private float f24685i = f24680d;

        /* renamed from: j */
        private float f24686j = f24681e;

        /* renamed from: k */
        private boolean f24687k = false;

        /* renamed from: n */
        private boolean f24690n = false;

        /* renamed from: m */
        private int f24689m = 13;

        /* renamed from: o */
        private int f24691o = 4;

        /* renamed from: p */
        private int f24692p = -1;

        /* renamed from: q */
        private int f24693q = Integer.MAX_VALUE;

        public C4346a(Context context) {
            this.f24688l = context;
        }

        /* renamed from: a */
        public C4346a m12079a(int i) {
            this.f24682f = i;
            return this;
        }

        /* renamed from: b */
        public C4346a m12074b(int i) {
            this.f24683g = i;
            return this;
        }

        /* renamed from: c */
        public C4346a m12071c(int i) {
            this.f24684h = i;
            return this;
        }

        /* renamed from: a */
        public C4346a m12080a(float f) {
            this.f24685i = f;
            return this;
        }

        /* renamed from: b */
        public C4346a m12075b(float f) {
            this.f24686j = f;
            return this;
        }

        /* renamed from: a */
        public C4346a m12077a(boolean z) {
            this.f24687k = z;
            return this;
        }

        /* renamed from: d */
        public C4346a m12069d(int i) {
            CircleLayoutManager.m12083v(i);
            this.f24689m = i;
            return this;
        }

        /* renamed from: b */
        public C4346a m12072b(boolean z) {
            this.f24690n = z;
            return this;
        }

        /* renamed from: e */
        public C4346a m12067e(int i) {
            CircleLayoutManager.m12082w(i);
            this.f24691o = i;
            return this;
        }

        /* renamed from: f */
        public C4346a m12065f(int i) {
            this.f24692p = i;
            return this;
        }

        /* renamed from: g */
        public C4346a m12063g(int i) {
            this.f24693q = i;
            return this;
        }

        /* renamed from: a */
        public CircleLayoutManager m12081a() {
            return new CircleLayoutManager(this);
        }
    }
}
