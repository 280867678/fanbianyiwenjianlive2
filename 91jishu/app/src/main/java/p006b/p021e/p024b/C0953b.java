package p006b.p021e.p024b;

import java.util.ArrayList;
import p006b.p021e.p024b.C0956d;
import p006b.p021e.p024b.C0965i;

/* renamed from: b.e.b.b */
/* loaded from: classes.dex */
public class C0953b implements C0956d.AbstractC0957a {

    /* renamed from: e */
    public AbstractC0954a f5024e;

    /* renamed from: a */
    C0965i f5020a = null;

    /* renamed from: b */
    float f5021b = 0.0f;

    /* renamed from: c */
    boolean f5022c = false;

    /* renamed from: d */
    ArrayList<C0965i> f5023d = new ArrayList<>();

    /* renamed from: f */
    boolean f5025f = false;

    /* renamed from: b.e.b.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0954a {
        /* renamed from: a */
        int mo22388a();

        /* renamed from: b */
        C0965i mo22387b(int i);

        /* renamed from: c */
        void mo22386c();

        void clear();

        /* renamed from: d */
        float mo22385d(int i);

        /* renamed from: e */
        void mo22384e(C0965i c0965i, float f, boolean z);

        /* renamed from: f */
        float mo22383f(C0965i c0965i);

        /* renamed from: g */
        boolean mo22382g(C0965i c0965i);

        /* renamed from: h */
        float mo22381h(C0953b c0953b, boolean z);

        /* renamed from: i */
        void mo22380i(C0965i c0965i, float f);

        /* renamed from: j */
        float mo22379j(C0965i c0965i, boolean z);

        /* renamed from: k */
        void mo22378k(float f);
    }

    public C0953b() {
    }

    public C0953b(C0955c c0955c) {
        this.f5024e = new C0952a(this, c0955c);
    }

    /* renamed from: u */
    private boolean m22447u(C0965i c0965i, C0956d c0956d) {
        return c0965i.f5082n <= 1;
    }

    /* renamed from: w */
    private C0965i m22445w(boolean[] zArr, C0965i c0965i) {
        C0965i.EnumC0966a enumC0966a;
        int mo22388a = this.f5024e.mo22388a();
        C0965i c0965i2 = null;
        float f = 0.0f;
        for (int i = 0; i < mo22388a; i++) {
            float mo22385d = this.f5024e.mo22385d(i);
            if (mo22385d < 0.0f) {
                C0965i mo22387b = this.f5024e.mo22387b(i);
                if ((zArr == null || !zArr[mo22387b.f5072d]) && mo22387b != c0965i && (((enumC0966a = mo22387b.f5079k) == C0965i.EnumC0966a.SLACK || enumC0966a == C0965i.EnumC0966a.ERROR) && mo22385d < f)) {
                    f = mo22385d;
                    c0965i2 = mo22387b;
                }
            }
        }
        return c0965i2;
    }

    /* renamed from: A */
    public void m22467A(C0956d c0956d, C0965i c0965i, boolean z) {
        if (!c0965i.f5076h) {
            return;
        }
        this.f5021b += c0965i.f5075g * this.f5024e.mo22383f(c0965i);
        this.f5024e.mo22379j(c0965i, z);
        if (z) {
            c0965i.m22393c(this);
        }
        if (!C0956d.f5032c || this.f5024e.mo22388a() != 0) {
            return;
        }
        this.f5025f = true;
        c0956d.f5039j = true;
    }

    /* renamed from: B */
    public void mo22407B(C0956d c0956d, C0953b c0953b, boolean z) {
        this.f5021b += c0953b.f5021b * this.f5024e.mo22381h(c0953b, z);
        if (z) {
            c0953b.f5020a.m22393c(this);
        }
        if (!C0956d.f5032c || this.f5020a == null || this.f5024e.mo22388a() != 0) {
            return;
        }
        this.f5025f = true;
        c0956d.f5039j = true;
    }

    /* renamed from: C */
    public void m22466C(C0956d c0956d, C0965i c0965i, boolean z) {
        if (!c0965i.f5083o) {
            return;
        }
        float mo22383f = this.f5024e.mo22383f(c0965i);
        this.f5021b += c0965i.f5085q * mo22383f;
        this.f5024e.mo22379j(c0965i, z);
        if (z) {
            c0965i.m22393c(this);
        }
        this.f5024e.mo22384e(c0956d.f5052w.f5029d[c0965i.f5084p], mo22383f, z);
        if (!C0956d.f5032c || this.f5024e.mo22388a() != 0) {
            return;
        }
        this.f5025f = true;
        c0956d.f5039j = true;
    }

    /* renamed from: D */
    public void m22465D(C0956d c0956d) {
        if (c0956d.f5045p.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int mo22388a = this.f5024e.mo22388a();
            for (int i = 0; i < mo22388a; i++) {
                C0965i mo22387b = this.f5024e.mo22387b(i);
                if (mo22387b.f5073e != -1 || mo22387b.f5076h || mo22387b.f5083o) {
                    this.f5023d.add(mo22387b);
                }
            }
            int size = this.f5023d.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    C0965i c0965i = this.f5023d.get(i2);
                    if (c0965i.f5076h) {
                        m22467A(c0956d, c0965i, true);
                    } else if (c0965i.f5083o) {
                        m22466C(c0956d, c0965i, true);
                    } else {
                        mo22407B(c0956d, c0956d.f5045p[c0965i.f5073e], true);
                    }
                }
                this.f5023d.clear();
            } else {
                z = true;
            }
        }
        if (!C0956d.f5032c || this.f5020a == null || this.f5024e.mo22388a() != 0) {
            return;
        }
        this.f5025f = true;
        c0956d.f5039j = true;
    }

    @Override // p006b.p021e.p024b.C0956d.AbstractC0957a
    /* renamed from: a */
    public void mo22403a(C0965i c0965i) {
        int i = c0965i.f5074f;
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
        this.f5024e.mo22380i(c0965i, f);
    }

    @Override // p006b.p021e.p024b.C0956d.AbstractC0957a
    /* renamed from: b */
    public C0965i mo22402b(C0956d c0956d, boolean[] zArr) {
        return m22445w(zArr, null);
    }

    @Override // p006b.p021e.p024b.C0956d.AbstractC0957a
    /* renamed from: c */
    public void mo22411c(C0956d.AbstractC0957a abstractC0957a) {
        if (abstractC0957a instanceof C0953b) {
            C0953b c0953b = (C0953b) abstractC0957a;
            this.f5020a = null;
            this.f5024e.clear();
            for (int i = 0; i < c0953b.f5024e.mo22388a(); i++) {
                this.f5024e.mo22384e(c0953b.f5024e.mo22387b(i), c0953b.f5024e.mo22385d(i), true);
            }
        }
    }

    @Override // p006b.p021e.p024b.C0956d.AbstractC0957a
    public void clear() {
        this.f5024e.clear();
        this.f5020a = null;
        this.f5021b = 0.0f;
    }

    /* renamed from: d */
    public C0953b m22464d(C0956d c0956d, int i) {
        this.f5024e.mo22380i(c0956d.m22423o(i, "ep"), 1.0f);
        this.f5024e.mo22380i(c0956d.m22423o(i, "em"), -1.0f);
        return this;
    }

    /* renamed from: e */
    public C0953b m22463e(C0965i c0965i, int i) {
        this.f5024e.mo22380i(c0965i, i);
        return this;
    }

    /* renamed from: f */
    public boolean m22462f(C0956d c0956d) {
        boolean z;
        C0965i m22461g = m22461g(c0956d);
        if (m22461g == null) {
            z = true;
        } else {
            m22444x(m22461g);
            z = false;
        }
        if (this.f5024e.mo22388a() == 0) {
            this.f5025f = true;
        }
        return z;
    }

    /* renamed from: g */
    C0965i m22461g(C0956d c0956d) {
        int mo22388a = this.f5024e.mo22388a();
        C0965i c0965i = null;
        C0965i c0965i2 = null;
        boolean z = false;
        boolean z2 = false;
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i = 0; i < mo22388a; i++) {
            float mo22385d = this.f5024e.mo22385d(i);
            C0965i mo22387b = this.f5024e.mo22387b(i);
            if (mo22387b.f5079k == C0965i.EnumC0966a.UNRESTRICTED) {
                if (c0965i == null || f > mo22385d) {
                    z = m22447u(mo22387b, c0956d);
                    f = mo22385d;
                    c0965i = mo22387b;
                } else if (!z && m22447u(mo22387b, c0956d)) {
                    f = mo22385d;
                    c0965i = mo22387b;
                    z = true;
                }
            } else if (c0965i == null && mo22385d < 0.0f) {
                if (c0965i2 == null || f2 > mo22385d) {
                    z2 = m22447u(mo22387b, c0956d);
                    f2 = mo22385d;
                    c0965i2 = mo22387b;
                } else if (!z2 && m22447u(mo22387b, c0956d)) {
                    f2 = mo22385d;
                    c0965i2 = mo22387b;
                    z2 = true;
                }
            }
        }
        return c0965i != null ? c0965i : c0965i2;
    }

    @Override // p006b.p021e.p024b.C0956d.AbstractC0957a
    public C0965i getKey() {
        return this.f5020a;
    }

    /* renamed from: h */
    public C0953b m22460h(C0965i c0965i, C0965i c0965i2, int i, float f, C0965i c0965i3, C0965i c0965i4, int i2) {
        float f2;
        int i3;
        if (c0965i2 == c0965i3) {
            this.f5024e.mo22380i(c0965i, 1.0f);
            this.f5024e.mo22380i(c0965i4, 1.0f);
            this.f5024e.mo22380i(c0965i2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f5024e.mo22380i(c0965i, 1.0f);
            this.f5024e.mo22380i(c0965i2, -1.0f);
            this.f5024e.mo22380i(c0965i3, -1.0f);
            this.f5024e.mo22380i(c0965i4, 1.0f);
            if (i > 0 || i2 > 0) {
                i3 = (-i) + i2;
                f2 = i3;
            }
            return this;
        } else if (f <= 0.0f) {
            this.f5024e.mo22380i(c0965i, -1.0f);
            this.f5024e.mo22380i(c0965i2, 1.0f);
            f2 = i;
        } else if (f < 1.0f) {
            float f3 = 1.0f - f;
            this.f5024e.mo22380i(c0965i, f3 * 1.0f);
            this.f5024e.mo22380i(c0965i2, f3 * (-1.0f));
            this.f5024e.mo22380i(c0965i3, (-1.0f) * f);
            this.f5024e.mo22380i(c0965i4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                f2 = ((-i) * f3) + (i2 * f);
            }
            return this;
        } else {
            this.f5024e.mo22380i(c0965i4, -1.0f);
            this.f5024e.mo22380i(c0965i3, 1.0f);
            i3 = -i2;
            f2 = i3;
        }
        this.f5021b = f2;
        return this;
    }

    /* renamed from: i */
    public C0953b m22459i(C0965i c0965i, int i) {
        this.f5020a = c0965i;
        float f = i;
        c0965i.f5075g = f;
        this.f5021b = f;
        this.f5025f = true;
        return this;
    }

    @Override // p006b.p021e.p024b.C0956d.AbstractC0957a
    public boolean isEmpty() {
        return this.f5020a == null && this.f5021b == 0.0f && this.f5024e.mo22388a() == 0;
    }

    /* renamed from: j */
    public C0953b m22458j(C0965i c0965i, C0965i c0965i2, float f) {
        this.f5024e.mo22380i(c0965i, -1.0f);
        this.f5024e.mo22380i(c0965i2, f);
        return this;
    }

    /* renamed from: k */
    public C0953b m22457k(C0965i c0965i, C0965i c0965i2, C0965i c0965i3, C0965i c0965i4, float f) {
        this.f5024e.mo22380i(c0965i, -1.0f);
        this.f5024e.mo22380i(c0965i2, 1.0f);
        this.f5024e.mo22380i(c0965i3, f);
        this.f5024e.mo22380i(c0965i4, -f);
        return this;
    }

    /* renamed from: l */
    public C0953b m22456l(float f, float f2, float f3, C0965i c0965i, C0965i c0965i2, C0965i c0965i3, C0965i c0965i4) {
        this.f5021b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f5024e.mo22380i(c0965i, 1.0f);
            this.f5024e.mo22380i(c0965i2, -1.0f);
            this.f5024e.mo22380i(c0965i4, 1.0f);
            this.f5024e.mo22380i(c0965i3, -1.0f);
        } else if (f == 0.0f) {
            this.f5024e.mo22380i(c0965i, 1.0f);
            this.f5024e.mo22380i(c0965i2, -1.0f);
        } else if (f3 == 0.0f) {
            this.f5024e.mo22380i(c0965i3, 1.0f);
            this.f5024e.mo22380i(c0965i4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f5024e.mo22380i(c0965i, 1.0f);
            this.f5024e.mo22380i(c0965i2, -1.0f);
            this.f5024e.mo22380i(c0965i4, f4);
            this.f5024e.mo22380i(c0965i3, -f4);
        }
        return this;
    }

    /* renamed from: m */
    public C0953b m22455m(C0965i c0965i, int i) {
        AbstractC0954a abstractC0954a;
        float f;
        if (i < 0) {
            this.f5021b = i * (-1);
            abstractC0954a = this.f5024e;
            f = 1.0f;
        } else {
            this.f5021b = i;
            abstractC0954a = this.f5024e;
            f = -1.0f;
        }
        abstractC0954a.mo22380i(c0965i, f);
        return this;
    }

    /* renamed from: n */
    public C0953b m22454n(C0965i c0965i, C0965i c0965i2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f5021b = i;
        }
        if (!z) {
            this.f5024e.mo22380i(c0965i, -1.0f);
            this.f5024e.mo22380i(c0965i2, 1.0f);
        } else {
            this.f5024e.mo22380i(c0965i, 1.0f);
            this.f5024e.mo22380i(c0965i2, -1.0f);
        }
        return this;
    }

    /* renamed from: o */
    public C0953b m22453o(C0965i c0965i, C0965i c0965i2, C0965i c0965i3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f5021b = i;
        }
        if (!z) {
            this.f5024e.mo22380i(c0965i, -1.0f);
            this.f5024e.mo22380i(c0965i2, 1.0f);
            this.f5024e.mo22380i(c0965i3, 1.0f);
        } else {
            this.f5024e.mo22380i(c0965i, 1.0f);
            this.f5024e.mo22380i(c0965i2, -1.0f);
            this.f5024e.mo22380i(c0965i3, -1.0f);
        }
        return this;
    }

    /* renamed from: p */
    public C0953b m22452p(C0965i c0965i, C0965i c0965i2, C0965i c0965i3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f5021b = i;
        }
        if (!z) {
            this.f5024e.mo22380i(c0965i, -1.0f);
            this.f5024e.mo22380i(c0965i2, 1.0f);
            this.f5024e.mo22380i(c0965i3, -1.0f);
        } else {
            this.f5024e.mo22380i(c0965i, 1.0f);
            this.f5024e.mo22380i(c0965i2, -1.0f);
            this.f5024e.mo22380i(c0965i3, 1.0f);
        }
        return this;
    }

    /* renamed from: q */
    public C0953b m22451q(C0965i c0965i, C0965i c0965i2, C0965i c0965i3, C0965i c0965i4, float f) {
        this.f5024e.mo22380i(c0965i3, 0.5f);
        this.f5024e.mo22380i(c0965i4, 0.5f);
        this.f5024e.mo22380i(c0965i, -0.5f);
        this.f5024e.mo22380i(c0965i2, -0.5f);
        this.f5021b = -f;
        return this;
    }

    /* renamed from: r */
    public void m22450r() {
        float f = this.f5021b;
        if (f < 0.0f) {
            this.f5021b = f * (-1.0f);
            this.f5024e.mo22386c();
        }
    }

    /* renamed from: s */
    public boolean m22449s() {
        C0965i c0965i = this.f5020a;
        return c0965i != null && (c0965i.f5079k == C0965i.EnumC0966a.UNRESTRICTED || this.f5021b >= 0.0f);
    }

    /* renamed from: t */
    public boolean m22448t(C0965i c0965i) {
        return this.f5024e.mo22382g(c0965i);
    }

    public String toString() {
        return m22442z();
    }

    /* renamed from: v */
    public C0965i m22446v(C0965i c0965i) {
        return m22445w(null, c0965i);
    }

    /* renamed from: x */
    public void m22444x(C0965i c0965i) {
        C0965i c0965i2 = this.f5020a;
        if (c0965i2 != null) {
            this.f5024e.mo22380i(c0965i2, -1.0f);
            this.f5020a.f5073e = -1;
            this.f5020a = null;
        }
        float mo22379j = this.f5024e.mo22379j(c0965i, true) * (-1.0f);
        this.f5020a = c0965i;
        if (mo22379j == 1.0f) {
            return;
        }
        this.f5021b /= mo22379j;
        this.f5024e.mo22378k(mo22379j);
    }

    /* renamed from: y */
    public void m22443y() {
        this.f5020a = null;
        this.f5024e.clear();
        this.f5021b = 0.0f;
        this.f5025f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    String m22442z() {
        StringBuilder sb;
        boolean z;
        float mo22385d;
        int i;
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        if (this.f5020a == null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append("0");
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f5020a);
        }
        String str2 = sb.toString() + " = ";
        if (this.f5021b != 0.0f) {
            str2 = str2 + this.f5021b;
            z = true;
        } else {
            z = false;
        }
        int mo22388a = this.f5024e.mo22388a();
        for (int i2 = 0; i2 < mo22388a; i2++) {
            C0965i mo22387b = this.f5024e.mo22387b(i2);
            if (mo22387b != null && (this.f5024e.mo22385d(i2)) != 0.0f) {
                String c0965i = mo22387b.toString();
                if (!z) {
                    if (mo22385d < 0.0f) {
                        sb2 = new StringBuilder();
                        sb2.append(str2);
                        str = "- ";
                        sb2.append(str);
                        str2 = sb2.toString();
                        mo22385d *= -1.0f;
                    }
                    if (mo22385d == 1.0f) {
                        sb3 = new StringBuilder();
                    } else {
                        sb3 = new StringBuilder();
                        sb3.append(str2);
                        sb3.append(mo22385d);
                        str2 = " ";
                    }
                    sb3.append(str2);
                    sb3.append(c0965i);
                    str2 = sb3.toString();
                    z = true;
                } else if (i > 0) {
                    str2 = str2 + " + ";
                    if (mo22385d == 1.0f) {
                    }
                    sb3.append(str2);
                    sb3.append(c0965i);
                    str2 = sb3.toString();
                    z = true;
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str2);
                    str = " - ";
                    sb2.append(str);
                    str2 = sb2.toString();
                    mo22385d *= -1.0f;
                    if (mo22385d == 1.0f) {
                    }
                    sb3.append(str2);
                    sb3.append(c0965i);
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
