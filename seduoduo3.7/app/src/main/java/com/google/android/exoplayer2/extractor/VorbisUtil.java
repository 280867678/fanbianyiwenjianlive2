package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class VorbisUtil {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class CodeBook {

        /* renamed from: a */
        public final int f15104a;

        /* renamed from: b */
        public final int f15105b;

        /* renamed from: c */
        public final long[] f15106c;

        /* renamed from: d */
        public final int f15107d;

        /* renamed from: e */
        public final boolean f15108e;

        public CodeBook(int i, int i2, long[] jArr, int i3, boolean z) {
            this.f15104a = i;
            this.f15105b = i2;
            this.f15106c = jArr;
            this.f15107d = i3;
            this.f15108e = z;
        }
    }

    /* loaded from: classes.dex */
    public static final class CommentHeader {

        /* renamed from: a */
        public final String f15109a;

        /* renamed from: b */
        public final String[] f15110b;

        /* renamed from: c */
        public final int f15111c;

        public CommentHeader(String str, String[] strArr, int i) {
            this.f15109a = str;
            this.f15110b = strArr;
            this.f15111c = i;
        }
    }

    /* loaded from: classes.dex */
    public static final class Mode {

        /* renamed from: a */
        public final boolean f15112a;

        /* renamed from: b */
        public final int f15113b;

        /* renamed from: c */
        public final int f15114c;

        /* renamed from: d */
        public final int f15115d;

        public Mode(boolean z, int i, int i2, int i3) {
            this.f15112a = z;
            this.f15113b = i;
            this.f15114c = i2;
            this.f15115d = i3;
        }
    }

    /* loaded from: classes.dex */
    public static final class VorbisIdHeader {

        /* renamed from: a */
        public final int f15116a;

        /* renamed from: b */
        public final int f15117b;

        /* renamed from: c */
        public final int f15118c;

        /* renamed from: d */
        public final int f15119d;

        /* renamed from: e */
        public final int f15120e;

        /* renamed from: f */
        public final int f15121f;

        /* renamed from: g */
        public final int f15122g;

        /* renamed from: h */
        public final int f15123h;

        /* renamed from: i */
        public final boolean f15124i;

        /* renamed from: j */
        public final byte[] f15125j;

        public VorbisIdHeader(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, byte[] bArr) {
            this.f15116a = i;
            this.f15117b = i2;
            this.f15118c = i3;
            this.f15119d = i4;
            this.f15120e = i5;
            this.f15121f = i6;
            this.f15122g = i7;
            this.f15123h = i8;
            this.f15124i = z;
            this.f15125j = bArr;
        }
    }

    /* renamed from: a */
    public static int m29308a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* renamed from: a */
    public static CommentHeader m29303a(ParsableByteArray parsableByteArray) throws ParserException {
        return m29301a(parsableByteArray, true, true);
    }

    /* renamed from: b */
    public static VorbisIdHeader m29299b(ParsableByteArray parsableByteArray) throws ParserException {
        boolean z = false;
        m29306a(1, parsableByteArray, false);
        int q = parsableByteArray.m25487q();
        int w = parsableByteArray.m25481w();
        int q2 = parsableByteArray.m25487q();
        int m = parsableByteArray.m25491m();
        if (m <= 0) {
            m = -1;
        }
        int m2 = parsableByteArray.m25491m();
        if (m2 <= 0) {
            m2 = -1;
        }
        int m3 = parsableByteArray.m25491m();
        if (m3 <= 0) {
            m3 = -1;
        }
        int w2 = parsableByteArray.m25481w();
        int pow = (int) Math.pow(2.0d, w2 & 15);
        int pow2 = (int) Math.pow(2.0d, (w2 & TbsListener.ErrorCode.TPATCH_VERSION_FAILED) >> 4);
        if ((parsableByteArray.m25481w() & 1) > 0) {
            z = true;
        }
        return new VorbisIdHeader(q, w, q2, m, m2, m3, pow, pow2, z, Arrays.copyOf(parsableByteArray.m25506c(), parsableByteArray.m25502e()));
    }

    /* renamed from: c */
    public static Mode[] m29298c(VorbisBitArray vorbisBitArray) {
        int a = vorbisBitArray.m29312a(6) + 1;
        Mode[] modeArr = new Mode[a];
        for (int i = 0; i < a; i++) {
            modeArr[i] = new Mode(vorbisBitArray.m29309c(), vorbisBitArray.m29312a(16), vorbisBitArray.m29312a(16), vorbisBitArray.m29312a(8));
        }
        return modeArr;
    }

    /* renamed from: d */
    public static void m29297d(VorbisBitArray vorbisBitArray) throws ParserException {
        int a = vorbisBitArray.m29312a(6) + 1;
        for (int i = 0; i < a; i++) {
            if (vorbisBitArray.m29312a(16) <= 2) {
                vorbisBitArray.m29310b(24);
                vorbisBitArray.m29310b(24);
                vorbisBitArray.m29310b(24);
                int a2 = vorbisBitArray.m29312a(6) + 1;
                vorbisBitArray.m29310b(8);
                int[] iArr = new int[a2];
                for (int i2 = 0; i2 < a2; i2++) {
                    iArr[i2] = ((vorbisBitArray.m29309c() ? vorbisBitArray.m29312a(5) : 0) * 8) + vorbisBitArray.m29312a(3);
                }
                for (int i3 = 0; i3 < a2; i3++) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        if ((iArr[i3] & (1 << i4)) != 0) {
                            vorbisBitArray.m29310b(8);
                        }
                    }
                }
            } else {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
        }
    }

    /* renamed from: a */
    public static CommentHeader m29301a(ParsableByteArray parsableByteArray, boolean z, boolean z2) throws ParserException {
        if (z) {
            m29306a(3, parsableByteArray, false);
        }
        String c = parsableByteArray.m25505c((int) parsableByteArray.m25488p());
        int length = 11 + c.length();
        long p = parsableByteArray.m25488p();
        String[] strArr = new String[(int) p];
        int i = length + 4;
        for (int i2 = 0; i2 < p; i2++) {
            strArr[i2] = parsableByteArray.m25505c((int) parsableByteArray.m25488p());
            i = i + 4 + strArr[i2].length();
        }
        if (!z2 || (parsableByteArray.m25481w() & 1) != 0) {
            return new CommentHeader(c, strArr, i + 1);
        }
        throw new ParserException("framing bit expected to be set");
    }

    /* renamed from: a */
    public static boolean m29306a(int i, ParsableByteArray parsableByteArray, boolean z) throws ParserException {
        if (parsableByteArray.m25516a() < 7) {
            if (z) {
                return false;
            }
            int a = parsableByteArray.m25516a();
            StringBuilder sb = new StringBuilder(29);
            sb.append("too short header: ");
            sb.append(a);
            throw new ParserException(sb.toString());
        } else if (parsableByteArray.m25481w() != i) {
            if (z) {
                return false;
            }
            String valueOf = String.valueOf(Integer.toHexString(i));
            throw new ParserException(valueOf.length() != 0 ? "expected header type ".concat(valueOf) : new String("expected header type "));
        } else if (parsableByteArray.m25481w() == 118 && parsableByteArray.m25481w() == 111 && parsableByteArray.m25481w() == 114 && parsableByteArray.m25481w() == 98 && parsableByteArray.m25481w() == 105 && parsableByteArray.m25481w() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        }
    }

    /* renamed from: b */
    public static void m29300b(VorbisBitArray vorbisBitArray) throws ParserException {
        int a = vorbisBitArray.m29312a(6) + 1;
        for (int i = 0; i < a; i++) {
            int a2 = vorbisBitArray.m29312a(16);
            if (a2 == 0) {
                vorbisBitArray.m29310b(8);
                vorbisBitArray.m29310b(16);
                vorbisBitArray.m29310b(16);
                vorbisBitArray.m29310b(6);
                vorbisBitArray.m29310b(8);
                int a3 = vorbisBitArray.m29312a(4) + 1;
                for (int i2 = 0; i2 < a3; i2++) {
                    vorbisBitArray.m29310b(8);
                }
            } else if (a2 == 1) {
                int a4 = vorbisBitArray.m29312a(5);
                int[] iArr = new int[a4];
                int i3 = -1;
                for (int i4 = 0; i4 < a4; i4++) {
                    iArr[i4] = vorbisBitArray.m29312a(4);
                    if (iArr[i4] > i3) {
                        i3 = iArr[i4];
                    }
                }
                int[] iArr2 = new int[i3 + 1];
                for (int i5 = 0; i5 < iArr2.length; i5++) {
                    iArr2[i5] = vorbisBitArray.m29312a(3) + 1;
                    int a5 = vorbisBitArray.m29312a(2);
                    if (a5 > 0) {
                        vorbisBitArray.m29310b(8);
                    }
                    for (int i6 = 0; i6 < (1 << a5); i6++) {
                        vorbisBitArray.m29310b(8);
                    }
                }
                vorbisBitArray.m29310b(2);
                int a6 = vorbisBitArray.m29312a(4);
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < a4; i9++) {
                    i7 += iArr2[iArr[i9]];
                    while (i8 < i7) {
                        vorbisBitArray.m29310b(a6);
                        i8++;
                    }
                }
            } else {
                StringBuilder sb = new StringBuilder(52);
                sb.append("floor type greater than 1 not decodable: ");
                sb.append(a2);
                throw new ParserException(sb.toString());
            }
        }
    }

    /* renamed from: a */
    public static Mode[] m29302a(ParsableByteArray parsableByteArray, int i) throws ParserException {
        m29306a(5, parsableByteArray, false);
        int w = parsableByteArray.m25481w() + 1;
        VorbisBitArray vorbisBitArray = new VorbisBitArray(parsableByteArray.m25506c());
        vorbisBitArray.m29310b(parsableByteArray.m25504d() * 8);
        for (int i2 = 0; i2 < w; i2++) {
            m29304a(vorbisBitArray);
        }
        int a = vorbisBitArray.m29312a(6) + 1;
        for (int i3 = 0; i3 < a; i3++) {
            if (vorbisBitArray.m29312a(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        m29300b(vorbisBitArray);
        m29297d(vorbisBitArray);
        m29307a(i, vorbisBitArray);
        Mode[] c = m29298c(vorbisBitArray);
        if (vorbisBitArray.m29309c()) {
            return c;
        }
        throw new ParserException("framing bit after modes not set as expected");
    }

    /* renamed from: a */
    public static void m29307a(int i, VorbisBitArray vorbisBitArray) throws ParserException {
        int a = vorbisBitArray.m29312a(6) + 1;
        for (int i2 = 0; i2 < a; i2++) {
            int a2 = vorbisBitArray.m29312a(16);
            if (a2 != 0) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("mapping type other than 0 not supported: ");
                sb.append(a2);
                Log.m25596b("VorbisUtil", sb.toString());
            } else {
                int a3 = vorbisBitArray.m29309c() ? vorbisBitArray.m29312a(4) + 1 : 1;
                if (vorbisBitArray.m29309c()) {
                    int a4 = vorbisBitArray.m29312a(8) + 1;
                    for (int i3 = 0; i3 < a4; i3++) {
                        int i4 = i - 1;
                        vorbisBitArray.m29310b(m29308a(i4));
                        vorbisBitArray.m29310b(m29308a(i4));
                    }
                }
                if (vorbisBitArray.m29312a(2) == 0) {
                    if (a3 > 1) {
                        for (int i5 = 0; i5 < i; i5++) {
                            vorbisBitArray.m29310b(4);
                        }
                    }
                    for (int i6 = 0; i6 < a3; i6++) {
                        vorbisBitArray.m29310b(8);
                        vorbisBitArray.m29310b(8);
                        vorbisBitArray.m29310b(8);
                    }
                } else {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
            }
        }
    }

    /* renamed from: a */
    public static CodeBook m29304a(VorbisBitArray vorbisBitArray) throws ParserException {
        if (vorbisBitArray.m29312a(24) == 5653314) {
            int a = vorbisBitArray.m29312a(16);
            int a2 = vorbisBitArray.m29312a(24);
            long[] jArr = new long[a2];
            boolean c = vorbisBitArray.m29309c();
            long j = 0;
            if (!c) {
                boolean c2 = vorbisBitArray.m29309c();
                for (int i = 0; i < jArr.length; i++) {
                    if (!c2) {
                        jArr[i] = vorbisBitArray.m29312a(5) + 1;
                    } else if (vorbisBitArray.m29309c()) {
                        jArr[i] = vorbisBitArray.m29312a(5) + 1;
                    } else {
                        jArr[i] = 0;
                    }
                }
            } else {
                int a3 = vorbisBitArray.m29312a(5) + 1;
                int i2 = 0;
                while (i2 < jArr.length) {
                    int a4 = vorbisBitArray.m29312a(m29308a(a2 - i2));
                    int i3 = i2;
                    for (int i4 = 0; i4 < a4 && i3 < jArr.length; i4++) {
                        jArr[i3] = a3;
                        i3++;
                    }
                    a3++;
                    i2 = i3;
                }
            }
            int a5 = vorbisBitArray.m29312a(4);
            if (a5 <= 2) {
                if (a5 == 1 || a5 == 2) {
                    vorbisBitArray.m29310b(32);
                    vorbisBitArray.m29310b(32);
                    int a6 = vorbisBitArray.m29312a(4) + 1;
                    vorbisBitArray.m29310b(1);
                    if (a5 != 1) {
                        j = a2 * a;
                    } else if (a != 0) {
                        j = m29305a(a2, a);
                    }
                    vorbisBitArray.m29310b((int) (j * a6));
                }
                return new CodeBook(a, a2, jArr, a5, c);
            }
            StringBuilder sb = new StringBuilder(53);
            sb.append("lookup type greater than 2 not decodable: ");
            sb.append(a5);
            throw new ParserException(sb.toString());
        }
        int b = vorbisBitArray.m29311b();
        StringBuilder sb2 = new StringBuilder(66);
        sb2.append("expected code book to start with [0x56, 0x43, 0x42] at ");
        sb2.append(b);
        throw new ParserException(sb2.toString());
    }

    /* renamed from: a */
    public static long m29305a(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }
}
