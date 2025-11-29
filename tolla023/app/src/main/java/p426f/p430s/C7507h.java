package p426f.p430s;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7626c;

/* renamed from: f.s.h */
/* loaded from: classes2.dex */
public class C7507h extends C7505g {
    /* renamed from: i */
    public static final <T> boolean m2149i(T[] tArr, T t) {
        C7603l.m1980e(tArr, "$this$contains");
        return m2144n(tArr, t) >= 0;
    }

    /* renamed from: j */
    public static final <T> List<T> m2148j(T[] tArr) {
        C7603l.m1980e(tArr, "$this$filterNotNull");
        return (List) m2147k(tArr, new ArrayList());
    }

    /* renamed from: k */
    public static final <C extends Collection<? super T>, T> C m2147k(T[] tArr, C c) {
        C7603l.m1980e(tArr, "$this$filterNotNullTo");
        C7603l.m1980e(c, "destination");
        for (T t : tArr) {
            if (t != null) {
                c.add(t);
            }
        }
        return c;
    }

    /* renamed from: l */
    public static <T> C7626c m2146l(T[] tArr) {
        int m2145m;
        C7603l.m1980e(tArr, "$this$indices");
        m2145m = m2145m(tArr);
        return new C7626c(0, m2145m);
    }

    /* renamed from: m */
    public static <T> int m2145m(T[] tArr) {
        C7603l.m1980e(tArr, "$this$lastIndex");
        return tArr.length - 1;
    }

    /* renamed from: n */
    public static final <T> int m2144n(T[] tArr, T t) {
        C7603l.m1980e(tArr, "$this$indexOf");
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
            if (C7603l.m1984a(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: o */
    public static char m2143o(char[] cArr) {
        C7603l.m1980e(cArr, "$this$single");
        int length = cArr.length;
        if (length != 0) {
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return cArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: p */
    public static <T> T m2142p(T[] tArr) {
        C7603l.m1980e(tArr, "$this$singleOrNull");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    /* renamed from: q */
    public static <T> List<T> m2141q(T[] tArr) {
        List<T> m2100g;
        List<T> m2105b;
        List<T> m2140r;
        C7603l.m1980e(tArr, "$this$toList");
        int length = tArr.length;
        if (length == 0) {
            m2100g = C7512l.m2100g();
            return m2100g;
        } else if (length != 1) {
            m2140r = m2140r(tArr);
            return m2140r;
        } else {
            m2105b = C7511k.m2105b(tArr[0]);
            return m2105b;
        }
    }

    /* renamed from: r */
    public static <T> List<T> m2140r(T[] tArr) {
        C7603l.m1980e(tArr, "$this$toMutableList");
        return new ArrayList(C7512l.m2103d(tArr));
    }
}
