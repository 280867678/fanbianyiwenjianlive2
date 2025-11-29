package p426f.p444y;

import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7626c;

/* renamed from: f.y.d */
/* loaded from: classes2.dex */
public final class C7621d {
    /* renamed from: a */
    public static final String m1944a(Object obj, Object obj2) {
        C7603l.m1980e(obj, "from");
        C7603l.m1980e(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    /* renamed from: b */
    public static final void m1943b(int i, int i2) {
        if (i2 > i) {
            return;
        }
        throw new IllegalArgumentException(m1944a(Integer.valueOf(i), Integer.valueOf(i2)).toString());
    }

    /* renamed from: c */
    public static final int m1942c(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: d */
    public static final int m1941d(AbstractC7619c abstractC7619c, C7626c c7626c) {
        C7603l.m1980e(abstractC7619c, "$this$nextInt");
        C7603l.m1980e(c7626c, "range");
        if (!c7626c.isEmpty()) {
            return c7626c.m1936c() < Integer.MAX_VALUE ? abstractC7619c.mo1939e(c7626c.m1937b(), c7626c.m1936c() + 1) : c7626c.m1937b() > Integer.MIN_VALUE ? abstractC7619c.mo1939e(c7626c.m1937b() - 1, c7626c.m1936c()) + 1 : abstractC7619c.mo1946c();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + c7626c);
    }

    /* renamed from: e */
    public static final int m1940e(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }
}
