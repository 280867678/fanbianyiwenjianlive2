package p423f.p443z;

import java.util.NoSuchElementException;
import p423f.p437x.p439c.C7234l;
import p423f.p441y.AbstractC7249c;
import p423f.p441y.C7251d;
import p423f.p443z.C7253a;

/* renamed from: f.z.f */
/* loaded from: classes2.dex */
public class C7260f extends C7259e {
    /* renamed from: b */
    public static int m30688b(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    /* renamed from: c */
    public static int m30689c(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    /* renamed from: d */
    public static int m30690d(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    /* renamed from: e */
    public static C7253a m30691e(int i, int i2) {
        return C7253a.f26360a.mo25055a(i, i2, -1);
    }

    /* renamed from: f */
    public static int m30692f(C7256c c7256c, AbstractC7249c abstractC7249c) {
        C7234l.m30617e(c7256c, "$this$random");
        C7234l.m30617e(abstractC7249c, "random");
        try {
            return C7251d.m30666d(abstractC7249c, c7256c);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    /* renamed from: g */
    public static C7253a m30693g(C7253a c7253a, int i) {
        C7234l.m30617e(c7253a, "$this$step");
        C7259e.m30687a(i > 0, Integer.valueOf(i));
        C7253a.C7254a c7254a = C7253a.f26360a;
        int mo25046b = c7253a.mo25046b();
        int mo25047c = c7253a.mo25047c();
        if (c7253a.mo25048d() <= 0) {
            i = -i;
        }
        return c7254a.mo25055a(mo25046b, mo25047c, i);
    }

    /* renamed from: h */
    public static C7256c m30694h(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? C7256c.f26369f.mo25059a() : new C7256c(i, i2 - 1);
    }
}
