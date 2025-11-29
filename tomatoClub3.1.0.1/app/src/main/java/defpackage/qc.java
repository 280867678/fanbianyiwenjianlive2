package defpackage;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.o;
import java.util.Arrays;

/* compiled from: VorbisUtil.java */
/* renamed from: qc  reason: default package */
/* loaded from: classes.dex */
final class qc {

    /* compiled from: VorbisUtil.java */
    /* renamed from: qc$a */
    /* loaded from: classes.dex */
    public static final class a {
        public a(int i, int i2, long[] jArr, int i3, boolean z) {
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: qc$b */
    /* loaded from: classes.dex */
    public static final class b {
        public b(String str, String[] strArr, int i) {
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: qc$c */
    /* loaded from: classes.dex */
    public static final class c {
        public final boolean a;

        public c(boolean z, int i, int i2, int i3) {
            this.a = z;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: qc$d */
    /* loaded from: classes.dex */
    public static final class d {
        public final int a;
        public final long b;
        public final int c;
        public final int d;
        public final int e;
        public final byte[] f;

        public d(long j, int i, long j2, int i2, int i3, int i4, int i5, int i6, boolean z, byte[] bArr) {
            this.a = i;
            this.b = j2;
            this.c = i3;
            this.d = i5;
            this.e = i6;
            this.f = bArr;
        }
    }

    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static b a(o oVar) throws ParserException {
        a(3, oVar, false);
        String b2 = oVar.b((int) oVar.l());
        int length = 11 + b2.length();
        long l = oVar.l();
        String[] strArr = new String[(int) l];
        int i = length + 4;
        for (int i2 = 0; i2 < l; i2++) {
            strArr[i2] = oVar.b((int) oVar.l());
            i = i + 4 + strArr[i2].length();
        }
        if ((oVar.s() & 1) != 0) {
            return new b(b2, strArr, i + 1);
        }
        throw new ParserException("framing bit expected to be set");
    }

    public static d b(o oVar) throws ParserException {
        a(1, oVar, false);
        long l = oVar.l();
        int s = oVar.s();
        long l2 = oVar.l();
        int j = oVar.j();
        int j2 = oVar.j();
        int j3 = oVar.j();
        int s2 = oVar.s();
        return new d(l, s, l2, j, j2, j3, (int) Math.pow(2.0d, s2 & 15), (int) Math.pow(2.0d, (s2 & 240) >> 4), (oVar.s() & 1) > 0, Arrays.copyOf(oVar.a, oVar.d()));
    }

    private static c[] c(oc ocVar) {
        int a2 = ocVar.a(6) + 1;
        c[] cVarArr = new c[a2];
        for (int i = 0; i < a2; i++) {
            cVarArr[i] = new c(ocVar.b(), ocVar.a(16), ocVar.a(16), ocVar.a(8));
        }
        return cVarArr;
    }

    private static void d(oc ocVar) throws ParserException {
        int a2 = ocVar.a(6) + 1;
        for (int i = 0; i < a2; i++) {
            if (ocVar.a(16) <= 2) {
                ocVar.b(24);
                ocVar.b(24);
                ocVar.b(24);
                int a3 = ocVar.a(6) + 1;
                ocVar.b(8);
                int[] iArr = new int[a3];
                for (int i2 = 0; i2 < a3; i2++) {
                    iArr[i2] = ((ocVar.b() ? ocVar.a(5) : 0) * 8) + ocVar.a(3);
                }
                for (int i3 = 0; i3 < a3; i3++) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        if ((iArr[i3] & (1 << i4)) != 0) {
                            ocVar.b(8);
                        }
                    }
                }
            } else {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
        }
    }

    public static boolean a(int i, o oVar, boolean z) throws ParserException {
        if (oVar.a() < 7) {
            if (z) {
                return false;
            }
            throw new ParserException("too short header: " + oVar.a());
        } else if (oVar.s() != i) {
            if (z) {
                return false;
            }
            throw new ParserException("expected header type " + Integer.toHexString(i));
        } else if (oVar.s() == 118 && oVar.s() == 111 && oVar.s() == 114 && oVar.s() == 98 && oVar.s() == 105 && oVar.s() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        }
    }

    private static void b(oc ocVar) throws ParserException {
        int a2 = ocVar.a(6) + 1;
        for (int i = 0; i < a2; i++) {
            int a3 = ocVar.a(16);
            if (a3 == 0) {
                ocVar.b(8);
                ocVar.b(16);
                ocVar.b(16);
                ocVar.b(6);
                ocVar.b(8);
                int a4 = ocVar.a(4) + 1;
                for (int i2 = 0; i2 < a4; i2++) {
                    ocVar.b(8);
                }
            } else if (a3 == 1) {
                int a5 = ocVar.a(5);
                int[] iArr = new int[a5];
                int i3 = -1;
                for (int i4 = 0; i4 < a5; i4++) {
                    iArr[i4] = ocVar.a(4);
                    if (iArr[i4] > i3) {
                        i3 = iArr[i4];
                    }
                }
                int[] iArr2 = new int[i3 + 1];
                for (int i5 = 0; i5 < iArr2.length; i5++) {
                    iArr2[i5] = ocVar.a(3) + 1;
                    int a6 = ocVar.a(2);
                    if (a6 > 0) {
                        ocVar.b(8);
                    }
                    for (int i6 = 0; i6 < (1 << a6); i6++) {
                        ocVar.b(8);
                    }
                }
                ocVar.b(2);
                int a7 = ocVar.a(4);
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < a5; i9++) {
                    i7 += iArr2[iArr[i9]];
                    while (i8 < i7) {
                        ocVar.b(a7);
                        i8++;
                    }
                }
            } else {
                throw new ParserException("floor type greater than 1 not decodable: " + a3);
            }
        }
    }

    public static c[] a(o oVar, int i) throws ParserException {
        a(5, oVar, false);
        int s = oVar.s() + 1;
        oc ocVar = new oc(oVar.a);
        ocVar.b(oVar.c() * 8);
        for (int i2 = 0; i2 < s; i2++) {
            a(ocVar);
        }
        int a2 = ocVar.a(6) + 1;
        for (int i3 = 0; i3 < a2; i3++) {
            if (ocVar.a(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        b(ocVar);
        d(ocVar);
        a(i, ocVar);
        c[] c2 = c(ocVar);
        if (ocVar.b()) {
            return c2;
        }
        throw new ParserException("framing bit after modes not set as expected");
    }

    private static void a(int i, oc ocVar) throws ParserException {
        int a2 = ocVar.a(6) + 1;
        for (int i2 = 0; i2 < a2; i2++) {
            int a3 = ocVar.a(16);
            if (a3 != 0) {
                Log.e("VorbisUtil", "mapping type other than 0 not supported: " + a3);
            } else {
                int a4 = ocVar.b() ? ocVar.a(4) + 1 : 1;
                if (ocVar.b()) {
                    int a5 = ocVar.a(8) + 1;
                    for (int i3 = 0; i3 < a5; i3++) {
                        int i4 = i - 1;
                        ocVar.b(a(i4));
                        ocVar.b(a(i4));
                    }
                }
                if (ocVar.a(2) == 0) {
                    if (a4 > 1) {
                        for (int i5 = 0; i5 < i; i5++) {
                            ocVar.b(4);
                        }
                    }
                    for (int i6 = 0; i6 < a4; i6++) {
                        ocVar.b(8);
                        ocVar.b(8);
                        ocVar.b(8);
                    }
                } else {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
            }
        }
    }

    private static a a(oc ocVar) throws ParserException {
        if (ocVar.a(24) == 5653314) {
            int a2 = ocVar.a(16);
            int a3 = ocVar.a(24);
            long[] jArr = new long[a3];
            boolean b2 = ocVar.b();
            long j = 0;
            if (!b2) {
                boolean b3 = ocVar.b();
                for (int i = 0; i < jArr.length; i++) {
                    if (!b3) {
                        jArr[i] = ocVar.a(5) + 1;
                    } else if (ocVar.b()) {
                        jArr[i] = ocVar.a(5) + 1;
                    } else {
                        jArr[i] = 0;
                    }
                }
            } else {
                int a4 = ocVar.a(5) + 1;
                int i2 = 0;
                while (i2 < jArr.length) {
                    int a5 = ocVar.a(a(a3 - i2));
                    int i3 = i2;
                    for (int i4 = 0; i4 < a5 && i3 < jArr.length; i4++) {
                        jArr[i3] = a4;
                        i3++;
                    }
                    a4++;
                    i2 = i3;
                }
            }
            int a6 = ocVar.a(4);
            if (a6 <= 2) {
                if (a6 == 1 || a6 == 2) {
                    ocVar.b(32);
                    ocVar.b(32);
                    int a7 = ocVar.a(4) + 1;
                    ocVar.b(1);
                    if (a6 != 1) {
                        j = a3 * a2;
                    } else if (a2 != 0) {
                        j = a(a3, a2);
                    }
                    ocVar.b((int) (j * a7));
                }
                return new a(a2, a3, jArr, a6, b2);
            }
            throw new ParserException("lookup type greater than 2 not decodable: " + a6);
        }
        throw new ParserException("expected code book to start with [0x56, 0x43, 0x42] at " + ocVar.a());
    }

    private static long a(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }
}
