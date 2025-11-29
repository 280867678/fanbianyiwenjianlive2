package com.google.android.exoplayer2.extractor.p185b;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.b.k */
/* loaded from: classes.dex */
final class VorbisUtil {

    /* renamed from: a */
    private static final String f15976a = "VorbisUtil";

    /* renamed from: a */
    public static int m25756a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* renamed from: a */
    public static C2515d m25751a(ParsableByteArray qVar) throws ParserException {
        m25754a(1, qVar, false);
        long r = qVar.m22757r();
        int h = qVar.m22767h();
        long r2 = qVar.m22757r();
        int t = qVar.m22755t();
        int t2 = qVar.m22755t();
        int t3 = qVar.m22755t();
        int h2 = qVar.m22767h();
        return new C2515d(r, h, r2, t, t2, t3, (int) Math.pow(2.0d, h2 & 15), (int) Math.pow(2.0d, (h2 & PsExtractor.f17129i) >> 4), (qVar.m22767h() & 1) > 0, Arrays.copyOf(qVar.f20508a, qVar.m22776c()));
    }

    /* renamed from: b */
    public static C2513b m25748b(ParsableByteArray qVar) throws ParserException {
        m25754a(3, qVar, false);
        String e = qVar.m22771e((int) qVar.m22757r());
        int length = 11 + e.length();
        long r = qVar.m22757r();
        String[] strArr = new String[(int) r];
        int i = length + 4;
        for (int i2 = 0; i2 < r; i2++) {
            strArr[i2] = qVar.m22771e((int) qVar.m22757r());
            i = i + 4 + strArr[i2].length();
        }
        if ((qVar.m22767h() & 1) != 0) {
            return new C2513b(e, strArr, i + 1);
        }
        throw new ParserException("framing bit expected to be set");
    }

    /* renamed from: a */
    public static boolean m25754a(int i, ParsableByteArray qVar, boolean z) throws ParserException {
        if (qVar.m22778b() < 7) {
            if (z) {
                return false;
            }
            throw new ParserException("too short header: " + qVar.m22778b());
        } else if (qVar.m22767h() != i) {
            if (z) {
                return false;
            }
            throw new ParserException("expected header type " + Integer.toHexString(i));
        } else if (qVar.m22767h() == 118 && qVar.m22767h() == 111 && qVar.m22767h() == 114 && qVar.m22767h() == 98 && qVar.m22767h() == 105 && qVar.m22767h() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        }
    }

    /* renamed from: a */
    public static C2514c[] m25750a(ParsableByteArray qVar, int i) throws ParserException {
        m25754a(5, qVar, false);
        int h = qVar.m22767h() + 1;
        VorbisBitArray iVar = new VorbisBitArray(qVar.f20508a);
        iVar.m25770b(qVar.m22774d() * 8);
        for (int i2 = 0; i2 < h; i2++) {
            m25746d(iVar);
        }
        int a = iVar.m25772a(6) + 1;
        for (int i3 = 0; i3 < a; i3++) {
            if (iVar.m25772a(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        m25747c(iVar);
        m25749b(iVar);
        m25755a(i, iVar);
        C2514c[] a2 = m25752a(iVar);
        if (iVar.m25771b()) {
            return a2;
        }
        throw new ParserException("framing bit after modes not set as expected");
    }

    /* renamed from: a */
    private static C2514c[] m25752a(VorbisBitArray iVar) {
        int a = iVar.m25772a(6) + 1;
        C2514c[] cVarArr = new C2514c[a];
        for (int i = 0; i < a; i++) {
            cVarArr[i] = new C2514c(iVar.m25771b(), iVar.m25772a(16), iVar.m25772a(16), iVar.m25772a(8));
        }
        return cVarArr;
    }

    /* renamed from: a */
    private static void m25755a(int i, VorbisBitArray iVar) throws ParserException {
        int a = iVar.m25772a(6) + 1;
        for (int i2 = 0; i2 < a; i2++) {
            int a2 = iVar.m25772a(16);
            if (a2 != 0) {
                Log.e(f15976a, "mapping type other than 0 not supported: " + a2);
            } else {
                int a3 = iVar.m25771b() ? iVar.m25772a(4) + 1 : 1;
                if (iVar.m25771b()) {
                    int a4 = iVar.m25772a(8) + 1;
                    for (int i3 = 0; i3 < a4; i3++) {
                        int i4 = i - 1;
                        iVar.m25770b(m25756a(i4));
                        iVar.m25770b(m25756a(i4));
                    }
                }
                if (iVar.m25772a(2) == 0) {
                    if (a3 > 1) {
                        for (int i5 = 0; i5 < i; i5++) {
                            iVar.m25770b(4);
                        }
                    }
                    for (int i6 = 0; i6 < a3; i6++) {
                        iVar.m25770b(8);
                        iVar.m25770b(8);
                        iVar.m25770b(8);
                    }
                } else {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
            }
        }
    }

    /* renamed from: b */
    private static void m25749b(VorbisBitArray iVar) throws ParserException {
        int a = iVar.m25772a(6) + 1;
        for (int i = 0; i < a; i++) {
            if (iVar.m25772a(16) <= 2) {
                iVar.m25770b(24);
                iVar.m25770b(24);
                iVar.m25770b(24);
                int a2 = iVar.m25772a(6) + 1;
                iVar.m25770b(8);
                int[] iArr = new int[a2];
                for (int i2 = 0; i2 < a2; i2++) {
                    iArr[i2] = ((iVar.m25771b() ? iVar.m25772a(5) : 0) * 8) + iVar.m25772a(3);
                }
                for (int i3 = 0; i3 < a2; i3++) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        if ((iArr[i3] & (1 << i4)) != 0) {
                            iVar.m25770b(8);
                        }
                    }
                }
            } else {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
        }
    }

    /* renamed from: c */
    private static void m25747c(VorbisBitArray iVar) throws ParserException {
        int a = iVar.m25772a(6) + 1;
        for (int i = 0; i < a; i++) {
            int a2 = iVar.m25772a(16);
            switch (a2) {
                case 0:
                    iVar.m25770b(8);
                    iVar.m25770b(16);
                    iVar.m25770b(16);
                    iVar.m25770b(6);
                    iVar.m25770b(8);
                    int a3 = iVar.m25772a(4) + 1;
                    for (int i2 = 0; i2 < a3; i2++) {
                        iVar.m25770b(8);
                    }
                    break;
                case 1:
                    int a4 = iVar.m25772a(5);
                    int[] iArr = new int[a4];
                    int i3 = -1;
                    for (int i4 = 0; i4 < a4; i4++) {
                        iArr[i4] = iVar.m25772a(4);
                        if (iArr[i4] > i3) {
                            i3 = iArr[i4];
                        }
                    }
                    int[] iArr2 = new int[i3 + 1];
                    for (int i5 = 0; i5 < iArr2.length; i5++) {
                        iArr2[i5] = iVar.m25772a(3) + 1;
                        int a5 = iVar.m25772a(2);
                        if (a5 > 0) {
                            iVar.m25770b(8);
                        }
                        for (int i6 = 0; i6 < (1 << a5); i6++) {
                            iVar.m25770b(8);
                        }
                    }
                    iVar.m25770b(2);
                    int a6 = iVar.m25772a(4);
                    int i7 = 0;
                    int i8 = 0;
                    for (int i9 = 0; i9 < a4; i9++) {
                        i7 += iArr2[iArr[i9]];
                        while (i8 < i7) {
                            iVar.m25770b(a6);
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
    private static C2512a m25746d(VorbisBitArray iVar) throws ParserException {
        if (iVar.m25772a(24) == 5653314) {
            int a = iVar.m25772a(16);
            int a2 = iVar.m25772a(24);
            long[] jArr = new long[a2];
            boolean b = iVar.m25771b();
            long j = 0;
            if (!b) {
                boolean b2 = iVar.m25771b();
                for (int i = 0; i < jArr.length; i++) {
                    if (!b2) {
                        jArr[i] = iVar.m25772a(5) + 1;
                    } else if (iVar.m25771b()) {
                        jArr[i] = iVar.m25772a(5) + 1;
                    } else {
                        jArr[i] = 0;
                    }
                }
            } else {
                int a3 = iVar.m25772a(5) + 1;
                int i2 = 0;
                while (i2 < jArr.length) {
                    int a4 = iVar.m25772a(m25756a(a2 - i2));
                    int i3 = i2;
                    for (int i4 = 0; i4 < a4 && i3 < jArr.length; i4++) {
                        jArr[i3] = a3;
                        i3++;
                    }
                    a3++;
                    i2 = i3;
                }
            }
            int a5 = iVar.m25772a(4);
            if (a5 <= 2) {
                if (a5 == 1 || a5 == 2) {
                    iVar.m25770b(32);
                    iVar.m25770b(32);
                    int a6 = iVar.m25772a(4) + 1;
                    iVar.m25770b(1);
                    if (a5 != 1) {
                        j = a2 * a;
                    } else if (a != 0) {
                        j = m25753a(a2, a);
                    }
                    iVar.m25770b((int) (j * a6));
                }
                return new C2512a(a, a2, jArr, a5, b);
            }
            throw new ParserException("lookup type greater than 2 not decodable: " + a5);
        }
        throw new ParserException("expected code book to start with [0x56, 0x43, 0x42] at " + iVar.m25769c());
    }

    /* renamed from: a */
    private static long m25753a(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    private VorbisUtil() {
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.k$a */
    /* loaded from: classes.dex */
    public static final class C2512a {

        /* renamed from: a */
        public final int f15977a;

        /* renamed from: b */
        public final int f15978b;

        /* renamed from: c */
        public final long[] f15979c;

        /* renamed from: d */
        public final int f15980d;

        /* renamed from: e */
        public final boolean f15981e;

        public C2512a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.f15977a = i;
            this.f15978b = i2;
            this.f15979c = jArr;
            this.f15980d = i3;
            this.f15981e = z;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.k$b */
    /* loaded from: classes.dex */
    public static final class C2513b {

        /* renamed from: a */
        public final String f15982a;

        /* renamed from: b */
        public final String[] f15983b;

        /* renamed from: c */
        public final int f15984c;

        public C2513b(String str, String[] strArr, int i) {
            this.f15982a = str;
            this.f15983b = strArr;
            this.f15984c = i;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.k$d */
    /* loaded from: classes.dex */
    public static final class C2515d {

        /* renamed from: a */
        public final long f15989a;

        /* renamed from: b */
        public final int f15990b;

        /* renamed from: c */
        public final long f15991c;

        /* renamed from: d */
        public final int f15992d;

        /* renamed from: e */
        public final int f15993e;

        /* renamed from: f */
        public final int f15994f;

        /* renamed from: g */
        public final int f15995g;

        /* renamed from: h */
        public final int f15996h;

        /* renamed from: i */
        public final boolean f15997i;

        /* renamed from: j */
        public final byte[] f15998j;

        public C2515d(long j, int i, long j2, int i2, int i3, int i4, int i5, int i6, boolean z, byte[] bArr) {
            this.f15989a = j;
            this.f15990b = i;
            this.f15991c = j2;
            this.f15992d = i2;
            this.f15993e = i3;
            this.f15994f = i4;
            this.f15995g = i5;
            this.f15996h = i6;
            this.f15997i = z;
            this.f15998j = bArr;
        }

        /* renamed from: a */
        public int m25745a() {
            int i = this.f15993e;
            return i == 0 ? (this.f15994f + this.f15992d) / 2 : i;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.k$c */
    /* loaded from: classes.dex */
    public static final class C2514c {

        /* renamed from: a */
        public final boolean f15985a;

        /* renamed from: b */
        public final int f15986b;

        /* renamed from: c */
        public final int f15987c;

        /* renamed from: d */
        public final int f15988d;

        public C2514c(boolean z, int i, int i2, int i3) {
            this.f15985a = z;
            this.f15986b = i;
            this.f15987c = i2;
            this.f15988d = i3;
        }
    }
}
