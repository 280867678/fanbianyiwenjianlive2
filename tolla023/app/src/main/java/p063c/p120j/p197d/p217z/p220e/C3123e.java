package p063c.p120j.p197d.p217z.p220e;

import com.arialyy.aria.core.listener.ISchedulers;
import com.taobao.sophix.PatchStatus;
import p063c.p120j.p197d.C2973s;
import p063c.p120j.p197d.p201u.C2981a;
import p063c.p120j.p197d.p217z.p218c.C3106j;
import p063c.p120j.p197d.p217z.p218c.EnumC3102f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.d.z.e.e */
/* loaded from: classes.dex */
public final class C3123e {

    /* renamed from: a */
    private static final int[][] f12869a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    private static final int[][] f12870b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    private static final int[][] f12871c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, PatchStatus.CODE_LOAD_LIB_LOST, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, PatchStatus.CODE_LOAD_LIB_CPUABIS, 158}, new int[]{6, 32, 58, 84, 110, PatchStatus.CODE_LOAD_LIB_INJECT, 162}, new int[]{6, 26, 54, 82, 110, 138, ISchedulers.SUB_RUNNING}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: d */
    private static final int[][] f12872d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m16098a(C2981a c2981a, EnumC3102f enumC3102f, C3106j c3106j, int i, C3119b c3119b) {
        m16096c(c3119b);
        m16095d(c3106j, c3119b);
        m16087l(enumC3102f, i, c3119b);
        m16080s(c3106j, c3119b);
        m16093f(c2981a, i, c3119b);
    }

    /* renamed from: b */
    static int m16097b(int i, int i2) {
        if (i2 != 0) {
            int m16085n = m16085n(i2);
            int i3 = i << (m16085n - 1);
            while (m16085n(i3) >= m16085n) {
                i3 ^= i2 << (m16085n(i3) - m16085n);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: c */
    static void m16096c(C3119b c3119b) {
        c3119b.m16135a((byte) -1);
    }

    /* renamed from: d */
    static void m16095d(C3106j c3106j, C3119b c3119b) {
        m16089j(c3119b);
        m16094e(c3119b);
        m16081r(c3106j, c3119b);
        m16088k(c3119b);
    }

    /* renamed from: e */
    private static void m16094e(C3119b c3119b) {
        if (c3119b.m16134b(8, c3119b.m16132d() - 8) != 0) {
            c3119b.m16130f(8, c3119b.m16132d() - 8, 1);
            return;
        }
        throw new C2973s();
    }

    /* renamed from: f */
    static void m16093f(C2981a c2981a, int i, C3119b c3119b) {
        boolean z;
        int m16131e = c3119b.m16131e() - 1;
        int m16132d = c3119b.m16132d() - 1;
        int i2 = 0;
        int i3 = -1;
        while (m16131e > 0) {
            if (m16131e == 6) {
                m16131e--;
            }
            while (m16132d >= 0 && m16132d < c3119b.m16132d()) {
                for (int i4 = 0; i4 < 2; i4++) {
                    int i5 = m16131e - i4;
                    if (m16084o(c3119b.m16134b(i5, m16132d))) {
                        if (i2 < c2981a.m16694k()) {
                            z = c2981a.m16698g(i2);
                            i2++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && C3122d.m16101f(i, i5, m16132d)) {
                            z = !z;
                        }
                        c3119b.m16129g(i5, m16132d, z);
                    }
                }
                m16132d += i3;
            }
            i3 = -i3;
            m16132d += i3;
            m16131e -= 2;
        }
        if (i2 == c2981a.m16694k()) {
            return;
        }
        throw new C2973s("Not all bits consumed: " + i2 + '/' + c2981a.m16694k());
    }

    /* renamed from: g */
    private static void m16092g(int i, int i2, C3119b c3119b) {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (!m16084o(c3119b.m16134b(i4, i2))) {
                throw new C2973s();
            }
            c3119b.m16130f(i4, i2, 0);
        }
    }

    /* renamed from: h */
    private static void m16091h(int i, int i2, C3119b c3119b) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = f12870b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                c3119b.m16130f(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: i */
    private static void m16090i(int i, int i2, C3119b c3119b) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = f12869a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                c3119b.m16130f(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: j */
    private static void m16089j(C3119b c3119b) {
        int length = f12869a[0].length;
        m16090i(0, 0, c3119b);
        m16090i(c3119b.m16131e() - length, 0, c3119b);
        m16090i(0, c3119b.m16131e() - length, c3119b);
        m16092g(0, 7, c3119b);
        m16092g(c3119b.m16131e() - 8, 7, c3119b);
        m16092g(0, c3119b.m16131e() - 8, c3119b);
        m16086m(7, 0, c3119b);
        m16086m((c3119b.m16132d() - 7) - 1, 0, c3119b);
        m16086m(7, c3119b.m16132d() - 7, c3119b);
    }

    /* renamed from: k */
    private static void m16088k(C3119b c3119b) {
        int i = 8;
        while (i < c3119b.m16131e() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (m16084o(c3119b.m16134b(i, 6))) {
                c3119b.m16130f(i, 6, i3);
            }
            if (m16084o(c3119b.m16134b(6, i))) {
                c3119b.m16130f(6, i, i3);
            }
            i = i2;
        }
    }

    /* renamed from: l */
    static void m16087l(EnumC3102f enumC3102f, int i, C3119b c3119b) {
        C2981a c2981a = new C2981a();
        m16083p(enumC3102f, i, c2981a);
        for (int i2 = 0; i2 < c2981a.m16694k(); i2++) {
            boolean m16698g = c2981a.m16698g((c2981a.m16694k() - 1) - i2);
            int[] iArr = f12872d[i2];
            c3119b.m16129g(iArr[0], iArr[1], m16698g);
            if (i2 < 8) {
                c3119b.m16129g((c3119b.m16131e() - i2) - 1, 8, m16698g);
            } else {
                c3119b.m16129g(8, (c3119b.m16132d() - 7) + (i2 - 8), m16698g);
            }
        }
    }

    /* renamed from: m */
    private static void m16086m(int i, int i2, C3119b c3119b) {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (!m16084o(c3119b.m16134b(i, i4))) {
                throw new C2973s();
            }
            c3119b.m16130f(i, i4, 0);
        }
    }

    /* renamed from: n */
    static int m16085n(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: o */
    private static boolean m16084o(int i) {
        return i == -1;
    }

    /* renamed from: p */
    static void m16083p(EnumC3102f enumC3102f, int i, C2981a c2981a) {
        if (C3124f.m16078b(i)) {
            int bits = (enumC3102f.getBits() << 3) | i;
            c2981a.m16702c(bits, 5);
            c2981a.m16702c(m16097b(bits, 1335), 10);
            C2981a c2981a2 = new C2981a();
            c2981a2.m16702c(21522, 15);
            c2981a.m16686t(c2981a2);
            if (c2981a.m16694k() == 15) {
                return;
            }
            throw new C2973s("should not happen but we got: " + c2981a.m16694k());
        }
        throw new C2973s("Invalid mask pattern");
    }

    /* renamed from: q */
    static void m16082q(C3106j c3106j, C2981a c2981a) {
        c2981a.m16702c(c3106j.m16184j(), 6);
        c2981a.m16702c(m16097b(c3106j.m16184j(), 7973), 12);
        if (c2981a.m16694k() == 18) {
            return;
        }
        throw new C2973s("should not happen but we got: " + c2981a.m16694k());
    }

    /* renamed from: r */
    private static void m16081r(C3106j c3106j, C3119b c3119b) {
        if (c3106j.m16184j() < 2) {
            return;
        }
        int[] iArr = f12871c[c3106j.m16184j() - 1];
        for (int i : iArr) {
            if (i >= 0) {
                for (int i2 : iArr) {
                    if (i2 >= 0 && m16084o(c3119b.m16134b(i2, i))) {
                        m16091h(i2 - 2, i - 2, c3119b);
                    }
                }
            }
        }
    }

    /* renamed from: s */
    static void m16080s(C3106j c3106j, C3119b c3119b) {
        if (c3106j.m16184j() < 7) {
            return;
        }
        C2981a c2981a = new C2981a();
        m16082q(c3106j, c2981a);
        int i = 17;
        for (int i2 = 0; i2 < 6; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                boolean m16698g = c2981a.m16698g(i);
                i--;
                c3119b.m16129g(i2, (c3119b.m16132d() - 11) + i3, m16698g);
                c3119b.m16129g((c3119b.m16132d() - 11) + i3, i2, m16698g);
            }
        }
    }
}
