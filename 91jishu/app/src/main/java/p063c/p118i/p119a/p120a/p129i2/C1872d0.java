package p063c.p118i.p119a.p120a.p129i2;

import java.util.Arrays;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.i2.d0 */
/* loaded from: classes.dex */
public final class C1872d0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.d0$a */
    /* loaded from: classes.dex */
    public static final class C1873a {

        /* renamed from: a */
        public final int f8005a;

        /* renamed from: b */
        public final int f8006b;

        /* renamed from: c */
        public final long[] f8007c;

        /* renamed from: d */
        public final int f8008d;

        /* renamed from: e */
        public final boolean f8009e;

        public C1873a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.f8005a = i;
            this.f8006b = i2;
            this.f8007c = jArr;
            this.f8008d = i3;
            this.f8009e = z;
        }
    }

    /* renamed from: c.i.a.a.i2.d0$b */
    /* loaded from: classes.dex */
    public static final class C1874b {

        /* renamed from: a */
        public final String f8010a;

        /* renamed from: b */
        public final String[] f8011b;

        /* renamed from: c */
        public final int f8012c;

        public C1874b(String str, String[] strArr, int i) {
            this.f8010a = str;
            this.f8011b = strArr;
            this.f8012c = i;
        }
    }

    /* renamed from: c.i.a.a.i2.d0$c */
    /* loaded from: classes.dex */
    public static final class C1875c {

        /* renamed from: a */
        public final boolean f8013a;

        /* renamed from: b */
        public final int f8014b;

        /* renamed from: c */
        public final int f8015c;

        /* renamed from: d */
        public final int f8016d;

        public C1875c(boolean z, int i, int i2, int i3) {
            this.f8013a = z;
            this.f8014b = i;
            this.f8015c = i2;
            this.f8016d = i3;
        }
    }

    /* renamed from: c.i.a.a.i2.d0$d */
    /* loaded from: classes.dex */
    public static final class C1876d {

        /* renamed from: a */
        public final int f8017a;

        /* renamed from: b */
        public final int f8018b;

        /* renamed from: c */
        public final int f8019c;

        /* renamed from: d */
        public final int f8020d;

        /* renamed from: e */
        public final int f8021e;

        /* renamed from: f */
        public final int f8022f;

        /* renamed from: g */
        public final int f8023g;

        /* renamed from: h */
        public final int f8024h;

        /* renamed from: i */
        public final boolean f8025i;

        /* renamed from: j */
        public final byte[] f8026j;

        public C1876d(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, byte[] bArr) {
            this.f8017a = i;
            this.f8018b = i2;
            this.f8019c = i3;
            this.f8020d = i4;
            this.f8021e = i5;
            this.f8022f = i6;
            this.f8023g = i7;
            this.f8024h = i8;
            this.f8025i = z;
            this.f8026j = bArr;
        }
    }

    /* renamed from: a */
    public static int m19537a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* renamed from: b */
    private static long m19536b(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    /* renamed from: c */
    private static C1873a m19535c(C1870c0 c1870c0) {
        if (c1870c0.m19542d(24) != 5653314) {
            int m19544b = c1870c0.m19544b();
            StringBuilder sb = new StringBuilder(66);
            sb.append("expected code book to start with [0x56, 0x43, 0x42] at ");
            sb.append(m19544b);
            throw new C1852h1(sb.toString());
        }
        int m19542d = c1870c0.m19542d(16);
        int m19542d2 = c1870c0.m19542d(24);
        long[] jArr = new long[m19542d2];
        boolean m19543c = c1870c0.m19543c();
        long j = 0;
        if (!m19543c) {
            boolean m19543c2 = c1870c0.m19543c();
            for (int i = 0; i < m19542d2; i++) {
                if (!m19543c2) {
                    jArr[i] = c1870c0.m19542d(5) + 1;
                } else if (c1870c0.m19543c()) {
                    jArr[i] = c1870c0.m19542d(5) + 1;
                } else {
                    jArr[i] = 0;
                }
            }
        } else {
            int m19542d3 = c1870c0.m19542d(5) + 1;
            int i2 = 0;
            while (i2 < m19542d2) {
                int m19542d4 = c1870c0.m19542d(m19537a(m19542d2 - i2));
                for (int i3 = 0; i3 < m19542d4 && i2 < m19542d2; i3++) {
                    jArr[i2] = m19542d3;
                    i2++;
                }
                m19542d3++;
            }
        }
        int m19542d5 = c1870c0.m19542d(4);
        if (m19542d5 > 2) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("lookup type greater than 2 not decodable: ");
            sb2.append(m19542d5);
            throw new C1852h1(sb2.toString());
        }
        if (m19542d5 == 1 || m19542d5 == 2) {
            c1870c0.m19541e(32);
            c1870c0.m19541e(32);
            int m19542d6 = c1870c0.m19542d(4) + 1;
            c1870c0.m19541e(1);
            if (m19542d5 != 1) {
                j = m19542d2 * m19542d;
            } else if (m19542d != 0) {
                j = m19536b(m19542d2, m19542d);
            }
            c1870c0.m19541e((int) (j * m19542d6));
        }
        return new C1873a(m19542d, m19542d2, jArr, m19542d5, m19543c);
    }

    /* renamed from: d */
    private static void m19534d(C1870c0 c1870c0) {
        int m19542d = c1870c0.m19542d(6) + 1;
        for (int i = 0; i < m19542d; i++) {
            int m19542d2 = c1870c0.m19542d(16);
            if (m19542d2 == 0) {
                c1870c0.m19541e(8);
                c1870c0.m19541e(16);
                c1870c0.m19541e(16);
                c1870c0.m19541e(6);
                c1870c0.m19541e(8);
                int m19542d3 = c1870c0.m19542d(4) + 1;
                for (int i2 = 0; i2 < m19542d3; i2++) {
                    c1870c0.m19541e(8);
                }
            } else if (m19542d2 != 1) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("floor type greater than 1 not decodable: ");
                sb.append(m19542d2);
                throw new C1852h1(sb.toString());
            } else {
                int m19542d4 = c1870c0.m19542d(5);
                int i3 = -1;
                int[] iArr = new int[m19542d4];
                for (int i4 = 0; i4 < m19542d4; i4++) {
                    iArr[i4] = c1870c0.m19542d(4);
                    if (iArr[i4] > i3) {
                        i3 = iArr[i4];
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = c1870c0.m19542d(3) + 1;
                    int m19542d5 = c1870c0.m19542d(2);
                    if (m19542d5 > 0) {
                        c1870c0.m19541e(8);
                    }
                    for (int i7 = 0; i7 < (1 << m19542d5); i7++) {
                        c1870c0.m19541e(8);
                    }
                }
                c1870c0.m19541e(2);
                int m19542d6 = c1870c0.m19542d(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < m19542d4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        c1870c0.m19541e(m19542d6);
                        i9++;
                    }
                }
            }
        }
    }

    /* renamed from: e */
    private static void m19533e(int i, C1870c0 c1870c0) {
        int m19542d = c1870c0.m19542d(6) + 1;
        for (int i2 = 0; i2 < m19542d; i2++) {
            int m19542d2 = c1870c0.m19542d(16);
            if (m19542d2 != 0) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("mapping type other than 0 not supported: ");
                sb.append(m19542d2);
                C2485u.m17301c("VorbisUtil", sb.toString());
            } else {
                int m19542d3 = c1870c0.m19543c() ? c1870c0.m19542d(4) + 1 : 1;
                if (c1870c0.m19543c()) {
                    int m19542d4 = c1870c0.m19542d(8) + 1;
                    for (int i3 = 0; i3 < m19542d4; i3++) {
                        int i4 = i - 1;
                        c1870c0.m19541e(m19537a(i4));
                        c1870c0.m19541e(m19537a(i4));
                    }
                }
                if (c1870c0.m19542d(2) != 0) {
                    throw new C1852h1("to reserved bits must be zero after mapping coupling steps");
                }
                if (m19542d3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        c1870c0.m19541e(4);
                    }
                }
                for (int i6 = 0; i6 < m19542d3; i6++) {
                    c1870c0.m19541e(8);
                    c1870c0.m19541e(8);
                    c1870c0.m19541e(8);
                }
            }
        }
    }

    /* renamed from: f */
    private static C1875c[] m19532f(C1870c0 c1870c0) {
        int m19542d = c1870c0.m19542d(6) + 1;
        C1875c[] c1875cArr = new C1875c[m19542d];
        for (int i = 0; i < m19542d; i++) {
            c1875cArr[i] = new C1875c(c1870c0.m19543c(), c1870c0.m19542d(16), c1870c0.m19542d(16), c1870c0.m19542d(8));
        }
        return c1875cArr;
    }

    /* renamed from: g */
    private static void m19531g(C1870c0 c1870c0) {
        int m19542d = c1870c0.m19542d(6) + 1;
        for (int i = 0; i < m19542d; i++) {
            if (c1870c0.m19542d(16) > 2) {
                throw new C1852h1("residueType greater than 2 is not decodable");
            }
            c1870c0.m19541e(24);
            c1870c0.m19541e(24);
            c1870c0.m19541e(24);
            int m19542d2 = c1870c0.m19542d(6) + 1;
            c1870c0.m19541e(8);
            int[] iArr = new int[m19542d2];
            for (int i2 = 0; i2 < m19542d2; i2++) {
                iArr[i2] = ((c1870c0.m19543c() ? c1870c0.m19542d(5) : 0) * 8) + c1870c0.m19542d(3);
            }
            for (int i3 = 0; i3 < m19542d2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        c1870c0.m19541e(8);
                    }
                }
            }
        }
    }

    /* renamed from: h */
    public static C1874b m19530h(C2437b0 c2437b0) {
        return m19529i(c2437b0, true, true);
    }

    /* renamed from: i */
    public static C1874b m19529i(C2437b0 c2437b0, boolean z, boolean z2) {
        if (z) {
            m19526l(3, c2437b0, false);
        }
        String m17624A = c2437b0.m17624A((int) c2437b0.m17588t());
        int length = 11 + m17624A.length();
        long m17588t = c2437b0.m17588t();
        String[] strArr = new String[(int) m17588t];
        int i = length + 4;
        for (int i2 = 0; i2 < m17588t; i2++) {
            strArr[i2] = c2437b0.m17624A((int) c2437b0.m17588t());
            i = i + 4 + strArr[i2].length();
        }
        if (!z2 || (c2437b0.m17621D() & 1) != 0) {
            return new C1874b(m17624A, strArr, i + 1);
        }
        throw new C1852h1("framing bit expected to be set");
    }

    /* renamed from: j */
    public static C1876d m19528j(C2437b0 c2437b0) {
        boolean z = true;
        m19526l(1, c2437b0, false);
        int m17587u = c2437b0.m17587u();
        int m17621D = c2437b0.m17621D();
        int m17587u2 = c2437b0.m17587u();
        int m17591q = c2437b0.m17591q();
        if (m17591q <= 0) {
            m17591q = -1;
        }
        int m17591q2 = c2437b0.m17591q();
        if (m17591q2 <= 0) {
            m17591q2 = -1;
        }
        int m17591q3 = c2437b0.m17591q();
        if (m17591q3 <= 0) {
            m17591q3 = -1;
        }
        int m17621D2 = c2437b0.m17621D();
        int pow = (int) Math.pow(2.0d, m17621D2 & 15);
        int pow2 = (int) Math.pow(2.0d, (m17621D2 & 240) >> 4);
        if ((c2437b0.m17621D() & 1) <= 0) {
            z = false;
        }
        return new C1876d(m17587u, m17621D, m17587u2, m17591q, m17591q2, m17591q3, pow, pow2, z, Arrays.copyOf(c2437b0.m17604d(), c2437b0.m17602f()));
    }

    /* renamed from: k */
    public static C1875c[] m19527k(C2437b0 c2437b0, int i) {
        m19526l(5, c2437b0, false);
        int m17621D = c2437b0.m17621D() + 1;
        C1870c0 c1870c0 = new C1870c0(c2437b0.m17604d());
        c1870c0.m19541e(c2437b0.m17603e() * 8);
        for (int i2 = 0; i2 < m17621D; i2++) {
            m19535c(c1870c0);
        }
        int m19542d = c1870c0.m19542d(6) + 1;
        for (int i3 = 0; i3 < m19542d; i3++) {
            if (c1870c0.m19542d(16) != 0) {
                throw new C1852h1("placeholder of time domain transforms not zeroed out");
            }
        }
        m19534d(c1870c0);
        m19531g(c1870c0);
        m19533e(i, c1870c0);
        C1875c[] m19532f = m19532f(c1870c0);
        if (c1870c0.m19543c()) {
            return m19532f;
        }
        throw new C1852h1("framing bit after modes not set as expected");
    }

    /* renamed from: l */
    public static boolean m19526l(int i, C2437b0 c2437b0, boolean z) {
        if (c2437b0.m17607a() < 7) {
            if (z) {
                return false;
            }
            int m17607a = c2437b0.m17607a();
            StringBuilder sb = new StringBuilder(29);
            sb.append("too short header: ");
            sb.append(m17607a);
            throw new C1852h1(sb.toString());
        } else if (c2437b0.m17621D() != i) {
            if (z) {
                return false;
            }
            String valueOf = String.valueOf(Integer.toHexString(i));
            throw new C1852h1(valueOf.length() != 0 ? "expected header type ".concat(valueOf) : new String("expected header type "));
        } else if (c2437b0.m17621D() == 118 && c2437b0.m17621D() == 111 && c2437b0.m17621D() == 114 && c2437b0.m17621D() == 98 && c2437b0.m17621D() == 105 && c2437b0.m17621D() == 115) {
            return true;
        } else {
            if (!z) {
                throw new C1852h1("expected characters 'vorbis'");
            }
            return false;
        }
    }
}
