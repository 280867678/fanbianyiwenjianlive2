package p421f.p439y;

import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7283c;

/* renamed from: f.y.d */
/* loaded from: classes2.dex */
public final class C7278d {
    /* renamed from: a */
    public static final String m1827a(Object obj, Object obj2) {
        C7261l.m1863e(obj, "from");
        C7261l.m1863e(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    /* renamed from: b */
    public static final void m1826b(int i, int i2) {
        if (i2 > i) {
            return;
        }
        throw new IllegalArgumentException(m1827a(Integer.valueOf(i), Integer.valueOf(i2)).toString());
    }

    /* renamed from: c */
    public static final int m1825c(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: d */
    public static final int m1824d(AbstractC7276c abstractC7276c, C7283c c7283c) {
        C7261l.m1863e(abstractC7276c, "$this$nextInt");
        C7261l.m1863e(c7283c, "range");
        if (!c7283c.isEmpty()) {
            return c7283c.m1819c() < Integer.MAX_VALUE ? abstractC7276c.mo1822e(c7283c.m1820b(), c7283c.m1819c() + 1) : c7283c.m1820b() > Integer.MIN_VALUE ? abstractC7276c.mo1822e(c7283c.m1820b() - 1, c7283c.m1819c()) + 1 : abstractC7276c.mo1829c();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + c7283c);
    }

    /* renamed from: e */
    public static final int m1823e(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }
}
