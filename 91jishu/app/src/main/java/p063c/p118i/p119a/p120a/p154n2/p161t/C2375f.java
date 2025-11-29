package p063c.p118i.p119a.p120a.p154n2.p161t;

import android.text.Layout;

/* renamed from: c.i.a.a.n2.t.f */
/* loaded from: classes.dex */
final class C2375f {

    /* renamed from: a */
    private String f10110a;

    /* renamed from: b */
    private int f10111b;

    /* renamed from: c */
    private boolean f10112c;

    /* renamed from: d */
    private int f10113d;

    /* renamed from: e */
    private boolean f10114e;

    /* renamed from: k */
    private float f10120k;

    /* renamed from: l */
    private String f10121l;

    /* renamed from: o */
    private Layout.Alignment f10124o;

    /* renamed from: f */
    private int f10115f = -1;

    /* renamed from: g */
    private int f10116g = -1;

    /* renamed from: h */
    private int f10117h = -1;

    /* renamed from: i */
    private int f10118i = -1;

    /* renamed from: j */
    private int f10119j = -1;

    /* renamed from: m */
    private int f10122m = -1;

    /* renamed from: n */
    private int f10123n = -1;

    /* renamed from: p */
    private int f10125p = -1;

    /* renamed from: o */
    private C2375f m17892o(C2375f c2375f, boolean z) {
        int i;
        Layout.Alignment alignment;
        String str;
        if (c2375f != null) {
            if (!this.f10112c && c2375f.f10112c) {
                m17887t(c2375f.f10111b);
            }
            if (this.f10117h == -1) {
                this.f10117h = c2375f.f10117h;
            }
            if (this.f10118i == -1) {
                this.f10118i = c2375f.f10118i;
            }
            if (this.f10110a == null && (str = c2375f.f10110a) != null) {
                this.f10110a = str;
            }
            if (this.f10115f == -1) {
                this.f10115f = c2375f.f10115f;
            }
            if (this.f10116g == -1) {
                this.f10116g = c2375f.f10116g;
            }
            if (this.f10123n == -1) {
                this.f10123n = c2375f.f10123n;
            }
            if (this.f10124o == null && (alignment = c2375f.f10124o) != null) {
                this.f10124o = alignment;
            }
            if (this.f10125p == -1) {
                this.f10125p = c2375f.f10125p;
            }
            if (this.f10119j == -1) {
                this.f10119j = c2375f.f10119j;
                this.f10120k = c2375f.f10120k;
            }
            if (z && !this.f10114e && c2375f.f10114e) {
                m17889r(c2375f.f10113d);
            }
            if (z && this.f10122m == -1 && (i = c2375f.f10122m) != -1) {
                this.f10122m = i;
            }
        }
        return this;
    }

    /* renamed from: A */
    public C2375f m17911A(int i) {
        this.f10123n = i;
        return this;
    }

    /* renamed from: B */
    public C2375f m17910B(int i) {
        this.f10122m = i;
        return this;
    }

    /* renamed from: C */
    public C2375f m17909C(Layout.Alignment alignment) {
        this.f10124o = alignment;
        return this;
    }

    /* renamed from: D */
    public C2375f m17908D(boolean z) {
        this.f10125p = z ? 1 : 0;
        return this;
    }

    /* renamed from: E */
    public C2375f m17907E(boolean z) {
        this.f10116g = z ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public C2375f m17906a(C2375f c2375f) {
        return m17892o(c2375f, true);
    }

    /* renamed from: b */
    public int m17905b() {
        if (this.f10114e) {
            return this.f10113d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* renamed from: c */
    public int m17904c() {
        if (this.f10112c) {
            return this.f10111b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* renamed from: d */
    public String m17903d() {
        return this.f10110a;
    }

    /* renamed from: e */
    public float m17902e() {
        return this.f10120k;
    }

    /* renamed from: f */
    public int m17901f() {
        return this.f10119j;
    }

    /* renamed from: g */
    public String m17900g() {
        return this.f10121l;
    }

    /* renamed from: h */
    public int m17899h() {
        return this.f10123n;
    }

    /* renamed from: i */
    public int m17898i() {
        return this.f10122m;
    }

    /* renamed from: j */
    public int m17897j() {
        int i = this.f10117h;
        if (i == -1 && this.f10118i == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = i == 1 ? 1 : 0;
        if (this.f10118i == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }

    /* renamed from: k */
    public Layout.Alignment m17896k() {
        return this.f10124o;
    }

    /* renamed from: l */
    public boolean m17895l() {
        return this.f10125p == 1;
    }

    /* renamed from: m */
    public boolean m17894m() {
        return this.f10114e;
    }

    /* renamed from: n */
    public boolean m17893n() {
        return this.f10112c;
    }

    /* renamed from: p */
    public boolean m17891p() {
        return this.f10115f == 1;
    }

    /* renamed from: q */
    public boolean m17890q() {
        return this.f10116g == 1;
    }

    /* renamed from: r */
    public C2375f m17889r(int i) {
        this.f10113d = i;
        this.f10114e = true;
        return this;
    }

    /* renamed from: s */
    public C2375f m17888s(boolean z) {
        this.f10117h = z ? 1 : 0;
        return this;
    }

    /* renamed from: t */
    public C2375f m17887t(int i) {
        this.f10111b = i;
        this.f10112c = true;
        return this;
    }

    /* renamed from: u */
    public C2375f m17886u(String str) {
        this.f10110a = str;
        return this;
    }

    /* renamed from: v */
    public C2375f m17885v(float f) {
        this.f10120k = f;
        return this;
    }

    /* renamed from: w */
    public C2375f m17884w(int i) {
        this.f10119j = i;
        return this;
    }

    /* renamed from: x */
    public C2375f m17883x(String str) {
        this.f10121l = str;
        return this;
    }

    /* renamed from: y */
    public C2375f m17882y(boolean z) {
        this.f10118i = z ? 1 : 0;
        return this;
    }

    /* renamed from: z */
    public C2375f m17881z(boolean z) {
        this.f10115f = z ? 1 : 0;
        return this;
    }
}
