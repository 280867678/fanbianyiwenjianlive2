package p063c.p118i.p119a.p120a.p129i2;

import java.util.Arrays;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.i2.d0 */
/* loaded from: classes.dex */
public final class C1854d0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.d0$a */
    /* loaded from: classes.dex */
    public static final class C1855a {

        /* renamed from: a */
        public final int f7999a;

        /* renamed from: b */
        public final int f8000b;

        /* renamed from: c */
        public final long[] f8001c;

        /* renamed from: d */
        public final int f8002d;

        /* renamed from: e */
        public final boolean f8003e;

        public C1855a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.f7999a = i;
            this.f8000b = i2;
            this.f8001c = jArr;
            this.f8002d = i3;
            this.f8003e = z;
        }
    }

    /* renamed from: c.i.a.a.i2.d0$b */
    /* loaded from: classes.dex */
    public static final class C1856b {

        /* renamed from: a */
        public final String f8004a;

        /* renamed from: b */
        public final String[] f8005b;

        /* renamed from: c */
        public final int f8006c;

        public C1856b(String str, String[] strArr, int i) {
            this.f8004a = str;
            this.f8005b = strArr;
            this.f8006c = i;
        }
    }

    /* renamed from: c.i.a.a.i2.d0$c */
    /* loaded from: classes.dex */
    public static final class C1857c {

        /* renamed from: a */
        public final boolean f8007a;

        /* renamed from: b */
        public final int f8008b;

        /* renamed from: c */
        public final int f8009c;

        /* renamed from: d */
        public final int f8010d;

        public C1857c(boolean z, int i, int i2, int i3) {
            this.f8007a = z;
            this.f8008b = i;
            this.f8009c = i2;
            this.f8010d = i3;
        }
    }

    /* renamed from: c.i.a.a.i2.d0$d */
    /* loaded from: classes.dex */
    public static final class C1858d {

        /* renamed from: a */
        public final int f8011a;

        /* renamed from: b */
        public final int f8012b;

        /* renamed from: c */
        public final int f8013c;

        /* renamed from: d */
        public final int f8014d;

        /* renamed from: e */
        public final int f8015e;

        /* renamed from: f */
        public final int f8016f;

        /* renamed from: g */
        public final int f8017g;

        /* renamed from: h */
        public final int f8018h;

        /* renamed from: i */
        public final boolean f8019i;

        /* renamed from: j */
        public final byte[] f8020j;

        public C1858d(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, byte[] bArr) {
            this.f8011a = i;
            this.f8012b = i2;
            this.f8013c = i3;
            this.f8014d = i4;
            this.f8015e = i5;
            this.f8016f = i6;
            this.f8017g = i7;
            this.f8018h = i8;
            this.f8019i = z;
            this.f8020j = bArr;
        }
    }

    /* renamed from: a */
    public static int m8894a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* renamed from: b */
    private static long m8895b(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    /* renamed from: c */
    private static C1855a m8896c(C1852c0 c1852c0) {
        if (c1852c0.mo7632d(24) != 5653314) {
            int mo7630b = c1852c0.mo7630b();
            StringBuilder sb = new StringBuilder(66);
            sb.append("expected code book to start with [0x56, 0x43, 0x42] at ");
            sb.append(mo7630b);
            throw new C1834h1(sb.toString());
        }
        int mo7632d = c1852c0.mo7632d(16);
        int mo7632d2 = c1852c0.mo7632d(24);
        long[] jArr = new long[mo7632d2];
        boolean mo7631c = c1852c0.mo7631c();
        long j = 0;
        if (!mo7631c) {
            boolean mo7631c2 = c1852c0.mo7631c();
            for (int i = 0; i < mo7632d2; i++) {
                if (!mo7631c2) {
                    jArr[i] = c1852c0.mo7632d(5) + 1;
                } else if (c1852c0.mo7631c()) {
                    jArr[i] = c1852c0.mo7632d(5) + 1;
                } else {
                    jArr[i] = 0;
                }
            }
        } else {
            int mo7632d3 = c1852c0.mo7632d(5) + 1;
            int i2 = 0;
            while (i2 < mo7632d2) {
                int mo7632d4 = c1852c0.mo7632d(m8894a(mo7632d2 - i2));
                for (int i3 = 0; i3 < mo7632d4 && i2 < mo7632d2; i3++) {
                    jArr[i2] = mo7632d3;
                    i2++;
                }
                mo7632d3++;
            }
        }
        int mo7632d5 = c1852c0.mo7632d(4);
        if (mo7632d5 > 2) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("lookup type greater than 2 not decodable: ");
            sb2.append(mo7632d5);
            throw new C1834h1(sb2.toString());
        }
        if (mo7632d5 == 1 || mo7632d5 == 2) {
            c1852c0.mo7633e(32);
            c1852c0.mo7633e(32);
            int mo7632d6 = c1852c0.mo7632d(4) + 1;
            c1852c0.mo7633e(1);
            if (mo7632d5 != 1) {
                j = mo7632d2 * mo7632d;
            } else if (mo7632d != 0) {
                j = m8895b(mo7632d2, mo7632d);
            }
            c1852c0.mo7633e((int) (j * mo7632d6));
        }
        return new C1855a(mo7632d, mo7632d2, jArr, mo7632d5, mo7631c);
    }

    /* renamed from: d */
    private static void m8897d(C1852c0 c1852c0) {
        int mo7632d = c1852c0.mo7632d(6) + 1;
        for (int i = 0; i < mo7632d; i++) {
            int mo7632d2 = c1852c0.mo7632d(16);
            if (mo7632d2 == 0) {
                c1852c0.mo7633e(8);
                c1852c0.mo7633e(16);
                c1852c0.mo7633e(16);
                c1852c0.mo7633e(6);
                c1852c0.mo7633e(8);
                int mo7632d3 = c1852c0.mo7632d(4) + 1;
                for (int i2 = 0; i2 < mo7632d3; i2++) {
                    c1852c0.mo7633e(8);
                }
            } else if (mo7632d2 != 1) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("floor type greater than 1 not decodable: ");
                sb.append(mo7632d2);
                throw new C1834h1(sb.toString());
            } else {
                int mo7632d4 = c1852c0.mo7632d(5);
                int i3 = -1;
                int[] iArr = new int[mo7632d4];
                for (int i4 = 0; i4 < mo7632d4; i4++) {
                    iArr[i4] = c1852c0.mo7632d(4);
                    if (iArr[i4] > i3) {
                        i3 = iArr[i4];
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = c1852c0.mo7632d(3) + 1;
                    int mo7632d5 = c1852c0.mo7632d(2);
                    if (mo7632d5 > 0) {
                        c1852c0.mo7633e(8);
                    }
                    for (int i7 = 0; i7 < (1 << mo7632d5); i7++) {
                        c1852c0.mo7633e(8);
                    }
                }
                c1852c0.mo7633e(2);
                int mo7632d6 = c1852c0.mo7632d(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < mo7632d4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        c1852c0.mo7633e(mo7632d6);
                        i9++;
                    }
                }
            }
        }
    }

    /* renamed from: e */
    private static void m8898e(int i, C1852c0 c1852c0) {
        int mo7632d = c1852c0.mo7632d(6) + 1;
        for (int i2 = 0; i2 < mo7632d; i2++) {
            int mo7632d2 = c1852c0.mo7632d(16);
            if (mo7632d2 != 0) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("mapping type other than 0 not supported: ");
                sb.append(mo7632d2);
                C2467u.m12049c("VorbisUtil", sb.toString());
            } else {
                int mo7632d3 = c1852c0.mo7631c() ? c1852c0.mo7632d(4) + 1 : 1;
                if (c1852c0.mo7631c()) {
                    int mo7632d4 = c1852c0.mo7632d(8) + 1;
                    for (int i3 = 0; i3 < mo7632d4; i3++) {
                        int i4 = i - 1;
                        c1852c0.mo7633e(m8894a(i4));
                        c1852c0.mo7633e(m8894a(i4));
                    }
                }
                if (c1852c0.mo7632d(2) != 0) {
                    throw new C1834h1("to reserved bits must be zero after mapping coupling steps");
                }
                if (mo7632d3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        c1852c0.mo7633e(4);
                    }
                }
                for (int i6 = 0; i6 < mo7632d3; i6++) {
                    c1852c0.mo7633e(8);
                    c1852c0.mo7633e(8);
                    c1852c0.mo7633e(8);
                }
            }
        }
    }

    /* renamed from: f */
    private static C1857c[] m8899f(C1852c0 c1852c0) {
        int mo7632d = c1852c0.mo7632d(6) + 1;
        C1857c[] c1857cArr = new C1857c[mo7632d];
        for (int i = 0; i < mo7632d; i++) {
            c1857cArr[i] = new C1857c(c1852c0.mo7631c(), c1852c0.mo7632d(16), c1852c0.mo7632d(16), c1852c0.mo7632d(8));
        }
        return c1857cArr;
    }

    /* renamed from: g */
    private static void m8900g(C1852c0 c1852c0) {
        int mo7632d = c1852c0.mo7632d(6) + 1;
        for (int i = 0; i < mo7632d; i++) {
            if (c1852c0.mo7632d(16) > 2) {
                throw new C1834h1("residueType greater than 2 is not decodable");
            }
            c1852c0.mo7633e(24);
            c1852c0.mo7633e(24);
            c1852c0.mo7633e(24);
            int mo7632d2 = c1852c0.mo7632d(6) + 1;
            c1852c0.mo7633e(8);
            int[] iArr = new int[mo7632d2];
            for (int i2 = 0; i2 < mo7632d2; i2++) {
                iArr[i2] = ((c1852c0.mo7631c() ? c1852c0.mo7632d(5) : 0) * 8) + c1852c0.mo7632d(3);
            }
            for (int i3 = 0; i3 < mo7632d2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        c1852c0.mo7633e(8);
                    }
                }
            }
        }
    }

    /* renamed from: h */
    public static C1856b m8901h(C2419b0 c2419b0) {
        return m8902i(c2419b0, true, true);
    }

    /* renamed from: i */
    public static C1856b m8902i(C2419b0 c2419b0, boolean z, boolean z2) {
        if (z) {
            m8905l(3, c2419b0, false);
        }
        String mo8850A = c2419b0.mo8850A((int) c2419b0.mo8886t());
        int length = 11 + mo8850A.length();
        long mo8886t = c2419b0.mo8886t();
        String[] strArr = new String[(int) mo8886t];
        int i = length + 4;
        for (int i2 = 0; i2 < mo8886t; i2++) {
            strArr[i2] = c2419b0.mo8850A((int) c2419b0.mo8886t());
            i = i + 4 + strArr[i2].length();
        }
        if (!z2 || (c2419b0.mo8853D() & 1) != 0) {
            return new C1856b(mo8850A, strArr, i + 1);
        }
        throw new C1834h1("framing bit expected to be set");
    }

    /* renamed from: j */
    public static C1858d m8903j(C2419b0 c2419b0) {
        boolean z = true;
        m8905l(1, c2419b0, false);
        int mo8887u = c2419b0.mo8887u();
        int mo8853D = c2419b0.mo8853D();
        int mo8887u2 = c2419b0.mo8887u();
        int mo8883q = c2419b0.mo8883q();
        if (mo8883q <= 0) {
            mo8883q = -1;
        }
        int mo8883q2 = c2419b0.mo8883q();
        if (mo8883q2 <= 0) {
            mo8883q2 = -1;
        }
        int mo8883q3 = c2419b0.mo8883q();
        if (mo8883q3 <= 0) {
            mo8883q3 = -1;
        }
        int mo8853D2 = c2419b0.mo8853D();
        int pow = (int) Math.pow(2.0d, mo8853D2 & 15);
        int pow2 = (int) Math.pow(2.0d, (mo8853D2 & 240) >> 4);
        if ((c2419b0.mo8853D() & 1) <= 0) {
            z = false;
        }
        return new C1858d(mo8887u, mo8853D, mo8887u2, mo8883q, mo8883q2, mo8883q3, pow, pow2, z, Arrays.copyOf(c2419b0.mo8870d(), c2419b0.mo8872f()));
    }

    /* renamed from: k */
    public static C1857c[] m8904k(C2419b0 c2419b0, int i) {
        m8905l(5, c2419b0, false);
        int mo8853D = c2419b0.mo8853D() + 1;
        C1852c0 c1852c0 = new C1852c0(c2419b0.mo8870d());
        c1852c0.mo7633e(c2419b0.mo8871e() * 8);
        for (int i2 = 0; i2 < mo8853D; i2++) {
            m8896c(c1852c0);
        }
        int mo7632d = c1852c0.mo7632d(6) + 1;
        for (int i3 = 0; i3 < mo7632d; i3++) {
            if (c1852c0.mo7632d(16) != 0) {
                throw new C1834h1("placeholder of time domain transforms not zeroed out");
            }
        }
        m8897d(c1852c0);
        m8900g(c1852c0);
        m8898e(i, c1852c0);
        C1857c[] m8899f = m8899f(c1852c0);
        if (c1852c0.mo7631c()) {
            return m8899f;
        }
        throw new C1834h1("framing bit after modes not set as expected");
    }

    /* renamed from: l */
    public static boolean m8905l(int i, C2419b0 c2419b0, boolean z) {
        if (c2419b0.mo8867a() < 7) {
            if (z) {
                return false;
            }
            int mo8867a = c2419b0.mo8867a();
            StringBuilder sb = new StringBuilder(29);
            sb.append("too short header: ");
            sb.append(mo8867a);
            throw new C1834h1(sb.toString());
        } else if (c2419b0.mo8853D() != i) {
            if (z) {
                return false;
            }
            String valueOf = String.valueOf(Integer.toHexString(i));
            throw new C1834h1(valueOf.length() != 0 ? "expected header type ".concat(valueOf) : new String("expected header type "));
        } else if (c2419b0.mo8853D() == 118 && c2419b0.mo8853D() == 111 && c2419b0.mo8853D() == 114 && c2419b0.mo8853D() == 98 && c2419b0.mo8853D() == 105 && c2419b0.mo8853D() == 115) {
            return true;
        } else {
            if (!z) {
                throw new C1834h1("expected characters 'vorbis'");
            }
            return false;
        }
    }
}
