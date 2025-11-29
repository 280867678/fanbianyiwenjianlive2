package com.google.android.exoplayer2.extractor.p200d;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.C6836r;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.d.k */
/* loaded from: classes4.dex */
final class C6133k {

    /* renamed from: a */
    private static final String f18422a = "VorbisUtil";

    /* renamed from: a */
    public static int m50462a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* renamed from: a */
    public static C6137d m50457a(C6836r rVar) throws ParserException {
        m50460a(1, rVar, false);
        long r = rVar.m47578r();
        int h = rVar.m47588h();
        long r2 = rVar.m47578r();
        int t = rVar.m47576t();
        int t2 = rVar.m47576t();
        int t3 = rVar.m47576t();
        int h2 = rVar.m47588h();
        return new C6137d(r, h, r2, t, t2, t3, (int) Math.pow(2.0d, h2 & 15), (int) Math.pow(2.0d, (h2 & 240) >> 4), (rVar.m47588h() & 1) > 0, Arrays.copyOf(rVar.f22633a, rVar.m47597c()));
    }

    /* renamed from: b */
    public static C6135b m50454b(C6836r rVar) throws ParserException {
        m50460a(3, rVar, false);
        String e = rVar.m47592e((int) rVar.m47578r());
        int length = 11 + e.length();
        long r = rVar.m47578r();
        String[] strArr = new String[(int) r];
        int i = length + 4;
        for (int i2 = 0; i2 < r; i2++) {
            strArr[i2] = rVar.m47592e((int) rVar.m47578r());
            i = i + 4 + strArr[i2].length();
        }
        if ((rVar.m47588h() & 1) != 0) {
            return new C6135b(e, strArr, i + 1);
        }
        throw new ParserException("framing bit expected to be set");
    }

    /* renamed from: a */
    public static boolean m50460a(int i, C6836r rVar, boolean z) throws ParserException {
        if (rVar.m47599b() < 7) {
            if (z) {
                return false;
            }
            throw new ParserException("too short header: " + rVar.m47599b());
        } else if (rVar.m47588h() != i) {
            if (z) {
                return false;
            }
            throw new ParserException("expected header type " + Integer.toHexString(i));
        } else if (rVar.m47588h() == 118 && rVar.m47588h() == 111 && rVar.m47588h() == 114 && rVar.m47588h() == 98 && rVar.m47588h() == 105 && rVar.m47588h() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        }
    }

    /* renamed from: a */
    public static C6136c[] m50456a(C6836r rVar, int i) throws ParserException {
        m50460a(5, rVar, false);
        int h = rVar.m47588h() + 1;
        C6130i iVar = new C6130i(rVar.f22633a);
        iVar.m50476b(rVar.m47595d() * 8);
        for (int i2 = 0; i2 < h; i2++) {
            m50452d(iVar);
        }
        int a = iVar.m50478a(6) + 1;
        for (int i3 = 0; i3 < a; i3++) {
            if (iVar.m50478a(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        m50453c(iVar);
        m50455b(iVar);
        m50461a(i, iVar);
        C6136c[] a2 = m50458a(iVar);
        if (iVar.m50477b()) {
            return a2;
        }
        throw new ParserException("framing bit after modes not set as expected");
    }

    /* renamed from: a */
    private static C6136c[] m50458a(C6130i iVar) {
        int a = iVar.m50478a(6) + 1;
        C6136c[] cVarArr = new C6136c[a];
        for (int i = 0; i < a; i++) {
            cVarArr[i] = new C6136c(iVar.m50477b(), iVar.m50478a(16), iVar.m50478a(16), iVar.m50478a(8));
        }
        return cVarArr;
    }

    /* renamed from: a */
    private static void m50461a(int i, C6130i iVar) throws ParserException {
        int a = iVar.m50478a(6) + 1;
        for (int i2 = 0; i2 < a; i2++) {
            int a2 = iVar.m50478a(16);
            if (a2 != 0) {
                Log.e(f18422a, "mapping type other than 0 not supported: " + a2);
            } else {
                int a3 = iVar.m50477b() ? iVar.m50478a(4) + 1 : 1;
                if (iVar.m50477b()) {
                    int a4 = iVar.m50478a(8) + 1;
                    for (int i3 = 0; i3 < a4; i3++) {
                        int i4 = i - 1;
                        iVar.m50476b(m50462a(i4));
                        iVar.m50476b(m50462a(i4));
                    }
                }
                if (iVar.m50478a(2) == 0) {
                    if (a3 > 1) {
                        for (int i5 = 0; i5 < i; i5++) {
                            iVar.m50476b(4);
                        }
                    }
                    for (int i6 = 0; i6 < a3; i6++) {
                        iVar.m50476b(8);
                        iVar.m50476b(8);
                        iVar.m50476b(8);
                    }
                } else {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
            }
        }
    }

    /* renamed from: b */
    private static void m50455b(C6130i iVar) throws ParserException {
        int a = iVar.m50478a(6) + 1;
        for (int i = 0; i < a; i++) {
            if (iVar.m50478a(16) <= 2) {
                iVar.m50476b(24);
                iVar.m50476b(24);
                iVar.m50476b(24);
                int a2 = iVar.m50478a(6) + 1;
                iVar.m50476b(8);
                int[] iArr = new int[a2];
                for (int i2 = 0; i2 < a2; i2++) {
                    iArr[i2] = ((iVar.m50477b() ? iVar.m50478a(5) : 0) * 8) + iVar.m50478a(3);
                }
                for (int i3 = 0; i3 < a2; i3++) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        if ((iArr[i3] & (1 << i4)) != 0) {
                            iVar.m50476b(8);
                        }
                    }
                }
            } else {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
        }
    }

    /* renamed from: c */
    private static void m50453c(C6130i iVar) throws ParserException {
        int a = iVar.m50478a(6) + 1;
        for (int i = 0; i < a; i++) {
            int a2 = iVar.m50478a(16);
            if (a2 == 0) {
                iVar.m50476b(8);
                iVar.m50476b(16);
                iVar.m50476b(16);
                iVar.m50476b(6);
                iVar.m50476b(8);
                int a3 = iVar.m50478a(4) + 1;
                for (int i2 = 0; i2 < a3; i2++) {
                    iVar.m50476b(8);
                }
            } else if (a2 == 1) {
                int a4 = iVar.m50478a(5);
                int[] iArr = new int[a4];
                int i3 = -1;
                for (int i4 = 0; i4 < a4; i4++) {
                    iArr[i4] = iVar.m50478a(4);
                    if (iArr[i4] > i3) {
                        i3 = iArr[i4];
                    }
                }
                int[] iArr2 = new int[i3 + 1];
                for (int i5 = 0; i5 < iArr2.length; i5++) {
                    iArr2[i5] = iVar.m50478a(3) + 1;
                    int a5 = iVar.m50478a(2);
                    if (a5 > 0) {
                        iVar.m50476b(8);
                    }
                    for (int i6 = 0; i6 < (1 << a5); i6++) {
                        iVar.m50476b(8);
                    }
                }
                iVar.m50476b(2);
                int a6 = iVar.m50478a(4);
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < a4; i9++) {
                    i7 += iArr2[iArr[i9]];
                    while (i8 < i7) {
                        iVar.m50476b(a6);
                        i8++;
                    }
                }
            } else {
                throw new ParserException("floor type greater than 1 not decodable: " + a2);
            }
        }
    }

    /* renamed from: d */
    private static C6134a m50452d(C6130i iVar) throws ParserException {
        if (iVar.m50478a(24) == 5653314) {
            int a = iVar.m50478a(16);
            int a2 = iVar.m50478a(24);
            long[] jArr = new long[a2];
            boolean b = iVar.m50477b();
            long j = 0;
            if (!b) {
                boolean b2 = iVar.m50477b();
                for (int i = 0; i < jArr.length; i++) {
                    if (!b2) {
                        jArr[i] = iVar.m50478a(5) + 1;
                    } else if (iVar.m50477b()) {
                        jArr[i] = iVar.m50478a(5) + 1;
                    } else {
                        jArr[i] = 0;
                    }
                }
            } else {
                int a3 = iVar.m50478a(5) + 1;
                int i2 = 0;
                while (i2 < jArr.length) {
                    int a4 = iVar.m50478a(m50462a(a2 - i2));
                    int i3 = i2;
                    for (int i4 = 0; i4 < a4 && i3 < jArr.length; i4++) {
                        jArr[i3] = a3;
                        i3++;
                    }
                    a3++;
                    i2 = i3;
                }
            }
            int a5 = iVar.m50478a(4);
            if (a5 <= 2) {
                if (a5 == 1 || a5 == 2) {
                    iVar.m50476b(32);
                    iVar.m50476b(32);
                    int a6 = iVar.m50478a(4) + 1;
                    iVar.m50476b(1);
                    if (a5 != 1) {
                        j = a2 * a;
                    } else if (a != 0) {
                        j = m50459a(a2, a);
                    }
                    iVar.m50476b((int) (j * a6));
                }
                return new C6134a(a, a2, jArr, a5, b);
            }
            throw new ParserException("lookup type greater than 2 not decodable: " + a5);
        }
        throw new ParserException("expected code book to start with [0x56, 0x43, 0x42] at " + iVar.m50475c());
    }

    /* renamed from: a */
    private static long m50459a(long j, long j2) {
        double d = j2;
        Double.isNaN(d);
        return (long) Math.floor(Math.pow(j, 1.0d / d));
    }

    private C6133k() {
    }

    /* renamed from: com.google.android.exoplayer2.extractor.d.k$a */
    /* loaded from: classes4.dex */
    public static final class C6134a {

        /* renamed from: a */
        public final int f18423a;

        /* renamed from: b */
        public final int f18424b;

        /* renamed from: c */
        public final long[] f18425c;

        /* renamed from: d */
        public final int f18426d;

        /* renamed from: e */
        public final boolean f18427e;

        public C6134a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.f18423a = i;
            this.f18424b = i2;
            this.f18425c = jArr;
            this.f18426d = i3;
            this.f18427e = z;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.d.k$b */
    /* loaded from: classes4.dex */
    public static final class C6135b {

        /* renamed from: a */
        public final String f18428a;

        /* renamed from: b */
        public final String[] f18429b;

        /* renamed from: c */
        public final int f18430c;

        public C6135b(String str, String[] strArr, int i) {
            this.f18428a = str;
            this.f18429b = strArr;
            this.f18430c = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.d.k$d */
    /* loaded from: classes4.dex */
    public static final class C6137d {

        /* renamed from: a */
        public final long f18435a;

        /* renamed from: b */
        public final int f18436b;

        /* renamed from: c */
        public final long f18437c;

        /* renamed from: d */
        public final int f18438d;

        /* renamed from: e */
        public final int f18439e;

        /* renamed from: f */
        public final int f18440f;

        /* renamed from: g */
        public final int f18441g;

        /* renamed from: h */
        public final int f18442h;

        /* renamed from: i */
        public final boolean f18443i;

        /* renamed from: j */
        public final byte[] f18444j;

        public C6137d(long j, int i, long j2, int i2, int i3, int i4, int i5, int i6, boolean z, byte[] bArr) {
            this.f18435a = j;
            this.f18436b = i;
            this.f18437c = j2;
            this.f18438d = i2;
            this.f18439e = i3;
            this.f18440f = i4;
            this.f18441g = i5;
            this.f18442h = i6;
            this.f18443i = z;
            this.f18444j = bArr;
        }

        /* renamed from: a */
        public int m50451a() {
            int i = this.f18439e;
            return i == 0 ? (this.f18440f + this.f18438d) / 2 : i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.d.k$c */
    /* loaded from: classes4.dex */
    public static final class C6136c {

        /* renamed from: a */
        public final boolean f18431a;

        /* renamed from: b */
        public final int f18432b;

        /* renamed from: c */
        public final int f18433c;

        /* renamed from: d */
        public final int f18434d;

        public C6136c(boolean z, int i, int i2, int i3) {
            this.f18431a = z;
            this.f18432b = i;
            this.f18433c = i2;
            this.f18434d = i3;
        }
    }
}
