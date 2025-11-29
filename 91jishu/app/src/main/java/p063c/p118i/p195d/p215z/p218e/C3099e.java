package p063c.p118i.p195d.p215z.p218e;

import com.arialyy.aria.core.listener.ISchedulers;
import com.taobao.sophix.PatchStatus;
import p063c.p118i.p195d.C2949s;
import p063c.p118i.p195d.p199u.C2957a;
import p063c.p118i.p195d.p215z.p216c.C3082j;
import p063c.p118i.p195d.p215z.p216c.EnumC3078f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.z.e.e */
/* loaded from: classes.dex */
public final class C3099e {

    /* renamed from: a */
    private static final int[][] f12841a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    private static final int[][] f12842b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    private static final int[][] f12843c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, PatchStatus.CODE_LOAD_LIB_LOST, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, PatchStatus.CODE_LOAD_LIB_CPUABIS, 158}, new int[]{6, 32, 58, 84, 110, PatchStatus.CODE_LOAD_LIB_INJECT, 162}, new int[]{6, 26, 54, 82, 110, 138, ISchedulers.SUB_RUNNING}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: d */
    private static final int[][] f12844d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m15091a(C2957a c2957a, EnumC3078f enumC3078f, C3082j c3082j, int i, C3095b c3095b) {
        m15089c(c3095b);
        m15088d(c3082j, c3095b);
        m15080l(enumC3078f, i, c3095b);
        m15073s(c3082j, c3095b);
        m15086f(c2957a, i, c3095b);
    }

    /* renamed from: b */
    static int m15090b(int i, int i2) {
        if (i2 != 0) {
            int m15078n = m15078n(i2);
            int i3 = i << (m15078n - 1);
            while (m15078n(i3) >= m15078n) {
                i3 ^= i2 << (m15078n(i3) - m15078n);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: c */
    static void m15089c(C3095b c3095b) {
        c3095b.m15128a((byte) -1);
    }

    /* renamed from: d */
    static void m15088d(C3082j c3082j, C3095b c3095b) {
        m15082j(c3095b);
        m15087e(c3095b);
        m15074r(c3082j, c3095b);
        m15081k(c3095b);
    }

    /* renamed from: e */
    private static void m15087e(C3095b c3095b) {
        if (c3095b.m15127b(8, c3095b.m15125d() - 8) != 0) {
            c3095b.m15123f(8, c3095b.m15125d() - 8, 1);
            return;
        }
        throw new C2949s();
    }

    /* renamed from: f */
    static void m15086f(C2957a c2957a, int i, C3095b c3095b) {
        boolean z;
        int m15124e = c3095b.m15124e() - 1;
        int m15125d = c3095b.m15125d() - 1;
        int i2 = 0;
        int i3 = -1;
        while (m15124e > 0) {
            if (m15124e == 6) {
                m15124e--;
            }
            while (m15125d >= 0 && m15125d < c3095b.m15125d()) {
                for (int i4 = 0; i4 < 2; i4++) {
                    int i5 = m15124e - i4;
                    if (m15077o(c3095b.m15127b(i5, m15125d))) {
                        if (i2 < c2957a.m15687k()) {
                            z = c2957a.m15691g(i2);
                            i2++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && C3098d.m15094f(i, i5, m15125d)) {
                            z = !z;
                        }
                        c3095b.m15122g(i5, m15125d, z);
                    }
                }
                m15125d += i3;
            }
            i3 = -i3;
            m15125d += i3;
            m15124e -= 2;
        }
        if (i2 == c2957a.m15687k()) {
            return;
        }
        throw new C2949s("Not all bits consumed: " + i2 + '/' + c2957a.m15687k());
    }

    /* renamed from: g */
    private static void m15085g(int i, int i2, C3095b c3095b) {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (!m15077o(c3095b.m15127b(i4, i2))) {
                throw new C2949s();
            }
            c3095b.m15123f(i4, i2, 0);
        }
    }

    /* renamed from: h */
    private static void m15084h(int i, int i2, C3095b c3095b) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = f12842b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                c3095b.m15123f(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: i */
    private static void m15083i(int i, int i2, C3095b c3095b) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = f12841a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                c3095b.m15123f(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: j */
    private static void m15082j(C3095b c3095b) {
        int length = f12841a[0].length;
        m15083i(0, 0, c3095b);
        m15083i(c3095b.m15124e() - length, 0, c3095b);
        m15083i(0, c3095b.m15124e() - length, c3095b);
        m15085g(0, 7, c3095b);
        m15085g(c3095b.m15124e() - 8, 7, c3095b);
        m15085g(0, c3095b.m15124e() - 8, c3095b);
        m15079m(7, 0, c3095b);
        m15079m((c3095b.m15125d() - 7) - 1, 0, c3095b);
        m15079m(7, c3095b.m15125d() - 7, c3095b);
    }

    /* renamed from: k */
    private static void m15081k(C3095b c3095b) {
        int i = 8;
        while (i < c3095b.m15124e() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (m15077o(c3095b.m15127b(i, 6))) {
                c3095b.m15123f(i, 6, i3);
            }
            if (m15077o(c3095b.m15127b(6, i))) {
                c3095b.m15123f(6, i, i3);
            }
            i = i2;
        }
    }

    /* renamed from: l */
    static void m15080l(EnumC3078f enumC3078f, int i, C3095b c3095b) {
        C2957a c2957a = new C2957a();
        m15076p(enumC3078f, i, c2957a);
        for (int i2 = 0; i2 < c2957a.m15687k(); i2++) {
            boolean m15691g = c2957a.m15691g((c2957a.m15687k() - 1) - i2);
            int[] iArr = f12844d[i2];
            c3095b.m15122g(iArr[0], iArr[1], m15691g);
            if (i2 < 8) {
                c3095b.m15122g((c3095b.m15124e() - i2) - 1, 8, m15691g);
            } else {
                c3095b.m15122g(8, (c3095b.m15125d() - 7) + (i2 - 8), m15691g);
            }
        }
    }

    /* renamed from: m */
    private static void m15079m(int i, int i2, C3095b c3095b) {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (!m15077o(c3095b.m15127b(i, i4))) {
                throw new C2949s();
            }
            c3095b.m15123f(i, i4, 0);
        }
    }

    /* renamed from: n */
    static int m15078n(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: o */
    private static boolean m15077o(int i) {
        return i == -1;
    }

    /* renamed from: p */
    static void m15076p(EnumC3078f enumC3078f, int i, C2957a c2957a) {
        if (C3100f.m15071b(i)) {
            int bits = (enumC3078f.getBits() << 3) | i;
            c2957a.m15695c(bits, 5);
            c2957a.m15695c(m15090b(bits, 1335), 10);
            C2957a c2957a2 = new C2957a();
            c2957a2.m15695c(21522, 15);
            c2957a.m15679t(c2957a2);
            if (c2957a.m15687k() == 15) {
                return;
            }
            throw new C2949s("should not happen but we got: " + c2957a.m15687k());
        }
        throw new C2949s("Invalid mask pattern");
    }

    /* renamed from: q */
    static void m15075q(C3082j c3082j, C2957a c2957a) {
        c2957a.m15695c(c3082j.m15177j(), 6);
        c2957a.m15695c(m15090b(c3082j.m15177j(), 7973), 12);
        if (c2957a.m15687k() == 18) {
            return;
        }
        throw new C2949s("should not happen but we got: " + c2957a.m15687k());
    }

    /* renamed from: r */
    private static void m15074r(C3082j c3082j, C3095b c3095b) {
        if (c3082j.m15177j() < 2) {
            return;
        }
        int[] iArr = f12843c[c3082j.m15177j() - 1];
        for (int i : iArr) {
            if (i >= 0) {
                for (int i2 : iArr) {
                    if (i2 >= 0 && m15077o(c3095b.m15127b(i2, i))) {
                        m15084h(i2 - 2, i - 2, c3095b);
                    }
                }
            }
        }
    }

    /* renamed from: s */
    static void m15073s(C3082j c3082j, C3095b c3095b) {
        if (c3082j.m15177j() < 7) {
            return;
        }
        C2957a c2957a = new C2957a();
        m15075q(c3082j, c2957a);
        int i = 17;
        for (int i2 = 0; i2 < 6; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                boolean m15691g = c2957a.m15691g(i);
                i--;
                c3095b.m15122g(i2, (c3095b.m15125d() - 11) + i3, m15691g);
                c3095b.m15122g((c3095b.m15125d() - 11) + i3, i2, m15691g);
            }
        }
    }
}
