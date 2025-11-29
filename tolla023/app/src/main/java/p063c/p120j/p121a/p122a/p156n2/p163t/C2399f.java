package p063c.p120j.p121a.p122a.p156n2.p163t;

import android.text.Layout;

/* renamed from: c.j.a.a.n2.t.f */
/* loaded from: classes.dex */
final class C2399f {

    /* renamed from: a */
    private String f10138a;

    /* renamed from: b */
    private int f10139b;

    /* renamed from: c */
    private boolean f10140c;

    /* renamed from: d */
    private int f10141d;

    /* renamed from: e */
    private boolean f10142e;

    /* renamed from: k */
    private float f10148k;

    /* renamed from: l */
    private String f10149l;

    /* renamed from: o */
    private Layout.Alignment f10152o;

    /* renamed from: f */
    private int f10143f = -1;

    /* renamed from: g */
    private int f10144g = -1;

    /* renamed from: h */
    private int f10145h = -1;

    /* renamed from: i */
    private int f10146i = -1;

    /* renamed from: j */
    private int f10147j = -1;

    /* renamed from: m */
    private int f10150m = -1;

    /* renamed from: n */
    private int f10151n = -1;

    /* renamed from: p */
    private int f10153p = -1;

    /* renamed from: o */
    private C2399f m18899o(C2399f c2399f, boolean z) {
        int i;
        Layout.Alignment alignment;
        String str;
        if (c2399f != null) {
            if (!this.f10140c && c2399f.f10140c) {
                m18894t(c2399f.f10139b);
            }
            if (this.f10145h == -1) {
                this.f10145h = c2399f.f10145h;
            }
            if (this.f10146i == -1) {
                this.f10146i = c2399f.f10146i;
            }
            if (this.f10138a == null && (str = c2399f.f10138a) != null) {
                this.f10138a = str;
            }
            if (this.f10143f == -1) {
                this.f10143f = c2399f.f10143f;
            }
            if (this.f10144g == -1) {
                this.f10144g = c2399f.f10144g;
            }
            if (this.f10151n == -1) {
                this.f10151n = c2399f.f10151n;
            }
            if (this.f10152o == null && (alignment = c2399f.f10152o) != null) {
                this.f10152o = alignment;
            }
            if (this.f10153p == -1) {
                this.f10153p = c2399f.f10153p;
            }
            if (this.f10147j == -1) {
                this.f10147j = c2399f.f10147j;
                this.f10148k = c2399f.f10148k;
            }
            if (z && !this.f10142e && c2399f.f10142e) {
                m18896r(c2399f.f10141d);
            }
            if (z && this.f10150m == -1 && (i = c2399f.f10150m) != -1) {
                this.f10150m = i;
            }
        }
        return this;
    }

    /* renamed from: A */
    public C2399f m18918A(int i) {
        this.f10151n = i;
        return this;
    }

    /* renamed from: B */
    public C2399f m18917B(int i) {
        this.f10150m = i;
        return this;
    }

    /* renamed from: C */
    public C2399f m18916C(Layout.Alignment alignment) {
        this.f10152o = alignment;
        return this;
    }

    /* renamed from: D */
    public C2399f m18915D(boolean z) {
        this.f10153p = z ? 1 : 0;
        return this;
    }

    /* renamed from: E */
    public C2399f m18914E(boolean z) {
        this.f10144g = z ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public C2399f m18913a(C2399f c2399f) {
        return m18899o(c2399f, true);
    }

    /* renamed from: b */
    public int m18912b() {
        if (this.f10142e) {
            return this.f10141d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* renamed from: c */
    public int m18911c() {
        if (this.f10140c) {
            return this.f10139b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* renamed from: d */
    public String m18910d() {
        return this.f10138a;
    }

    /* renamed from: e */
    public float m18909e() {
        return this.f10148k;
    }

    /* renamed from: f */
    public int m18908f() {
        return this.f10147j;
    }

    /* renamed from: g */
    public String m18907g() {
        return this.f10149l;
    }

    /* renamed from: h */
    public int m18906h() {
        return this.f10151n;
    }

    /* renamed from: i */
    public int m18905i() {
        return this.f10150m;
    }

    /* renamed from: j */
    public int m18904j() {
        int i = this.f10145h;
        if (i == -1 && this.f10146i == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = i == 1 ? 1 : 0;
        if (this.f10146i == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }

    /* renamed from: k */
    public Layout.Alignment m18903k() {
        return this.f10152o;
    }

    /* renamed from: l */
    public boolean m18902l() {
        return this.f10153p == 1;
    }

    /* renamed from: m */
    public boolean m18901m() {
        return this.f10142e;
    }

    /* renamed from: n */
    public boolean m18900n() {
        return this.f10140c;
    }

    /* renamed from: p */
    public boolean m18898p() {
        return this.f10143f == 1;
    }

    /* renamed from: q */
    public boolean m18897q() {
        return this.f10144g == 1;
    }

    /* renamed from: r */
    public C2399f m18896r(int i) {
        this.f10141d = i;
        this.f10142e = true;
        return this;
    }

    /* renamed from: s */
    public C2399f m18895s(boolean z) {
        this.f10145h = z ? 1 : 0;
        return this;
    }

    /* renamed from: t */
    public C2399f m18894t(int i) {
        this.f10139b = i;
        this.f10140c = true;
        return this;
    }

    /* renamed from: u */
    public C2399f m18893u(String str) {
        this.f10138a = str;
        return this;
    }

    /* renamed from: v */
    public C2399f m18892v(float f) {
        this.f10148k = f;
        return this;
    }

    /* renamed from: w */
    public C2399f m18891w(int i) {
        this.f10147j = i;
        return this;
    }

    /* renamed from: x */
    public C2399f m18890x(String str) {
        this.f10149l = str;
        return this;
    }

    /* renamed from: y */
    public C2399f m18889y(boolean z) {
        this.f10146i = z ? 1 : 0;
        return this;
    }

    /* renamed from: z */
    public C2399f m18888z(boolean z) {
        this.f10143f = z ? 1 : 0;
        return this;
    }
}
