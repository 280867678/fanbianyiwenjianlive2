package p063c.p120j.p121a.p122a.p131i2;

import java.util.Arrays;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.i2.d0 */
/* loaded from: classes.dex */
public final class C1896d0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.d0$a */
    /* loaded from: classes.dex */
    public static final class C1897a {

        /* renamed from: a */
        public final int f8033a;

        /* renamed from: b */
        public final int f8034b;

        /* renamed from: c */
        public final long[] f8035c;

        /* renamed from: d */
        public final int f8036d;

        /* renamed from: e */
        public final boolean f8037e;

        public C1897a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.f8033a = i;
            this.f8034b = i2;
            this.f8035c = jArr;
            this.f8036d = i3;
            this.f8037e = z;
        }
    }

    /* renamed from: c.j.a.a.i2.d0$b */
    /* loaded from: classes.dex */
    public static final class C1898b {

        /* renamed from: a */
        public final String f8038a;

        /* renamed from: b */
        public final String[] f8039b;

        /* renamed from: c */
        public final int f8040c;

        public C1898b(String str, String[] strArr, int i) {
            this.f8038a = str;
            this.f8039b = strArr;
            this.f8040c = i;
        }
    }

    /* renamed from: c.j.a.a.i2.d0$c */
    /* loaded from: classes.dex */
    public static final class C1899c {

        /* renamed from: a */
        public final boolean f8041a;

        /* renamed from: b */
        public final int f8042b;

        /* renamed from: c */
        public final int f8043c;

        /* renamed from: d */
        public final int f8044d;

        public C1899c(boolean z, int i, int i2, int i3) {
            this.f8041a = z;
            this.f8042b = i;
            this.f8043c = i2;
            this.f8044d = i3;
        }
    }

    /* renamed from: c.j.a.a.i2.d0$d */
    /* loaded from: classes.dex */
    public static final class C1900d {

        /* renamed from: a */
        public final int f8045a;

        /* renamed from: b */
        public final int f8046b;

        /* renamed from: c */
        public final int f8047c;

        /* renamed from: d */
        public final int f8048d;

        /* renamed from: e */
        public final int f8049e;

        /* renamed from: f */
        public final int f8050f;

        /* renamed from: g */
        public final int f8051g;

        /* renamed from: h */
        public final int f8052h;

        /* renamed from: i */
        public final boolean f8053i;

        /* renamed from: j */
        public final byte[] f8054j;

        public C1900d(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, byte[] bArr) {
            this.f8045a = i;
            this.f8046b = i2;
            this.f8047c = i3;
            this.f8048d = i4;
            this.f8049e = i5;
            this.f8050f = i6;
            this.f8051g = i7;
            this.f8052h = i8;
            this.f8053i = z;
            this.f8054j = bArr;
        }
    }

    /* renamed from: a */
    public static int m20544a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* renamed from: b */
    private static long m20543b(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    /* renamed from: c */
    private static C1897a m20542c(C1894c0 c1894c0) {
        if (c1894c0.m20549d(24) != 5653314) {
            int m20551b = c1894c0.m20551b();
            StringBuilder sb = new StringBuilder(66);
            sb.append("expected code book to start with [0x56, 0x43, 0x42] at ");
            sb.append(m20551b);
            throw new C1876h1(sb.toString());
        }
        int m20549d = c1894c0.m20549d(16);
        int m20549d2 = c1894c0.m20549d(24);
        long[] jArr = new long[m20549d2];
        boolean m20550c = c1894c0.m20550c();
        long j = 0;
        if (!m20550c) {
            boolean m20550c2 = c1894c0.m20550c();
            for (int i = 0; i < m20549d2; i++) {
                if (!m20550c2) {
                    jArr[i] = c1894c0.m20549d(5) + 1;
                } else if (c1894c0.m20550c()) {
                    jArr[i] = c1894c0.m20549d(5) + 1;
                } else {
                    jArr[i] = 0;
                }
            }
        } else {
            int m20549d3 = c1894c0.m20549d(5) + 1;
            int i2 = 0;
            while (i2 < m20549d2) {
                int m20549d4 = c1894c0.m20549d(m20544a(m20549d2 - i2));
                for (int i3 = 0; i3 < m20549d4 && i2 < m20549d2; i3++) {
                    jArr[i2] = m20549d3;
                    i2++;
                }
                m20549d3++;
            }
        }
        int m20549d5 = c1894c0.m20549d(4);
        if (m20549d5 > 2) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("lookup type greater than 2 not decodable: ");
            sb2.append(m20549d5);
            throw new C1876h1(sb2.toString());
        }
        if (m20549d5 == 1 || m20549d5 == 2) {
            c1894c0.m20548e(32);
            c1894c0.m20548e(32);
            int m20549d6 = c1894c0.m20549d(4) + 1;
            c1894c0.m20548e(1);
            if (m20549d5 != 1) {
                j = m20549d2 * m20549d;
            } else if (m20549d != 0) {
                j = m20543b(m20549d2, m20549d);
            }
            c1894c0.m20548e((int) (j * m20549d6));
        }
        return new C1897a(m20549d, m20549d2, jArr, m20549d5, m20550c);
    }

    /* renamed from: d */
    private static void m20541d(C1894c0 c1894c0) {
        int m20549d = c1894c0.m20549d(6) + 1;
        for (int i = 0; i < m20549d; i++) {
            int m20549d2 = c1894c0.m20549d(16);
            if (m20549d2 == 0) {
                c1894c0.m20548e(8);
                c1894c0.m20548e(16);
                c1894c0.m20548e(16);
                c1894c0.m20548e(6);
                c1894c0.m20548e(8);
                int m20549d3 = c1894c0.m20549d(4) + 1;
                for (int i2 = 0; i2 < m20549d3; i2++) {
                    c1894c0.m20548e(8);
                }
            } else if (m20549d2 != 1) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("floor type greater than 1 not decodable: ");
                sb.append(m20549d2);
                throw new C1876h1(sb.toString());
            } else {
                int m20549d4 = c1894c0.m20549d(5);
                int i3 = -1;
                int[] iArr = new int[m20549d4];
                for (int i4 = 0; i4 < m20549d4; i4++) {
                    iArr[i4] = c1894c0.m20549d(4);
                    if (iArr[i4] > i3) {
                        i3 = iArr[i4];
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = c1894c0.m20549d(3) + 1;
                    int m20549d5 = c1894c0.m20549d(2);
                    if (m20549d5 > 0) {
                        c1894c0.m20548e(8);
                    }
                    for (int i7 = 0; i7 < (1 << m20549d5); i7++) {
                        c1894c0.m20548e(8);
                    }
                }
                c1894c0.m20548e(2);
                int m20549d6 = c1894c0.m20549d(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < m20549d4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        c1894c0.m20548e(m20549d6);
                        i9++;
                    }
                }
            }
        }
    }

    /* renamed from: e */
    private static void m20540e(int i, C1894c0 c1894c0) {
        int m20549d = c1894c0.m20549d(6) + 1;
        for (int i2 = 0; i2 < m20549d; i2++) {
            int m20549d2 = c1894c0.m20549d(16);
            if (m20549d2 != 0) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("mapping type other than 0 not supported: ");
                sb.append(m20549d2);
                C2509u.m18308c("VorbisUtil", sb.toString());
            } else {
                int m20549d3 = c1894c0.m20550c() ? c1894c0.m20549d(4) + 1 : 1;
                if (c1894c0.m20550c()) {
                    int m20549d4 = c1894c0.m20549d(8) + 1;
                    for (int i3 = 0; i3 < m20549d4; i3++) {
                        int i4 = i - 1;
                        c1894c0.m20548e(m20544a(i4));
                        c1894c0.m20548e(m20544a(i4));
                    }
                }
                if (c1894c0.m20549d(2) != 0) {
                    throw new C1876h1("to reserved bits must be zero after mapping coupling steps");
                }
                if (m20549d3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        c1894c0.m20548e(4);
                    }
                }
                for (int i6 = 0; i6 < m20549d3; i6++) {
                    c1894c0.m20548e(8);
                    c1894c0.m20548e(8);
                    c1894c0.m20548e(8);
                }
            }
        }
    }

    /* renamed from: f */
    private static C1899c[] m20539f(C1894c0 c1894c0) {
        int m20549d = c1894c0.m20549d(6) + 1;
        C1899c[] c1899cArr = new C1899c[m20549d];
        for (int i = 0; i < m20549d; i++) {
            c1899cArr[i] = new C1899c(c1894c0.m20550c(), c1894c0.m20549d(16), c1894c0.m20549d(16), c1894c0.m20549d(8));
        }
        return c1899cArr;
    }

    /* renamed from: g */
    private static void m20538g(C1894c0 c1894c0) {
        int m20549d = c1894c0.m20549d(6) + 1;
        for (int i = 0; i < m20549d; i++) {
            if (c1894c0.m20549d(16) > 2) {
                throw new C1876h1("residueType greater than 2 is not decodable");
            }
            c1894c0.m20548e(24);
            c1894c0.m20548e(24);
            c1894c0.m20548e(24);
            int m20549d2 = c1894c0.m20549d(6) + 1;
            c1894c0.m20548e(8);
            int[] iArr = new int[m20549d2];
            for (int i2 = 0; i2 < m20549d2; i2++) {
                iArr[i2] = ((c1894c0.m20550c() ? c1894c0.m20549d(5) : 0) * 8) + c1894c0.m20549d(3);
            }
            for (int i3 = 0; i3 < m20549d2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        c1894c0.m20548e(8);
                    }
                }
            }
        }
    }

    /* renamed from: h */
    public static C1898b m20537h(C2461b0 c2461b0) {
        return m20536i(c2461b0, true, true);
    }

    /* renamed from: i */
    public static C1898b m20536i(C2461b0 c2461b0, boolean z, boolean z2) {
        if (z) {
            m20533l(3, c2461b0, false);
        }
        String m18631A = c2461b0.m18631A((int) c2461b0.m18595t());
        int length = 11 + m18631A.length();
        long m18595t = c2461b0.m18595t();
        String[] strArr = new String[(int) m18595t];
        int i = length + 4;
        for (int i2 = 0; i2 < m18595t; i2++) {
            strArr[i2] = c2461b0.m18631A((int) c2461b0.m18595t());
            i = i + 4 + strArr[i2].length();
        }
        if (!z2 || (c2461b0.m18628D() & 1) != 0) {
            return new C1898b(m18631A, strArr, i + 1);
        }
        throw new C1876h1("framing bit expected to be set");
    }

    /* renamed from: j */
    public static C1900d m20535j(C2461b0 c2461b0) {
        boolean z = true;
        m20533l(1, c2461b0, false);
        int m18594u = c2461b0.m18594u();
        int m18628D = c2461b0.m18628D();
        int m18594u2 = c2461b0.m18594u();
        int m18598q = c2461b0.m18598q();
        if (m18598q <= 0) {
            m18598q = -1;
        }
        int m18598q2 = c2461b0.m18598q();
        if (m18598q2 <= 0) {
            m18598q2 = -1;
        }
        int m18598q3 = c2461b0.m18598q();
        if (m18598q3 <= 0) {
            m18598q3 = -1;
        }
        int m18628D2 = c2461b0.m18628D();
        int pow = (int) Math.pow(2.0d, m18628D2 & 15);
        int pow2 = (int) Math.pow(2.0d, (m18628D2 & 240) >> 4);
        if ((c2461b0.m18628D() & 1) <= 0) {
            z = false;
        }
        return new C1900d(m18594u, m18628D, m18594u2, m18598q, m18598q2, m18598q3, pow, pow2, z, Arrays.copyOf(c2461b0.m18611d(), c2461b0.m18609f()));
    }

    /* renamed from: k */
    public static C1899c[] m20534k(C2461b0 c2461b0, int i) {
        m20533l(5, c2461b0, false);
        int m18628D = c2461b0.m18628D() + 1;
        C1894c0 c1894c0 = new C1894c0(c2461b0.m18611d());
        c1894c0.m20548e(c2461b0.m18610e() * 8);
        for (int i2 = 0; i2 < m18628D; i2++) {
            m20542c(c1894c0);
        }
        int m20549d = c1894c0.m20549d(6) + 1;
        for (int i3 = 0; i3 < m20549d; i3++) {
            if (c1894c0.m20549d(16) != 0) {
                throw new C1876h1("placeholder of time domain transforms not zeroed out");
            }
        }
        m20541d(c1894c0);
        m20538g(c1894c0);
        m20540e(i, c1894c0);
        C1899c[] m20539f = m20539f(c1894c0);
        if (c1894c0.m20550c()) {
            return m20539f;
        }
        throw new C1876h1("framing bit after modes not set as expected");
    }

    /* renamed from: l */
    public static boolean m20533l(int i, C2461b0 c2461b0, boolean z) {
        if (c2461b0.m18614a() < 7) {
            if (z) {
                return false;
            }
            int m18614a = c2461b0.m18614a();
            StringBuilder sb = new StringBuilder(29);
            sb.append("too short header: ");
            sb.append(m18614a);
            throw new C1876h1(sb.toString());
        } else if (c2461b0.m18628D() != i) {
            if (z) {
                return false;
            }
            String valueOf = String.valueOf(Integer.toHexString(i));
            throw new C1876h1(valueOf.length() != 0 ? "expected header type ".concat(valueOf) : new String("expected header type "));
        } else if (c2461b0.m18628D() == 118 && c2461b0.m18628D() == 111 && c2461b0.m18628D() == 114 && c2461b0.m18628D() == 98 && c2461b0.m18628D() == 105 && c2461b0.m18628D() == 115) {
            return true;
        } else {
            if (!z) {
                throw new C1876h1("expected characters 'vorbis'");
            }
            return false;
        }
    }
}
