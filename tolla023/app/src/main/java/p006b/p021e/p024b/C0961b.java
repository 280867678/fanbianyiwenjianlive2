package p006b.p021e.p024b;

import java.util.ArrayList;
import p006b.p021e.p024b.C0964d;
import p006b.p021e.p024b.C0973i;

/* renamed from: b.e.b.b */
/* loaded from: classes.dex */
public class C0961b implements C0964d.AbstractC0965a {

    /* renamed from: e */
    public AbstractC0962a f5009e;

    /* renamed from: a */
    C0973i f5005a = null;

    /* renamed from: b */
    float f5006b = 0.0f;

    /* renamed from: c */
    boolean f5007c = false;

    /* renamed from: d */
    ArrayList<C0973i> f5008d = new ArrayList<>();

    /* renamed from: f */
    boolean f5010f = false;

    /* renamed from: b.e.b.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0962a {
        /* renamed from: a */
        int mo23433a();

        /* renamed from: b */
        C0973i mo23432b(int i);

        /* renamed from: c */
        void mo23431c();

        void clear();

        /* renamed from: d */
        float mo23430d(int i);

        /* renamed from: e */
        void mo23429e(C0973i c0973i, float f, boolean z);

        /* renamed from: f */
        float mo23428f(C0973i c0973i);

        /* renamed from: g */
        boolean mo23427g(C0973i c0973i);

        /* renamed from: h */
        float mo23426h(C0961b c0961b, boolean z);

        /* renamed from: i */
        void mo23425i(C0973i c0973i, float f);

        /* renamed from: j */
        float mo23424j(C0973i c0973i, boolean z);

        /* renamed from: k */
        void mo23423k(float f);
    }

    public C0961b() {
    }

    public C0961b(C0963c c0963c) {
        this.f5009e = new C0960a(this, c0963c);
    }

    /* renamed from: u */
    private boolean m23492u(C0973i c0973i, C0964d c0964d) {
        return c0973i.f5067n <= 1;
    }

    /* renamed from: w */
    private C0973i m23490w(boolean[] zArr, C0973i c0973i) {
        C0973i.EnumC0974a enumC0974a;
        int mo23433a = this.f5009e.mo23433a();
        C0973i c0973i2 = null;
        float f = 0.0f;
        for (int i = 0; i < mo23433a; i++) {
            float mo23430d = this.f5009e.mo23430d(i);
            if (mo23430d < 0.0f) {
                C0973i mo23432b = this.f5009e.mo23432b(i);
                if ((zArr == null || !zArr[mo23432b.f5057d]) && mo23432b != c0973i && (((enumC0974a = mo23432b.f5064k) == C0973i.EnumC0974a.SLACK || enumC0974a == C0973i.EnumC0974a.ERROR) && mo23430d < f)) {
                    f = mo23430d;
                    c0973i2 = mo23432b;
                }
            }
        }
        return c0973i2;
    }

    /* renamed from: A */
    public void m23512A(C0964d c0964d, C0973i c0973i, boolean z) {
        if (!c0973i.f5061h) {
            return;
        }
        this.f5006b += c0973i.f5060g * this.f5009e.mo23428f(c0973i);
        this.f5009e.mo23424j(c0973i, z);
        if (z) {
            c0973i.m23438c(this);
        }
        if (!C0964d.f5017c || this.f5009e.mo23433a() != 0) {
            return;
        }
        this.f5010f = true;
        c0964d.f5024j = true;
    }

    /* renamed from: B */
    public void mo23452B(C0964d c0964d, C0961b c0961b, boolean z) {
        this.f5006b += c0961b.f5006b * this.f5009e.mo23426h(c0961b, z);
        if (z) {
            c0961b.f5005a.m23438c(this);
        }
        if (!C0964d.f5017c || this.f5005a == null || this.f5009e.mo23433a() != 0) {
            return;
        }
        this.f5010f = true;
        c0964d.f5024j = true;
    }

    /* renamed from: C */
    public void m23511C(C0964d c0964d, C0973i c0973i, boolean z) {
        if (!c0973i.f5068o) {
            return;
        }
        float mo23428f = this.f5009e.mo23428f(c0973i);
        this.f5006b += c0973i.f5070q * mo23428f;
        this.f5009e.mo23424j(c0973i, z);
        if (z) {
            c0973i.m23438c(this);
        }
        this.f5009e.mo23429e(c0964d.f5037w.f5014d[c0973i.f5069p], mo23428f, z);
        if (!C0964d.f5017c || this.f5009e.mo23433a() != 0) {
            return;
        }
        this.f5010f = true;
        c0964d.f5024j = true;
    }

    /* renamed from: D */
    public void m23510D(C0964d c0964d) {
        if (c0964d.f5030p.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int mo23433a = this.f5009e.mo23433a();
            for (int i = 0; i < mo23433a; i++) {
                C0973i mo23432b = this.f5009e.mo23432b(i);
                if (mo23432b.f5058e != -1 || mo23432b.f5061h || mo23432b.f5068o) {
                    this.f5008d.add(mo23432b);
                }
            }
            int size = this.f5008d.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    C0973i c0973i = this.f5008d.get(i2);
                    if (c0973i.f5061h) {
                        m23512A(c0964d, c0973i, true);
                    } else if (c0973i.f5068o) {
                        m23511C(c0964d, c0973i, true);
                    } else {
                        mo23452B(c0964d, c0964d.f5030p[c0973i.f5058e], true);
                    }
                }
                this.f5008d.clear();
            } else {
                z = true;
            }
        }
        if (!C0964d.f5017c || this.f5005a == null || this.f5009e.mo23433a() != 0) {
            return;
        }
        this.f5010f = true;
        c0964d.f5024j = true;
    }

    @Override // p006b.p021e.p024b.C0964d.AbstractC0965a
    /* renamed from: a */
    public void mo23448a(C0973i c0973i) {
        int i = c0973i.f5059f;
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
        this.f5009e.mo23425i(c0973i, f);
    }

    @Override // p006b.p021e.p024b.C0964d.AbstractC0965a
    /* renamed from: b */
    public C0973i mo23447b(C0964d c0964d, boolean[] zArr) {
        return m23490w(zArr, null);
    }

    @Override // p006b.p021e.p024b.C0964d.AbstractC0965a
    /* renamed from: c */
    public void mo23456c(C0964d.AbstractC0965a abstractC0965a) {
        if (abstractC0965a instanceof C0961b) {
            C0961b c0961b = (C0961b) abstractC0965a;
            this.f5005a = null;
            this.f5009e.clear();
            for (int i = 0; i < c0961b.f5009e.mo23433a(); i++) {
                this.f5009e.mo23429e(c0961b.f5009e.mo23432b(i), c0961b.f5009e.mo23430d(i), true);
            }
        }
    }

    @Override // p006b.p021e.p024b.C0964d.AbstractC0965a
    public void clear() {
        this.f5009e.clear();
        this.f5005a = null;
        this.f5006b = 0.0f;
    }

    /* renamed from: d */
    public C0961b m23509d(C0964d c0964d, int i) {
        this.f5009e.mo23425i(c0964d.m23468o(i, "ep"), 1.0f);
        this.f5009e.mo23425i(c0964d.m23468o(i, "em"), -1.0f);
        return this;
    }

    /* renamed from: e */
    public C0961b m23508e(C0973i c0973i, int i) {
        this.f5009e.mo23425i(c0973i, i);
        return this;
    }

    /* renamed from: f */
    public boolean m23507f(C0964d c0964d) {
        boolean z;
        C0973i m23506g = m23506g(c0964d);
        if (m23506g == null) {
            z = true;
        } else {
            m23489x(m23506g);
            z = false;
        }
        if (this.f5009e.mo23433a() == 0) {
            this.f5010f = true;
        }
        return z;
    }

    /* renamed from: g */
    C0973i m23506g(C0964d c0964d) {
        int mo23433a = this.f5009e.mo23433a();
        C0973i c0973i = null;
        C0973i c0973i2 = null;
        boolean z = false;
        boolean z2 = false;
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i = 0; i < mo23433a; i++) {
            float mo23430d = this.f5009e.mo23430d(i);
            C0973i mo23432b = this.f5009e.mo23432b(i);
            if (mo23432b.f5064k == C0973i.EnumC0974a.UNRESTRICTED) {
                if (c0973i == null || f > mo23430d) {
                    z = m23492u(mo23432b, c0964d);
                    f = mo23430d;
                    c0973i = mo23432b;
                } else if (!z && m23492u(mo23432b, c0964d)) {
                    f = mo23430d;
                    c0973i = mo23432b;
                    z = true;
                }
            } else if (c0973i == null && mo23430d < 0.0f) {
                if (c0973i2 == null || f2 > mo23430d) {
                    z2 = m23492u(mo23432b, c0964d);
                    f2 = mo23430d;
                    c0973i2 = mo23432b;
                } else if (!z2 && m23492u(mo23432b, c0964d)) {
                    f2 = mo23430d;
                    c0973i2 = mo23432b;
                    z2 = true;
                }
            }
        }
        return c0973i != null ? c0973i : c0973i2;
    }

    @Override // p006b.p021e.p024b.C0964d.AbstractC0965a
    public C0973i getKey() {
        return this.f5005a;
    }

    /* renamed from: h */
    public C0961b m23505h(C0973i c0973i, C0973i c0973i2, int i, float f, C0973i c0973i3, C0973i c0973i4, int i2) {
        float f2;
        int i3;
        if (c0973i2 == c0973i3) {
            this.f5009e.mo23425i(c0973i, 1.0f);
            this.f5009e.mo23425i(c0973i4, 1.0f);
            this.f5009e.mo23425i(c0973i2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f5009e.mo23425i(c0973i, 1.0f);
            this.f5009e.mo23425i(c0973i2, -1.0f);
            this.f5009e.mo23425i(c0973i3, -1.0f);
            this.f5009e.mo23425i(c0973i4, 1.0f);
            if (i > 0 || i2 > 0) {
                i3 = (-i) + i2;
                f2 = i3;
            }
            return this;
        } else if (f <= 0.0f) {
            this.f5009e.mo23425i(c0973i, -1.0f);
            this.f5009e.mo23425i(c0973i2, 1.0f);
            f2 = i;
        } else if (f < 1.0f) {
            float f3 = 1.0f - f;
            this.f5009e.mo23425i(c0973i, f3 * 1.0f);
            this.f5009e.mo23425i(c0973i2, f3 * (-1.0f));
            this.f5009e.mo23425i(c0973i3, (-1.0f) * f);
            this.f5009e.mo23425i(c0973i4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                f2 = ((-i) * f3) + (i2 * f);
            }
            return this;
        } else {
            this.f5009e.mo23425i(c0973i4, -1.0f);
            this.f5009e.mo23425i(c0973i3, 1.0f);
            i3 = -i2;
            f2 = i3;
        }
        this.f5006b = f2;
        return this;
    }

    /* renamed from: i */
    public C0961b m23504i(C0973i c0973i, int i) {
        this.f5005a = c0973i;
        float f = i;
        c0973i.f5060g = f;
        this.f5006b = f;
        this.f5010f = true;
        return this;
    }

    @Override // p006b.p021e.p024b.C0964d.AbstractC0965a
    public boolean isEmpty() {
        return this.f5005a == null && this.f5006b == 0.0f && this.f5009e.mo23433a() == 0;
    }

    /* renamed from: j */
    public C0961b m23503j(C0973i c0973i, C0973i c0973i2, float f) {
        this.f5009e.mo23425i(c0973i, -1.0f);
        this.f5009e.mo23425i(c0973i2, f);
        return this;
    }

    /* renamed from: k */
    public C0961b m23502k(C0973i c0973i, C0973i c0973i2, C0973i c0973i3, C0973i c0973i4, float f) {
        this.f5009e.mo23425i(c0973i, -1.0f);
        this.f5009e.mo23425i(c0973i2, 1.0f);
        this.f5009e.mo23425i(c0973i3, f);
        this.f5009e.mo23425i(c0973i4, -f);
        return this;
    }

    /* renamed from: l */
    public C0961b m23501l(float f, float f2, float f3, C0973i c0973i, C0973i c0973i2, C0973i c0973i3, C0973i c0973i4) {
        this.f5006b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f5009e.mo23425i(c0973i, 1.0f);
            this.f5009e.mo23425i(c0973i2, -1.0f);
            this.f5009e.mo23425i(c0973i4, 1.0f);
            this.f5009e.mo23425i(c0973i3, -1.0f);
        } else if (f == 0.0f) {
            this.f5009e.mo23425i(c0973i, 1.0f);
            this.f5009e.mo23425i(c0973i2, -1.0f);
        } else if (f3 == 0.0f) {
            this.f5009e.mo23425i(c0973i3, 1.0f);
            this.f5009e.mo23425i(c0973i4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f5009e.mo23425i(c0973i, 1.0f);
            this.f5009e.mo23425i(c0973i2, -1.0f);
            this.f5009e.mo23425i(c0973i4, f4);
            this.f5009e.mo23425i(c0973i3, -f4);
        }
        return this;
    }

    /* renamed from: m */
    public C0961b m23500m(C0973i c0973i, int i) {
        AbstractC0962a abstractC0962a;
        float f;
        if (i < 0) {
            this.f5006b = i * (-1);
            abstractC0962a = this.f5009e;
            f = 1.0f;
        } else {
            this.f5006b = i;
            abstractC0962a = this.f5009e;
            f = -1.0f;
        }
        abstractC0962a.mo23425i(c0973i, f);
        return this;
    }

    /* renamed from: n */
    public C0961b m23499n(C0973i c0973i, C0973i c0973i2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f5006b = i;
        }
        if (!z) {
            this.f5009e.mo23425i(c0973i, -1.0f);
            this.f5009e.mo23425i(c0973i2, 1.0f);
        } else {
            this.f5009e.mo23425i(c0973i, 1.0f);
            this.f5009e.mo23425i(c0973i2, -1.0f);
        }
        return this;
    }

    /* renamed from: o */
    public C0961b m23498o(C0973i c0973i, C0973i c0973i2, C0973i c0973i3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f5006b = i;
        }
        if (!z) {
            this.f5009e.mo23425i(c0973i, -1.0f);
            this.f5009e.mo23425i(c0973i2, 1.0f);
            this.f5009e.mo23425i(c0973i3, 1.0f);
        } else {
            this.f5009e.mo23425i(c0973i, 1.0f);
            this.f5009e.mo23425i(c0973i2, -1.0f);
            this.f5009e.mo23425i(c0973i3, -1.0f);
        }
        return this;
    }

    /* renamed from: p */
    public C0961b m23497p(C0973i c0973i, C0973i c0973i2, C0973i c0973i3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f5006b = i;
        }
        if (!z) {
            this.f5009e.mo23425i(c0973i, -1.0f);
            this.f5009e.mo23425i(c0973i2, 1.0f);
            this.f5009e.mo23425i(c0973i3, -1.0f);
        } else {
            this.f5009e.mo23425i(c0973i, 1.0f);
            this.f5009e.mo23425i(c0973i2, -1.0f);
            this.f5009e.mo23425i(c0973i3, 1.0f);
        }
        return this;
    }

    /* renamed from: q */
    public C0961b m23496q(C0973i c0973i, C0973i c0973i2, C0973i c0973i3, C0973i c0973i4, float f) {
        this.f5009e.mo23425i(c0973i3, 0.5f);
        this.f5009e.mo23425i(c0973i4, 0.5f);
        this.f5009e.mo23425i(c0973i, -0.5f);
        this.f5009e.mo23425i(c0973i2, -0.5f);
        this.f5006b = -f;
        return this;
    }

    /* renamed from: r */
    public void m23495r() {
        float f = this.f5006b;
        if (f < 0.0f) {
            this.f5006b = f * (-1.0f);
            this.f5009e.mo23431c();
        }
    }

    /* renamed from: s */
    public boolean m23494s() {
        C0973i c0973i = this.f5005a;
        return c0973i != null && (c0973i.f5064k == C0973i.EnumC0974a.UNRESTRICTED || this.f5006b >= 0.0f);
    }

    /* renamed from: t */
    public boolean m23493t(C0973i c0973i) {
        return this.f5009e.mo23427g(c0973i);
    }

    public String toString() {
        return m23487z();
    }

    /* renamed from: v */
    public C0973i m23491v(C0973i c0973i) {
        return m23490w(null, c0973i);
    }

    /* renamed from: x */
    public void m23489x(C0973i c0973i) {
        C0973i c0973i2 = this.f5005a;
        if (c0973i2 != null) {
            this.f5009e.mo23425i(c0973i2, -1.0f);
            this.f5005a.f5058e = -1;
            this.f5005a = null;
        }
        float mo23424j = this.f5009e.mo23424j(c0973i, true) * (-1.0f);
        this.f5005a = c0973i;
        if (mo23424j == 1.0f) {
            return;
        }
        this.f5006b /= mo23424j;
        this.f5009e.mo23423k(mo23424j);
    }

    /* renamed from: y */
    public void m23488y() {
        this.f5005a = null;
        this.f5009e.clear();
        this.f5006b = 0.0f;
        this.f5010f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    String m23487z() {
        StringBuilder sb;
        boolean z;
        float mo23430d;
        int i;
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        if (this.f5005a == null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append("0");
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f5005a);
        }
        String str2 = sb.toString() + " = ";
        if (this.f5006b != 0.0f) {
            str2 = str2 + this.f5006b;
            z = true;
        } else {
            z = false;
        }
        int mo23433a = this.f5009e.mo23433a();
        for (int i2 = 0; i2 < mo23433a; i2++) {
            C0973i mo23432b = this.f5009e.mo23432b(i2);
            if (mo23432b != null && (this.f5009e.mo23430d(i2)) != 0.0f) {
                String c0973i = mo23432b.toString();
                if (!z) {
                    if (mo23430d < 0.0f) {
                        sb2 = new StringBuilder();
                        sb2.append(str2);
                        str = "- ";
                        sb2.append(str);
                        str2 = sb2.toString();
                        mo23430d *= -1.0f;
                    }
                    if (mo23430d == 1.0f) {
                        sb3 = new StringBuilder();
                    } else {
                        sb3 = new StringBuilder();
                        sb3.append(str2);
                        sb3.append(mo23430d);
                        str2 = " ";
                    }
                    sb3.append(str2);
                    sb3.append(c0973i);
                    str2 = sb3.toString();
                    z = true;
                } else if (i > 0) {
                    str2 = str2 + " + ";
                    if (mo23430d == 1.0f) {
                    }
                    sb3.append(str2);
                    sb3.append(c0973i);
                    str2 = sb3.toString();
                    z = true;
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str2);
                    str = " - ";
                    sb2.append(str);
                    str2 = sb2.toString();
                    mo23430d *= -1.0f;
                    if (mo23430d == 1.0f) {
                    }
                    sb3.append(str2);
                    sb3.append(c0973i);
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
