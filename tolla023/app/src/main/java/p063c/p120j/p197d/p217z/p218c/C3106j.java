package p063c.p120j.p197d.p217z.p218c;

import com.arialyy.aria.core.listener.ISchedulers;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.taobao.sophix.PatchStatus;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.p201u.C2982b;

/* renamed from: c.j.d.z.c.j */
/* loaded from: classes.dex */
public final class C3106j {

    /* renamed from: a */
    private static final int[] f12828a = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* renamed from: b */
    private static final C3106j[] f12829b = m16192b();

    /* renamed from: c */
    private final int f12830c;

    /* renamed from: d */
    private final int[] f12831d;

    /* renamed from: e */
    private final C3108b[] f12832e;

    /* renamed from: f */
    private final int f12833f;

    /* renamed from: c.j.d.z.c.j$a */
    /* loaded from: classes.dex */
    public static final class C3107a {

        /* renamed from: a */
        private final int f12834a;

        /* renamed from: b */
        private final int f12835b;

        C3107a(int i, int i2) {
            this.f12834a = i;
            this.f12835b = i2;
        }

        /* renamed from: a */
        public int m16183a() {
            return this.f12834a;
        }

        /* renamed from: b */
        public int m16182b() {
            return this.f12835b;
        }
    }

    /* renamed from: c.j.d.z.c.j$b */
    /* loaded from: classes.dex */
    public static final class C3108b {

        /* renamed from: a */
        private final int f12836a;

        /* renamed from: b */
        private final C3107a[] f12837b;

        C3108b(int i, C3107a... c3107aArr) {
            this.f12836a = i;
            this.f12837b = c3107aArr;
        }

        /* renamed from: a */
        public C3107a[] m16181a() {
            return this.f12837b;
        }

        /* renamed from: b */
        public int m16180b() {
            return this.f12836a;
        }

        /* renamed from: c */
        public int m16179c() {
            int i = 0;
            for (C3107a c3107a : this.f12837b) {
                i += c3107a.m16183a();
            }
            return i;
        }

        /* renamed from: d */
        public int m16178d() {
            return this.f12836a * m16179c();
        }
    }

    private C3106j(int i, int[] iArr, C3108b... c3108bArr) {
        C3107a[] m16181a;
        this.f12830c = i;
        this.f12831d = iArr;
        this.f12832e = c3108bArr;
        int m16180b = c3108bArr[0].m16180b();
        int i2 = 0;
        for (C3107a c3107a : c3108bArr[0].m16181a()) {
            i2 += c3107a.m16183a() * (c3107a.m16182b() + m16180b);
        }
        this.f12833f = i2;
    }

    /* renamed from: b */
    private static C3106j[] m16192b() {
        return new C3106j[]{new C3106j(1, new int[0], new C3108b(7, new C3107a(1, 19)), new C3108b(10, new C3107a(1, 16)), new C3108b(13, new C3107a(1, 13)), new C3108b(17, new C3107a(1, 9))), new C3106j(2, new int[]{6, 18}, new C3108b(10, new C3107a(1, 34)), new C3108b(16, new C3107a(1, 28)), new C3108b(22, new C3107a(1, 22)), new C3108b(28, new C3107a(1, 16))), new C3106j(3, new int[]{6, 22}, new C3108b(15, new C3107a(1, 55)), new C3108b(26, new C3107a(1, 44)), new C3108b(18, new C3107a(2, 17)), new C3108b(22, new C3107a(2, 13))), new C3106j(4, new int[]{6, 26}, new C3108b(20, new C3107a(1, 80)), new C3108b(18, new C3107a(2, 32)), new C3108b(26, new C3107a(2, 24)), new C3108b(16, new C3107a(4, 9))), new C3106j(5, new int[]{6, 30}, new C3108b(26, new C3107a(1, 108)), new C3108b(24, new C3107a(2, 43)), new C3108b(18, new C3107a(2, 15), new C3107a(2, 16)), new C3108b(22, new C3107a(2, 11), new C3107a(2, 12))), new C3106j(6, new int[]{6, 34}, new C3108b(18, new C3107a(2, 68)), new C3108b(16, new C3107a(4, 27)), new C3108b(24, new C3107a(4, 19)), new C3108b(28, new C3107a(4, 15))), new C3106j(7, new int[]{6, 22, 38}, new C3108b(20, new C3107a(2, 78)), new C3108b(18, new C3107a(4, 31)), new C3108b(18, new C3107a(2, 14), new C3107a(4, 15)), new C3108b(26, new C3107a(4, 13), new C3107a(1, 14))), new C3106j(8, new int[]{6, 24, 42}, new C3108b(24, new C3107a(2, 97)), new C3108b(22, new C3107a(2, 38), new C3107a(2, 39)), new C3108b(22, new C3107a(4, 18), new C3107a(2, 19)), new C3108b(26, new C3107a(4, 14), new C3107a(2, 15))), new C3106j(9, new int[]{6, 26, 46}, new C3108b(30, new C3107a(2, 116)), new C3108b(22, new C3107a(3, 36), new C3107a(2, 37)), new C3108b(20, new C3107a(4, 16), new C3107a(4, 17)), new C3108b(24, new C3107a(4, 12), new C3107a(4, 13))), new C3106j(10, new int[]{6, 28, 50}, new C3108b(18, new C3107a(2, 68), new C3107a(2, 69)), new C3108b(26, new C3107a(4, 43), new C3107a(1, 44)), new C3108b(24, new C3107a(6, 19), new C3107a(2, 20)), new C3108b(28, new C3107a(6, 15), new C3107a(2, 16))), new C3106j(11, new int[]{6, 30, 54}, new C3108b(20, new C3107a(4, 81)), new C3108b(30, new C3107a(1, 50), new C3107a(4, 51)), new C3108b(28, new C3107a(4, 22), new C3107a(4, 23)), new C3108b(24, new C3107a(3, 12), new C3107a(8, 13))), new C3106j(12, new int[]{6, 32, 58}, new C3108b(24, new C3107a(2, 92), new C3107a(2, 93)), new C3108b(22, new C3107a(6, 36), new C3107a(2, 37)), new C3108b(26, new C3107a(4, 20), new C3107a(6, 21)), new C3108b(28, new C3107a(7, 14), new C3107a(4, 15))), new C3106j(13, new int[]{6, 34, 62}, new C3108b(26, new C3107a(4, 107)), new C3108b(22, new C3107a(8, 37), new C3107a(1, 38)), new C3108b(24, new C3107a(8, 20), new C3107a(4, 21)), new C3108b(22, new C3107a(12, 11), new C3107a(4, 12))), new C3106j(14, new int[]{6, 26, 46, 66}, new C3108b(30, new C3107a(3, 115), new C3107a(1, 116)), new C3108b(24, new C3107a(4, 40), new C3107a(5, 41)), new C3108b(20, new C3107a(11, 16), new C3107a(5, 17)), new C3108b(24, new C3107a(11, 12), new C3107a(5, 13))), new C3106j(15, new int[]{6, 26, 48, 70}, new C3108b(22, new C3107a(5, 87), new C3107a(1, 88)), new C3108b(24, new C3107a(5, 41), new C3107a(5, 42)), new C3108b(30, new C3107a(5, 24), new C3107a(7, 25)), new C3108b(24, new C3107a(11, 12), new C3107a(7, 13))), new C3106j(16, new int[]{6, 26, 50, 74}, new C3108b(24, new C3107a(5, 98), new C3107a(1, 99)), new C3108b(28, new C3107a(7, 45), new C3107a(3, 46)), new C3108b(24, new C3107a(15, 19), new C3107a(2, 20)), new C3108b(30, new C3107a(3, 15), new C3107a(13, 16))), new C3106j(17, new int[]{6, 30, 54, 78}, new C3108b(28, new C3107a(1, 107), new C3107a(5, 108)), new C3108b(28, new C3107a(10, 46), new C3107a(1, 47)), new C3108b(28, new C3107a(1, 22), new C3107a(15, 23)), new C3108b(28, new C3107a(2, 14), new C3107a(17, 15))), new C3106j(18, new int[]{6, 30, 56, 82}, new C3108b(30, new C3107a(5, 120), new C3107a(1, 121)), new C3108b(26, new C3107a(9, 43), new C3107a(4, 44)), new C3108b(28, new C3107a(17, 22), new C3107a(1, 23)), new C3108b(28, new C3107a(2, 14), new C3107a(19, 15))), new C3106j(19, new int[]{6, 30, 58, 86}, new C3108b(28, new C3107a(3, 113), new C3107a(4, 114)), new C3108b(26, new C3107a(3, 44), new C3107a(11, 45)), new C3108b(26, new C3107a(17, 21), new C3107a(4, 22)), new C3108b(26, new C3107a(9, 13), new C3107a(16, 14))), new C3106j(20, new int[]{6, 34, 62, 90}, new C3108b(28, new C3107a(3, 107), new C3107a(5, 108)), new C3108b(26, new C3107a(3, 41), new C3107a(13, 42)), new C3108b(30, new C3107a(15, 24), new C3107a(5, 25)), new C3108b(28, new C3107a(15, 15), new C3107a(10, 16))), new C3106j(21, new int[]{6, 28, 50, 72, 94}, new C3108b(28, new C3107a(4, 116), new C3107a(4, 117)), new C3108b(26, new C3107a(17, 42)), new C3108b(28, new C3107a(17, 22), new C3107a(6, 23)), new C3108b(30, new C3107a(19, 16), new C3107a(6, 17))), new C3106j(22, new int[]{6, 26, 50, 74, 98}, new C3108b(28, new C3107a(2, 111), new C3107a(7, 112)), new C3108b(28, new C3107a(17, 46)), new C3108b(30, new C3107a(7, 24), new C3107a(16, 25)), new C3108b(24, new C3107a(34, 13))), new C3106j(23, new int[]{6, 30, 54, 78, 102}, new C3108b(30, new C3107a(4, 121), new C3107a(5, 122)), new C3108b(28, new C3107a(4, 47), new C3107a(14, 48)), new C3108b(30, new C3107a(11, 24), new C3107a(14, 25)), new C3108b(30, new C3107a(16, 15), new C3107a(14, 16))), new C3106j(24, new int[]{6, 28, 54, 80, 106}, new C3108b(30, new C3107a(6, 117), new C3107a(4, 118)), new C3108b(28, new C3107a(6, 45), new C3107a(14, 46)), new C3108b(30, new C3107a(11, 24), new C3107a(16, 25)), new C3108b(30, new C3107a(30, 16), new C3107a(2, 17))), new C3106j(25, new int[]{6, 32, 58, 84, 110}, new C3108b(26, new C3107a(8, 106), new C3107a(4, 107)), new C3108b(28, new C3107a(8, 47), new C3107a(13, 48)), new C3108b(30, new C3107a(7, 24), new C3107a(22, 25)), new C3108b(30, new C3107a(22, 15), new C3107a(13, 16))), new C3106j(26, new int[]{6, 30, 58, 86, 114}, new C3108b(28, new C3107a(10, 114), new C3107a(2, 115)), new C3108b(28, new C3107a(19, 46), new C3107a(4, 47)), new C3108b(28, new C3107a(28, 22), new C3107a(6, 23)), new C3108b(30, new C3107a(33, 16), new C3107a(4, 17))), new C3106j(27, new int[]{6, 34, 62, 90, 118}, new C3108b(30, new C3107a(8, 122), new C3107a(4, 123)), new C3108b(28, new C3107a(22, 45), new C3107a(3, 46)), new C3108b(30, new C3107a(8, 23), new C3107a(26, 24)), new C3108b(30, new C3107a(12, 15), new C3107a(28, 16))), new C3106j(28, new int[]{6, 26, 50, 74, 98, 122}, new C3108b(30, new C3107a(3, 117), new C3107a(10, 118)), new C3108b(28, new C3107a(3, 45), new C3107a(23, 46)), new C3108b(30, new C3107a(4, 24), new C3107a(31, 25)), new C3108b(30, new C3107a(11, 15), new C3107a(31, 16))), new C3106j(29, new int[]{6, 30, 54, 78, 102, 126}, new C3108b(30, new C3107a(7, 116), new C3107a(7, 117)), new C3108b(28, new C3107a(21, 45), new C3107a(7, 46)), new C3108b(30, new C3107a(1, 23), new C3107a(37, 24)), new C3108b(30, new C3107a(19, 15), new C3107a(26, 16))), new C3106j(30, new int[]{6, 26, 52, 78, 104, 130}, new C3108b(30, new C3107a(5, 115), new C3107a(10, 116)), new C3108b(28, new C3107a(19, 47), new C3107a(10, 48)), new C3108b(30, new C3107a(15, 24), new C3107a(25, 25)), new C3108b(30, new C3107a(23, 15), new C3107a(25, 16))), new C3106j(31, new int[]{6, 30, 56, 82, 108, PatchStatus.CODE_LOAD_LIB_LOST}, new C3108b(30, new C3107a(13, 115), new C3107a(3, 116)), new C3108b(28, new C3107a(2, 46), new C3107a(29, 47)), new C3108b(30, new C3107a(42, 24), new C3107a(1, 25)), new C3108b(30, new C3107a(23, 15), new C3107a(28, 16))), new C3106j(32, new int[]{6, 34, 60, 86, 112, 138}, new C3108b(30, new C3107a(17, 115)), new C3108b(28, new C3107a(10, 46), new C3107a(23, 47)), new C3108b(30, new C3107a(10, 24), new C3107a(35, 25)), new C3108b(30, new C3107a(19, 15), new C3107a(35, 16))), new C3106j(33, new int[]{6, 30, 58, 86, 114, 142}, new C3108b(30, new C3107a(17, 115), new C3107a(1, 116)), new C3108b(28, new C3107a(14, 46), new C3107a(21, 47)), new C3108b(30, new C3107a(29, 24), new C3107a(19, 25)), new C3108b(30, new C3107a(11, 15), new C3107a(46, 16))), new C3106j(34, new int[]{6, 34, 62, 90, 118, 146}, new C3108b(30, new C3107a(13, 115), new C3107a(6, 116)), new C3108b(28, new C3107a(14, 46), new C3107a(23, 47)), new C3108b(30, new C3107a(44, 24), new C3107a(7, 25)), new C3108b(30, new C3107a(59, 16), new C3107a(1, 17))), new C3106j(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new C3108b(30, new C3107a(12, 121), new C3107a(7, 122)), new C3108b(28, new C3107a(12, 47), new C3107a(26, 48)), new C3108b(30, new C3107a(39, 24), new C3107a(14, 25)), new C3108b(30, new C3107a(22, 15), new C3107a(41, 16))), new C3106j(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new C3108b(30, new C3107a(6, 121), new C3107a(14, 122)), new C3108b(28, new C3107a(6, 47), new C3107a(34, 48)), new C3108b(30, new C3107a(46, 24), new C3107a(10, 25)), new C3108b(30, new C3107a(2, 15), new C3107a(64, 16))), new C3106j(37, new int[]{6, 28, 54, 80, 106, PatchStatus.CODE_LOAD_LIB_CPUABIS, 158}, new C3108b(30, new C3107a(17, 122), new C3107a(4, 123)), new C3108b(28, new C3107a(29, 46), new C3107a(14, 47)), new C3108b(30, new C3107a(49, 24), new C3107a(10, 25)), new C3108b(30, new C3107a(24, 15), new C3107a(46, 16))), new C3106j(38, new int[]{6, 32, 58, 84, 110, PatchStatus.CODE_LOAD_LIB_INJECT, 162}, new C3108b(30, new C3107a(4, 122), new C3107a(18, 123)), new C3108b(28, new C3107a(13, 46), new C3107a(32, 47)), new C3108b(30, new C3107a(48, 24), new C3107a(14, 25)), new C3108b(30, new C3107a(42, 15), new C3107a(32, 16))), new C3106j(39, new int[]{6, 26, 54, 82, 110, 138, ISchedulers.SUB_RUNNING}, new C3108b(30, new C3107a(20, 117), new C3107a(4, 118)), new C3108b(28, new C3107a(40, 47), new C3107a(7, 48)), new C3108b(30, new C3107a(43, 24), new C3107a(22, 25)), new C3108b(30, new C3107a(10, 15), new C3107a(67, 16))), new C3106j(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new C3108b(30, new C3107a(19, 118), new C3107a(6, 119)), new C3108b(28, new C3107a(18, 47), new C3107a(31, 48)), new C3108b(30, new C3107a(34, 24), new C3107a(34, 25)), new C3108b(30, new C3107a(20, 15), new C3107a(61, 16)))};
    }

    /* renamed from: c */
    public static C3106j m16191c(int i) {
        int i2 = 0;
        int i3 = 0;
        int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        while (true) {
            int[] iArr = f12828a;
            if (i2 >= iArr.length) {
                if (i4 > 3) {
                    return null;
                }
                return m16185i(i3);
            }
            int i5 = iArr[i2];
            if (i5 == i) {
                return m16185i(i2 + 7);
            }
            int m16195e = C3103g.m16195e(i, i5);
            if (m16195e < i4) {
                i3 = i2 + 7;
                i4 = m16195e;
            }
            i2++;
        }
    }

    /* renamed from: g */
    public static C3106j m16187g(int i) {
        if (i % 4 == 1) {
            try {
                return m16185i((i - 17) / 4);
            } catch (IllegalArgumentException unused) {
                throw C2961g.m16765a();
            }
        }
        throw C2961g.m16765a();
    }

    /* renamed from: i */
    public static C3106j m16185i(int i) {
        if (i <= 0 || i > 40) {
            throw new IllegalArgumentException();
        }
        return f12829b[i - 1];
    }

    /* renamed from: a */
    public C2982b m16193a() {
        int m16189e = m16189e();
        C2982b c2982b = new C2982b(m16189e);
        c2982b.m16673m(0, 0, 9, 9);
        int i = m16189e - 8;
        c2982b.m16673m(i, 0, 8, 9);
        c2982b.m16673m(0, i, 9, 8);
        int length = this.f12831d.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = this.f12831d[i2] - 2;
            for (int i4 = 0; i4 < length; i4++) {
                if ((i2 != 0 || (i4 != 0 && i4 != length - 1)) && (i2 != length - 1 || i4 != 0)) {
                    c2982b.m16673m(this.f12831d[i4] - 2, i3, 5, 5);
                }
            }
        }
        int i5 = m16189e - 17;
        c2982b.m16673m(6, 9, 1, i5);
        c2982b.m16673m(9, 6, i5, 1);
        if (this.f12830c > 6) {
            int i6 = m16189e - 11;
            c2982b.m16673m(i6, 0, 3, 6);
            c2982b.m16673m(0, i6, 6, 3);
        }
        return c2982b;
    }

    /* renamed from: d */
    public int[] m16190d() {
        return this.f12831d;
    }

    /* renamed from: e */
    public int m16189e() {
        return (this.f12830c * 4) + 17;
    }

    /* renamed from: f */
    public C3108b m16188f(EnumC3102f enumC3102f) {
        return this.f12832e[enumC3102f.ordinal()];
    }

    /* renamed from: h */
    public int m16186h() {
        return this.f12833f;
    }

    /* renamed from: j */
    public int m16184j() {
        return this.f12830c;
    }

    public String toString() {
        return String.valueOf(this.f12830c);
    }
}
