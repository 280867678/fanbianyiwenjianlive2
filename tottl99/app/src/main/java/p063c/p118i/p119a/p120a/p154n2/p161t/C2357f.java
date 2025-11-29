package p063c.p118i.p119a.p120a.p154n2.p161t;

import android.text.Layout;

/* renamed from: c.i.a.a.n2.t.f */
/* loaded from: classes.dex */
final class C2357f {

    /* renamed from: a */
    private String f10104a;

    /* renamed from: b */
    private int f10105b;

    /* renamed from: c */
    private boolean f10106c;

    /* renamed from: d */
    private int f10107d;

    /* renamed from: e */
    private boolean f10108e;

    /* renamed from: k */
    private float f10114k;

    /* renamed from: l */
    private String f10115l;

    /* renamed from: o */
    private Layout.Alignment f10118o;

    /* renamed from: f */
    private int f10109f = -1;

    /* renamed from: g */
    private int f10110g = -1;

    /* renamed from: h */
    private int f10111h = -1;

    /* renamed from: i */
    private int f10112i = -1;

    /* renamed from: j */
    private int f10113j = -1;

    /* renamed from: m */
    private int f10116m = -1;

    /* renamed from: n */
    private int f10117n = -1;

    /* renamed from: p */
    private int f10119p = -1;

    /* renamed from: o */
    private C2357f m11357o(C2357f c2357f, boolean z) {
        int i;
        Layout.Alignment alignment;
        String str;
        if (c2357f != null) {
            if (!this.f10106c && c2357f.f10106c) {
                mo8674t(c2357f.f10105b);
            }
            if (this.f10111h == -1) {
                this.f10111h = c2357f.f10111h;
            }
            if (this.f10112i == -1) {
                this.f10112i = c2357f.f10112i;
            }
            if (this.f10104a == null && (str = c2357f.f10104a) != null) {
                this.f10104a = str;
            }
            if (this.f10109f == -1) {
                this.f10109f = c2357f.f10109f;
            }
            if (this.f10110g == -1) {
                this.f10110g = c2357f.f10110g;
            }
            if (this.f10117n == -1) {
                this.f10117n = c2357f.f10117n;
            }
            if (this.f10118o == null && (alignment = c2357f.f10118o) != null) {
                this.f10118o = alignment;
            }
            if (this.f10119p == -1) {
                this.f10119p = c2357f.f10119p;
            }
            if (this.f10113j == -1) {
                this.f10113j = c2357f.f10113j;
                this.f10114k = c2357f.f10114k;
            }
            if (z && !this.f10108e && c2357f.f10108e) {
                mo8672r(c2357f.f10107d);
            }
            if (z && this.f10116m == -1 && (i = c2357f.f10116m) != -1) {
                this.f10116m = i;
            }
        }
        return this;
    }

    /* renamed from: A */
    public C2357f mo8651A(int i) {
        this.f10117n = i;
        return this;
    }

    /* renamed from: B */
    public C2357f mo8652B(int i) {
        this.f10116m = i;
        return this;
    }

    /* renamed from: C */
    public C2357f mo8653C(Layout.Alignment alignment) {
        this.f10118o = alignment;
        return this;
    }

    /* renamed from: D */
    public C2357f mo8654D(boolean z) {
        this.f10119p = z ? 1 : 0;
        return this;
    }

    /* renamed from: E */
    public C2357f mo8655E(boolean z) {
        this.f10110g = z ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public C2357f mo8656a(C2357f c2357f) {
        return m11357o(c2357f, true);
    }

    /* renamed from: b */
    public int mo8657b() {
        if (this.f10108e) {
            return this.f10107d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* renamed from: c */
    public int mo8658c() {
        if (this.f10106c) {
            return this.f10105b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* renamed from: d */
    public String mo8659d() {
        return this.f10104a;
    }

    /* renamed from: e */
    public float mo8660e() {
        return this.f10114k;
    }

    /* renamed from: f */
    public int mo8661f() {
        return this.f10113j;
    }

    /* renamed from: g */
    public String mo8662g() {
        return this.f10115l;
    }

    /* renamed from: h */
    public int mo8663h() {
        return this.f10117n;
    }

    /* renamed from: i */
    public int mo8664i() {
        return this.f10116m;
    }

    /* renamed from: j */
    public int mo8665j() {
        int i = this.f10111h;
        if (i == -1 && this.f10112i == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = i == 1 ? 1 : 0;
        if (this.f10112i == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }

    /* renamed from: k */
    public Layout.Alignment mo8666k() {
        return this.f10118o;
    }

    /* renamed from: l */
    public boolean mo8667l() {
        return this.f10119p == 1;
    }

    /* renamed from: m */
    public boolean mo8668m() {
        return this.f10108e;
    }

    /* renamed from: n */
    public boolean mo8669n() {
        return this.f10106c;
    }

    /* renamed from: p */
    public boolean mo8670p() {
        return this.f10109f == 1;
    }

    /* renamed from: q */
    public boolean mo8671q() {
        return this.f10110g == 1;
    }

    /* renamed from: r */
    public C2357f mo8672r(int i) {
        this.f10107d = i;
        this.f10108e = true;
        return this;
    }

    /* renamed from: s */
    public C2357f mo8673s(boolean z) {
        this.f10111h = z ? 1 : 0;
        return this;
    }

    /* renamed from: t */
    public C2357f mo8674t(int i) {
        this.f10105b = i;
        this.f10106c = true;
        return this;
    }

    /* renamed from: u */
    public C2357f mo8675u(String str) {
        this.f10104a = str;
        return this;
    }

    /* renamed from: v */
    public C2357f mo8676v(float f) {
        this.f10114k = f;
        return this;
    }

    /* renamed from: w */
    public C2357f mo8677w(int i) {
        this.f10113j = i;
        return this;
    }

    /* renamed from: x */
    public C2357f mo8678x(String str) {
        this.f10115l = str;
        return this;
    }

    /* renamed from: y */
    public C2357f mo8679y(boolean z) {
        this.f10112i = z ? 1 : 0;
        return this;
    }

    /* renamed from: z */
    public C2357f mo8680z(boolean z) {
        this.f10109f = z ? 1 : 0;
        return this;
    }
}
