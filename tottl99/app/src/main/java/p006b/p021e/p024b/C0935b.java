package p006b.p021e.p024b;

import java.util.ArrayList;
import p006b.p021e.p024b.C0938d;
import p006b.p021e.p024b.C0947i;

/* renamed from: b.e.b.b */
/* loaded from: classes.dex */
public class C0935b implements C0938d.AbstractC0939a {

    /* renamed from: e */
    public AbstractC0936a f5018e;

    /* renamed from: a */
    C0947i f5014a = null;

    /* renamed from: b */
    float f5015b = 0.0f;

    /* renamed from: c */
    boolean f5016c = false;

    /* renamed from: d */
    ArrayList<C0947i> f5017d = new ArrayList<>();

    /* renamed from: f */
    boolean f5019f = false;

    /* renamed from: b.e.b.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0936a {
        /* renamed from: a */
        int mo5450a();

        /* renamed from: b */
        C0947i mo5451b(int i);

        /* renamed from: c */
        void mo5452c();

        void clear();

        /* renamed from: d */
        float mo5454d(int i);

        /* renamed from: e */
        void mo5455e(C0947i c0947i, float f, boolean z);

        /* renamed from: f */
        float mo5456f(C0947i c0947i);

        /* renamed from: g */
        boolean mo5457g(C0947i c0947i);

        /* renamed from: h */
        float mo5458h(C0935b c0935b, boolean z);

        /* renamed from: i */
        void mo5459i(C0947i c0947i, float f);

        /* renamed from: j */
        float mo5460j(C0947i c0947i, boolean z);

        /* renamed from: k */
        void mo5461k(float f);
    }

    public C0935b() {
    }

    public C0935b(C0937c c0937c) {
        this.f5018e = new C0934a(this, c0937c);
    }

    /* renamed from: u */
    private boolean m5244u(C0947i c0947i, C0938d c0938d) {
        return c0947i.f5076n <= 1;
    }

    /* renamed from: w */
    private C0947i m5245w(boolean[] zArr, C0947i c0947i) {
        C0947i.EnumC0948a enumC0948a;
        int mo5450a = this.f5018e.mo5450a();
        C0947i c0947i2 = null;
        float f = 0.0f;
        for (int i = 0; i < mo5450a; i++) {
            float mo5454d = this.f5018e.mo5454d(i);
            if (mo5454d < 0.0f) {
                C0947i mo5451b = this.f5018e.mo5451b(i);
                if ((zArr == null || !zArr[mo5451b.f5066d]) && mo5451b != c0947i && (((enumC0948a = mo5451b.f5073k) == C0947i.EnumC0948a.SLACK || enumC0948a == C0947i.EnumC0948a.ERROR) && mo5454d < f)) {
                    f = mo5454d;
                    c0947i2 = mo5451b;
                }
            }
        }
        return c0947i2;
    }

    /* renamed from: A */
    public void mo5463A(C0938d c0938d, C0947i c0947i, boolean z) {
        if (!c0947i.f5070h) {
            return;
        }
        this.f5015b += c0947i.f5069g * this.f5018e.mo5456f(c0947i);
        this.f5018e.mo5460j(c0947i, z);
        if (z) {
            c0947i.mo5529c(this);
        }
        if (!C0938d.f5026c || this.f5018e.mo5450a() != 0) {
            return;
        }
        this.f5019f = true;
        c0938d.f5033j = true;
    }

    /* renamed from: B */
    public void mo5464B(C0938d c0938d, C0935b c0935b, boolean z) {
        this.f5015b += c0935b.f5015b * this.f5018e.mo5458h(c0935b, z);
        if (z) {
            c0935b.f5014a.mo5529c(this);
        }
        if (!C0938d.f5026c || this.f5014a == null || this.f5018e.mo5450a() != 0) {
            return;
        }
        this.f5019f = true;
        c0938d.f5033j = true;
    }

    /* renamed from: C */
    public void mo5465C(C0938d c0938d, C0947i c0947i, boolean z) {
        if (!c0947i.f5077o) {
            return;
        }
        float mo5456f = this.f5018e.mo5456f(c0947i);
        this.f5015b += c0947i.f5079q * mo5456f;
        this.f5018e.mo5460j(c0947i, z);
        if (z) {
            c0947i.mo5529c(this);
        }
        this.f5018e.mo5455e(c0938d.f5046w.f5023d[c0947i.f5078p], mo5456f, z);
        if (!C0938d.f5026c || this.f5018e.mo5450a() != 0) {
            return;
        }
        this.f5019f = true;
        c0938d.f5033j = true;
    }

    /* renamed from: D */
    public void mo5466D(C0938d c0938d) {
        if (c0938d.f5039p.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int mo5450a = this.f5018e.mo5450a();
            for (int i = 0; i < mo5450a; i++) {
                C0947i mo5451b = this.f5018e.mo5451b(i);
                if (mo5451b.f5067e != -1 || mo5451b.f5070h || mo5451b.f5077o) {
                    this.f5017d.add(mo5451b);
                }
            }
            int size = this.f5017d.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    C0947i c0947i = this.f5017d.get(i2);
                    if (c0947i.f5070h) {
                        mo5463A(c0938d, c0947i, true);
                    } else if (c0947i.f5077o) {
                        mo5465C(c0938d, c0947i, true);
                    } else {
                        mo5464B(c0938d, c0938d.f5039p[c0947i.f5067e], true);
                    }
                }
                this.f5017d.clear();
            } else {
                z = true;
            }
        }
        if (!C0938d.f5026c || this.f5014a == null || this.f5018e.mo5450a() != 0) {
            return;
        }
        this.f5019f = true;
        c0938d.f5033j = true;
    }

    @Override // p006b.p021e.p024b.C0938d.AbstractC0939a
    /* renamed from: a */
    public void mo5467a(C0947i c0947i) {
        int i = c0947i.f5068f;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.f5018e.mo5459i(c0947i, f);
    }

    @Override // p006b.p021e.p024b.C0938d.AbstractC0939a
    /* renamed from: b */
    public C0947i mo5468b(C0938d c0938d, boolean[] zArr) {
        return m5245w(zArr, null);
    }

    @Override // p006b.p021e.p024b.C0938d.AbstractC0939a
    /* renamed from: c */
    public void mo5469c(C0938d.AbstractC0939a abstractC0939a) {
        if (abstractC0939a instanceof C0935b) {
            C0935b c0935b = (C0935b) abstractC0939a;
            this.f5014a = null;
            this.f5018e.clear();
            for (int i = 0; i < c0935b.f5018e.mo5450a(); i++) {
                this.f5018e.mo5455e(c0935b.f5018e.mo5451b(i), c0935b.f5018e.mo5454d(i), true);
            }
        }
    }

    @Override // p006b.p021e.p024b.C0938d.AbstractC0939a
    public void clear() {
        this.f5018e.clear();
        this.f5014a = null;
        this.f5015b = 0.0f;
    }

    /* renamed from: d */
    public C0935b mo5471d(C0938d c0938d, int i) {
        this.f5018e.mo5459i(c0938d.mo5508o(i, "ep"), 1.0f);
        this.f5018e.mo5459i(c0938d.mo5508o(i, "em"), -1.0f);
        return this;
    }

    /* renamed from: e */
    public C0935b mo5472e(C0947i c0947i, int i) {
        this.f5018e.mo5459i(c0947i, i);
        return this;
    }

    /* renamed from: f */
    public boolean mo5473f(C0938d c0938d) {
        boolean z;
        C0947i mo5474g = mo5474g(c0938d);
        if (mo5474g == null) {
            z = true;
        } else {
            mo5492x(mo5474g);
            z = false;
        }
        if (this.f5018e.mo5450a() == 0) {
            this.f5019f = true;
        }
        return z;
    }

    /* renamed from: g */
    C0947i mo5474g(C0938d c0938d) {
        int mo5450a = this.f5018e.mo5450a();
        C0947i c0947i = null;
        C0947i c0947i2 = null;
        boolean z = false;
        boolean z2 = false;
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i = 0; i < mo5450a; i++) {
            float mo5454d = this.f5018e.mo5454d(i);
            C0947i mo5451b = this.f5018e.mo5451b(i);
            if (mo5451b.f5073k == C0947i.EnumC0948a.UNRESTRICTED) {
                if (c0947i == null || f > mo5454d) {
                    z = m5244u(mo5451b, c0938d);
                    f = mo5454d;
                    c0947i = mo5451b;
                } else if (!z && m5244u(mo5451b, c0938d)) {
                    f = mo5454d;
                    c0947i = mo5451b;
                    z = true;
                }
            } else if (c0947i == null && mo5454d < 0.0f) {
                if (c0947i2 == null || f2 > mo5454d) {
                    z2 = m5244u(mo5451b, c0938d);
                    f2 = mo5454d;
                    c0947i2 = mo5451b;
                } else if (!z2 && m5244u(mo5451b, c0938d)) {
                    f2 = mo5454d;
                    c0947i2 = mo5451b;
                    z2 = true;
                }
            }
        }
        return c0947i != null ? c0947i : c0947i2;
    }

    @Override // p006b.p021e.p024b.C0938d.AbstractC0939a
    public C0947i getKey() {
        return this.f5014a;
    }

    /* renamed from: h */
    public C0935b mo5476h(C0947i c0947i, C0947i c0947i2, int i, float f, C0947i c0947i3, C0947i c0947i4, int i2) {
        float f2;
        int i3;
        if (c0947i2 == c0947i3) {
            this.f5018e.mo5459i(c0947i, 1.0f);
            this.f5018e.mo5459i(c0947i4, 1.0f);
            this.f5018e.mo5459i(c0947i2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f5018e.mo5459i(c0947i, 1.0f);
            this.f5018e.mo5459i(c0947i2, -1.0f);
            this.f5018e.mo5459i(c0947i3, -1.0f);
            this.f5018e.mo5459i(c0947i4, 1.0f);
            if (i > 0 || i2 > 0) {
                i3 = (-i) + i2;
                f2 = i3;
            }
            return this;
        } else if (f <= 0.0f) {
            this.f5018e.mo5459i(c0947i, -1.0f);
            this.f5018e.mo5459i(c0947i2, 1.0f);
            f2 = i;
        } else if (f < 1.0f) {
            float f3 = 1.0f - f;
            this.f5018e.mo5459i(c0947i, f3 * 1.0f);
            this.f5018e.mo5459i(c0947i2, f3 * (-1.0f));
            this.f5018e.mo5459i(c0947i3, (-1.0f) * f);
            this.f5018e.mo5459i(c0947i4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                f2 = ((-i) * f3) + (i2 * f);
            }
            return this;
        } else {
            this.f5018e.mo5459i(c0947i4, -1.0f);
            this.f5018e.mo5459i(c0947i3, 1.0f);
            i3 = -i2;
            f2 = i3;
        }
        this.f5015b = f2;
        return this;
    }

    /* renamed from: i */
    public C0935b mo5477i(C0947i c0947i, int i) {
        this.f5014a = c0947i;
        float f = i;
        c0947i.f5069g = f;
        this.f5015b = f;
        this.f5019f = true;
        return this;
    }

    @Override // p006b.p021e.p024b.C0938d.AbstractC0939a
    public boolean isEmpty() {
        return this.f5014a == null && this.f5015b == 0.0f && this.f5018e.mo5450a() == 0;
    }

    /* renamed from: j */
    public C0935b mo5479j(C0947i c0947i, C0947i c0947i2, float f) {
        this.f5018e.mo5459i(c0947i, -1.0f);
        this.f5018e.mo5459i(c0947i2, f);
        return this;
    }

    /* renamed from: k */
    public C0935b mo5480k(C0947i c0947i, C0947i c0947i2, C0947i c0947i3, C0947i c0947i4, float f) {
        this.f5018e.mo5459i(c0947i, -1.0f);
        this.f5018e.mo5459i(c0947i2, 1.0f);
        this.f5018e.mo5459i(c0947i3, f);
        this.f5018e.mo5459i(c0947i4, -f);
        return this;
    }

    /* renamed from: l */
    public C0935b mo5481l(float f, float f2, float f3, C0947i c0947i, C0947i c0947i2, C0947i c0947i3, C0947i c0947i4) {
        this.f5015b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f5018e.mo5459i(c0947i, 1.0f);
            this.f5018e.mo5459i(c0947i2, -1.0f);
            this.f5018e.mo5459i(c0947i4, 1.0f);
            this.f5018e.mo5459i(c0947i3, -1.0f);
        } else if (f == 0.0f) {
            this.f5018e.mo5459i(c0947i, 1.0f);
            this.f5018e.mo5459i(c0947i2, -1.0f);
        } else if (f3 == 0.0f) {
            this.f5018e.mo5459i(c0947i3, 1.0f);
            this.f5018e.mo5459i(c0947i4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f5018e.mo5459i(c0947i, 1.0f);
            this.f5018e.mo5459i(c0947i2, -1.0f);
            this.f5018e.mo5459i(c0947i4, f4);
            this.f5018e.mo5459i(c0947i3, -f4);
        }
        return this;
    }

    /* renamed from: m */
    public C0935b mo5482m(C0947i c0947i, int i) {
        AbstractC0936a abstractC0936a;
        float f;
        if (i < 0) {
            this.f5015b = i * (-1);
            abstractC0936a = this.f5018e;
            f = 1.0f;
        } else {
            this.f5015b = i;
            abstractC0936a = this.f5018e;
            f = -1.0f;
        }
        abstractC0936a.mo5459i(c0947i, f);
        return this;
    }

    /* renamed from: n */
    public C0935b mo5483n(C0947i c0947i, C0947i c0947i2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f5015b = i;
        }
        if (!z) {
            this.f5018e.mo5459i(c0947i, -1.0f);
            this.f5018e.mo5459i(c0947i2, 1.0f);
        } else {
            this.f5018e.mo5459i(c0947i, 1.0f);
            this.f5018e.mo5459i(c0947i2, -1.0f);
        }
        return this;
    }

    /* renamed from: o */
    public C0935b mo5484o(C0947i c0947i, C0947i c0947i2, C0947i c0947i3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f5015b = i;
        }
        if (!z) {
            this.f5018e.mo5459i(c0947i, -1.0f);
            this.f5018e.mo5459i(c0947i2, 1.0f);
            this.f5018e.mo5459i(c0947i3, 1.0f);
        } else {
            this.f5018e.mo5459i(c0947i, 1.0f);
            this.f5018e.mo5459i(c0947i2, -1.0f);
            this.f5018e.mo5459i(c0947i3, -1.0f);
        }
        return this;
    }

    /* renamed from: p */
    public C0935b mo5485p(C0947i c0947i, C0947i c0947i2, C0947i c0947i3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f5015b = i;
        }
        if (!z) {
            this.f5018e.mo5459i(c0947i, -1.0f);
            this.f5018e.mo5459i(c0947i2, 1.0f);
            this.f5018e.mo5459i(c0947i3, -1.0f);
        } else {
            this.f5018e.mo5459i(c0947i, 1.0f);
            this.f5018e.mo5459i(c0947i2, -1.0f);
            this.f5018e.mo5459i(c0947i3, 1.0f);
        }
        return this;
    }

    /* renamed from: q */
    public C0935b mo5486q(C0947i c0947i, C0947i c0947i2, C0947i c0947i3, C0947i c0947i4, float f) {
        this.f5018e.mo5459i(c0947i3, 0.5f);
        this.f5018e.mo5459i(c0947i4, 0.5f);
        this.f5018e.mo5459i(c0947i, -0.5f);
        this.f5018e.mo5459i(c0947i2, -0.5f);
        this.f5015b = -f;
        return this;
    }

    /* renamed from: r */
    public void mo5487r() {
        float f = this.f5015b;
        if (f < 0.0f) {
            this.f5015b = f * (-1.0f);
            this.f5018e.mo5452c();
        }
    }

    /* renamed from: s */
    public boolean mo5488s() {
        C0947i c0947i = this.f5014a;
        return c0947i != null && (c0947i.f5073k == C0947i.EnumC0948a.UNRESTRICTED || this.f5015b >= 0.0f);
    }

    /* renamed from: t */
    public boolean mo5489t(C0947i c0947i) {
        return this.f5018e.mo5457g(c0947i);
    }

    public String toString() {
        return mo5494z();
    }

    /* renamed from: v */
    public C0947i mo5491v(C0947i c0947i) {
        return m5245w(null, c0947i);
    }

    /* renamed from: x */
    public void mo5492x(C0947i c0947i) {
        C0947i c0947i2 = this.f5014a;
        if (c0947i2 != null) {
            this.f5018e.mo5459i(c0947i2, -1.0f);
            this.f5014a.f5067e = -1;
            this.f5014a = null;
        }
        float mo5460j = this.f5018e.mo5460j(c0947i, true) * (-1.0f);
        this.f5014a = c0947i;
        if (mo5460j == 1.0f) {
            return;
        }
        this.f5015b /= mo5460j;
        this.f5018e.mo5461k(mo5460j);
    }

    /* renamed from: y */
    public void mo5493y() {
        this.f5014a = null;
        this.f5018e.clear();
        this.f5015b = 0.0f;
        this.f5019f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    String mo5494z() {
        StringBuilder sb;
        boolean z;
        float mo5454d;
        int i;
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        if (this.f5014a == null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append("0");
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f5014a);
        }
        String str2 = sb.toString() + " = ";
        if (this.f5015b != 0.0f) {
            str2 = str2 + this.f5015b;
            z = true;
        } else {
            z = false;
        }
        int mo5450a = this.f5018e.mo5450a();
        for (int i2 = 0; i2 < mo5450a; i2++) {
            C0947i mo5451b = this.f5018e.mo5451b(i2);
            if (mo5451b != null && (this.f5018e.mo5454d(i2)) != 0.0f) {
                String c0947i = mo5451b.toString();
                if (!z) {
                    if (mo5454d < 0.0f) {
                        sb2 = new StringBuilder();
                        sb2.append(str2);
                        str = "- ";
                        sb2.append(str);
                        str2 = sb2.toString();
                        mo5454d *= -1.0f;
                    }
                    if (mo5454d == 1.0f) {
                        sb3 = new StringBuilder();
                    } else {
                        sb3 = new StringBuilder();
                        sb3.append(str2);
                        sb3.append(mo5454d);
                        str2 = " ";
                    }
                    sb3.append(str2);
                    sb3.append(c0947i);
                    str2 = sb3.toString();
                    z = true;
                } else if (i > 0) {
                    str2 = str2 + " + ";
                    if (mo5454d == 1.0f) {
                    }
                    sb3.append(str2);
                    sb3.append(c0947i);
                    str2 = sb3.toString();
                    z = true;
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str2);
                    str = " - ";
                    sb2.append(str);
                    str2 = sb2.toString();
                    mo5454d *= -1.0f;
                    if (mo5454d == 1.0f) {
                    }
                    sb3.append(str2);
                    sb3.append(c0947i);
                    str2 = sb3.toString();
                    z = true;
                }
            }
        }
        if (!z) {
            return str2 + "0.0";
        }
        return str2;
    }
}
