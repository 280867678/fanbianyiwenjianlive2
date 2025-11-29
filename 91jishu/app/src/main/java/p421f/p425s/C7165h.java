package p421f.p425s;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7283c;

/* renamed from: f.s.h */
/* loaded from: classes2.dex */
public class C7165h extends C7163g {
    /* renamed from: h */
    public static final <T> boolean m2026h(T[] tArr, T t) {
        C7261l.m1863e(tArr, "$this$contains");
        return m2021m(tArr, t) >= 0;
    }

    /* renamed from: i */
    public static final <T> List<T> m2025i(T[] tArr) {
        C7261l.m1863e(tArr, "$this$filterNotNull");
        return (List) m2024j(tArr, new ArrayList());
    }

    /* renamed from: j */
    public static final <C extends Collection<? super T>, T> C m2024j(T[] tArr, C c) {
        C7261l.m1863e(tArr, "$this$filterNotNullTo");
        C7261l.m1863e(c, "destination");
        for (T t : tArr) {
            if (t != null) {
                c.add(t);
            }
        }
        return c;
    }

    /* renamed from: k */
    public static <T> C7283c m2023k(T[] tArr) {
        int m2022l;
        C7261l.m1863e(tArr, "$this$indices");
        m2022l = m2022l(tArr);
        return new C7283c(0, m2022l);
    }

    /* renamed from: l */
    public static <T> int m2022l(T[] tArr) {
        C7261l.m1863e(tArr, "$this$lastIndex");
        return tArr.length - 1;
    }

    /* renamed from: m */
    public static final <T> int m2021m(T[] tArr, T t) {
        C7261l.m1863e(tArr, "$this$indexOf");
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
            if (C7261l.m1867a(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: n */
    public static char m2020n(char[] cArr) {
        C7261l.m1863e(cArr, "$this$single");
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
    public static <T> T m2019o(T[] tArr) {
        C7261l.m1863e(tArr, "$this$singleOrNull");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    /* renamed from: p */
    public static <T> List<T> m2018p(T[] tArr) {
        List<T> m1981f;
        List<T> m1985b;
        List<T> m2017q;
        C7261l.m1863e(tArr, "$this$toList");
        int length = tArr.length;
        if (length == 0) {
            m1981f = C7170l.m1981f();
            return m1981f;
        } else if (length != 1) {
            m2017q = m2017q(tArr);
            return m2017q;
        } else {
            m1985b = C7169k.m1985b(tArr[0]);
            return m1985b;
        }
    }

    /* renamed from: q */
    public static <T> List<T> m2017q(T[] tArr) {
        C7261l.m1863e(tArr, "$this$toMutableList");
        return new ArrayList(C7170l.m1984c(tArr));
    }
}
