package p426f.p446z;

import java.util.NoSuchElementException;
import p426f.p440x.p442c.C7603l;
import p426f.p444y.AbstractC7619c;
import p426f.p444y.C7621d;
import p426f.p446z.C7623a;

/* renamed from: f.z.f */
/* loaded from: classes2.dex */
public class C7630f extends C7629e {
    /* renamed from: b */
    public static int m1919b(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    /* renamed from: c */
    public static int m1918c(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    /* renamed from: d */
    public static int m1917d(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    /* renamed from: e */
    public static C7623a m1916e(int i, int i2) {
        return C7623a.f29968a.m1933a(i, i2, -1);
    }

    /* renamed from: f */
    public static int m1915f(C7626c c7626c, AbstractC7619c abstractC7619c) {
        C7603l.m1980e(c7626c, "$this$random");
        C7603l.m1980e(abstractC7619c, "random");
        try {
            return C7621d.m1941d(abstractC7619c, c7626c);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    /* renamed from: g */
    public static C7623a m1914g(C7623a c7623a, int i) {
        C7603l.m1980e(c7623a, "$this$step");
        C7629e.m1920a(i > 0, Integer.valueOf(i));
        C7623a.C7624a c7624a = C7623a.f29968a;
        int m1937b = c7623a.m1937b();
        int m1936c = c7623a.m1936c();
        if (c7623a.m1935d() <= 0) {
            i = -i;
        }
        return c7624a.m1933a(m1937b, m1936c, i);
    }

    /* renamed from: h */
    public static C7626c m1913h(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? C7626c.f29977f.m1928a() : new C7626c(i, i2 - 1);
    }
}
