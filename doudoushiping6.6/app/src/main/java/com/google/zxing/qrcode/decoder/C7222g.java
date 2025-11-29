package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.C7061b;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;

/* renamed from: com.google.zxing.qrcode.decoder.g */
/* loaded from: classes4.dex */
public final class C7222g {

    /* renamed from: a */
    private static final int[] f23819a = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* renamed from: b */
    private static final C7222g[] f23820b = m46029f();

    /* renamed from: c */
    private final int f23821c;

    /* renamed from: d */
    private final int[] f23822d;

    /* renamed from: e */
    private final C7224b[] f23823e;

    /* renamed from: f */
    private final int f23824f;

    private C7222g(int i, int[] iArr, C7224b... bVarArr) {
        C7223a[] d;
        this.f23821c = i;
        this.f23822d = iArr;
        this.f23823e = bVarArr;
        int a = bVarArr[0].m46026a();
        int i2 = 0;
        for (C7223a aVar : bVarArr[0].m46023d()) {
            i2 += aVar.m46028a() * (aVar.m46027b() + a);
        }
        this.f23824f = i2;
    }

    /* renamed from: a */
    public int m46038a() {
        return this.f23821c;
    }

    /* renamed from: b */
    public int[] m46035b() {
        return this.f23822d;
    }

    /* renamed from: c */
    public int m46033c() {
        return this.f23824f;
    }

    /* renamed from: d */
    public int m46031d() {
        return (this.f23821c * 4) + 17;
    }

    /* renamed from: a */
    public C7224b m46036a(ErrorCorrectionLevel errorCorrectionLevel) {
        return this.f23823e[errorCorrectionLevel.ordinal()];
    }

    /* renamed from: a */
    public static C7222g m46037a(int i) throws FormatException {
        if (i % 4 == 1) {
            try {
                return m46034b((i - 17) / 4);
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: b */
    public static C7222g m46034b(int i) {
        if (i > 0 && i <= 40) {
            return f23820b[i - 1];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C7222g m46032c(int i) {
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        while (true) {
            int[] iArr = f23819a;
            if (i2 < iArr.length) {
                int i5 = iArr[i2];
                if (i5 == i) {
                    return m46034b(i2 + 7);
                }
                int a = C7220e.m46044a(i, i5);
                if (a < i3) {
                    i4 = i2 + 7;
                    i3 = a;
                }
                i2++;
            } else if (i3 <= 3) {
                return m46034b(i4);
            } else {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public C7061b m46030e() {
        int d = m46031d();
        C7061b bVar = new C7061b(d);
        bVar.m46792a(0, 0, 9, 9);
        int i = d - 8;
        bVar.m46792a(i, 0, 8, 9);
        bVar.m46792a(0, i, 9, 8);
        int length = this.f23822d.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = this.f23822d[i2] - 2;
            for (int i4 = 0; i4 < length; i4++) {
                if (!((i2 == 0 && (i4 == 0 || i4 == length - 1)) || (i2 == length - 1 && i4 == 0))) {
                    bVar.m46792a(this.f23822d[i4] - 2, i3, 5, 5);
                }
            }
        }
        int i5 = d - 17;
        bVar.m46792a(6, 9, 1, i5);
        bVar.m46792a(9, 6, i5, 1);
        if (this.f23821c > 6) {
            int i6 = d - 11;
            bVar.m46792a(i6, 0, 3, 6);
            bVar.m46792a(0, i6, 6, 3);
        }
        return bVar;
    }

    /* renamed from: com.google.zxing.qrcode.decoder.g$b */
    /* loaded from: classes4.dex */
    public static final class C7224b {

        /* renamed from: a */
        private final int f23827a;

        /* renamed from: b */
        private final C7223a[] f23828b;

        C7224b(int i, C7223a... aVarArr) {
            this.f23827a = i;
            this.f23828b = aVarArr;
        }

        /* renamed from: a */
        public int m46026a() {
            return this.f23827a;
        }

        /* renamed from: b */
        public int m46025b() {
            int i = 0;
            for (C7223a aVar : this.f23828b) {
                i += aVar.m46028a();
            }
            return i;
        }

        /* renamed from: c */
        public int m46024c() {
            return this.f23827a * m46025b();
        }

        /* renamed from: d */
        public C7223a[] m46023d() {
            return this.f23828b;
        }
    }

    /* renamed from: com.google.zxing.qrcode.decoder.g$a */
    /* loaded from: classes4.dex */
    public static final class C7223a {

        /* renamed from: a */
        private final int f23825a;

        /* renamed from: b */
        private final int f23826b;

        C7223a(int i, int i2) {
            this.f23825a = i;
            this.f23826b = i2;
        }

        /* renamed from: a */
        public int m46028a() {
            return this.f23825a;
        }

        /* renamed from: b */
        public int m46027b() {
            return this.f23826b;
        }
    }

    public String toString() {
        return String.valueOf(this.f23821c);
    }

    /* renamed from: f */
    private static C7222g[] m46029f() {
        return new C7222g[]{new C7222g(1, new int[0], new C7224b(7, new C7223a(1, 19)), new C7224b(10, new C7223a(1, 16)), new C7224b(13, new C7223a(1, 13)), new C7224b(17, new C7223a(1, 9))), new C7222g(2, new int[]{6, 18}, new C7224b(10, new C7223a(1, 34)), new C7224b(16, new C7223a(1, 28)), new C7224b(22, new C7223a(1, 22)), new C7224b(28, new C7223a(1, 16))), new C7222g(3, new int[]{6, 22}, new C7224b(15, new C7223a(1, 55)), new C7224b(26, new C7223a(1, 44)), new C7224b(18, new C7223a(2, 17)), new C7224b(22, new C7223a(2, 13))), new C7222g(4, new int[]{6, 26}, new C7224b(20, new C7223a(1, 80)), new C7224b(18, new C7223a(2, 32)), new C7224b(26, new C7223a(2, 24)), new C7224b(16, new C7223a(4, 9))), new C7222g(5, new int[]{6, 30}, new C7224b(26, new C7223a(1, 108)), new C7224b(24, new C7223a(2, 43)), new C7224b(18, new C7223a(2, 15), new C7223a(2, 16)), new C7224b(22, new C7223a(2, 11), new C7223a(2, 12))), new C7222g(6, new int[]{6, 34}, new C7224b(18, new C7223a(2, 68)), new C7224b(16, new C7223a(4, 27)), new C7224b(24, new C7223a(4, 19)), new C7224b(28, new C7223a(4, 15))), new C7222g(7, new int[]{6, 22, 38}, new C7224b(20, new C7223a(2, 78)), new C7224b(18, new C7223a(4, 31)), new C7224b(18, new C7223a(2, 14), new C7223a(4, 15)), new C7224b(26, new C7223a(4, 13), new C7223a(1, 14))), new C7222g(8, new int[]{6, 24, 42}, new C7224b(24, new C7223a(2, 97)), new C7224b(22, new C7223a(2, 38), new C7223a(2, 39)), new C7224b(22, new C7223a(4, 18), new C7223a(2, 19)), new C7224b(26, new C7223a(4, 14), new C7223a(2, 15))), new C7222g(9, new int[]{6, 26, 46}, new C7224b(30, new C7223a(2, 116)), new C7224b(22, new C7223a(3, 36), new C7223a(2, 37)), new C7224b(20, new C7223a(4, 16), new C7223a(4, 17)), new C7224b(24, new C7223a(4, 12), new C7223a(4, 13))), new C7222g(10, new int[]{6, 28, 50}, new C7224b(18, new C7223a(2, 68), new C7223a(2, 69)), new C7224b(26, new C7223a(4, 43), new C7223a(1, 44)), new C7224b(24, new C7223a(6, 19), new C7223a(2, 20)), new C7224b(28, new C7223a(6, 15), new C7223a(2, 16))), new C7222g(11, new int[]{6, 30, 54}, new C7224b(20, new C7223a(4, 81)), new C7224b(30, new C7223a(1, 50), new C7223a(4, 51)), new C7224b(28, new C7223a(4, 22), new C7223a(4, 23)), new C7224b(24, new C7223a(3, 12), new C7223a(8, 13))), new C7222g(12, new int[]{6, 32, 58}, new C7224b(24, new C7223a(2, 92), new C7223a(2, 93)), new C7224b(22, new C7223a(6, 36), new C7223a(2, 37)), new C7224b(26, new C7223a(4, 20), new C7223a(6, 21)), new C7224b(28, new C7223a(7, 14), new C7223a(4, 15))), new C7222g(13, new int[]{6, 34, 62}, new C7224b(26, new C7223a(4, 107)), new C7224b(22, new C7223a(8, 37), new C7223a(1, 38)), new C7224b(24, new C7223a(8, 20), new C7223a(4, 21)), new C7224b(22, new C7223a(12, 11), new C7223a(4, 12))), new C7222g(14, new int[]{6, 26, 46, 66}, new C7224b(30, new C7223a(3, 115), new C7223a(1, 116)), new C7224b(24, new C7223a(4, 40), new C7223a(5, 41)), new C7224b(20, new C7223a(11, 16), new C7223a(5, 17)), new C7224b(24, new C7223a(11, 12), new C7223a(5, 13))), new C7222g(15, new int[]{6, 26, 48, 70}, new C7224b(22, new C7223a(5, 87), new C7223a(1, 88)), new C7224b(24, new C7223a(5, 41), new C7223a(5, 42)), new C7224b(30, new C7223a(5, 24), new C7223a(7, 25)), new C7224b(24, new C7223a(11, 12), new C7223a(7, 13))), new C7222g(16, new int[]{6, 26, 50, 74}, new C7224b(24, new C7223a(5, 98), new C7223a(1, 99)), new C7224b(28, new C7223a(7, 45), new C7223a(3, 46)), new C7224b(24, new C7223a(15, 19), new C7223a(2, 20)), new C7224b(30, new C7223a(3, 15), new C7223a(13, 16))), new C7222g(17, new int[]{6, 30, 54, 78}, new C7224b(28, new C7223a(1, 107), new C7223a(5, 108)), new C7224b(28, new C7223a(10, 46), new C7223a(1, 47)), new C7224b(28, new C7223a(1, 22), new C7223a(15, 23)), new C7224b(28, new C7223a(2, 14), new C7223a(17, 15))), new C7222g(18, new int[]{6, 30, 56, 82}, new C7224b(30, new C7223a(5, 120), new C7223a(1, 121)), new C7224b(26, new C7223a(9, 43), new C7223a(4, 44)), new C7224b(28, new C7223a(17, 22), new C7223a(1, 23)), new C7224b(28, new C7223a(2, 14), new C7223a(19, 15))), new C7222g(19, new int[]{6, 30, 58, 86}, new C7224b(28, new C7223a(3, 113), new C7223a(4, 114)), new C7224b(26, new C7223a(3, 44), new C7223a(11, 45)), new C7224b(26, new C7223a(17, 21), new C7223a(4, 22)), new C7224b(26, new C7223a(9, 13), new C7223a(16, 14))), new C7222g(20, new int[]{6, 34, 62, 90}, new C7224b(28, new C7223a(3, 107), new C7223a(5, 108)), new C7224b(26, new C7223a(3, 41), new C7223a(13, 42)), new C7224b(30, new C7223a(15, 24), new C7223a(5, 25)), new C7224b(28, new C7223a(15, 15), new C7223a(10, 16))), new C7222g(21, new int[]{6, 28, 50, 72, 94}, new C7224b(28, new C7223a(4, 116), new C7223a(4, 117)), new C7224b(26, new C7223a(17, 42)), new C7224b(28, new C7223a(17, 22), new C7223a(6, 23)), new C7224b(30, new C7223a(19, 16), new C7223a(6, 17))), new C7222g(22, new int[]{6, 26, 50, 74, 98}, new C7224b(28, new C7223a(2, 111), new C7223a(7, 112)), new C7224b(28, new C7223a(17, 46)), new C7224b(30, new C7223a(7, 24), new C7223a(16, 25)), new C7224b(24, new C7223a(34, 13))), new C7222g(23, new int[]{6, 30, 54, 78, 102}, new C7224b(30, new C7223a(4, 121), new C7223a(5, 122)), new C7224b(28, new C7223a(4, 47), new C7223a(14, 48)), new C7224b(30, new C7223a(11, 24), new C7223a(14, 25)), new C7224b(30, new C7223a(16, 15), new C7223a(14, 16))), new C7222g(24, new int[]{6, 28, 54, 80, 106}, new C7224b(30, new C7223a(6, 117), new C7223a(4, 118)), new C7224b(28, new C7223a(6, 45), new C7223a(14, 46)), new C7224b(30, new C7223a(11, 24), new C7223a(16, 25)), new C7224b(30, new C7223a(30, 16), new C7223a(2, 17))), new C7222g(25, new int[]{6, 32, 58, 84, 110}, new C7224b(26, new C7223a(8, 106), new C7223a(4, 107)), new C7224b(28, new C7223a(8, 47), new C7223a(13, 48)), new C7224b(30, new C7223a(7, 24), new C7223a(22, 25)), new C7224b(30, new C7223a(22, 15), new C7223a(13, 16))), new C7222g(26, new int[]{6, 30, 58, 86, 114}, new C7224b(28, new C7223a(10, 114), new C7223a(2, 115)), new C7224b(28, new C7223a(19, 46), new C7223a(4, 47)), new C7224b(28, new C7223a(28, 22), new C7223a(6, 23)), new C7224b(30, new C7223a(33, 16), new C7223a(4, 17))), new C7222g(27, new int[]{6, 34, 62, 90, 118}, new C7224b(30, new C7223a(8, 122), new C7223a(4, 123)), new C7224b(28, new C7223a(22, 45), new C7223a(3, 46)), new C7224b(30, new C7223a(8, 23), new C7223a(26, 24)), new C7224b(30, new C7223a(12, 15), new C7223a(28, 16))), new C7222g(28, new int[]{6, 26, 50, 74, 98, 122}, new C7224b(30, new C7223a(3, 117), new C7223a(10, 118)), new C7224b(28, new C7223a(3, 45), new C7223a(23, 46)), new C7224b(30, new C7223a(4, 24), new C7223a(31, 25)), new C7224b(30, new C7223a(11, 15), new C7223a(31, 16))), new C7222g(29, new int[]{6, 30, 54, 78, 102, 126}, new C7224b(30, new C7223a(7, 116), new C7223a(7, 117)), new C7224b(28, new C7223a(21, 45), new C7223a(7, 46)), new C7224b(30, new C7223a(1, 23), new C7223a(37, 24)), new C7224b(30, new C7223a(19, 15), new C7223a(26, 16))), new C7222g(30, new int[]{6, 26, 52, 78, 104, 130}, new C7224b(30, new C7223a(5, 115), new C7223a(10, 116)), new C7224b(28, new C7223a(19, 47), new C7223a(10, 48)), new C7224b(30, new C7223a(15, 24), new C7223a(25, 25)), new C7224b(30, new C7223a(23, 15), new C7223a(25, 16))), new C7222g(31, new int[]{6, 30, 56, 82, 108, 134}, new C7224b(30, new C7223a(13, 115), new C7223a(3, 116)), new C7224b(28, new C7223a(2, 46), new C7223a(29, 47)), new C7224b(30, new C7223a(42, 24), new C7223a(1, 25)), new C7224b(30, new C7223a(23, 15), new C7223a(28, 16))), new C7222g(32, new int[]{6, 34, 60, 86, 112, 138}, new C7224b(30, new C7223a(17, 115)), new C7224b(28, new C7223a(10, 46), new C7223a(23, 47)), new C7224b(30, new C7223a(10, 24), new C7223a(35, 25)), new C7224b(30, new C7223a(19, 15), new C7223a(35, 16))), new C7222g(33, new int[]{6, 30, 58, 86, 114, 142}, new C7224b(30, new C7223a(17, 115), new C7223a(1, 116)), new C7224b(28, new C7223a(14, 46), new C7223a(21, 47)), new C7224b(30, new C7223a(29, 24), new C7223a(19, 25)), new C7224b(30, new C7223a(11, 15), new C7223a(46, 16))), new C7222g(34, new int[]{6, 34, 62, 90, 118, 146}, new C7224b(30, new C7223a(13, 115), new C7223a(6, 116)), new C7224b(28, new C7223a(14, 46), new C7223a(23, 47)), new C7224b(30, new C7223a(44, 24), new C7223a(7, 25)), new C7224b(30, new C7223a(59, 16), new C7223a(1, 17))), new C7222g(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new C7224b(30, new C7223a(12, 121), new C7223a(7, 122)), new C7224b(28, new C7223a(12, 47), new C7223a(26, 48)), new C7224b(30, new C7223a(39, 24), new C7223a(14, 25)), new C7224b(30, new C7223a(22, 15), new C7223a(41, 16))), new C7222g(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new C7224b(30, new C7223a(6, 121), new C7223a(14, 122)), new C7224b(28, new C7223a(6, 47), new C7223a(34, 48)), new C7224b(30, new C7223a(46, 24), new C7223a(10, 25)), new C7224b(30, new C7223a(2, 15), new C7223a(64, 16))), new C7222g(37, new int[]{6, 28, 54, 80, 106, Opcodes.LONG_TO_INT, Opcodes.DIV_LONG}, new C7224b(30, new C7223a(17, 122), new C7223a(4, 123)), new C7224b(28, new C7223a(29, 46), new C7223a(14, 47)), new C7224b(30, new C7223a(49, 24), new C7223a(10, 25)), new C7224b(30, new C7223a(24, 15), new C7223a(46, 16))), new C7222g(38, new int[]{6, 32, 58, 84, 110, Opcodes.FLOAT_TO_LONG, 162}, new C7224b(30, new C7223a(4, 122), new C7223a(18, 123)), new C7224b(28, new C7223a(13, 46), new C7223a(32, 47)), new C7224b(30, new C7223a(48, 24), new C7223a(14, 25)), new C7224b(30, new C7223a(42, 15), new C7223a(32, 16))), new C7222g(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new C7224b(30, new C7223a(20, 117), new C7223a(4, 118)), new C7224b(28, new C7223a(40, 47), new C7223a(7, 48)), new C7224b(30, new C7223a(43, 24), new C7223a(22, 25)), new C7224b(30, new C7223a(10, 15), new C7223a(67, 16))), new C7222g(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new C7224b(30, new C7223a(19, 118), new C7223a(6, 119)), new C7224b(28, new C7223a(18, 47), new C7223a(31, 48)), new C7224b(30, new C7223a(34, 24), new C7223a(34, 25)), new C7224b(30, new C7223a(20, 15), new C7223a(61, 16)))};
    }
}
