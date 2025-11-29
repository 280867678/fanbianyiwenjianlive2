package p063c.p118i.p195d.p215z.p216c;

import com.arialyy.aria.core.listener.ISchedulers;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.taobao.sophix.PatchStatus;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.p199u.C2958b;

/* renamed from: c.i.d.z.c.j */
/* loaded from: classes.dex */
public final class C3082j {

    /* renamed from: a */
    private static final int[] f12800a = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* renamed from: b */
    private static final C3082j[] f12801b = m15185b();

    /* renamed from: c */
    private final int f12802c;

    /* renamed from: d */
    private final int[] f12803d;

    /* renamed from: e */
    private final C3084b[] f12804e;

    /* renamed from: f */
    private final int f12805f;

    /* renamed from: c.i.d.z.c.j$a */
    /* loaded from: classes.dex */
    public static final class C3083a {

        /* renamed from: a */
        private final int f12806a;

        /* renamed from: b */
        private final int f12807b;

        C3083a(int i, int i2) {
            this.f12806a = i;
            this.f12807b = i2;
        }

        /* renamed from: a */
        public int m15176a() {
            return this.f12806a;
        }

        /* renamed from: b */
        public int m15175b() {
            return this.f12807b;
        }
    }

    /* renamed from: c.i.d.z.c.j$b */
    /* loaded from: classes.dex */
    public static final class C3084b {

        /* renamed from: a */
        private final int f12808a;

        /* renamed from: b */
        private final C3083a[] f12809b;

        C3084b(int i, C3083a... c3083aArr) {
            this.f12808a = i;
            this.f12809b = c3083aArr;
        }

        /* renamed from: a */
        public C3083a[] m15174a() {
            return this.f12809b;
        }

        /* renamed from: b */
        public int m15173b() {
            return this.f12808a;
        }

        /* renamed from: c */
        public int m15172c() {
            int i = 0;
            for (C3083a c3083a : this.f12809b) {
                i += c3083a.m15176a();
            }
            return i;
        }

        /* renamed from: d */
        public int m15171d() {
            return this.f12808a * m15172c();
        }
    }

    private C3082j(int i, int[] iArr, C3084b... c3084bArr) {
        C3083a[] m15174a;
        this.f12802c = i;
        this.f12803d = iArr;
        this.f12804e = c3084bArr;
        int m15173b = c3084bArr[0].m15173b();
        int i2 = 0;
        for (C3083a c3083a : c3084bArr[0].m15174a()) {
            i2 += c3083a.m15176a() * (c3083a.m15175b() + m15173b);
        }
        this.f12805f = i2;
    }

    /* renamed from: b */
    private static C3082j[] m15185b() {
        return new C3082j[]{new C3082j(1, new int[0], new C3084b(7, new C3083a(1, 19)), new C3084b(10, new C3083a(1, 16)), new C3084b(13, new C3083a(1, 13)), new C3084b(17, new C3083a(1, 9))), new C3082j(2, new int[]{6, 18}, new C3084b(10, new C3083a(1, 34)), new C3084b(16, new C3083a(1, 28)), new C3084b(22, new C3083a(1, 22)), new C3084b(28, new C3083a(1, 16))), new C3082j(3, new int[]{6, 22}, new C3084b(15, new C3083a(1, 55)), new C3084b(26, new C3083a(1, 44)), new C3084b(18, new C3083a(2, 17)), new C3084b(22, new C3083a(2, 13))), new C3082j(4, new int[]{6, 26}, new C3084b(20, new C3083a(1, 80)), new C3084b(18, new C3083a(2, 32)), new C3084b(26, new C3083a(2, 24)), new C3084b(16, new C3083a(4, 9))), new C3082j(5, new int[]{6, 30}, new C3084b(26, new C3083a(1, 108)), new C3084b(24, new C3083a(2, 43)), new C3084b(18, new C3083a(2, 15), new C3083a(2, 16)), new C3084b(22, new C3083a(2, 11), new C3083a(2, 12))), new C3082j(6, new int[]{6, 34}, new C3084b(18, new C3083a(2, 68)), new C3084b(16, new C3083a(4, 27)), new C3084b(24, new C3083a(4, 19)), new C3084b(28, new C3083a(4, 15))), new C3082j(7, new int[]{6, 22, 38}, new C3084b(20, new C3083a(2, 78)), new C3084b(18, new C3083a(4, 31)), new C3084b(18, new C3083a(2, 14), new C3083a(4, 15)), new C3084b(26, new C3083a(4, 13), new C3083a(1, 14))), new C3082j(8, new int[]{6, 24, 42}, new C3084b(24, new C3083a(2, 97)), new C3084b(22, new C3083a(2, 38), new C3083a(2, 39)), new C3084b(22, new C3083a(4, 18), new C3083a(2, 19)), new C3084b(26, new C3083a(4, 14), new C3083a(2, 15))), new C3082j(9, new int[]{6, 26, 46}, new C3084b(30, new C3083a(2, 116)), new C3084b(22, new C3083a(3, 36), new C3083a(2, 37)), new C3084b(20, new C3083a(4, 16), new C3083a(4, 17)), new C3084b(24, new C3083a(4, 12), new C3083a(4, 13))), new C3082j(10, new int[]{6, 28, 50}, new C3084b(18, new C3083a(2, 68), new C3083a(2, 69)), new C3084b(26, new C3083a(4, 43), new C3083a(1, 44)), new C3084b(24, new C3083a(6, 19), new C3083a(2, 20)), new C3084b(28, new C3083a(6, 15), new C3083a(2, 16))), new C3082j(11, new int[]{6, 30, 54}, new C3084b(20, new C3083a(4, 81)), new C3084b(30, new C3083a(1, 50), new C3083a(4, 51)), new C3084b(28, new C3083a(4, 22), new C3083a(4, 23)), new C3084b(24, new C3083a(3, 12), new C3083a(8, 13))), new C3082j(12, new int[]{6, 32, 58}, new C3084b(24, new C3083a(2, 92), new C3083a(2, 93)), new C3084b(22, new C3083a(6, 36), new C3083a(2, 37)), new C3084b(26, new C3083a(4, 20), new C3083a(6, 21)), new C3084b(28, new C3083a(7, 14), new C3083a(4, 15))), new C3082j(13, new int[]{6, 34, 62}, new C3084b(26, new C3083a(4, 107)), new C3084b(22, new C3083a(8, 37), new C3083a(1, 38)), new C3084b(24, new C3083a(8, 20), new C3083a(4, 21)), new C3084b(22, new C3083a(12, 11), new C3083a(4, 12))), new C3082j(14, new int[]{6, 26, 46, 66}, new C3084b(30, new C3083a(3, 115), new C3083a(1, 116)), new C3084b(24, new C3083a(4, 40), new C3083a(5, 41)), new C3084b(20, new C3083a(11, 16), new C3083a(5, 17)), new C3084b(24, new C3083a(11, 12), new C3083a(5, 13))), new C3082j(15, new int[]{6, 26, 48, 70}, new C3084b(22, new C3083a(5, 87), new C3083a(1, 88)), new C3084b(24, new C3083a(5, 41), new C3083a(5, 42)), new C3084b(30, new C3083a(5, 24), new C3083a(7, 25)), new C3084b(24, new C3083a(11, 12), new C3083a(7, 13))), new C3082j(16, new int[]{6, 26, 50, 74}, new C3084b(24, new C3083a(5, 98), new C3083a(1, 99)), new C3084b(28, new C3083a(7, 45), new C3083a(3, 46)), new C3084b(24, new C3083a(15, 19), new C3083a(2, 20)), new C3084b(30, new C3083a(3, 15), new C3083a(13, 16))), new C3082j(17, new int[]{6, 30, 54, 78}, new C3084b(28, new C3083a(1, 107), new C3083a(5, 108)), new C3084b(28, new C3083a(10, 46), new C3083a(1, 47)), new C3084b(28, new C3083a(1, 22), new C3083a(15, 23)), new C3084b(28, new C3083a(2, 14), new C3083a(17, 15))), new C3082j(18, new int[]{6, 30, 56, 82}, new C3084b(30, new C3083a(5, 120), new C3083a(1, 121)), new C3084b(26, new C3083a(9, 43), new C3083a(4, 44)), new C3084b(28, new C3083a(17, 22), new C3083a(1, 23)), new C3084b(28, new C3083a(2, 14), new C3083a(19, 15))), new C3082j(19, new int[]{6, 30, 58, 86}, new C3084b(28, new C3083a(3, 113), new C3083a(4, 114)), new C3084b(26, new C3083a(3, 44), new C3083a(11, 45)), new C3084b(26, new C3083a(17, 21), new C3083a(4, 22)), new C3084b(26, new C3083a(9, 13), new C3083a(16, 14))), new C3082j(20, new int[]{6, 34, 62, 90}, new C3084b(28, new C3083a(3, 107), new C3083a(5, 108)), new C3084b(26, new C3083a(3, 41), new C3083a(13, 42)), new C3084b(30, new C3083a(15, 24), new C3083a(5, 25)), new C3084b(28, new C3083a(15, 15), new C3083a(10, 16))), new C3082j(21, new int[]{6, 28, 50, 72, 94}, new C3084b(28, new C3083a(4, 116), new C3083a(4, 117)), new C3084b(26, new C3083a(17, 42)), new C3084b(28, new C3083a(17, 22), new C3083a(6, 23)), new C3084b(30, new C3083a(19, 16), new C3083a(6, 17))), new C3082j(22, new int[]{6, 26, 50, 74, 98}, new C3084b(28, new C3083a(2, 111), new C3083a(7, 112)), new C3084b(28, new C3083a(17, 46)), new C3084b(30, new C3083a(7, 24), new C3083a(16, 25)), new C3084b(24, new C3083a(34, 13))), new C3082j(23, new int[]{6, 30, 54, 78, 102}, new C3084b(30, new C3083a(4, 121), new C3083a(5, 122)), new C3084b(28, new C3083a(4, 47), new C3083a(14, 48)), new C3084b(30, new C3083a(11, 24), new C3083a(14, 25)), new C3084b(30, new C3083a(16, 15), new C3083a(14, 16))), new C3082j(24, new int[]{6, 28, 54, 80, 106}, new C3084b(30, new C3083a(6, 117), new C3083a(4, 118)), new C3084b(28, new C3083a(6, 45), new C3083a(14, 46)), new C3084b(30, new C3083a(11, 24), new C3083a(16, 25)), new C3084b(30, new C3083a(30, 16), new C3083a(2, 17))), new C3082j(25, new int[]{6, 32, 58, 84, 110}, new C3084b(26, new C3083a(8, 106), new C3083a(4, 107)), new C3084b(28, new C3083a(8, 47), new C3083a(13, 48)), new C3084b(30, new C3083a(7, 24), new C3083a(22, 25)), new C3084b(30, new C3083a(22, 15), new C3083a(13, 16))), new C3082j(26, new int[]{6, 30, 58, 86, 114}, new C3084b(28, new C3083a(10, 114), new C3083a(2, 115)), new C3084b(28, new C3083a(19, 46), new C3083a(4, 47)), new C3084b(28, new C3083a(28, 22), new C3083a(6, 23)), new C3084b(30, new C3083a(33, 16), new C3083a(4, 17))), new C3082j(27, new int[]{6, 34, 62, 90, 118}, new C3084b(30, new C3083a(8, 122), new C3083a(4, 123)), new C3084b(28, new C3083a(22, 45), new C3083a(3, 46)), new C3084b(30, new C3083a(8, 23), new C3083a(26, 24)), new C3084b(30, new C3083a(12, 15), new C3083a(28, 16))), new C3082j(28, new int[]{6, 26, 50, 74, 98, 122}, new C3084b(30, new C3083a(3, 117), new C3083a(10, 118)), new C3084b(28, new C3083a(3, 45), new C3083a(23, 46)), new C3084b(30, new C3083a(4, 24), new C3083a(31, 25)), new C3084b(30, new C3083a(11, 15), new C3083a(31, 16))), new C3082j(29, new int[]{6, 30, 54, 78, 102, 126}, new C3084b(30, new C3083a(7, 116), new C3083a(7, 117)), new C3084b(28, new C3083a(21, 45), new C3083a(7, 46)), new C3084b(30, new C3083a(1, 23), new C3083a(37, 24)), new C3084b(30, new C3083a(19, 15), new C3083a(26, 16))), new C3082j(30, new int[]{6, 26, 52, 78, 104, 130}, new C3084b(30, new C3083a(5, 115), new C3083a(10, 116)), new C3084b(28, new C3083a(19, 47), new C3083a(10, 48)), new C3084b(30, new C3083a(15, 24), new C3083a(25, 25)), new C3084b(30, new C3083a(23, 15), new C3083a(25, 16))), new C3082j(31, new int[]{6, 30, 56, 82, 108, PatchStatus.CODE_LOAD_LIB_LOST}, new C3084b(30, new C3083a(13, 115), new C3083a(3, 116)), new C3084b(28, new C3083a(2, 46), new C3083a(29, 47)), new C3084b(30, new C3083a(42, 24), new C3083a(1, 25)), new C3084b(30, new C3083a(23, 15), new C3083a(28, 16))), new C3082j(32, new int[]{6, 34, 60, 86, 112, 138}, new C3084b(30, new C3083a(17, 115)), new C3084b(28, new C3083a(10, 46), new C3083a(23, 47)), new C3084b(30, new C3083a(10, 24), new C3083a(35, 25)), new C3084b(30, new C3083a(19, 15), new C3083a(35, 16))), new C3082j(33, new int[]{6, 30, 58, 86, 114, 142}, new C3084b(30, new C3083a(17, 115), new C3083a(1, 116)), new C3084b(28, new C3083a(14, 46), new C3083a(21, 47)), new C3084b(30, new C3083a(29, 24), new C3083a(19, 25)), new C3084b(30, new C3083a(11, 15), new C3083a(46, 16))), new C3082j(34, new int[]{6, 34, 62, 90, 118, 146}, new C3084b(30, new C3083a(13, 115), new C3083a(6, 116)), new C3084b(28, new C3083a(14, 46), new C3083a(23, 47)), new C3084b(30, new C3083a(44, 24), new C3083a(7, 25)), new C3084b(30, new C3083a(59, 16), new C3083a(1, 17))), new C3082j(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new C3084b(30, new C3083a(12, 121), new C3083a(7, 122)), new C3084b(28, new C3083a(12, 47), new C3083a(26, 48)), new C3084b(30, new C3083a(39, 24), new C3083a(14, 25)), new C3084b(30, new C3083a(22, 15), new C3083a(41, 16))), new C3082j(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new C3084b(30, new C3083a(6, 121), new C3083a(14, 122)), new C3084b(28, new C3083a(6, 47), new C3083a(34, 48)), new C3084b(30, new C3083a(46, 24), new C3083a(10, 25)), new C3084b(30, new C3083a(2, 15), new C3083a(64, 16))), new C3082j(37, new int[]{6, 28, 54, 80, 106, PatchStatus.CODE_LOAD_LIB_CPUABIS, 158}, new C3084b(30, new C3083a(17, 122), new C3083a(4, 123)), new C3084b(28, new C3083a(29, 46), new C3083a(14, 47)), new C3084b(30, new C3083a(49, 24), new C3083a(10, 25)), new C3084b(30, new C3083a(24, 15), new C3083a(46, 16))), new C3082j(38, new int[]{6, 32, 58, 84, 110, PatchStatus.CODE_LOAD_LIB_INJECT, 162}, new C3084b(30, new C3083a(4, 122), new C3083a(18, 123)), new C3084b(28, new C3083a(13, 46), new C3083a(32, 47)), new C3084b(30, new C3083a(48, 24), new C3083a(14, 25)), new C3084b(30, new C3083a(42, 15), new C3083a(32, 16))), new C3082j(39, new int[]{6, 26, 54, 82, 110, 138, ISchedulers.SUB_RUNNING}, new C3084b(30, new C3083a(20, 117), new C3083a(4, 118)), new C3084b(28, new C3083a(40, 47), new C3083a(7, 48)), new C3084b(30, new C3083a(43, 24), new C3083a(22, 25)), new C3084b(30, new C3083a(10, 15), new C3083a(67, 16))), new C3082j(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new C3084b(30, new C3083a(19, 118), new C3083a(6, 119)), new C3084b(28, new C3083a(18, 47), new C3083a(31, 48)), new C3084b(30, new C3083a(34, 24), new C3083a(34, 25)), new C3084b(30, new C3083a(20, 15), new C3083a(61, 16)))};
    }

    /* renamed from: c */
    public static C3082j m15184c(int i) {
        int i2 = 0;
        int i3 = 0;
        int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        while (true) {
            int[] iArr = f12800a;
            if (i2 >= iArr.length) {
                if (i4 > 3) {
                    return null;
                }
                return m15178i(i3);
            }
            int i5 = iArr[i2];
            if (i5 == i) {
                return m15178i(i2 + 7);
            }
            int m15188e = C3079g.m15188e(i, i5);
            if (m15188e < i4) {
                i3 = i2 + 7;
                i4 = m15188e;
            }
            i2++;
        }
    }

    /* renamed from: g */
    public static C3082j m15180g(int i) {
        if (i % 4 == 1) {
            try {
                return m15178i((i - 17) / 4);
            } catch (IllegalArgumentException unused) {
                throw C2937g.m15758a();
            }
        }
        throw C2937g.m15758a();
    }

    /* renamed from: i */
    public static C3082j m15178i(int i) {
        if (i <= 0 || i > 40) {
            throw new IllegalArgumentException();
        }
        return f12801b[i - 1];
    }

    /* renamed from: a */
    public C2958b m15186a() {
        int m15182e = m15182e();
        C2958b c2958b = new C2958b(m15182e);
        c2958b.m15666n(0, 0, 9, 9);
        int i = m15182e - 8;
        c2958b.m15666n(i, 0, 8, 9);
        c2958b.m15666n(0, i, 9, 8);
        int length = this.f12803d.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = this.f12803d[i2] - 2;
            for (int i4 = 0; i4 < length; i4++) {
                if ((i2 != 0 || (i4 != 0 && i4 != length - 1)) && (i2 != length - 1 || i4 != 0)) {
                    c2958b.m15666n(this.f12803d[i4] - 2, i3, 5, 5);
                }
            }
        }
        int i5 = m15182e - 17;
        c2958b.m15666n(6, 9, 1, i5);
        c2958b.m15666n(9, 6, i5, 1);
        if (this.f12802c > 6) {
            int i6 = m15182e - 11;
            c2958b.m15666n(i6, 0, 3, 6);
            c2958b.m15666n(0, i6, 6, 3);
        }
        return c2958b;
    }

    /* renamed from: d */
    public int[] m15183d() {
        return this.f12803d;
    }

    /* renamed from: e */
    public int m15182e() {
        return (this.f12802c * 4) + 17;
    }

    /* renamed from: f */
    public C3084b m15181f(EnumC3078f enumC3078f) {
        return this.f12804e[enumC3078f.ordinal()];
    }

    /* renamed from: h */
    public int m15179h() {
        return this.f12805f;
    }

    /* renamed from: j */
    public int m15177j() {
        return this.f12802c;
    }

    public String toString() {
        return String.valueOf(this.f12802c);
    }
}
