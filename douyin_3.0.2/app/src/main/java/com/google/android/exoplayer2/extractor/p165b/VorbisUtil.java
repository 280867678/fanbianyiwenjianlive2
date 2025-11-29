package com.google.android.exoplayer2.extractor.p165b;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.b.k */
/* loaded from: classes.dex */
final class VorbisUtil {

    /* renamed from: a */
    private static final String f13950a = "VorbisUtil";

    /* renamed from: a */
    public static int m23171a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* renamed from: a */
    public static C2153d m23166a(ParsableByteArray qVar) throws ParserException {
        m23169a(1, qVar, false);
        long r = qVar.m20172r();
        int h = qVar.m20182h();
        long r2 = qVar.m20172r();
        int t = qVar.m20170t();
        int t2 = qVar.m20170t();
        int t3 = qVar.m20170t();
        int h2 = qVar.m20182h();
        return new C2153d(r, h, r2, t, t2, t3, (int) Math.pow(2.0d, h2 & 15), (int) Math.pow(2.0d, (h2 & PsExtractor.f15103i) >> 4), (qVar.m20182h() & 1) > 0, Arrays.copyOf(qVar.f18482a, qVar.m20191c()));
    }

    /* renamed from: b */
    public static C2151b m23163b(ParsableByteArray qVar) throws ParserException {
        m23169a(3, qVar, false);
        String e = qVar.m20186e((int) qVar.m20172r());
        int length = 11 + e.length();
        long r = qVar.m20172r();
        String[] strArr = new String[(int) r];
        int i = length + 4;
        for (int i2 = 0; i2 < r; i2++) {
            strArr[i2] = qVar.m20186e((int) qVar.m20172r());
            i = i + 4 + strArr[i2].length();
        }
        if ((qVar.m20182h() & 1) != 0) {
            return new C2151b(e, strArr, i + 1);
        }
        throw new ParserException("framing bit expected to be set");
    }

    /* renamed from: a */
    public static boolean m23169a(int i, ParsableByteArray qVar, boolean z) throws ParserException {
        if (qVar.m20193b() < 7) {
            if (z) {
                return false;
            }
            throw new ParserException("too short header: " + qVar.m20193b());
        } else if (qVar.m20182h() != i) {
            if (z) {
                return false;
            }
            throw new ParserException("expected header type " + Integer.toHexString(i));
        } else if (qVar.m20182h() == 118 && qVar.m20182h() == 111 && qVar.m20182h() == 114 && qVar.m20182h() == 98 && qVar.m20182h() == 105 && qVar.m20182h() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        }
    }

    /* renamed from: a */
    public static C2152c[] m23165a(ParsableByteArray qVar, int i) throws ParserException {
        m23169a(5, qVar, false);
        int h = qVar.m20182h() + 1;
        VorbisBitArray iVar = new VorbisBitArray(qVar.f18482a);
        iVar.m23185b(qVar.m20189d() * 8);
        for (int i2 = 0; i2 < h; i2++) {
            m23161d(iVar);
        }
        int a = iVar.m23187a(6) + 1;
        for (int i3 = 0; i3 < a; i3++) {
            if (iVar.m23187a(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        m23162c(iVar);
        m23164b(iVar);
        m23170a(i, iVar);
        C2152c[] a2 = m23167a(iVar);
        if (iVar.m23186b()) {
            return a2;
        }
        throw new ParserException("framing bit after modes not set as expected");
    }

    /* renamed from: a */
    private static C2152c[] m23167a(VorbisBitArray iVar) {
        int a = iVar.m23187a(6) + 1;
        C2152c[] cVarArr = new C2152c[a];
        for (int i = 0; i < a; i++) {
            cVarArr[i] = new C2152c(iVar.m23186b(), iVar.m23187a(16), iVar.m23187a(16), iVar.m23187a(8));
        }
        return cVarArr;
    }

    /* renamed from: a */
    private static void m23170a(int i, VorbisBitArray iVar) throws ParserException {
        int a = iVar.m23187a(6) + 1;
        for (int i2 = 0; i2 < a; i2++) {
            int a2 = iVar.m23187a(16);
            if (a2 != 0) {
                Log.e(f13950a, "mapping type other than 0 not supported: " + a2);
            } else {
                int a3 = iVar.m23186b() ? iVar.m23187a(4) + 1 : 1;
                if (iVar.m23186b()) {
                    int a4 = iVar.m23187a(8) + 1;
                    for (int i3 = 0; i3 < a4; i3++) {
                        int i4 = i - 1;
                        iVar.m23185b(m23171a(i4));
                        iVar.m23185b(m23171a(i4));
                    }
                }
                if (iVar.m23187a(2) == 0) {
                    if (a3 > 1) {
                        for (int i5 = 0; i5 < i; i5++) {
                            iVar.m23185b(4);
                        }
                    }
                    for (int i6 = 0; i6 < a3; i6++) {
                        iVar.m23185b(8);
                        iVar.m23185b(8);
                        iVar.m23185b(8);
                    }
                } else {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
            }
        }
    }

    /* renamed from: b */
    private static void m23164b(VorbisBitArray iVar) throws ParserException {
        int a = iVar.m23187a(6) + 1;
        for (int i = 0; i < a; i++) {
            if (iVar.m23187a(16) <= 2) {
                iVar.m23185b(24);
                iVar.m23185b(24);
                iVar.m23185b(24);
                int a2 = iVar.m23187a(6) + 1;
                iVar.m23185b(8);
                int[] iArr = new int[a2];
                for (int i2 = 0; i2 < a2; i2++) {
                    iArr[i2] = ((iVar.m23186b() ? iVar.m23187a(5) : 0) * 8) + iVar.m23187a(3);
                }
                for (int i3 = 0; i3 < a2; i3++) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        if ((iArr[i3] & (1 << i4)) != 0) {
                            iVar.m23185b(8);
                        }
                    }
                }
            } else {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
        }
    }

    /* renamed from: c */
    private static void m23162c(VorbisBitArray iVar) throws ParserException {
        int a = iVar.m23187a(6) + 1;
        for (int i = 0; i < a; i++) {
            int a2 = iVar.m23187a(16);
            switch (a2) {
                case 0:
                    iVar.m23185b(8);
                    iVar.m23185b(16);
                    iVar.m23185b(16);
                    iVar.m23185b(6);
                    iVar.m23185b(8);
                    int a3 = iVar.m23187a(4) + 1;
                    for (int i2 = 0; i2 < a3; i2++) {
                        iVar.m23185b(8);
                    }
                    break;
                case 1:
                    int a4 = iVar.m23187a(5);
                    int[] iArr = new int[a4];
                    int i3 = -1;
                    for (int i4 = 0; i4 < a4; i4++) {
                        iArr[i4] = iVar.m23187a(4);
                        if (iArr[i4] > i3) {
                            i3 = iArr[i4];
                        }
                    }
                    int[] iArr2 = new int[i3 + 1];
                    for (int i5 = 0; i5 < iArr2.length; i5++) {
                        iArr2[i5] = iVar.m23187a(3) + 1;
                        int a5 = iVar.m23187a(2);
                        if (a5 > 0) {
                            iVar.m23185b(8);
                        }
                        for (int i6 = 0; i6 < (1 << a5); i6++) {
                            iVar.m23185b(8);
                        }
                    }
                    iVar.m23185b(2);
                    int a6 = iVar.m23187a(4);
                    int i7 = 0;
                    int i8 = 0;
                    for (int i9 = 0; i9 < a4; i9++) {
                        i7 += iArr2[iArr[i9]];
                        while (i8 < i7) {
                            iVar.m23185b(a6);
                            i8++;
                        }
                    }
                    break;
                default:
                    throw new ParserException("floor type greater than 1 not decodable: " + a2);
            }
        }
    }

    /* renamed from: d */
    private static C2150a m23161d(VorbisBitArray iVar) throws ParserException {
        if (iVar.m23187a(24) == 5653314) {
            int a = iVar.m23187a(16);
            int a2 = iVar.m23187a(24);
            long[] jArr = new long[a2];
            boolean b = iVar.m23186b();
            long j = 0;
            if (!b) {
                boolean b2 = iVar.m23186b();
                for (int i = 0; i < jArr.length; i++) {
                    if (!b2) {
                        jArr[i] = iVar.m23187a(5) + 1;
                    } else if (iVar.m23186b()) {
                        jArr[i] = iVar.m23187a(5) + 1;
                    } else {
                        jArr[i] = 0;
                    }
                }
            } else {
                int a3 = iVar.m23187a(5) + 1;
                int i2 = 0;
                while (i2 < jArr.length) {
                    int a4 = iVar.m23187a(m23171a(a2 - i2));
                    int i3 = i2;
                    for (int i4 = 0; i4 < a4 && i3 < jArr.length; i4++) {
                        jArr[i3] = a3;
                        i3++;
                    }
                    a3++;
                    i2 = i3;
                }
            }
            int a5 = iVar.m23187a(4);
            if (a5 <= 2) {
                if (a5 == 1 || a5 == 2) {
                    iVar.m23185b(32);
                    iVar.m23185b(32);
                    int a6 = iVar.m23187a(4) + 1;
                    iVar.m23185b(1);
                    if (a5 != 1) {
                        j = a2 * a;
                    } else if (a != 0) {
                        j = m23168a(a2, a);
                    }
                    iVar.m23185b((int) (j * a6));
                }
                return new C2150a(a, a2, jArr, a5, b);
            }
            throw new ParserException("lookup type greater than 2 not decodable: " + a5);
        }
        throw new ParserException("expected code book to start with [0x56, 0x43, 0x42] at " + iVar.m23184c());
    }

    /* renamed from: a */
    private static long m23168a(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    private VorbisUtil() {
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.k$a */
    /* loaded from: classes.dex */
    public static final class C2150a {

        /* renamed from: a */
        public final int f13951a;

        /* renamed from: b */
        public final int f13952b;

        /* renamed from: c */
        public final long[] f13953c;

        /* renamed from: d */
        public final int f13954d;

        /* renamed from: e */
        public final boolean f13955e;

        public C2150a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.f13951a = i;
            this.f13952b = i2;
            this.f13953c = jArr;
            this.f13954d = i3;
            this.f13955e = z;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.k$b */
    /* loaded from: classes.dex */
    public static final class C2151b {

        /* renamed from: a */
        public final String f13956a;

        /* renamed from: b */
        public final String[] f13957b;

        /* renamed from: c */
        public final int f13958c;

        public C2151b(String str, String[] strArr, int i) {
            this.f13956a = str;
            this.f13957b = strArr;
            this.f13958c = i;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.k$d */
    /* loaded from: classes.dex */
    public static final class C2153d {

        /* renamed from: a */
        public final long f13963a;

        /* renamed from: b */
        public final int f13964b;

        /* renamed from: c */
        public final long f13965c;

        /* renamed from: d */
        public final int f13966d;

        /* renamed from: e */
        public final int f13967e;

        /* renamed from: f */
        public final int f13968f;

        /* renamed from: g */
        public final int f13969g;

        /* renamed from: h */
        public final int f13970h;

        /* renamed from: i */
        public final boolean f13971i;

        /* renamed from: j */
        public final byte[] f13972j;

        public C2153d(long j, int i, long j2, int i2, int i3, int i4, int i5, int i6, boolean z, byte[] bArr) {
            this.f13963a = j;
            this.f13964b = i;
            this.f13965c = j2;
            this.f13966d = i2;
            this.f13967e = i3;
            this.f13968f = i4;
            this.f13969g = i5;
            this.f13970h = i6;
            this.f13971i = z;
            this.f13972j = bArr;
        }

        /* renamed from: a */
        public int m23160a() {
            int i = this.f13967e;
            return i == 0 ? (this.f13968f + this.f13966d) / 2 : i;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.k$c */
    /* loaded from: classes.dex */
    public static final class C2152c {

        /* renamed from: a */
        public final boolean f13959a;

        /* renamed from: b */
        public final int f13960b;

        /* renamed from: c */
        public final int f13961c;

        /* renamed from: d */
        public final int f13962d;

        public C2152c(boolean z, int i, int i2, int i3) {
            this.f13959a = z;
            this.f13960b = i;
            this.f13961c = i2;
            this.f13962d = i3;
        }
    }
}
