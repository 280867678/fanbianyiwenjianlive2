package p067e.p170j.p222b.p244u.p245c;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.FormatException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;
import p067e.p170j.p222b.p226o.BitMatrix;

/* compiled from: Version.java */
/* renamed from: e.j.b.u.c.g */
/* loaded from: classes.dex */
public final class C4690g {

    /* renamed from: e */
    public static final int[] f16990e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* renamed from: f */
    public static final C4690g[] f16991f = m5234f();

    /* renamed from: a */
    public final int f16992a;

    /* renamed from: b */
    public final int[] f16993b;

    /* renamed from: c */
    public final C4692b[] f16994c;

    /* renamed from: d */
    public final int f16995d;

    /* compiled from: Version.java */
    /* renamed from: e.j.b.u.c.g$a */
    /* loaded from: classes.dex */
    public static final class C4691a {

        /* renamed from: a */
        public final int f16996a;

        /* renamed from: b */
        public final int f16997b;

        public C4691a(int i, int i2) {
            this.f16996a = i;
            this.f16997b = i2;
        }

        /* renamed from: a */
        public int m5233a() {
            return this.f16996a;
        }

        /* renamed from: b */
        public int m5232b() {
            return this.f16997b;
        }
    }

    /* compiled from: Version.java */
    /* renamed from: e.j.b.u.c.g$b */
    /* loaded from: classes.dex */
    public static final class C4692b {

        /* renamed from: a */
        public final int f16998a;

        /* renamed from: b */
        public final C4691a[] f16999b;

        public C4692b(int i, C4691a... aVarArr) {
            this.f16998a = i;
            this.f16999b = aVarArr;
        }

        /* renamed from: a */
        public C4691a[] m5231a() {
            return this.f16999b;
        }

        /* renamed from: b */
        public int m5230b() {
            return this.f16998a;
        }

        /* renamed from: c */
        public int m5229c() {
            int i = 0;
            for (C4691a aVar : this.f16999b) {
                i += aVar.m5233a();
            }
            return i;
        }

        /* renamed from: d */
        public int m5228d() {
            return this.f16998a * m5229c();
        }
    }

    public C4690g(int i, int[] iArr, C4692b... bVarArr) {
        C4691a[] a;
        this.f16992a = i;
        this.f16993b = iArr;
        this.f16994c = bVarArr;
        int b = bVarArr[0].m5230b();
        int i2 = 0;
        for (C4691a aVar : bVarArr[0].m5231a()) {
            i2 += aVar.m5233a() * (aVar.m5232b() + b);
        }
        this.f16995d = i2;
    }

    /* renamed from: f */
    public static C4690g[] m5234f() {
        return new C4690g[]{new C4690g(1, new int[0], new C4692b(7, new C4691a(1, 19)), new C4692b(10, new C4691a(1, 16)), new C4692b(13, new C4691a(1, 13)), new C4692b(17, new C4691a(1, 9))), new C4690g(2, new int[]{6, 18}, new C4692b(10, new C4691a(1, 34)), new C4692b(16, new C4691a(1, 28)), new C4692b(22, new C4691a(1, 22)), new C4692b(28, new C4691a(1, 16))), new C4690g(3, new int[]{6, 22}, new C4692b(15, new C4691a(1, 55)), new C4692b(26, new C4691a(1, 44)), new C4692b(18, new C4691a(2, 17)), new C4692b(22, new C4691a(2, 13))), new C4690g(4, new int[]{6, 26}, new C4692b(20, new C4691a(1, 80)), new C4692b(18, new C4691a(2, 32)), new C4692b(26, new C4691a(2, 24)), new C4692b(16, new C4691a(4, 9))), new C4690g(5, new int[]{6, 30}, new C4692b(26, new C4691a(1, 108)), new C4692b(24, new C4691a(2, 43)), new C4692b(18, new C4691a(2, 15), new C4691a(2, 16)), new C4692b(22, new C4691a(2, 11), new C4691a(2, 12))), new C4690g(6, new int[]{6, 34}, new C4692b(18, new C4691a(2, 68)), new C4692b(16, new C4691a(4, 27)), new C4692b(24, new C4691a(4, 19)), new C4692b(28, new C4691a(4, 15))), new C4690g(7, new int[]{6, 22, 38}, new C4692b(20, new C4691a(2, 78)), new C4692b(18, new C4691a(4, 31)), new C4692b(18, new C4691a(2, 14), new C4691a(4, 15)), new C4692b(26, new C4691a(4, 13), new C4691a(1, 14))), new C4690g(8, new int[]{6, 24, 42}, new C4692b(24, new C4691a(2, 97)), new C4692b(22, new C4691a(2, 38), new C4691a(2, 39)), new C4692b(22, new C4691a(4, 18), new C4691a(2, 19)), new C4692b(26, new C4691a(4, 14), new C4691a(2, 15))), new C4690g(9, new int[]{6, 26, 46}, new C4692b(30, new C4691a(2, 116)), new C4692b(22, new C4691a(3, 36), new C4691a(2, 37)), new C4692b(20, new C4691a(4, 16), new C4691a(4, 17)), new C4692b(24, new C4691a(4, 12), new C4691a(4, 13))), new C4690g(10, new int[]{6, 28, 50}, new C4692b(18, new C4691a(2, 68), new C4691a(2, 69)), new C4692b(26, new C4691a(4, 43), new C4691a(1, 44)), new C4692b(24, new C4691a(6, 19), new C4691a(2, 20)), new C4692b(28, new C4691a(6, 15), new C4691a(2, 16))), new C4690g(11, new int[]{6, 30, 54}, new C4692b(20, new C4691a(4, 81)), new C4692b(30, new C4691a(1, 50), new C4691a(4, 51)), new C4692b(28, new C4691a(4, 22), new C4691a(4, 23)), new C4692b(24, new C4691a(3, 12), new C4691a(8, 13))), new C4690g(12, new int[]{6, 32, 58}, new C4692b(24, new C4691a(2, 92), new C4691a(2, 93)), new C4692b(22, new C4691a(6, 36), new C4691a(2, 37)), new C4692b(26, new C4691a(4, 20), new C4691a(6, 21)), new C4692b(28, new C4691a(7, 14), new C4691a(4, 15))), new C4690g(13, new int[]{6, 34, 62}, new C4692b(26, new C4691a(4, 107)), new C4692b(22, new C4691a(8, 37), new C4691a(1, 38)), new C4692b(24, new C4691a(8, 20), new C4691a(4, 21)), new C4692b(22, new C4691a(12, 11), new C4691a(4, 12))), new C4690g(14, new int[]{6, 26, 46, 66}, new C4692b(30, new C4691a(3, 115), new C4691a(1, 116)), new C4692b(24, new C4691a(4, 40), new C4691a(5, 41)), new C4692b(20, new C4691a(11, 16), new C4691a(5, 17)), new C4692b(24, new C4691a(11, 12), new C4691a(5, 13))), new C4690g(15, new int[]{6, 26, 48, 70}, new C4692b(22, new C4691a(5, 87), new C4691a(1, 88)), new C4692b(24, new C4691a(5, 41), new C4691a(5, 42)), new C4692b(30, new C4691a(5, 24), new C4691a(7, 25)), new C4692b(24, new C4691a(11, 12), new C4691a(7, 13))), new C4690g(16, new int[]{6, 26, 50, 74}, new C4692b(24, new C4691a(5, 98), new C4691a(1, 99)), new C4692b(28, new C4691a(7, 45), new C4691a(3, 46)), new C4692b(24, new C4691a(15, 19), new C4691a(2, 20)), new C4692b(30, new C4691a(3, 15), new C4691a(13, 16))), new C4690g(17, new int[]{6, 30, 54, 78}, new C4692b(28, new C4691a(1, 107), new C4691a(5, 108)), new C4692b(28, new C4691a(10, 46), new C4691a(1, 47)), new C4692b(28, new C4691a(1, 22), new C4691a(15, 23)), new C4692b(28, new C4691a(2, 14), new C4691a(17, 15))), new C4690g(18, new int[]{6, 30, 56, 82}, new C4692b(30, new C4691a(5, 120), new C4691a(1, 121)), new C4692b(26, new C4691a(9, 43), new C4691a(4, 44)), new C4692b(28, new C4691a(17, 22), new C4691a(1, 23)), new C4692b(28, new C4691a(2, 14), new C4691a(19, 15))), new C4690g(19, new int[]{6, 30, 58, 86}, new C4692b(28, new C4691a(3, 113), new C4691a(4, 114)), new C4692b(26, new C4691a(3, 44), new C4691a(11, 45)), new C4692b(26, new C4691a(17, 21), new C4691a(4, 22)), new C4692b(26, new C4691a(9, 13), new C4691a(16, 14))), new C4690g(20, new int[]{6, 34, 62, 90}, new C4692b(28, new C4691a(3, 107), new C4691a(5, 108)), new C4692b(26, new C4691a(3, 41), new C4691a(13, 42)), new C4692b(30, new C4691a(15, 24), new C4691a(5, 25)), new C4692b(28, new C4691a(15, 15), new C4691a(10, 16))), new C4690g(21, new int[]{6, 28, 50, 72, 94}, new C4692b(28, new C4691a(4, 116), new C4691a(4, 117)), new C4692b(26, new C4691a(17, 42)), new C4692b(28, new C4691a(17, 22), new C4691a(6, 23)), new C4692b(30, new C4691a(19, 16), new C4691a(6, 17))), new C4690g(22, new int[]{6, 26, 50, 74, 98}, new C4692b(28, new C4691a(2, 111), new C4691a(7, 112)), new C4692b(28, new C4691a(17, 46)), new C4692b(30, new C4691a(7, 24), new C4691a(16, 25)), new C4692b(24, new C4691a(34, 13))), new C4690g(23, new int[]{6, 30, 54, 78, 102}, new C4692b(30, new C4691a(4, 121), new C4691a(5, 122)), new C4692b(28, new C4691a(4, 47), new C4691a(14, 48)), new C4692b(30, new C4691a(11, 24), new C4691a(14, 25)), new C4692b(30, new C4691a(16, 15), new C4691a(14, 16))), new C4690g(24, new int[]{6, 28, 54, 80, 106}, new C4692b(30, new C4691a(6, 117), new C4691a(4, 118)), new C4692b(28, new C4691a(6, 45), new C4691a(14, 46)), new C4692b(30, new C4691a(11, 24), new C4691a(16, 25)), new C4692b(30, new C4691a(30, 16), new C4691a(2, 17))), new C4690g(25, new int[]{6, 32, 58, 84, 110}, new C4692b(26, new C4691a(8, 106), new C4691a(4, 107)), new C4692b(28, new C4691a(8, 47), new C4691a(13, 48)), new C4692b(30, new C4691a(7, 24), new C4691a(22, 25)), new C4692b(30, new C4691a(22, 15), new C4691a(13, 16))), new C4690g(26, new int[]{6, 30, 58, 86, 114}, new C4692b(28, new C4691a(10, 114), new C4691a(2, 115)), new C4692b(28, new C4691a(19, 46), new C4691a(4, 47)), new C4692b(28, new C4691a(28, 22), new C4691a(6, 23)), new C4692b(30, new C4691a(33, 16), new C4691a(4, 17))), new C4690g(27, new int[]{6, 34, 62, 90, 118}, new C4692b(30, new C4691a(8, 122), new C4691a(4, 123)), new C4692b(28, new C4691a(22, 45), new C4691a(3, 46)), new C4692b(30, new C4691a(8, 23), new C4691a(26, 24)), new C4692b(30, new C4691a(12, 15), new C4691a(28, 16))), new C4690g(28, new int[]{6, 26, 50, 74, 98, 122}, new C4692b(30, new C4691a(3, 117), new C4691a(10, 118)), new C4692b(28, new C4691a(3, 45), new C4691a(23, 46)), new C4692b(30, new C4691a(4, 24), new C4691a(31, 25)), new C4692b(30, new C4691a(11, 15), new C4691a(31, 16))), new C4690g(29, new int[]{6, 30, 54, 78, 102, 126}, new C4692b(30, new C4691a(7, 116), new C4691a(7, 117)), new C4692b(28, new C4691a(21, 45), new C4691a(7, 46)), new C4692b(30, new C4691a(1, 23), new C4691a(37, 24)), new C4692b(30, new C4691a(19, 15), new C4691a(26, 16))), new C4690g(30, new int[]{6, 26, 52, 78, 104, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED}, new C4692b(30, new C4691a(5, 115), new C4691a(10, 116)), new C4692b(28, new C4691a(19, 47), new C4691a(10, 48)), new C4692b(30, new C4691a(15, 24), new C4691a(25, 25)), new C4692b(30, new C4691a(23, 15), new C4691a(25, 16))), new C4690g(31, new int[]{6, 30, 56, 82, 108, 134}, new C4692b(30, new C4691a(13, 115), new C4691a(3, 116)), new C4692b(28, new C4691a(2, 46), new C4691a(29, 47)), new C4692b(30, new C4691a(42, 24), new C4691a(1, 25)), new C4692b(30, new C4691a(23, 15), new C4691a(28, 16))), new C4690g(32, new int[]{6, 34, 60, 86, 112, 138}, new C4692b(30, new C4691a(17, 115)), new C4692b(28, new C4691a(10, 46), new C4691a(23, 47)), new C4692b(30, new C4691a(10, 24), new C4691a(35, 25)), new C4692b(30, new C4691a(19, 15), new C4691a(35, 16))), new C4690g(33, new int[]{6, 30, 58, 86, 114, TbsListener.ErrorCode.NEEDDOWNLOAD_3}, new C4692b(30, new C4691a(17, 115), new C4691a(1, 116)), new C4692b(28, new C4691a(14, 46), new C4691a(21, 47)), new C4692b(30, new C4691a(29, 24), new C4691a(19, 25)), new C4692b(30, new C4691a(11, 15), new C4691a(46, 16))), new C4690g(34, new int[]{6, 34, 62, 90, 118, TbsListener.ErrorCode.NEEDDOWNLOAD_7}, new C4692b(30, new C4691a(13, 115), new C4691a(6, 116)), new C4692b(28, new C4691a(14, 46), new C4691a(23, 47)), new C4692b(30, new C4691a(44, 24), new C4691a(7, 25)), new C4692b(30, new C4691a(59, 16), new C4691a(1, 17))), new C4690g(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new C4692b(30, new C4691a(12, 121), new C4691a(7, 122)), new C4692b(28, new C4691a(12, 47), new C4691a(26, 48)), new C4692b(30, new C4691a(39, 24), new C4691a(14, 25)), new C4692b(30, new C4691a(22, 15), new C4691a(41, 16))), new C4690g(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new C4692b(30, new C4691a(6, 121), new C4691a(14, 122)), new C4692b(28, new C4691a(6, 47), new C4691a(34, 48)), new C4692b(30, new C4691a(46, 24), new C4691a(10, 25)), new C4692b(30, new C4691a(2, 15), new C4691a(64, 16))), new C4690g(37, new int[]{6, 28, 54, 80, 106, 132, Opcodes.IFLE}, new C4692b(30, new C4691a(17, 122), new C4691a(4, 123)), new C4692b(28, new C4691a(29, 46), new C4691a(14, 47)), new C4692b(30, new C4691a(49, 24), new C4691a(10, 25)), new C4692b(30, new C4691a(24, 15), new C4691a(46, 16))), new C4690g(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new C4692b(30, new C4691a(4, 122), new C4691a(18, 123)), new C4692b(28, new C4691a(13, 46), new C4691a(32, 47)), new C4692b(30, new C4691a(48, 24), new C4691a(14, 25)), new C4692b(30, new C4691a(42, 15), new C4691a(32, 16))), new C4690g(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new C4692b(30, new C4691a(20, 117), new C4691a(4, 118)), new C4692b(28, new C4691a(40, 47), new C4691a(7, 48)), new C4692b(30, new C4691a(43, 24), new C4691a(22, 25)), new C4692b(30, new C4691a(10, 15), new C4691a(67, 16))), new C4690g(40, new int[]{6, 30, 58, 86, 114, TbsListener.ErrorCode.NEEDDOWNLOAD_3, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE}, new C4692b(30, new C4691a(19, 118), new C4691a(6, 119)), new C4692b(28, new C4691a(18, 47), new C4691a(31, 48)), new C4692b(30, new C4691a(34, 24), new C4691a(34, 25)), new C4692b(30, new C4691a(20, 15), new C4691a(61, 16)))};
    }

    /* renamed from: a */
    public C4692b m5241a(ErrorCorrectionLevel errorCorrectionLevel) {
        return this.f16994c[errorCorrectionLevel.ordinal()];
    }

    /* renamed from: b */
    public int[] m5240b() {
        return this.f16993b;
    }

    /* renamed from: c */
    public int m5238c() {
        return (this.f16992a * 4) + 17;
    }

    /* renamed from: d */
    public int m5236d() {
        return this.f16995d;
    }

    /* renamed from: e */
    public int m5235e() {
        return this.f16992a;
    }

    public String toString() {
        return String.valueOf(this.f16992a);
    }

    /* renamed from: a */
    public static C4690g m5242a(int i) {
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        while (true) {
            int[] iArr = f16990e;
            if (i2 < iArr.length) {
                int i5 = iArr[i2];
                if (i5 == i) {
                    return m5237c(i2 + 7);
                }
                int c = FormatInformation.m5245c(i, i5);
                if (c < i3) {
                    i4 = i2 + 7;
                    i3 = c;
                }
                i2++;
            } else if (i3 <= 3) {
                return m5237c(i4);
            } else {
                return null;
            }
        }
    }

    /* renamed from: b */
    public static C4690g m5239b(int i) throws FormatException {
        if (i % 4 == 1) {
            try {
                return m5237c((i - 17) / 4);
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: c */
    public static C4690g m5237c(int i) {
        if (i > 0 && i <= 40) {
            return f16991f[i - 1];
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public BitMatrix m5243a() {
        int c = m5238c();
        BitMatrix bVar = new BitMatrix(c);
        bVar.m5821a(0, 0, 9, 9);
        int i = c - 8;
        bVar.m5821a(i, 0, 8, 9);
        bVar.m5821a(0, i, 9, 8);
        int length = this.f16993b.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = this.f16993b[i2] - 2;
            for (int i4 = 0; i4 < length; i4++) {
                if (!((i2 == 0 && (i4 == 0 || i4 == length - 1)) || (i2 == length - 1 && i4 == 0))) {
                    bVar.m5821a(this.f16993b[i4] - 2, i3, 5, 5);
                }
            }
        }
        int i5 = c - 17;
        bVar.m5821a(6, 9, 1, i5);
        bVar.m5821a(9, 6, i5, 1);
        if (this.f16992a > 6) {
            int i6 = c - 11;
            bVar.m5821a(i6, 0, 3, 6);
            bVar.m5821a(0, i6, 6, 3);
        }
        return bVar;
    }
}
