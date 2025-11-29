package e.j.a.a.m0.w;

import com.google.android.exoplayer2.ParserException;
import e.j.a.a.w0.o;
import e.j.a.a.w0.v;
import java.util.Arrays;

/* compiled from: VorbisUtil.java */
/* loaded from: classes.dex */
public final class l {

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class a {
        public a(int i2, int i3, long[] jArr, int i4, boolean z) {
        }
    }

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class b {
        public b(String str, String[] strArr, int i2) {
        }
    }

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f9526a;

        public c(boolean z, int i2, int i3, int i4) {
            this.f9526a = z;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f9527a;

        /* renamed from: b  reason: collision with root package name */
        public final long f9528b;

        /* renamed from: c  reason: collision with root package name */
        public final int f9529c;

        /* renamed from: d  reason: collision with root package name */
        public final int f9530d;

        /* renamed from: e  reason: collision with root package name */
        public final int f9531e;

        /* renamed from: f  reason: collision with root package name */
        public final byte[] f9532f;

        public d(long j, int i2, long j2, int i3, int i4, int i5, int i6, int i7, boolean z, byte[] bArr) {
            this.f9527a = i2;
            this.f9528b = j2;
            this.f9529c = i4;
            this.f9530d = i6;
            this.f9531e = i7;
            this.f9532f = bArr;
        }
    }

    public static int a(int i2) {
        int i3 = 0;
        while (i2 > 0) {
            i3++;
            i2 >>>= 1;
        }
        return i3;
    }

    public static b a(v vVar) throws ParserException {
        a(3, vVar, false);
        String b2 = vVar.b((int) vVar.n());
        int length = 11 + b2.length();
        long n = vVar.n();
        String[] strArr = new String[(int) n];
        int i2 = length + 4;
        for (int i3 = 0; i3 < n; i3++) {
            strArr[i3] = vVar.b((int) vVar.n());
            i2 = i2 + 4 + strArr[i3].length();
        }
        if ((vVar.u() & 1) != 0) {
            return new b(b2, strArr, i2 + 1);
        }
        throw new ParserException("framing bit expected to be set");
    }

    public static d b(v vVar) throws ParserException {
        a(1, vVar, false);
        long n = vVar.n();
        int u = vVar.u();
        long n2 = vVar.n();
        int l = vVar.l();
        int l2 = vVar.l();
        int l3 = vVar.l();
        int u2 = vVar.u();
        return new d(n, u, n2, l, l2, l3, (int) Math.pow(2.0d, u2 & 15), (int) Math.pow(2.0d, (u2 & 240) >> 4), (vVar.u() & 1) > 0, Arrays.copyOf(vVar.f10906a, vVar.d()));
    }

    public static c[] c(j jVar) {
        int a2 = jVar.a(6) + 1;
        c[] cVarArr = new c[a2];
        for (int i2 = 0; i2 < a2; i2++) {
            cVarArr[i2] = new c(jVar.c(), jVar.a(16), jVar.a(16), jVar.a(8));
        }
        return cVarArr;
    }

    public static void d(j jVar) throws ParserException {
        int a2 = jVar.a(6) + 1;
        for (int i2 = 0; i2 < a2; i2++) {
            if (jVar.a(16) <= 2) {
                jVar.b(24);
                jVar.b(24);
                jVar.b(24);
                int a3 = jVar.a(6) + 1;
                jVar.b(8);
                int[] iArr = new int[a3];
                for (int i3 = 0; i3 < a3; i3++) {
                    iArr[i3] = ((jVar.c() ? jVar.a(5) : 0) * 8) + jVar.a(3);
                }
                for (int i4 = 0; i4 < a3; i4++) {
                    for (int i5 = 0; i5 < 8; i5++) {
                        if ((iArr[i4] & (1 << i5)) != 0) {
                            jVar.b(8);
                        }
                    }
                }
            } else {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
        }
    }

    public static boolean a(int i2, v vVar, boolean z) throws ParserException {
        if (vVar.a() < 7) {
            if (z) {
                return false;
            }
            throw new ParserException("too short header: " + vVar.a());
        } else if (vVar.u() != i2) {
            if (z) {
                return false;
            }
            throw new ParserException("expected header type " + Integer.toHexString(i2));
        } else if (vVar.u() == 118 && vVar.u() == 111 && vVar.u() == 114 && vVar.u() == 98 && vVar.u() == 105 && vVar.u() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        }
    }

    public static void b(j jVar) throws ParserException {
        int a2 = jVar.a(6) + 1;
        for (int i2 = 0; i2 < a2; i2++) {
            int a3 = jVar.a(16);
            if (a3 == 0) {
                jVar.b(8);
                jVar.b(16);
                jVar.b(16);
                jVar.b(6);
                jVar.b(8);
                int a4 = jVar.a(4) + 1;
                for (int i3 = 0; i3 < a4; i3++) {
                    jVar.b(8);
                }
            } else if (a3 == 1) {
                int a5 = jVar.a(5);
                int[] iArr = new int[a5];
                int i4 = -1;
                for (int i5 = 0; i5 < a5; i5++) {
                    iArr[i5] = jVar.a(4);
                    if (iArr[i5] > i4) {
                        i4 = iArr[i5];
                    }
                }
                int[] iArr2 = new int[i4 + 1];
                for (int i6 = 0; i6 < iArr2.length; i6++) {
                    iArr2[i6] = jVar.a(3) + 1;
                    int a6 = jVar.a(2);
                    if (a6 > 0) {
                        jVar.b(8);
                    }
                    for (int i7 = 0; i7 < (1 << a6); i7++) {
                        jVar.b(8);
                    }
                }
                jVar.b(2);
                int a7 = jVar.a(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < a5; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        jVar.b(a7);
                        i9++;
                    }
                }
            } else {
                throw new ParserException("floor type greater than 1 not decodable: " + a3);
            }
        }
    }

    public static c[] a(v vVar, int i2) throws ParserException {
        a(5, vVar, false);
        int u = vVar.u() + 1;
        j jVar = new j(vVar.f10906a);
        jVar.b(vVar.c() * 8);
        for (int i3 = 0; i3 < u; i3++) {
            a(jVar);
        }
        int a2 = jVar.a(6) + 1;
        for (int i4 = 0; i4 < a2; i4++) {
            if (jVar.a(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        b(jVar);
        d(jVar);
        a(i2, jVar);
        c[] c2 = c(jVar);
        if (jVar.c()) {
            return c2;
        }
        throw new ParserException("framing bit after modes not set as expected");
    }

    public static void a(int i2, j jVar) throws ParserException {
        int a2 = jVar.a(6) + 1;
        for (int i3 = 0; i3 < a2; i3++) {
            int a3 = jVar.a(16);
            if (a3 != 0) {
                o.b("VorbisUtil", "mapping type other than 0 not supported: " + a3);
            } else {
                int a4 = jVar.c() ? jVar.a(4) + 1 : 1;
                if (jVar.c()) {
                    int a5 = jVar.a(8) + 1;
                    for (int i4 = 0; i4 < a5; i4++) {
                        int i5 = i2 - 1;
                        jVar.b(a(i5));
                        jVar.b(a(i5));
                    }
                }
                if (jVar.a(2) == 0) {
                    if (a4 > 1) {
                        for (int i6 = 0; i6 < i2; i6++) {
                            jVar.b(4);
                        }
                    }
                    for (int i7 = 0; i7 < a4; i7++) {
                        jVar.b(8);
                        jVar.b(8);
                        jVar.b(8);
                    }
                } else {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
            }
        }
    }

    public static a a(j jVar) throws ParserException {
        if (jVar.a(24) == 5653314) {
            int a2 = jVar.a(16);
            int a3 = jVar.a(24);
            long[] jArr = new long[a3];
            boolean c2 = jVar.c();
            long j = 0;
            if (!c2) {
                boolean c3 = jVar.c();
                for (int i2 = 0; i2 < jArr.length; i2++) {
                    if (!c3) {
                        jArr[i2] = jVar.a(5) + 1;
                    } else if (jVar.c()) {
                        jArr[i2] = jVar.a(5) + 1;
                    } else {
                        jArr[i2] = 0;
                    }
                }
            } else {
                int a4 = jVar.a(5) + 1;
                int i3 = 0;
                while (i3 < jArr.length) {
                    int a5 = jVar.a(a(a3 - i3));
                    int i4 = i3;
                    for (int i5 = 0; i5 < a5 && i4 < jArr.length; i5++) {
                        jArr[i4] = a4;
                        i4++;
                    }
                    a4++;
                    i3 = i4;
                }
            }
            int a6 = jVar.a(4);
            if (a6 <= 2) {
                if (a6 == 1 || a6 == 2) {
                    jVar.b(32);
                    jVar.b(32);
                    int a7 = jVar.a(4) + 1;
                    jVar.b(1);
                    if (a6 != 1) {
                        j = a3 * a2;
                    } else if (a2 != 0) {
                        j = a(a3, a2);
                    }
                    jVar.b((int) (j * a7));
                }
                return new a(a2, a3, jArr, a6, c2);
            }
            throw new ParserException("lookup type greater than 2 not decodable: " + a6);
        }
        throw new ParserException("expected code book to start with [0x56, 0x43, 0x42] at " + jVar.b());
    }

    public static long a(long j, long j2) {
        double d2 = j2;
        Double.isNaN(d2);
        return (long) Math.floor(Math.pow(j, 1.0d / d2));
    }
}
