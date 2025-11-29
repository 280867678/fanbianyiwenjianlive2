package com.google.zxing.qrcode.decoder;

import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

/* compiled from: Version.java */
/* renamed from: com.google.zxing.qrcode.decoder.h */
/* loaded from: classes2.dex */
public final class C4675h {

    /* renamed from: a */
    private static final int[] f26528a = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* renamed from: b */
    private static final C4675h[] f26529b = m14874f();

    /* renamed from: c */
    private final int f26530c;

    /* renamed from: d */
    private final int[] f26531d;

    /* renamed from: e */
    private final C4677b[] f26532e;

    /* renamed from: f */
    private final int f26533f;

    private C4675h(int i, int[] iArr, C4677b... bVarArr) {
        C4676a[] d;
        this.f26530c = i;
        this.f26531d = iArr;
        this.f26532e = bVarArr;
        int a = bVarArr[0].m14871a();
        int i2 = 0;
        for (C4676a aVar : bVarArr[0].m14868d()) {
            i2 += aVar.m14873a() * (aVar.m14872b() + a);
        }
        this.f26533f = i2;
    }

    /* renamed from: a */
    public int m14883a() {
        return this.f26530c;
    }

    /* renamed from: b */
    public int[] m14880b() {
        return this.f26531d;
    }

    /* renamed from: c */
    public int m14878c() {
        return this.f26533f;
    }

    /* renamed from: d */
    public int m14876d() {
        return (this.f26530c * 4) + 17;
    }

    /* renamed from: a */
    public C4677b m14881a(ErrorCorrectionLevel errorCorrectionLevel) {
        return this.f26532e[errorCorrectionLevel.ordinal()];
    }

    /* renamed from: a */
    public static C4675h m14882a(int i) throws FormatException {
        if (i % 4 == 1) {
            try {
                return m14879b((i - 17) / 4);
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: b */
    public static C4675h m14879b(int i) {
        if (i > 0 && i <= 40) {
            return f26529b[i - 1];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C4675h m14877c(int i) {
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        while (true) {
            int[] iArr = f26528a;
            if (i2 < iArr.length) {
                int i5 = iArr[i2];
                if (i5 == i) {
                    return m14879b(i2 + 7);
                }
                int a = FormatInformation.m14889a(i, i5);
                if (a < i3) {
                    i4 = i2 + 7;
                    i3 = a;
                }
                i2++;
            } else if (i3 <= 3) {
                return m14879b(i4);
            } else {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public BitMatrix m14875e() {
        int d = m14876d();
        BitMatrix bVar = new BitMatrix(d);
        bVar.m15688a(0, 0, 9, 9);
        int i = d - 8;
        bVar.m15688a(i, 0, 8, 9);
        bVar.m15688a(0, i, 9, 8);
        int length = this.f26531d.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = this.f26531d[i2] - 2;
            for (int i4 = 0; i4 < length; i4++) {
                if (!((i2 == 0 && (i4 == 0 || i4 == length - 1)) || (i2 == length - 1 && i4 == 0))) {
                    bVar.m15688a(this.f26531d[i4] - 2, i3, 5, 5);
                }
            }
        }
        int i5 = d - 17;
        bVar.m15688a(6, 9, 1, i5);
        bVar.m15688a(9, 6, i5, 1);
        if (this.f26530c > 6) {
            int i6 = d - 11;
            bVar.m15688a(i6, 0, 3, 6);
            bVar.m15688a(0, i6, 6, 3);
        }
        return bVar;
    }

    /* compiled from: Version.java */
    /* renamed from: com.google.zxing.qrcode.decoder.h$b */
    /* loaded from: classes2.dex */
    public static final class C4677b {

        /* renamed from: a */
        private final int f26536a;

        /* renamed from: b */
        private final C4676a[] f26537b;

        C4677b(int i, C4676a... aVarArr) {
            this.f26536a = i;
            this.f26537b = aVarArr;
        }

        /* renamed from: a */
        public int m14871a() {
            return this.f26536a;
        }

        /* renamed from: b */
        public int m14870b() {
            int i = 0;
            for (C4676a aVar : this.f26537b) {
                i += aVar.m14873a();
            }
            return i;
        }

        /* renamed from: c */
        public int m14869c() {
            return this.f26536a * m14870b();
        }

        /* renamed from: d */
        public C4676a[] m14868d() {
            return this.f26537b;
        }
    }

    /* compiled from: Version.java */
    /* renamed from: com.google.zxing.qrcode.decoder.h$a */
    /* loaded from: classes2.dex */
    public static final class C4676a {

        /* renamed from: a */
        private final int f26534a;

        /* renamed from: b */
        private final int f26535b;

        C4676a(int i, int i2) {
            this.f26534a = i;
            this.f26535b = i2;
        }

        /* renamed from: a */
        public int m14873a() {
            return this.f26534a;
        }

        /* renamed from: b */
        public int m14872b() {
            return this.f26535b;
        }
    }

    public String toString() {
        return String.valueOf(this.f26530c);
    }

    /* renamed from: f */
    private static C4675h[] m14874f() {
        return new C4675h[]{new C4675h(1, new int[0], new C4677b(7, new C4676a(1, 19)), new C4677b(10, new C4676a(1, 16)), new C4677b(13, new C4676a(1, 13)), new C4677b(17, new C4676a(1, 9))), new C4675h(2, new int[]{6, 18}, new C4677b(10, new C4676a(1, 34)), new C4677b(16, new C4676a(1, 28)), new C4677b(22, new C4676a(1, 22)), new C4677b(28, new C4676a(1, 16))), new C4675h(3, new int[]{6, 22}, new C4677b(15, new C4676a(1, 55)), new C4677b(26, new C4676a(1, 44)), new C4677b(18, new C4676a(2, 17)), new C4677b(22, new C4676a(2, 13))), new C4675h(4, new int[]{6, 26}, new C4677b(20, new C4676a(1, 80)), new C4677b(18, new C4676a(2, 32)), new C4677b(26, new C4676a(2, 24)), new C4677b(16, new C4676a(4, 9))), new C4675h(5, new int[]{6, 30}, new C4677b(26, new C4676a(1, 108)), new C4677b(24, new C4676a(2, 43)), new C4677b(18, new C4676a(2, 15), new C4676a(2, 16)), new C4677b(22, new C4676a(2, 11), new C4676a(2, 12))), new C4675h(6, new int[]{6, 34}, new C4677b(18, new C4676a(2, 68)), new C4677b(16, new C4676a(4, 27)), new C4677b(24, new C4676a(4, 19)), new C4677b(28, new C4676a(4, 15))), new C4675h(7, new int[]{6, 22, 38}, new C4677b(20, new C4676a(2, 78)), new C4677b(18, new C4676a(4, 31)), new C4677b(18, new C4676a(2, 14), new C4676a(4, 15)), new C4677b(26, new C4676a(4, 13), new C4676a(1, 14))), new C4675h(8, new int[]{6, 24, 42}, new C4677b(24, new C4676a(2, 97)), new C4677b(22, new C4676a(2, 38), new C4676a(2, 39)), new C4677b(22, new C4676a(4, 18), new C4676a(2, 19)), new C4677b(26, new C4676a(4, 14), new C4676a(2, 15))), new C4675h(9, new int[]{6, 26, 46}, new C4677b(30, new C4676a(2, 116)), new C4677b(22, new C4676a(3, 36), new C4676a(2, 37)), new C4677b(20, new C4676a(4, 16), new C4676a(4, 17)), new C4677b(24, new C4676a(4, 12), new C4676a(4, 13))), new C4675h(10, new int[]{6, 28, 50}, new C4677b(18, new C4676a(2, 68), new C4676a(2, 69)), new C4677b(26, new C4676a(4, 43), new C4676a(1, 44)), new C4677b(24, new C4676a(6, 19), new C4676a(2, 20)), new C4677b(28, new C4676a(6, 15), new C4676a(2, 16))), new C4675h(11, new int[]{6, 30, 54}, new C4677b(20, new C4676a(4, 81)), new C4677b(30, new C4676a(1, 50), new C4676a(4, 51)), new C4677b(28, new C4676a(4, 22), new C4676a(4, 23)), new C4677b(24, new C4676a(3, 12), new C4676a(8, 13))), new C4675h(12, new int[]{6, 32, 58}, new C4677b(24, new C4676a(2, 92), new C4676a(2, 93)), new C4677b(22, new C4676a(6, 36), new C4676a(2, 37)), new C4677b(26, new C4676a(4, 20), new C4676a(6, 21)), new C4677b(28, new C4676a(7, 14), new C4676a(4, 15))), new C4675h(13, new int[]{6, 34, 62}, new C4677b(26, new C4676a(4, 107)), new C4677b(22, new C4676a(8, 37), new C4676a(1, 38)), new C4677b(24, new C4676a(8, 20), new C4676a(4, 21)), new C4677b(22, new C4676a(12, 11), new C4676a(4, 12))), new C4675h(14, new int[]{6, 26, 46, 66}, new C4677b(30, new C4676a(3, 115), new C4676a(1, 116)), new C4677b(24, new C4676a(4, 40), new C4676a(5, 41)), new C4677b(20, new C4676a(11, 16), new C4676a(5, 17)), new C4677b(24, new C4676a(11, 12), new C4676a(5, 13))), new C4675h(15, new int[]{6, 26, 48, 70}, new C4677b(22, new C4676a(5, 87), new C4676a(1, 88)), new C4677b(24, new C4676a(5, 41), new C4676a(5, 42)), new C4677b(30, new C4676a(5, 24), new C4676a(7, 25)), new C4677b(24, new C4676a(11, 12), new C4676a(7, 13))), new C4675h(16, new int[]{6, 26, 50, 74}, new C4677b(24, new C4676a(5, 98), new C4676a(1, 99)), new C4677b(28, new C4676a(7, 45), new C4676a(3, 46)), new C4677b(24, new C4676a(15, 19), new C4676a(2, 20)), new C4677b(30, new C4676a(3, 15), new C4676a(13, 16))), new C4675h(17, new int[]{6, 30, 54, 78}, new C4677b(28, new C4676a(1, 107), new C4676a(5, 108)), new C4677b(28, new C4676a(10, 46), new C4676a(1, 47)), new C4677b(28, new C4676a(1, 22), new C4676a(15, 23)), new C4677b(28, new C4676a(2, 14), new C4676a(17, 15))), new C4675h(18, new int[]{6, 30, 56, 82}, new C4677b(30, new C4676a(5, 120), new C4676a(1, 121)), new C4677b(26, new C4676a(9, 43), new C4676a(4, 44)), new C4677b(28, new C4676a(17, 22), new C4676a(1, 23)), new C4677b(28, new C4676a(2, 14), new C4676a(19, 15))), new C4675h(19, new int[]{6, 30, 58, 86}, new C4677b(28, new C4676a(3, 113), new C4676a(4, 114)), new C4677b(26, new C4676a(3, 44), new C4676a(11, 45)), new C4677b(26, new C4676a(17, 21), new C4676a(4, 22)), new C4677b(26, new C4676a(9, 13), new C4676a(16, 14))), new C4675h(20, new int[]{6, 34, 62, 90}, new C4677b(28, new C4676a(3, 107), new C4676a(5, 108)), new C4677b(26, new C4676a(3, 41), new C4676a(13, 42)), new C4677b(30, new C4676a(15, 24), new C4676a(5, 25)), new C4677b(28, new C4676a(15, 15), new C4676a(10, 16))), new C4675h(21, new int[]{6, 28, 50, 72, 94}, new C4677b(28, new C4676a(4, 116), new C4676a(4, 117)), new C4677b(26, new C4676a(17, 42)), new C4677b(28, new C4676a(17, 22), new C4676a(6, 23)), new C4677b(30, new C4676a(19, 16), new C4676a(6, 17))), new C4675h(22, new int[]{6, 26, 50, 74, 98}, new C4677b(28, new C4676a(2, 111), new C4676a(7, 112)), new C4677b(28, new C4676a(17, 46)), new C4677b(30, new C4676a(7, 24), new C4676a(16, 25)), new C4677b(24, new C4676a(34, 13))), new C4675h(23, new int[]{6, 30, 54, 78, 102}, new C4677b(30, new C4676a(4, 121), new C4676a(5, 122)), new C4677b(28, new C4676a(4, 47), new C4676a(14, 48)), new C4677b(30, new C4676a(11, 24), new C4676a(14, 25)), new C4677b(30, new C4676a(16, 15), new C4676a(14, 16))), new C4675h(24, new int[]{6, 28, 54, 80, 106}, new C4677b(30, new C4676a(6, 117), new C4676a(4, 118)), new C4677b(28, new C4676a(6, 45), new C4676a(14, 46)), new C4677b(30, new C4676a(11, 24), new C4676a(16, 25)), new C4677b(30, new C4676a(30, 16), new C4676a(2, 17))), new C4675h(25, new int[]{6, 32, 58, 84, 110}, new C4677b(26, new C4676a(8, 106), new C4676a(4, 107)), new C4677b(28, new C4676a(8, 47), new C4676a(13, 48)), new C4677b(30, new C4676a(7, 24), new C4676a(22, 25)), new C4677b(30, new C4676a(22, 15), new C4676a(13, 16))), new C4675h(26, new int[]{6, 30, 58, 86, 114}, new C4677b(28, new C4676a(10, 114), new C4676a(2, 115)), new C4677b(28, new C4676a(19, 46), new C4676a(4, 47)), new C4677b(28, new C4676a(28, 22), new C4676a(6, 23)), new C4677b(30, new C4676a(33, 16), new C4676a(4, 17))), new C4675h(27, new int[]{6, 34, 62, 90, 118}, new C4677b(30, new C4676a(8, 122), new C4676a(4, 123)), new C4677b(28, new C4676a(22, 45), new C4676a(3, 46)), new C4677b(30, new C4676a(8, 23), new C4676a(26, 24)), new C4677b(30, new C4676a(12, 15), new C4676a(28, 16))), new C4675h(28, new int[]{6, 26, 50, 74, 98, 122}, new C4677b(30, new C4676a(3, 117), new C4676a(10, 118)), new C4677b(28, new C4676a(3, 45), new C4676a(23, 46)), new C4677b(30, new C4676a(4, 24), new C4676a(31, 25)), new C4677b(30, new C4676a(11, 15), new C4676a(31, 16))), new C4675h(29, new int[]{6, 30, 54, 78, 102, 126}, new C4677b(30, new C4676a(7, 116), new C4676a(7, 117)), new C4677b(28, new C4676a(21, 45), new C4676a(7, 46)), new C4677b(30, new C4676a(1, 23), new C4676a(37, 24)), new C4677b(30, new C4676a(19, 15), new C4676a(26, 16))), new C4675h(30, new int[]{6, 26, 52, 78, 104, TsExtractor.f16806n}, new C4677b(30, new C4676a(5, 115), new C4676a(10, 116)), new C4677b(28, new C4676a(19, 47), new C4676a(10, 48)), new C4677b(30, new C4676a(15, 24), new C4676a(25, 25)), new C4677b(30, new C4676a(23, 15), new C4676a(25, 16))), new C4675h(31, new int[]{6, 30, 56, 82, 108, TsExtractor.f16812t}, new C4677b(30, new C4676a(13, 115), new C4676a(3, 116)), new C4677b(28, new C4676a(2, 46), new C4676a(29, 47)), new C4677b(30, new C4676a(42, 24), new C4676a(1, 25)), new C4677b(30, new C4676a(23, 15), new C4676a(28, 16))), new C4675h(32, new int[]{6, 34, 60, 86, 112, TsExtractor.f16805m}, new C4677b(30, new C4676a(17, 115)), new C4677b(28, new C4676a(10, 46), new C4676a(23, 47)), new C4677b(30, new C4676a(10, 24), new C4676a(35, 25)), new C4677b(30, new C4676a(19, 15), new C4676a(35, 16))), new C4675h(33, new int[]{6, 30, 58, 86, 114, 142}, new C4677b(30, new C4676a(17, 115), new C4676a(1, 116)), new C4677b(28, new C4676a(14, 46), new C4676a(21, 47)), new C4677b(30, new C4676a(29, 24), new C4676a(19, 25)), new C4677b(30, new C4676a(11, 15), new C4676a(46, 16))), new C4675h(34, new int[]{6, 34, 62, 90, 118, 146}, new C4677b(30, new C4676a(13, 115), new C4676a(6, 116)), new C4677b(28, new C4676a(14, 46), new C4676a(23, 47)), new C4677b(30, new C4676a(44, 24), new C4676a(7, 25)), new C4677b(30, new C4676a(59, 16), new C4676a(1, 17))), new C4675h(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new C4677b(30, new C4676a(12, 121), new C4676a(7, 122)), new C4677b(28, new C4676a(12, 47), new C4676a(26, 48)), new C4677b(30, new C4676a(39, 24), new C4676a(14, 25)), new C4677b(30, new C4676a(22, 15), new C4676a(41, 16))), new C4675h(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new C4677b(30, new C4676a(6, 121), new C4676a(14, 122)), new C4677b(28, new C4676a(6, 47), new C4676a(34, 48)), new C4677b(30, new C4676a(46, 24), new C4676a(10, 25)), new C4677b(30, new C4676a(2, 15), new C4676a(64, 16))), new C4675h(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new C4677b(30, new C4676a(17, 122), new C4676a(4, 123)), new C4677b(28, new C4676a(29, 46), new C4676a(14, 47)), new C4677b(30, new C4676a(49, 24), new C4676a(10, 25)), new C4677b(30, new C4676a(24, 15), new C4676a(46, 16))), new C4675h(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new C4677b(30, new C4676a(4, 122), new C4676a(18, 123)), new C4677b(28, new C4676a(13, 46), new C4676a(32, 47)), new C4677b(30, new C4676a(48, 24), new C4676a(14, 25)), new C4677b(30, new C4676a(42, 15), new C4676a(32, 16))), new C4675h(39, new int[]{6, 26, 54, 82, 110, TsExtractor.f16805m, 166}, new C4677b(30, new C4676a(20, 117), new C4676a(4, 118)), new C4677b(28, new C4676a(40, 47), new C4676a(7, 48)), new C4677b(30, new C4676a(43, 24), new C4676a(22, 25)), new C4677b(30, new C4676a(10, 15), new C4676a(67, 16))), new C4675h(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new C4677b(30, new C4676a(19, 118), new C4676a(6, 119)), new C4677b(28, new C4676a(18, 47), new C4676a(31, 48)), new C4677b(30, new C4676a(34, 24), new C4676a(34, 25)), new C4677b(30, new C4676a(20, 15), new C4676a(61, 16)))};
    }
}
