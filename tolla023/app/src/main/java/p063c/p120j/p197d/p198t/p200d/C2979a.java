package p063c.p120j.p197d.p198t.p200d;

import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.p198t.C2974a;
import p063c.p120j.p197d.p201u.AbstractC2989i;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p201u.p202m.C2993a;
import p063c.p120j.p197d.p201u.p202m.C2994b;
import p063c.p120j.p197d.p201u.p203n.C2995a;
import p063c.p120j.p197d.p201u.p203n.C2997c;
import p063c.p120j.p197d.p201u.p203n.C2999e;

/* renamed from: c.j.d.t.d.a */
/* loaded from: classes.dex */
public final class C2979a {

    /* renamed from: a */
    private static final int[] f12526a = {3808, 476, 2107, 1799};

    /* renamed from: b */
    private final C2982b f12527b;

    /* renamed from: c */
    private boolean f12528c;

    /* renamed from: d */
    private int f12529d;

    /* renamed from: e */
    private int f12530e;

    /* renamed from: f */
    private int f12531f;

    /* renamed from: g */
    private int f12532g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.d.t.d.a$a */
    /* loaded from: classes.dex */
    public static final class C2980a {

        /* renamed from: a */
        private final int f12533a;

        /* renamed from: b */
        private final int f12534b;

        C2980a(int i, int i2) {
            this.f12533a = i;
            this.f12534b = i2;
        }

        /* renamed from: a */
        int m16707a() {
            return this.f12533a;
        }

        /* renamed from: b */
        int m16706b() {
            return this.f12534b;
        }

        /* renamed from: c */
        C2971q m16705c() {
            return new C2971q(m16707a(), m16706b());
        }

        public String toString() {
            return "<" + this.f12533a + ' ' + this.f12534b + '>';
        }
    }

    public C2979a(C2982b c2982b) {
        this.f12527b = c2982b;
    }

    /* renamed from: b */
    private static float m16724b(C2971q c2971q, C2971q c2971q2) {
        return C2993a.m16631a(c2971q.m16742c(), c2971q.m16741d(), c2971q2.m16742c(), c2971q2.m16741d());
    }

    /* renamed from: c */
    private static float m16723c(C2980a c2980a, C2980a c2980a2) {
        return C2993a.m16630b(c2980a.m16707a(), c2980a.m16706b(), c2980a2.m16707a(), c2980a2.m16706b());
    }

    /* renamed from: d */
    private static C2971q[] m16722d(C2971q[] c2971qArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float m16742c = c2971qArr[0].m16742c() - c2971qArr[2].m16742c();
        float m16741d = c2971qArr[0].m16741d() - c2971qArr[2].m16741d();
        float m16742c2 = (c2971qArr[0].m16742c() + c2971qArr[2].m16742c()) / 2.0f;
        float m16741d2 = (c2971qArr[0].m16741d() + c2971qArr[2].m16741d()) / 2.0f;
        float f2 = m16742c * f;
        float f3 = m16741d * f;
        C2971q c2971q = new C2971q(m16742c2 + f2, m16741d2 + f3);
        C2971q c2971q2 = new C2971q(m16742c2 - f2, m16741d2 - f3);
        float m16742c3 = c2971qArr[1].m16742c() - c2971qArr[3].m16742c();
        float m16741d3 = c2971qArr[1].m16741d() - c2971qArr[3].m16741d();
        float m16742c4 = (c2971qArr[1].m16742c() + c2971qArr[3].m16742c()) / 2.0f;
        float m16741d4 = (c2971qArr[1].m16741d() + c2971qArr[3].m16741d()) / 2.0f;
        float f4 = m16742c3 * f;
        float f5 = f * m16741d3;
        return new C2971q[]{c2971q, new C2971q(m16742c4 + f4, m16741d4 + f5), c2971q2, new C2971q(m16742c4 - f4, m16741d4 - f5)};
    }

    /* renamed from: e */
    private void m16721e(C2971q[] c2971qArr) {
        int i;
        long j;
        long j2;
        if (!m16711o(c2971qArr[0]) || !m16711o(c2971qArr[1]) || !m16711o(c2971qArr[2]) || !m16711o(c2971qArr[3])) {
            throw C2964j.m16756a();
        }
        int i2 = this.f12531f * 2;
        int[] iArr = {m16708r(c2971qArr[0], c2971qArr[1], i2), m16708r(c2971qArr[1], c2971qArr[2], i2), m16708r(c2971qArr[2], c2971qArr[3], i2), m16708r(c2971qArr[3], c2971qArr[0], i2)};
        this.f12532g = m16713m(iArr, i2);
        long j3 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = iArr[(this.f12532g + i3) % 4];
            if (this.f12528c) {
                j = j3 << 7;
                j2 = (i4 >> 1) & 127;
            } else {
                j = j3 << 10;
                j2 = ((i4 >> 2) & 992) + ((i4 >> 1) & 31);
            }
            j3 = j + j2;
        }
        int m16718h = m16718h(j3, this.f12528c);
        if (this.f12528c) {
            this.f12529d = (m16718h >> 6) + 1;
            i = m16718h & 63;
        } else {
            this.f12529d = (m16718h >> 11) + 1;
            i = m16718h & 2047;
        }
        this.f12530e = i + 1;
    }

    /* renamed from: f */
    private C2971q[] m16720f(C2980a c2980a) {
        this.f12531f = 1;
        C2980a c2980a2 = c2980a;
        C2980a c2980a3 = c2980a2;
        C2980a c2980a4 = c2980a3;
        C2980a c2980a5 = c2980a4;
        boolean z = true;
        while (this.f12531f < 9) {
            C2980a m16716j = m16716j(c2980a2, z, 1, -1);
            C2980a m16716j2 = m16716j(c2980a3, z, 1, 1);
            C2980a m16716j3 = m16716j(c2980a4, z, -1, 1);
            C2980a m16716j4 = m16716j(c2980a5, z, -1, -1);
            if (this.f12531f > 2) {
                double m16723c = (m16723c(m16716j4, m16716j) * this.f12531f) / (m16723c(c2980a5, c2980a2) * (this.f12531f + 2));
                if (m16723c < 0.75d || m16723c > 1.25d || !m16710p(m16716j, m16716j2, m16716j3, m16716j4)) {
                    break;
                }
            }
            z = !z;
            this.f12531f++;
            c2980a5 = m16716j4;
            c2980a2 = m16716j;
            c2980a3 = m16716j2;
            c2980a4 = m16716j3;
        }
        int i = this.f12531f;
        if (i == 5 || i == 7) {
            this.f12528c = i == 5;
            C2971q[] c2971qArr = {new C2971q(c2980a2.m16707a() + 0.5f, c2980a2.m16706b() - 0.5f), new C2971q(c2980a3.m16707a() + 0.5f, c2980a3.m16706b() + 0.5f), new C2971q(c2980a4.m16707a() - 0.5f, c2980a4.m16706b() + 0.5f), new C2971q(c2980a5.m16707a() - 0.5f, c2980a5.m16706b() - 0.5f)};
            int i2 = this.f12531f;
            return m16722d(c2971qArr, (i2 * 2) - 3, i2 * 2);
        }
        throw C2964j.m16756a();
    }

    /* renamed from: g */
    private int m16719g(C2980a c2980a, C2980a c2980a2) {
        float m16723c = m16723c(c2980a, c2980a2);
        float m16707a = (c2980a2.m16707a() - c2980a.m16707a()) / m16723c;
        float m16706b = (c2980a2.m16706b() - c2980a.m16706b()) / m16723c;
        float m16707a2 = c2980a.m16707a();
        float m16706b2 = c2980a.m16706b();
        boolean m16682d = this.f12527b.m16682d(c2980a.m16707a(), c2980a.m16706b());
        int ceil = (int) Math.ceil(m16723c);
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < ceil; i2++) {
            m16707a2 += m16707a;
            m16706b2 += m16706b;
            if (this.f12527b.m16682d(C2993a.m16629c(m16707a2), C2993a.m16629c(m16706b2)) != m16682d) {
                i++;
            }
        }
        float f = i / m16723c;
        if (f <= 0.1f || f >= 0.9f) {
            if (f <= 0.1f) {
                z = true;
            }
            return z == m16682d ? 1 : -1;
        }
        return 0;
    }

    /* renamed from: h */
    private static int m16718h(long j, boolean z) {
        int i;
        int i2;
        if (z) {
            i = 7;
            i2 = 2;
        } else {
            i = 10;
            i2 = 4;
        }
        int i3 = i - i2;
        int[] iArr = new int[i];
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iArr[i4] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            new C2997c(C2995a.f12582d).m16603a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (C2999e unused) {
            throw C2964j.m16756a();
        }
    }

    /* renamed from: i */
    private int m16717i() {
        if (this.f12528c) {
            return (this.f12529d * 4) + 11;
        }
        int i = this.f12529d;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    /* renamed from: j */
    private C2980a m16716j(C2980a c2980a, boolean z, int i, int i2) {
        int m16707a = c2980a.m16707a() + i;
        int m16706b = c2980a.m16706b();
        while (true) {
            m16706b += i2;
            if (!m16712n(m16707a, m16706b) || this.f12527b.m16682d(m16707a, m16706b) != z) {
                break;
            }
            m16707a += i;
        }
        int i3 = m16707a - i;
        int i4 = m16706b - i2;
        while (m16712n(i3, i4) && this.f12527b.m16682d(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (m16712n(i5, i4) && this.f12527b.m16682d(i5, i4) == z) {
            i4 += i2;
        }
        return new C2980a(i5, i4 - i2);
    }

    /* renamed from: k */
    private C2980a m16715k() {
        C2971q m16705c;
        C2971q c2971q;
        C2971q c2971q2;
        C2971q c2971q3;
        C2971q m16705c2;
        C2971q m16705c3;
        C2971q m16705c4;
        C2971q m16705c5;
        try {
            C2971q[] m16625c = new C2994b(this.f12527b).m16625c();
            c2971q2 = m16625c[0];
            c2971q3 = m16625c[1];
            c2971q = m16625c[2];
            m16705c = m16625c[3];
        } catch (C2964j unused) {
            int m16676j = this.f12527b.m16676j() / 2;
            int m16679g = this.f12527b.m16679g() / 2;
            int i = m16676j + 7;
            int i2 = m16679g - 7;
            C2971q m16705c6 = m16716j(new C2980a(i, i2), false, 1, -1).m16705c();
            int i3 = m16679g + 7;
            C2971q m16705c7 = m16716j(new C2980a(i, i3), false, 1, 1).m16705c();
            int i4 = m16676j - 7;
            C2971q m16705c8 = m16716j(new C2980a(i4, i3), false, -1, 1).m16705c();
            m16705c = m16716j(new C2980a(i4, i2), false, -1, -1).m16705c();
            c2971q = m16705c8;
            c2971q2 = m16705c6;
            c2971q3 = m16705c7;
        }
        int m16629c = C2993a.m16629c((((c2971q2.m16742c() + m16705c.m16742c()) + c2971q3.m16742c()) + c2971q.m16742c()) / 4.0f);
        int m16629c2 = C2993a.m16629c((((c2971q2.m16741d() + m16705c.m16741d()) + c2971q3.m16741d()) + c2971q.m16741d()) / 4.0f);
        try {
            C2971q[] m16625c2 = new C2994b(this.f12527b, 15, m16629c, m16629c2).m16625c();
            m16705c2 = m16625c2[0];
            m16705c3 = m16625c2[1];
            m16705c4 = m16625c2[2];
            m16705c5 = m16625c2[3];
        } catch (C2964j unused2) {
            int i5 = m16629c + 7;
            int i6 = m16629c2 - 7;
            m16705c2 = m16716j(new C2980a(i5, i6), false, 1, -1).m16705c();
            int i7 = m16629c2 + 7;
            m16705c3 = m16716j(new C2980a(i5, i7), false, 1, 1).m16705c();
            int i8 = m16629c - 7;
            m16705c4 = m16716j(new C2980a(i8, i7), false, -1, 1).m16705c();
            m16705c5 = m16716j(new C2980a(i8, i6), false, -1, -1).m16705c();
        }
        return new C2980a(C2993a.m16629c((((m16705c2.m16742c() + m16705c5.m16742c()) + m16705c3.m16742c()) + m16705c4.m16742c()) / 4.0f), C2993a.m16629c((((m16705c2.m16741d() + m16705c5.m16741d()) + m16705c3.m16741d()) + m16705c4.m16741d()) / 4.0f));
    }

    /* renamed from: l */
    private C2971q[] m16714l(C2971q[] c2971qArr) {
        return m16722d(c2971qArr, this.f12531f * 2, m16717i());
    }

    /* renamed from: m */
    private static int m16713m(int[] iArr, int i) {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(f12526a[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw C2964j.m16756a();
    }

    /* renamed from: n */
    private boolean m16712n(int i, int i2) {
        return i >= 0 && i < this.f12527b.m16676j() && i2 > 0 && i2 < this.f12527b.m16679g();
    }

    /* renamed from: o */
    private boolean m16711o(C2971q c2971q) {
        return m16712n(C2993a.m16629c(c2971q.m16742c()), C2993a.m16629c(c2971q.m16741d()));
    }

    /* renamed from: p */
    private boolean m16710p(C2980a c2980a, C2980a c2980a2, C2980a c2980a3, C2980a c2980a4) {
        C2980a c2980a5 = new C2980a(c2980a.m16707a() - 3, c2980a.m16706b() + 3);
        C2980a c2980a6 = new C2980a(c2980a2.m16707a() - 3, c2980a2.m16706b() - 3);
        C2980a c2980a7 = new C2980a(c2980a3.m16707a() + 3, c2980a3.m16706b() - 3);
        C2980a c2980a8 = new C2980a(c2980a4.m16707a() + 3, c2980a4.m16706b() + 3);
        int m16719g = m16719g(c2980a8, c2980a5);
        return m16719g != 0 && m16719g(c2980a5, c2980a6) == m16719g && m16719g(c2980a6, c2980a7) == m16719g && m16719g(c2980a7, c2980a8) == m16719g;
    }

    /* renamed from: q */
    private C2982b m16709q(C2982b c2982b, C2971q c2971q, C2971q c2971q2, C2971q c2971q3, C2971q c2971q4) {
        AbstractC2989i m16647b = AbstractC2989i.m16647b();
        int m16717i = m16717i();
        float f = m16717i / 2.0f;
        int i = this.f12531f;
        float f2 = f - i;
        float f3 = f + i;
        return m16647b.mo16646c(c2982b, m16717i, m16717i, f2, f2, f3, f2, f3, f3, f2, f3, c2971q.m16742c(), c2971q.m16741d(), c2971q2.m16742c(), c2971q2.m16741d(), c2971q3.m16742c(), c2971q3.m16741d(), c2971q4.m16742c(), c2971q4.m16741d());
    }

    /* renamed from: r */
    private int m16708r(C2971q c2971q, C2971q c2971q2, int i) {
        float m16724b = m16724b(c2971q, c2971q2);
        float f = m16724b / i;
        float m16742c = c2971q.m16742c();
        float m16741d = c2971q.m16741d();
        float m16742c2 = ((c2971q2.m16742c() - c2971q.m16742c()) * f) / m16724b;
        float m16741d2 = (f * (c2971q2.m16741d() - c2971q.m16741d())) / m16724b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.f12527b.m16682d(C2993a.m16629c((f2 * m16742c2) + m16742c), C2993a.m16629c((f2 * m16741d2) + m16741d))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    /* renamed from: a */
    public C2974a m16725a(boolean z) {
        C2971q[] m16720f = m16720f(m16715k());
        if (z) {
            C2971q c2971q = m16720f[0];
            m16720f[0] = m16720f[2];
            m16720f[2] = c2971q;
        }
        m16721e(m16720f);
        C2982b c2982b = this.f12527b;
        int i = this.f12532g;
        return new C2974a(m16709q(c2982b, m16720f[i % 4], m16720f[(i + 1) % 4], m16720f[(i + 2) % 4], m16720f[(i + 3) % 4]), m16714l(m16720f), this.f12528c, this.f12530e, this.f12529d);
    }
}
