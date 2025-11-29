package p063c.p118i.p195d.p196t.p198d;

import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.p196t.C2932a;
import p063c.p118i.p195d.p199u.AbstractC2947i;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p199u.p200m.C2951a;
import p063c.p118i.p195d.p199u.p200m.C2952b;
import p063c.p118i.p195d.p199u.p201n.C2953a;
import p063c.p118i.p195d.p199u.p201n.C2955c;
import p063c.p118i.p195d.p199u.p201n.C2957e;

/* renamed from: c.i.d.t.d.a */
/* loaded from: classes.dex */
public final class C2937a {

    /* renamed from: a */
    private static final int[] f12492a = {3808, 476, 2107, 1799};

    /* renamed from: b */
    private final C2940b f12493b;

    /* renamed from: c */
    private boolean f12494c;

    /* renamed from: d */
    private int f12495d;

    /* renamed from: e */
    private int f12496e;

    /* renamed from: f */
    private int f12497f;

    /* renamed from: g */
    private int f12498g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.d.t.d.a$a */
    /* loaded from: classes.dex */
    public static final class C2938a {

        /* renamed from: a */
        private final int f12499a;

        /* renamed from: b */
        private final int f12500b;

        C2938a(int i, int i2) {
            this.f12499a = i;
            this.f12500b = i2;
        }

        /* renamed from: a */
        int mo10161a() {
            return this.f12499a;
        }

        /* renamed from: b */
        int mo10162b() {
            return this.f12500b;
        }

        /* renamed from: c */
        C2929q mo10163c() {
            return new C2929q(mo10161a(), mo10162b());
        }

        public String toString() {
            return "<" + this.f12499a + ' ' + this.f12500b + '>';
        }
    }

    public C2937a(C2940b c2940b) {
        this.f12493b = c2940b;
    }

    /* renamed from: b */
    private static float m13998b(C2929q c2929q, C2929q c2929q2) {
        return C2951a.m14096a(c2929q.mo10150c(), c2929q.mo10151d(), c2929q2.mo10150c(), c2929q2.mo10151d());
    }

    /* renamed from: c */
    private static float m13999c(C2938a c2938a, C2938a c2938a2) {
        return C2951a.m14097b(c2938a.mo10161a(), c2938a.mo10162b(), c2938a2.mo10161a(), c2938a2.mo10162b());
    }

    /* renamed from: d */
    private static C2929q[] m14000d(C2929q[] c2929qArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float mo10150c = c2929qArr[0].mo10150c() - c2929qArr[2].mo10150c();
        float mo10151d = c2929qArr[0].mo10151d() - c2929qArr[2].mo10151d();
        float mo10150c2 = (c2929qArr[0].mo10150c() + c2929qArr[2].mo10150c()) / 2.0f;
        float mo10151d2 = (c2929qArr[0].mo10151d() + c2929qArr[2].mo10151d()) / 2.0f;
        float f2 = mo10150c * f;
        float f3 = mo10151d * f;
        C2929q c2929q = new C2929q(mo10150c2 + f2, mo10151d2 + f3);
        C2929q c2929q2 = new C2929q(mo10150c2 - f2, mo10151d2 - f3);
        float mo10150c3 = c2929qArr[1].mo10150c() - c2929qArr[3].mo10150c();
        float mo10151d3 = c2929qArr[1].mo10151d() - c2929qArr[3].mo10151d();
        float mo10150c4 = (c2929qArr[1].mo10150c() + c2929qArr[3].mo10150c()) / 2.0f;
        float mo10151d4 = (c2929qArr[1].mo10151d() + c2929qArr[3].mo10151d()) / 2.0f;
        float f4 = mo10150c3 * f;
        float f5 = f * mo10151d3;
        return new C2929q[]{c2929q, new C2929q(mo10150c4 + f4, mo10151d4 + f5), c2929q2, new C2929q(mo10150c4 - f4, mo10151d4 - f5)};
    }

    /* renamed from: e */
    private void m14001e(C2929q[] c2929qArr) {
        int i;
        long j;
        long j2;
        if (!m14011o(c2929qArr[0]) || !m14011o(c2929qArr[1]) || !m14011o(c2929qArr[2]) || !m14011o(c2929qArr[3])) {
            throw C2922j.m13963a();
        }
        int i2 = this.f12497f * 2;
        int[] iArr = {m14014r(c2929qArr[0], c2929qArr[1], i2), m14014r(c2929qArr[1], c2929qArr[2], i2), m14014r(c2929qArr[2], c2929qArr[3], i2), m14014r(c2929qArr[3], c2929qArr[0], i2)};
        this.f12498g = m14009m(iArr, i2);
        long j3 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = iArr[(this.f12498g + i3) % 4];
            if (this.f12494c) {
                j = j3 << 7;
                j2 = (i4 >> 1) & 127;
            } else {
                j = j3 << 10;
                j2 = ((i4 >> 2) & 992) + ((i4 >> 1) & 31);
            }
            j3 = j + j2;
        }
        int m14004h = m14004h(j3, this.f12494c);
        if (this.f12494c) {
            this.f12495d = (m14004h >> 6) + 1;
            i = m14004h & 63;
        } else {
            this.f12495d = (m14004h >> 11) + 1;
            i = m14004h & 2047;
        }
        this.f12496e = i + 1;
    }

    /* renamed from: f */
    private C2929q[] m14002f(C2938a c2938a) {
        this.f12497f = 1;
        C2938a c2938a2 = c2938a;
        C2938a c2938a3 = c2938a2;
        C2938a c2938a4 = c2938a3;
        C2938a c2938a5 = c2938a4;
        boolean z = true;
        while (this.f12497f < 9) {
            C2938a m14006j = m14006j(c2938a2, z, 1, -1);
            C2938a m14006j2 = m14006j(c2938a3, z, 1, 1);
            C2938a m14006j3 = m14006j(c2938a4, z, -1, 1);
            C2938a m14006j4 = m14006j(c2938a5, z, -1, -1);
            if (this.f12497f > 2) {
                double m13999c = (m13999c(m14006j4, m14006j) * this.f12497f) / (m13999c(c2938a5, c2938a2) * (this.f12497f + 2));
                if (m13999c < 0.75d || m13999c > 1.25d || !m14012p(m14006j, m14006j2, m14006j3, m14006j4)) {
                    break;
                }
            }
            z = !z;
            this.f12497f++;
            c2938a5 = m14006j4;
            c2938a2 = m14006j;
            c2938a3 = m14006j2;
            c2938a4 = m14006j3;
        }
        int i = this.f12497f;
        if (i == 5 || i == 7) {
            this.f12494c = i == 5;
            C2929q[] c2929qArr = {new C2929q(c2938a2.mo10161a() + 0.5f, c2938a2.mo10162b() - 0.5f), new C2929q(c2938a3.mo10161a() + 0.5f, c2938a3.mo10162b() + 0.5f), new C2929q(c2938a4.mo10161a() - 0.5f, c2938a4.mo10162b() + 0.5f), new C2929q(c2938a5.mo10161a() - 0.5f, c2938a5.mo10162b() - 0.5f)};
            int i2 = this.f12497f;
            return m14000d(c2929qArr, (i2 * 2) - 3, i2 * 2);
        }
        throw C2922j.m13963a();
    }

    /* renamed from: g */
    private int m14003g(C2938a c2938a, C2938a c2938a2) {
        float m13999c = m13999c(c2938a, c2938a2);
        float mo10161a = (c2938a2.mo10161a() - c2938a.mo10161a()) / m13999c;
        float mo10162b = (c2938a2.mo10162b() - c2938a.mo10162b()) / m13999c;
        float mo10161a2 = c2938a.mo10161a();
        float mo10162b2 = c2938a.mo10162b();
        boolean mo10189d = this.f12493b.mo10189d(c2938a.mo10161a(), c2938a.mo10162b());
        int ceil = (int) Math.ceil(m13999c);
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < ceil; i2++) {
            mo10161a2 += mo10161a;
            mo10162b2 += mo10162b;
            if (this.f12493b.mo10189d(C2951a.m14098c(mo10161a2), C2951a.m14098c(mo10162b2)) != mo10189d) {
                i++;
            }
        }
        float f = i / m13999c;
        if (f <= 0.1f || f >= 0.9f) {
            if (f <= 0.1f) {
                z = true;
            }
            return z == mo10189d ? 1 : -1;
        }
        return 0;
    }

    /* renamed from: h */
    private static int m14004h(long j, boolean z) {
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
            new C2955c(C2953a.f12548d).mo10251a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (C2957e unused) {
            throw C2922j.m13963a();
        }
    }

    /* renamed from: i */
    private int m14005i() {
        if (this.f12494c) {
            return (this.f12495d * 4) + 11;
        }
        int i = this.f12495d;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    /* renamed from: j */
    private C2938a m14006j(C2938a c2938a, boolean z, int i, int i2) {
        int mo10161a = c2938a.mo10161a() + i;
        int mo10162b = c2938a.mo10162b();
        while (true) {
            mo10162b += i2;
            if (!m14010n(mo10161a, mo10162b) || this.f12493b.mo10189d(mo10161a, mo10162b) != z) {
                break;
            }
            mo10161a += i;
        }
        int i3 = mo10161a - i;
        int i4 = mo10162b - i2;
        while (m14010n(i3, i4) && this.f12493b.mo10189d(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (m14010n(i5, i4) && this.f12493b.mo10189d(i5, i4) == z) {
            i4 += i2;
        }
        return new C2938a(i5, i4 - i2);
    }

    /* renamed from: k */
    private C2938a m14007k() {
        C2929q mo10163c;
        C2929q c2929q;
        C2929q c2929q2;
        C2929q c2929q3;
        C2929q mo10163c2;
        C2929q mo10163c3;
        C2929q mo10163c4;
        C2929q mo10163c5;
        try {
            C2929q[] mo10229c = new C2952b(this.f12493b).mo10229c();
            c2929q2 = mo10229c[0];
            c2929q3 = mo10229c[1];
            c2929q = mo10229c[2];
            mo10163c = mo10229c[3];
        } catch (C2922j unused) {
            int mo10197j = this.f12493b.mo10197j() / 2;
            int mo10193g = this.f12493b.mo10193g() / 2;
            int i = mo10197j + 7;
            int i2 = mo10193g - 7;
            C2929q mo10163c6 = m14006j(new C2938a(i, i2), false, 1, -1).mo10163c();
            int i3 = mo10193g + 7;
            C2929q mo10163c7 = m14006j(new C2938a(i, i3), false, 1, 1).mo10163c();
            int i4 = mo10197j - 7;
            C2929q mo10163c8 = m14006j(new C2938a(i4, i3), false, -1, 1).mo10163c();
            mo10163c = m14006j(new C2938a(i4, i2), false, -1, -1).mo10163c();
            c2929q = mo10163c8;
            c2929q2 = mo10163c6;
            c2929q3 = mo10163c7;
        }
        int m14098c = C2951a.m14098c((((c2929q2.mo10150c() + mo10163c.mo10150c()) + c2929q3.mo10150c()) + c2929q.mo10150c()) / 4.0f);
        int m14098c2 = C2951a.m14098c((((c2929q2.mo10151d() + mo10163c.mo10151d()) + c2929q3.mo10151d()) + c2929q.mo10151d()) / 4.0f);
        try {
            C2929q[] mo10229c2 = new C2952b(this.f12493b, 15, m14098c, m14098c2).mo10229c();
            mo10163c2 = mo10229c2[0];
            mo10163c3 = mo10229c2[1];
            mo10163c4 = mo10229c2[2];
            mo10163c5 = mo10229c2[3];
        } catch (C2922j unused2) {
            int i5 = m14098c + 7;
            int i6 = m14098c2 - 7;
            mo10163c2 = m14006j(new C2938a(i5, i6), false, 1, -1).mo10163c();
            int i7 = m14098c2 + 7;
            mo10163c3 = m14006j(new C2938a(i5, i7), false, 1, 1).mo10163c();
            int i8 = m14098c - 7;
            mo10163c4 = m14006j(new C2938a(i8, i7), false, -1, 1).mo10163c();
            mo10163c5 = m14006j(new C2938a(i8, i6), false, -1, -1).mo10163c();
        }
        return new C2938a(C2951a.m14098c((((mo10163c2.mo10150c() + mo10163c5.mo10150c()) + mo10163c3.mo10150c()) + mo10163c4.mo10150c()) / 4.0f), C2951a.m14098c((((mo10163c2.mo10151d() + mo10163c5.mo10151d()) + mo10163c3.mo10151d()) + mo10163c4.mo10151d()) / 4.0f));
    }

    /* renamed from: l */
    private C2929q[] m14008l(C2929q[] c2929qArr) {
        return m14000d(c2929qArr, this.f12497f * 2, m14005i());
    }

    /* renamed from: m */
    private static int m14009m(int[] iArr, int i) {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(f12492a[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw C2922j.m13963a();
    }

    /* renamed from: n */
    private boolean m14010n(int i, int i2) {
        return i >= 0 && i < this.f12493b.mo10197j() && i2 > 0 && i2 < this.f12493b.mo10193g();
    }

    /* renamed from: o */
    private boolean m14011o(C2929q c2929q) {
        return m14010n(C2951a.m14098c(c2929q.mo10150c()), C2951a.m14098c(c2929q.mo10151d()));
    }

    /* renamed from: p */
    private boolean m14012p(C2938a c2938a, C2938a c2938a2, C2938a c2938a3, C2938a c2938a4) {
        C2938a c2938a5 = new C2938a(c2938a.mo10161a() - 3, c2938a.mo10162b() + 3);
        C2938a c2938a6 = new C2938a(c2938a2.mo10161a() - 3, c2938a2.mo10162b() - 3);
        C2938a c2938a7 = new C2938a(c2938a3.mo10161a() + 3, c2938a3.mo10162b() - 3);
        C2938a c2938a8 = new C2938a(c2938a4.mo10161a() + 3, c2938a4.mo10162b() + 3);
        int m14003g = m14003g(c2938a8, c2938a5);
        return m14003g != 0 && m14003g(c2938a5, c2938a6) == m14003g && m14003g(c2938a6, c2938a7) == m14003g && m14003g(c2938a7, c2938a8) == m14003g;
    }

    /* renamed from: q */
    private C2940b m14013q(C2940b c2940b, C2929q c2929q, C2929q c2929q2, C2929q c2929q3, C2929q c2929q4) {
        AbstractC2947i m14080b = AbstractC2947i.m14080b();
        int m14005i = m14005i();
        float f = m14005i / 2.0f;
        int i = this.f12497f;
        float f2 = f - i;
        float f3 = f + i;
        return m14080b.mo10222c(c2940b, m14005i, m14005i, f2, f2, f3, f2, f3, f3, f2, f3, c2929q.mo10150c(), c2929q.mo10151d(), c2929q2.mo10150c(), c2929q2.mo10151d(), c2929q3.mo10150c(), c2929q3.mo10151d(), c2929q4.mo10150c(), c2929q4.mo10151d());
    }

    /* renamed from: r */
    private int m14014r(C2929q c2929q, C2929q c2929q2, int i) {
        float m13998b = m13998b(c2929q, c2929q2);
        float f = m13998b / i;
        float mo10150c = c2929q.mo10150c();
        float mo10151d = c2929q.mo10151d();
        float mo10150c2 = ((c2929q2.mo10150c() - c2929q.mo10150c()) * f) / m13998b;
        float mo10151d2 = (f * (c2929q2.mo10151d() - c2929q.mo10151d())) / m13998b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.f12493b.mo10189d(C2951a.m14098c((f2 * mo10150c2) + mo10150c), C2951a.m14098c((f2 * mo10151d2) + mo10151d))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    /* renamed from: a */
    public C2932a mo10160a(boolean z) {
        C2929q[] m14002f = m14002f(m14007k());
        if (z) {
            C2929q c2929q = m14002f[0];
            m14002f[0] = m14002f[2];
            m14002f[2] = c2929q;
        }
        m14001e(m14002f);
        C2940b c2940b = this.f12493b;
        int i = this.f12498g;
        return new C2932a(m14013q(c2940b, m14002f[i % 4], m14002f[(i + 1) % 4], m14002f[(i + 2) % 4], m14002f[(i + 3) % 4]), m14008l(m14002f), this.f12494c, this.f12496e, this.f12495d);
    }
}
