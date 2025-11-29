package p063c.p118i.p195d.p196t.p198d;

import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.p196t.C2950a;
import p063c.p118i.p195d.p199u.AbstractC2965i;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p199u.p200m.C2969a;
import p063c.p118i.p195d.p199u.p200m.C2970b;
import p063c.p118i.p195d.p199u.p201n.C2971a;
import p063c.p118i.p195d.p199u.p201n.C2973c;
import p063c.p118i.p195d.p199u.p201n.C2975e;

/* renamed from: c.i.d.t.d.a */
/* loaded from: classes.dex */
public final class C2955a {

    /* renamed from: a */
    private static final int[] f12498a = {3808, 476, 2107, 1799};

    /* renamed from: b */
    private final C2958b f12499b;

    /* renamed from: c */
    private boolean f12500c;

    /* renamed from: d */
    private int f12501d;

    /* renamed from: e */
    private int f12502e;

    /* renamed from: f */
    private int f12503f;

    /* renamed from: g */
    private int f12504g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.d.t.d.a$a */
    /* loaded from: classes.dex */
    public static final class C2956a {

        /* renamed from: a */
        private final int f12505a;

        /* renamed from: b */
        private final int f12506b;

        C2956a(int i, int i2) {
            this.f12505a = i;
            this.f12506b = i2;
        }

        /* renamed from: a */
        int m15700a() {
            return this.f12505a;
        }

        /* renamed from: b */
        int m15699b() {
            return this.f12506b;
        }

        /* renamed from: c */
        C2947q m15698c() {
            return new C2947q(m15700a(), m15699b());
        }

        public String toString() {
            return "<" + this.f12505a + ' ' + this.f12506b + '>';
        }
    }

    public C2955a(C2958b c2958b) {
        this.f12499b = c2958b;
    }

    /* renamed from: b */
    private static float m15717b(C2947q c2947q, C2947q c2947q2) {
        return C2969a.m15624a(c2947q.m15735c(), c2947q.m15734d(), c2947q2.m15735c(), c2947q2.m15734d());
    }

    /* renamed from: c */
    private static float m15716c(C2956a c2956a, C2956a c2956a2) {
        return C2969a.m15623b(c2956a.m15700a(), c2956a.m15699b(), c2956a2.m15700a(), c2956a2.m15699b());
    }

    /* renamed from: d */
    private static C2947q[] m15715d(C2947q[] c2947qArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float m15735c = c2947qArr[0].m15735c() - c2947qArr[2].m15735c();
        float m15734d = c2947qArr[0].m15734d() - c2947qArr[2].m15734d();
        float m15735c2 = (c2947qArr[0].m15735c() + c2947qArr[2].m15735c()) / 2.0f;
        float m15734d2 = (c2947qArr[0].m15734d() + c2947qArr[2].m15734d()) / 2.0f;
        float f2 = m15735c * f;
        float f3 = m15734d * f;
        C2947q c2947q = new C2947q(m15735c2 + f2, m15734d2 + f3);
        C2947q c2947q2 = new C2947q(m15735c2 - f2, m15734d2 - f3);
        float m15735c3 = c2947qArr[1].m15735c() - c2947qArr[3].m15735c();
        float m15734d3 = c2947qArr[1].m15734d() - c2947qArr[3].m15734d();
        float m15735c4 = (c2947qArr[1].m15735c() + c2947qArr[3].m15735c()) / 2.0f;
        float m15734d4 = (c2947qArr[1].m15734d() + c2947qArr[3].m15734d()) / 2.0f;
        float f4 = m15735c3 * f;
        float f5 = f * m15734d3;
        return new C2947q[]{c2947q, new C2947q(m15735c4 + f4, m15734d4 + f5), c2947q2, new C2947q(m15735c4 - f4, m15734d4 - f5)};
    }

    /* renamed from: e */
    private void m15714e(C2947q[] c2947qArr) {
        int i;
        long j;
        long j2;
        if (!m15704o(c2947qArr[0]) || !m15704o(c2947qArr[1]) || !m15704o(c2947qArr[2]) || !m15704o(c2947qArr[3])) {
            throw C2940j.m15749a();
        }
        int i2 = this.f12503f * 2;
        int[] iArr = {m15701r(c2947qArr[0], c2947qArr[1], i2), m15701r(c2947qArr[1], c2947qArr[2], i2), m15701r(c2947qArr[2], c2947qArr[3], i2), m15701r(c2947qArr[3], c2947qArr[0], i2)};
        this.f12504g = m15706m(iArr, i2);
        long j3 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = iArr[(this.f12504g + i3) % 4];
            if (this.f12500c) {
                j = j3 << 7;
                j2 = (i4 >> 1) & 127;
            } else {
                j = j3 << 10;
                j2 = ((i4 >> 2) & 992) + ((i4 >> 1) & 31);
            }
            j3 = j + j2;
        }
        int m15711h = m15711h(j3, this.f12500c);
        if (this.f12500c) {
            this.f12501d = (m15711h >> 6) + 1;
            i = m15711h & 63;
        } else {
            this.f12501d = (m15711h >> 11) + 1;
            i = m15711h & 2047;
        }
        this.f12502e = i + 1;
    }

    /* renamed from: f */
    private C2947q[] m15713f(C2956a c2956a) {
        this.f12503f = 1;
        C2956a c2956a2 = c2956a;
        C2956a c2956a3 = c2956a2;
        C2956a c2956a4 = c2956a3;
        C2956a c2956a5 = c2956a4;
        boolean z = true;
        while (this.f12503f < 9) {
            C2956a m15709j = m15709j(c2956a2, z, 1, -1);
            C2956a m15709j2 = m15709j(c2956a3, z, 1, 1);
            C2956a m15709j3 = m15709j(c2956a4, z, -1, 1);
            C2956a m15709j4 = m15709j(c2956a5, z, -1, -1);
            if (this.f12503f > 2) {
                double m15716c = (m15716c(m15709j4, m15709j) * this.f12503f) / (m15716c(c2956a5, c2956a2) * (this.f12503f + 2));
                if (m15716c < 0.75d || m15716c > 1.25d || !m15703p(m15709j, m15709j2, m15709j3, m15709j4)) {
                    break;
                }
            }
            z = !z;
            this.f12503f++;
            c2956a5 = m15709j4;
            c2956a2 = m15709j;
            c2956a3 = m15709j2;
            c2956a4 = m15709j3;
        }
        int i = this.f12503f;
        if (i == 5 || i == 7) {
            this.f12500c = i == 5;
            C2947q[] c2947qArr = {new C2947q(c2956a2.m15700a() + 0.5f, c2956a2.m15699b() - 0.5f), new C2947q(c2956a3.m15700a() + 0.5f, c2956a3.m15699b() + 0.5f), new C2947q(c2956a4.m15700a() - 0.5f, c2956a4.m15699b() + 0.5f), new C2947q(c2956a5.m15700a() - 0.5f, c2956a5.m15699b() - 0.5f)};
            int i2 = this.f12503f;
            return m15715d(c2947qArr, (i2 * 2) - 3, i2 * 2);
        }
        throw C2940j.m15749a();
    }

    /* renamed from: g */
    private int m15712g(C2956a c2956a, C2956a c2956a2) {
        float m15716c = m15716c(c2956a, c2956a2);
        float m15700a = (c2956a2.m15700a() - c2956a.m15700a()) / m15716c;
        float m15699b = (c2956a2.m15699b() - c2956a.m15699b()) / m15716c;
        float m15700a2 = c2956a.m15700a();
        float m15699b2 = c2956a.m15699b();
        boolean m15675d = this.f12499b.m15675d(c2956a.m15700a(), c2956a.m15699b());
        int ceil = (int) Math.ceil(m15716c);
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < ceil; i2++) {
            m15700a2 += m15700a;
            m15699b2 += m15699b;
            if (this.f12499b.m15675d(C2969a.m15622c(m15700a2), C2969a.m15622c(m15699b2)) != m15675d) {
                i++;
            }
        }
        float f = i / m15716c;
        if (f <= 0.1f || f >= 0.9f) {
            if (f <= 0.1f) {
                z = true;
            }
            return z == m15675d ? 1 : -1;
        }
        return 0;
    }

    /* renamed from: h */
    private static int m15711h(long j, boolean z) {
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
            new C2973c(C2971a.f12554d).m15596a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (C2975e unused) {
            throw C2940j.m15749a();
        }
    }

    /* renamed from: i */
    private int m15710i() {
        if (this.f12500c) {
            return (this.f12501d * 4) + 11;
        }
        int i = this.f12501d;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    /* renamed from: j */
    private C2956a m15709j(C2956a c2956a, boolean z, int i, int i2) {
        int m15700a = c2956a.m15700a() + i;
        int m15699b = c2956a.m15699b();
        while (true) {
            m15699b += i2;
            if (!m15705n(m15700a, m15699b) || this.f12499b.m15675d(m15700a, m15699b) != z) {
                break;
            }
            m15700a += i;
        }
        int i3 = m15700a - i;
        int i4 = m15699b - i2;
        while (m15705n(i3, i4) && this.f12499b.m15675d(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (m15705n(i5, i4) && this.f12499b.m15675d(i5, i4) == z) {
            i4 += i2;
        }
        return new C2956a(i5, i4 - i2);
    }

    /* renamed from: k */
    private C2956a m15708k() {
        C2947q m15698c;
        C2947q c2947q;
        C2947q c2947q2;
        C2947q c2947q3;
        C2947q m15698c2;
        C2947q m15698c3;
        C2947q m15698c4;
        C2947q m15698c5;
        try {
            C2947q[] m15618c = new C2970b(this.f12499b).m15618c();
            c2947q2 = m15618c[0];
            c2947q3 = m15618c[1];
            c2947q = m15618c[2];
            m15698c = m15618c[3];
        } catch (C2940j unused) {
            int m15669j = this.f12499b.m15669j() / 2;
            int m15672g = this.f12499b.m15672g() / 2;
            int i = m15669j + 7;
            int i2 = m15672g - 7;
            C2947q m15698c6 = m15709j(new C2956a(i, i2), false, 1, -1).m15698c();
            int i3 = m15672g + 7;
            C2947q m15698c7 = m15709j(new C2956a(i, i3), false, 1, 1).m15698c();
            int i4 = m15669j - 7;
            C2947q m15698c8 = m15709j(new C2956a(i4, i3), false, -1, 1).m15698c();
            m15698c = m15709j(new C2956a(i4, i2), false, -1, -1).m15698c();
            c2947q = m15698c8;
            c2947q2 = m15698c6;
            c2947q3 = m15698c7;
        }
        int m15622c = C2969a.m15622c((((c2947q2.m15735c() + m15698c.m15735c()) + c2947q3.m15735c()) + c2947q.m15735c()) / 4.0f);
        int m15622c2 = C2969a.m15622c((((c2947q2.m15734d() + m15698c.m15734d()) + c2947q3.m15734d()) + c2947q.m15734d()) / 4.0f);
        try {
            C2947q[] m15618c2 = new C2970b(this.f12499b, 15, m15622c, m15622c2).m15618c();
            m15698c2 = m15618c2[0];
            m15698c3 = m15618c2[1];
            m15698c4 = m15618c2[2];
            m15698c5 = m15618c2[3];
        } catch (C2940j unused2) {
            int i5 = m15622c + 7;
            int i6 = m15622c2 - 7;
            m15698c2 = m15709j(new C2956a(i5, i6), false, 1, -1).m15698c();
            int i7 = m15622c2 + 7;
            m15698c3 = m15709j(new C2956a(i5, i7), false, 1, 1).m15698c();
            int i8 = m15622c - 7;
            m15698c4 = m15709j(new C2956a(i8, i7), false, -1, 1).m15698c();
            m15698c5 = m15709j(new C2956a(i8, i6), false, -1, -1).m15698c();
        }
        return new C2956a(C2969a.m15622c((((m15698c2.m15735c() + m15698c5.m15735c()) + m15698c3.m15735c()) + m15698c4.m15735c()) / 4.0f), C2969a.m15622c((((m15698c2.m15734d() + m15698c5.m15734d()) + m15698c3.m15734d()) + m15698c4.m15734d()) / 4.0f));
    }

    /* renamed from: l */
    private C2947q[] m15707l(C2947q[] c2947qArr) {
        return m15715d(c2947qArr, this.f12503f * 2, m15710i());
    }

    /* renamed from: m */
    private static int m15706m(int[] iArr, int i) {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(f12498a[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw C2940j.m15749a();
    }

    /* renamed from: n */
    private boolean m15705n(int i, int i2) {
        return i >= 0 && i < this.f12499b.m15669j() && i2 > 0 && i2 < this.f12499b.m15672g();
    }

    /* renamed from: o */
    private boolean m15704o(C2947q c2947q) {
        return m15705n(C2969a.m15622c(c2947q.m15735c()), C2969a.m15622c(c2947q.m15734d()));
    }

    /* renamed from: p */
    private boolean m15703p(C2956a c2956a, C2956a c2956a2, C2956a c2956a3, C2956a c2956a4) {
        C2956a c2956a5 = new C2956a(c2956a.m15700a() - 3, c2956a.m15699b() + 3);
        C2956a c2956a6 = new C2956a(c2956a2.m15700a() - 3, c2956a2.m15699b() - 3);
        C2956a c2956a7 = new C2956a(c2956a3.m15700a() + 3, c2956a3.m15699b() - 3);
        C2956a c2956a8 = new C2956a(c2956a4.m15700a() + 3, c2956a4.m15699b() + 3);
        int m15712g = m15712g(c2956a8, c2956a5);
        return m15712g != 0 && m15712g(c2956a5, c2956a6) == m15712g && m15712g(c2956a6, c2956a7) == m15712g && m15712g(c2956a7, c2956a8) == m15712g;
    }

    /* renamed from: q */
    private C2958b m15702q(C2958b c2958b, C2947q c2947q, C2947q c2947q2, C2947q c2947q3, C2947q c2947q4) {
        AbstractC2965i m15640b = AbstractC2965i.m15640b();
        int m15710i = m15710i();
        float f = m15710i / 2.0f;
        int i = this.f12503f;
        float f2 = f - i;
        float f3 = f + i;
        return m15640b.mo15639c(c2958b, m15710i, m15710i, f2, f2, f3, f2, f3, f3, f2, f3, c2947q.m15735c(), c2947q.m15734d(), c2947q2.m15735c(), c2947q2.m15734d(), c2947q3.m15735c(), c2947q3.m15734d(), c2947q4.m15735c(), c2947q4.m15734d());
    }

    /* renamed from: r */
    private int m15701r(C2947q c2947q, C2947q c2947q2, int i) {
        float m15717b = m15717b(c2947q, c2947q2);
        float f = m15717b / i;
        float m15735c = c2947q.m15735c();
        float m15734d = c2947q.m15734d();
        float m15735c2 = ((c2947q2.m15735c() - c2947q.m15735c()) * f) / m15717b;
        float m15734d2 = (f * (c2947q2.m15734d() - c2947q.m15734d())) / m15717b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.f12499b.m15675d(C2969a.m15622c((f2 * m15735c2) + m15735c), C2969a.m15622c((f2 * m15734d2) + m15734d))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    /* renamed from: a */
    public C2950a m15718a(boolean z) {
        C2947q[] m15713f = m15713f(m15708k());
        if (z) {
            C2947q c2947q = m15713f[0];
            m15713f[0] = m15713f[2];
            m15713f[2] = c2947q;
        }
        m15714e(m15713f);
        C2958b c2958b = this.f12499b;
        int i = this.f12504g;
        return new C2950a(m15702q(c2958b, m15713f[i % 4], m15713f[(i + 1) % 4], m15713f[(i + 2) % 4], m15713f[(i + 3) % 4]), m15707l(m15713f), this.f12500c, this.f12502e, this.f12501d);
    }
}
