package p423f.p441y;

import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7256c;

/* renamed from: f.y.d */
/* loaded from: classes2.dex */
public final class C7251d {
    /* renamed from: a */
    public static final String m30663a(Object obj, Object obj2) {
        C7234l.m30617e(obj, "from");
        C7234l.m30617e(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    /* renamed from: b */
    public static final void m30664b(int i, int i2) {
        if (i2 > i) {
            return;
        }
        throw new IllegalArgumentException(m30663a(Integer.valueOf(i), Integer.valueOf(i2)).toString());
    }

    /* renamed from: c */
    public static final int m30665c(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: d */
    public static final int m30666d(AbstractC7249c abstractC7249c, C7256c c7256c) {
        C7234l.m30617e(abstractC7249c, "$this$nextInt");
        C7234l.m30617e(c7256c, "range");
        if (!c7256c.isEmpty()) {
            return c7256c.mo25047c() < Integer.MAX_VALUE ? abstractC7249c.mo25045e(c7256c.mo25046b(), c7256c.mo25047c() + 1) : c7256c.mo25046b() > Integer.MIN_VALUE ? abstractC7249c.mo25045e(c7256c.mo25046b() - 1, c7256c.mo25047c()) + 1 : abstractC7249c.mo25040c();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + c7256c);
    }

    /* renamed from: e */
    public static final int m30667e(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }
}
