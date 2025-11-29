package p067e.p170j.p171a.p172a.p179m0.p185w;

import com.google.android.exoplayer2.ParserException;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.w.l */
/* loaded from: classes.dex */
public final class VorbisUtil {

    /* compiled from: VorbisUtil.java */
    /* renamed from: e.j.a.a.m0.w.l$a */
    /* loaded from: classes.dex */
    public static final class C4449a {
        public C4449a(int i, int i2, long[] jArr, int i3, boolean z) {
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: e.j.a.a.m0.w.l$b */
    /* loaded from: classes.dex */
    public static final class C4450b {
        public C4450b(String str, String[] strArr, int i) {
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: e.j.a.a.m0.w.l$c */
    /* loaded from: classes.dex */
    public static final class C4451c {

        /* renamed from: a */
        public final boolean f14453a;

        public C4451c(boolean z, int i, int i2, int i3) {
            this.f14453a = z;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: e.j.a.a.m0.w.l$d */
    /* loaded from: classes.dex */
    public static final class C4452d {

        /* renamed from: a */
        public final int f14454a;

        /* renamed from: b */
        public final long f14455b;

        /* renamed from: c */
        public final int f14456c;

        /* renamed from: d */
        public final int f14457d;

        /* renamed from: e */
        public final int f14458e;

        /* renamed from: f */
        public final byte[] f14459f;

        public C4452d(long j, int i, long j2, int i2, int i3, int i4, int i5, int i6, boolean z, byte[] bArr) {
            this.f14454a = i;
            this.f14455b = j2;
            this.f14456c = i3;
            this.f14457d = i5;
            this.f14458e = i6;
            this.f14459f = bArr;
        }
    }

    /* renamed from: a */
    public static int m7990a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* renamed from: a */
    public static C4450b m7985a(ParsableByteArray vVar) throws ParserException {
        m7988a(3, vVar, false);
        String b = vVar.m6121b((int) vVar.m6105n());
        int length = 11 + b.length();
        long n = vVar.m6105n();
        String[] strArr = new String[(int) n];
        int i = length + 4;
        for (int i2 = 0; i2 < n; i2++) {
            strArr[i2] = vVar.m6121b((int) vVar.m6105n());
            i = i + 4 + strArr[i2].length();
        }
        if ((vVar.m6098u() & 1) != 0) {
            return new C4450b(b, strArr, i + 1);
        }
        throw new ParserException("framing bit expected to be set");
    }

    /* renamed from: b */
    public static C4452d m7982b(ParsableByteArray vVar) throws ParserException {
        m7988a(1, vVar, false);
        long n = vVar.m6105n();
        int u = vVar.m6098u();
        long n2 = vVar.m6105n();
        int l = vVar.m6107l();
        int l2 = vVar.m6107l();
        int l3 = vVar.m6107l();
        int u2 = vVar.m6098u();
        return new C4452d(n, u, n2, l, l2, l3, (int) Math.pow(2.0d, u2 & 15), (int) Math.pow(2.0d, (u2 & 240) >> 4), (vVar.m6098u() & 1) > 0, Arrays.copyOf(vVar.f16474a, vVar.m6118d()));
    }

    /* renamed from: c */
    public static C4451c[] m7981c(VorbisBitArray jVar) {
        int a = jVar.m8003a(6) + 1;
        C4451c[] cVarArr = new C4451c[a];
        for (int i = 0; i < a; i++) {
            cVarArr[i] = new C4451c(jVar.m8000c(), jVar.m8003a(16), jVar.m8003a(16), jVar.m8003a(8));
        }
        return cVarArr;
    }

    /* renamed from: d */
    public static void m7980d(VorbisBitArray jVar) throws ParserException {
        int a = jVar.m8003a(6) + 1;
        for (int i = 0; i < a; i++) {
            if (jVar.m8003a(16) <= 2) {
                jVar.m8001b(24);
                jVar.m8001b(24);
                jVar.m8001b(24);
                int a2 = jVar.m8003a(6) + 1;
                jVar.m8001b(8);
                int[] iArr = new int[a2];
                for (int i2 = 0; i2 < a2; i2++) {
                    iArr[i2] = ((jVar.m8000c() ? jVar.m8003a(5) : 0) * 8) + jVar.m8003a(3);
                }
                for (int i3 = 0; i3 < a2; i3++) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        if ((iArr[i3] & (1 << i4)) != 0) {
                            jVar.m8001b(8);
                        }
                    }
                }
            } else {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
        }
    }

    /* renamed from: a */
    public static boolean m7988a(int i, ParsableByteArray vVar, boolean z) throws ParserException {
        if (vVar.m6129a() < 7) {
            if (z) {
                return false;
            }
            throw new ParserException("too short header: " + vVar.m6129a());
        } else if (vVar.m6098u() != i) {
            if (z) {
                return false;
            }
            throw new ParserException("expected header type " + Integer.toHexString(i));
        } else if (vVar.m6098u() == 118 && vVar.m6098u() == 111 && vVar.m6098u() == 114 && vVar.m6098u() == 98 && vVar.m6098u() == 105 && vVar.m6098u() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        }
    }

    /* renamed from: b */
    public static void m7983b(VorbisBitArray jVar) throws ParserException {
        int a = jVar.m8003a(6) + 1;
        for (int i = 0; i < a; i++) {
            int a2 = jVar.m8003a(16);
            if (a2 == 0) {
                jVar.m8001b(8);
                jVar.m8001b(16);
                jVar.m8001b(16);
                jVar.m8001b(6);
                jVar.m8001b(8);
                int a3 = jVar.m8003a(4) + 1;
                for (int i2 = 0; i2 < a3; i2++) {
                    jVar.m8001b(8);
                }
            } else if (a2 == 1) {
                int a4 = jVar.m8003a(5);
                int[] iArr = new int[a4];
                int i3 = -1;
                for (int i4 = 0; i4 < a4; i4++) {
                    iArr[i4] = jVar.m8003a(4);
                    if (iArr[i4] > i3) {
                        i3 = iArr[i4];
                    }
                }
                int[] iArr2 = new int[i3 + 1];
                for (int i5 = 0; i5 < iArr2.length; i5++) {
                    iArr2[i5] = jVar.m8003a(3) + 1;
                    int a5 = jVar.m8003a(2);
                    if (a5 > 0) {
                        jVar.m8001b(8);
                    }
                    for (int i6 = 0; i6 < (1 << a5); i6++) {
                        jVar.m8001b(8);
                    }
                }
                jVar.m8001b(2);
                int a6 = jVar.m8003a(4);
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < a4; i9++) {
                    i7 += iArr2[iArr[i9]];
                    while (i8 < i7) {
                        jVar.m8001b(a6);
                        i8++;
                    }
                }
            } else {
                throw new ParserException("floor type greater than 1 not decodable: " + a2);
            }
        }
    }

    /* renamed from: a */
    public static C4451c[] m7984a(ParsableByteArray vVar, int i) throws ParserException {
        m7988a(5, vVar, false);
        int u = vVar.m6098u() + 1;
        VorbisBitArray jVar = new VorbisBitArray(vVar.f16474a);
        jVar.m8001b(vVar.m6120c() * 8);
        for (int i2 = 0; i2 < u; i2++) {
            m7986a(jVar);
        }
        int a = jVar.m8003a(6) + 1;
        for (int i3 = 0; i3 < a; i3++) {
            if (jVar.m8003a(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        m7983b(jVar);
        m7980d(jVar);
        m7989a(i, jVar);
        C4451c[] c = m7981c(jVar);
        if (jVar.m8000c()) {
            return c;
        }
        throw new ParserException("framing bit after modes not set as expected");
    }

    /* renamed from: a */
    public static void m7989a(int i, VorbisBitArray jVar) throws ParserException {
        int a = jVar.m8003a(6) + 1;
        for (int i2 = 0; i2 < a; i2++) {
            int a2 = jVar.m8003a(16);
            if (a2 != 0) {
                C4646o.m6185b("VorbisUtil", "mapping type other than 0 not supported: " + a2);
            } else {
                int a3 = jVar.m8000c() ? jVar.m8003a(4) + 1 : 1;
                if (jVar.m8000c()) {
                    int a4 = jVar.m8003a(8) + 1;
                    for (int i3 = 0; i3 < a4; i3++) {
                        int i4 = i - 1;
                        jVar.m8001b(m7990a(i4));
                        jVar.m8001b(m7990a(i4));
                    }
                }
                if (jVar.m8003a(2) == 0) {
                    if (a3 > 1) {
                        for (int i5 = 0; i5 < i; i5++) {
                            jVar.m8001b(4);
                        }
                    }
                    for (int i6 = 0; i6 < a3; i6++) {
                        jVar.m8001b(8);
                        jVar.m8001b(8);
                        jVar.m8001b(8);
                    }
                } else {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
            }
        }
    }

    /* renamed from: a */
    public static C4449a m7986a(VorbisBitArray jVar) throws ParserException {
        if (jVar.m8003a(24) == 5653314) {
            int a = jVar.m8003a(16);
            int a2 = jVar.m8003a(24);
            long[] jArr = new long[a2];
            boolean c = jVar.m8000c();
            long j = 0;
            if (!c) {
                boolean c2 = jVar.m8000c();
                for (int i = 0; i < jArr.length; i++) {
                    if (!c2) {
                        jArr[i] = jVar.m8003a(5) + 1;
                    } else if (jVar.m8000c()) {
                        jArr[i] = jVar.m8003a(5) + 1;
                    } else {
                        jArr[i] = 0;
                    }
                }
            } else {
                int a3 = jVar.m8003a(5) + 1;
                int i2 = 0;
                while (i2 < jArr.length) {
                    int a4 = jVar.m8003a(m7990a(a2 - i2));
                    int i3 = i2;
                    for (int i4 = 0; i4 < a4 && i3 < jArr.length; i4++) {
                        jArr[i3] = a3;
                        i3++;
                    }
                    a3++;
                    i2 = i3;
                }
            }
            int a5 = jVar.m8003a(4);
            if (a5 <= 2) {
                if (a5 == 1 || a5 == 2) {
                    jVar.m8001b(32);
                    jVar.m8001b(32);
                    int a6 = jVar.m8003a(4) + 1;
                    jVar.m8001b(1);
                    if (a5 != 1) {
                        j = a2 * a;
                    } else if (a != 0) {
                        j = m7987a(a2, a);
                    }
                    jVar.m8001b((int) (j * a6));
                }
                return new C4449a(a, a2, jArr, a5, c);
            }
            throw new ParserException("lookup type greater than 2 not decodable: " + a5);
        }
        throw new ParserException("expected code book to start with [0x56, 0x43, 0x42] at " + jVar.m8002b());
    }

    /* renamed from: a */
    public static long m7987a(long j, long j2) {
        double d = j2;
        Double.isNaN(d);
        return (long) Math.floor(Math.pow(j, 1.0d / d));
    }
}
