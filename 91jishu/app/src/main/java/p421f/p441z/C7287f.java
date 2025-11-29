package p421f.p441z;

import java.util.NoSuchElementException;
import p421f.p435x.p437c.C7261l;
import p421f.p439y.AbstractC7276c;
import p421f.p439y.C7278d;
import p421f.p441z.C7280a;

/* renamed from: f.z.f */
/* loaded from: classes2.dex */
public class C7287f extends C7286e {
    /* renamed from: b */
    public static int m1802b(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    /* renamed from: c */
    public static int m1801c(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    /* renamed from: d */
    public static int m1800d(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    /* renamed from: e */
    public static C7280a m1799e(int i, int i2) {
        return C7280a.f29209a.m1816a(i, i2, -1);
    }

    /* renamed from: f */
    public static int m1798f(C7283c c7283c, AbstractC7276c abstractC7276c) {
        C7261l.m1863e(c7283c, "$this$random");
        C7261l.m1863e(abstractC7276c, "random");
        try {
            return C7278d.m1824d(abstractC7276c, c7283c);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    /* renamed from: g */
    public static C7280a m1797g(C7280a c7280a, int i) {
        C7261l.m1863e(c7280a, "$this$step");
        C7286e.m1803a(i > 0, Integer.valueOf(i));
        C7280a.C7281a c7281a = C7280a.f29209a;
        int m1820b = c7280a.m1820b();
        int m1819c = c7280a.m1819c();
        if (c7280a.m1818d() <= 0) {
            i = -i;
        }
        return c7281a.m1816a(m1820b, m1819c, i);
    }

    /* renamed from: h */
    public static C7283c m1796h(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? C7283c.f29218f.m1811a() : new C7283c(i, i2 - 1);
    }
}
