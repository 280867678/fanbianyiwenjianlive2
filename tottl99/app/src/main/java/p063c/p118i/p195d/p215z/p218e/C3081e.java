package p063c.p118i.p195d.p215z.p218e;

import com.arialyy.aria.core.listener.ISchedulers;
import com.taobao.sophix.PatchStatus;
import p063c.p118i.p195d.C2931s;
import p063c.p118i.p195d.p199u.C2939a;
import p063c.p118i.p195d.p215z.p216c.C3064j;
import p063c.p118i.p195d.p215z.p216c.EnumC3060f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.z.e.e */
/* loaded from: classes.dex */
public final class C3081e {

    /* renamed from: a */
    private static final int[][] f12835a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    private static final int[][] f12836b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    private static final int[][] f12837c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, PatchStatus.CODE_LOAD_LIB_LOST, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, PatchStatus.CODE_LOAD_LIB_CPUABIS, 158}, new int[]{6, 32, 58, 84, 110, PatchStatus.CODE_LOAD_LIB_INJECT, 162}, new int[]{6, 26, 54, 82, 110, 138, ISchedulers.SUB_RUNNING}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: d */
    private static final int[][] f12838d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14668a(C2939a c2939a, EnumC3060f enumC3060f, C3064j c3064j, int i, C3077b c3077b) {
        m14670c(c3077b);
        m14671d(c3064j, c3077b);
        m14679l(enumC3060f, i, c3077b);
        m14686s(c3064j, c3077b);
        m14673f(c2939a, i, c3077b);
    }

    /* renamed from: b */
    static int m14669b(int i, int i2) {
        if (i2 != 0) {
            int m14681n = m14681n(i2);
            int i3 = i << (m14681n - 1);
            while (m14681n(i3) >= m14681n) {
                i3 ^= i2 << (m14681n(i3) - m14681n);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: c */
    static void m14670c(C3077b c3077b) {
        c3077b.mo10495a((byte) -1);
    }

    /* renamed from: d */
    static void m14671d(C3064j c3064j, C3077b c3077b) {
        m14677j(c3077b);
        m14672e(c3077b);
        m14685r(c3064j, c3077b);
        m14678k(c3077b);
    }

    /* renamed from: e */
    private static void m14672e(C3077b c3077b) {
        if (c3077b.mo10496b(8, c3077b.mo10498d() - 8) != 0) {
            c3077b.mo10500f(8, c3077b.mo10498d() - 8, 1);
            return;
        }
        throw new C2931s();
    }

    /* renamed from: f */
    static void m14673f(C2939a c2939a, int i, C3077b c3077b) {
        boolean z;
        int mo10499e = c3077b.mo10499e() - 1;
        int mo10498d = c3077b.mo10498d() - 1;
        int i2 = 0;
        int i3 = -1;
        while (mo10499e > 0) {
            if (mo10499e == 6) {
                mo10499e--;
            }
            while (mo10498d >= 0 && mo10498d < c3077b.mo10498d()) {
                for (int i4 = 0; i4 < 2; i4++) {
                    int i5 = mo10499e - i4;
                    if (m14682o(c3077b.mo10496b(i5, mo10498d))) {
                        if (i2 < c2939a.mo10177k()) {
                            z = c2939a.mo10172g(i2);
                            i2++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && C3080d.m14665f(i, i5, mo10498d)) {
                            z = !z;
                        }
                        c3077b.mo10501g(i5, mo10498d, z);
                    }
                }
                mo10498d += i3;
            }
            i3 = -i3;
            mo10498d += i3;
            mo10499e -= 2;
        }
        if (i2 == c2939a.mo10177k()) {
            return;
        }
        throw new C2931s("Not all bits consumed: " + i2 + '/' + c2939a.mo10177k());
    }

    /* renamed from: g */
    private static void m14674g(int i, int i2, C3077b c3077b) {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (!m14682o(c3077b.mo10496b(i4, i2))) {
                throw new C2931s();
            }
            c3077b.mo10500f(i4, i2, 0);
        }
    }

    /* renamed from: h */
    private static void m14675h(int i, int i2, C3077b c3077b) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = f12836b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                c3077b.mo10500f(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: i */
    private static void m14676i(int i, int i2, C3077b c3077b) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = f12835a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                c3077b.mo10500f(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: j */
    private static void m14677j(C3077b c3077b) {
        int length = f12835a[0].length;
        m14676i(0, 0, c3077b);
        m14676i(c3077b.mo10499e() - length, 0, c3077b);
        m14676i(0, c3077b.mo10499e() - length, c3077b);
        m14674g(0, 7, c3077b);
        m14674g(c3077b.mo10499e() - 8, 7, c3077b);
        m14674g(0, c3077b.mo10499e() - 8, c3077b);
        m14680m(7, 0, c3077b);
        m14680m((c3077b.mo10498d() - 7) - 1, 0, c3077b);
        m14680m(7, c3077b.mo10498d() - 7, c3077b);
    }

    /* renamed from: k */
    private static void m14678k(C3077b c3077b) {
        int i = 8;
        while (i < c3077b.mo10499e() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (m14682o(c3077b.mo10496b(i, 6))) {
                c3077b.mo10500f(i, 6, i3);
            }
            if (m14682o(c3077b.mo10496b(6, i))) {
                c3077b.mo10500f(6, i, i3);
            }
            i = i2;
        }
    }

    /* renamed from: l */
    static void m14679l(EnumC3060f enumC3060f, int i, C3077b c3077b) {
        C2939a c2939a = new C2939a();
        m14683p(enumC3060f, i, c2939a);
        for (int i2 = 0; i2 < c2939a.mo10177k(); i2++) {
            boolean mo10172g = c2939a.mo10172g((c2939a.mo10177k() - 1) - i2);
            int[] iArr = f12838d[i2];
            c3077b.mo10501g(iArr[0], iArr[1], mo10172g);
            if (i2 < 8) {
                c3077b.mo10501g((c3077b.mo10499e() - i2) - 1, 8, mo10172g);
            } else {
                c3077b.mo10501g(8, (c3077b.mo10498d() - 7) + (i2 - 8), mo10172g);
            }
        }
    }

    /* renamed from: m */
    private static void m14680m(int i, int i2, C3077b c3077b) {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (!m14682o(c3077b.mo10496b(i, i4))) {
                throw new C2931s();
            }
            c3077b.mo10500f(i, i4, 0);
        }
    }

    /* renamed from: n */
    static int m14681n(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: o */
    private static boolean m14682o(int i) {
        return i == -1;
    }

    /* renamed from: p */
    static void m14683p(EnumC3060f enumC3060f, int i, C2939a c2939a) {
        if (C3082f.m14687b(i)) {
            int bits = (enumC3060f.getBits() << 3) | i;
            c2939a.mo10167c(bits, 5);
            c2939a.mo10167c(m14669b(bits, 1335), 10);
            C2939a c2939a2 = new C2939a();
            c2939a2.mo10167c(21522, 15);
            c2939a.mo10184t(c2939a2);
            if (c2939a.mo10177k() == 15) {
                return;
            }
            throw new C2931s("should not happen but we got: " + c2939a.mo10177k());
        }
        throw new C2931s("Invalid mask pattern");
    }

    /* renamed from: q */
    static void m14684q(C3064j c3064j, C2939a c2939a) {
        c2939a.mo10167c(c3064j.mo10463j(), 6);
        c2939a.mo10167c(m14669b(c3064j.mo10463j(), 7973), 12);
        if (c2939a.mo10177k() == 18) {
            return;
        }
        throw new C2931s("should not happen but we got: " + c2939a.mo10177k());
    }

    /* renamed from: r */
    private static void m14685r(C3064j c3064j, C3077b c3077b) {
        if (c3064j.mo10463j() < 2) {
            return;
        }
        int[] iArr = f12837c[c3064j.mo10463j() - 1];
        for (int i : iArr) {
            if (i >= 0) {
                for (int i2 : iArr) {
                    if (i2 >= 0 && m14682o(c3077b.mo10496b(i2, i))) {
                        m14675h(i2 - 2, i - 2, c3077b);
                    }
                }
            }
        }
    }

    /* renamed from: s */
    static void m14686s(C3064j c3064j, C3077b c3077b) {
        if (c3064j.mo10463j() < 7) {
            return;
        }
        C2939a c2939a = new C2939a();
        m14684q(c3064j, c2939a);
        int i = 17;
        for (int i2 = 0; i2 < 6; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                boolean mo10172g = c2939a.mo10172g(i);
                i--;
                c3077b.mo10501g(i2, (c3077b.mo10498d() - 11) + i3, mo10172g);
                c3077b.mo10501g((c3077b.mo10498d() - 11) + i3, i2, mo10172g);
            }
        }
    }
}
