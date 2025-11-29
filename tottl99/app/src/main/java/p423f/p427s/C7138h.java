package p423f.p427s;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7256c;

/* renamed from: f.s.h */
/* loaded from: classes2.dex */
public class C7138h extends C7136g {
    /* renamed from: h */
    public static final <T> boolean m30440h(T[] tArr, T t) {
        C7234l.m30617e(tArr, "$this$contains");
        return m30445m(tArr, t) >= 0;
    }

    /* renamed from: i */
    public static final <T> List<T> m30441i(T[] tArr) {
        C7234l.m30617e(tArr, "$this$filterNotNull");
        return (List) m30442j(tArr, new ArrayList());
    }

    /* renamed from: j */
    public static final <C extends Collection<? super T>, T> C m30442j(T[] tArr, C c) {
        C7234l.m30617e(tArr, "$this$filterNotNullTo");
        C7234l.m30617e(c, "destination");
        for (T t : tArr) {
            if (t != null) {
                c.add(t);
            }
        }
        return c;
    }

    /* renamed from: k */
    public static <T> C7256c m30443k(T[] tArr) {
        int m30444l;
        C7234l.m30617e(tArr, "$this$indices");
        m30444l = m30444l(tArr);
        return new C7256c(0, m30444l);
    }

    /* renamed from: l */
    public static <T> int m30444l(T[] tArr) {
        C7234l.m30617e(tArr, "$this$lastIndex");
        return tArr.length - 1;
    }

    /* renamed from: m */
    public static final <T> int m30445m(T[] tArr, T t) {
        C7234l.m30617e(tArr, "$this$indexOf");
        int i = 0;
        if (t == null) {
            int length = tArr.length;
            while (i < length) {
                if (tArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            if (C7234l.m30613a(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: n */
    public static char m30446n(char[] cArr) {
        C7234l.m30617e(cArr, "$this$single");
        int length = cArr.length;
        if (length != 0) {
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return cArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: o */
    public static <T> T m30447o(T[] tArr) {
        C7234l.m30617e(tArr, "$this$singleOrNull");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    /* renamed from: p */
    public static <T> List<T> m30448p(T[] tArr) {
        List<T> m30485f;
        List<T> m30481b;
        List<T> m30449q;
        C7234l.m30617e(tArr, "$this$toList");
        int length = tArr.length;
        if (length == 0) {
            m30485f = C7143l.m30485f();
            return m30485f;
        } else if (length != 1) {
            m30449q = m30449q(tArr);
            return m30449q;
        } else {
            m30481b = C7142k.m30481b(tArr[0]);
            return m30481b;
        }
    }

    /* renamed from: q */
    public static <T> List<T> m30449q(T[] tArr) {
        C7234l.m30617e(tArr, "$this$toMutableList");
        return new ArrayList(C7143l.m30482c(tArr));
    }
}
