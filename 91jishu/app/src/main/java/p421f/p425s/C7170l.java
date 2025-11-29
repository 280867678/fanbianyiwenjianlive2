package p421f.p425s;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p421f.p426t.C7187b;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7283c;

/* renamed from: f.s.l */
/* loaded from: classes2.dex */
public class C7170l extends C7169k {
    /* renamed from: c */
    public static final <T> Collection<T> m1984c(T[] tArr) {
        C7261l.m1863e(tArr, "$this$asCollection");
        return new C7155c(tArr, false);
    }

    /* renamed from: d */
    public static final <T extends Comparable<? super T>> int m1983d(List<? extends T> list, T t, int i, int i2) {
        int m1924a;
        C7261l.m1863e(list, "$this$binarySearch");
        m1974m(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            m1924a = C7187b.m1924a(list.get(i4), t);
            if (m1924a < 0) {
                i = i4 + 1;
            } else if (m1924a <= 0) {
                return i4;
            } else {
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    /* renamed from: e */
    public static /* synthetic */ int m1982e(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return m1983d(list, comparable, i, i2);
    }

    /* renamed from: f */
    public static <T> List<T> m1981f() {
        return C7181v.f29156a;
    }

    /* renamed from: g */
    public static C7283c m1980g(Collection<?> collection) {
        C7261l.m1863e(collection, "$this$indices");
        return new C7283c(0, collection.size() - 1);
    }

    /* renamed from: h */
    public static <T> int m1979h(List<? extends T> list) {
        C7261l.m1863e(list, "$this$lastIndex");
        return list.size() - 1;
    }

    /* renamed from: i */
    public static <T> List<T> m1978i(T... tArr) {
        List<T> m1981f;
        List<T> m2034b;
        C7261l.m1863e(tArr, "elements");
        if (tArr.length > 0) {
            m2034b = C7163g.m2034b(tArr);
            return m2034b;
        }
        m1981f = m1981f();
        return m1981f;
    }

    /* renamed from: j */
    public static <T> List<T> m1977j(T... tArr) {
        C7261l.m1863e(tArr, "elements");
        return C7165h.m2025i(tArr);
    }

    /* renamed from: k */
    public static <T> List<T> m1976k(T... tArr) {
        C7261l.m1863e(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new C7155c(tArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static <T> List<T> m1975l(List<? extends T> list) {
        List<T> m1981f;
        List<T> m1985b;
        C7261l.m1863e(list, "$this$optimizeReadOnlyList");
        int size = list.size();
        if (size == 0) {
            m1981f = m1981f();
            return m1981f;
        } else if (size != 1) {
            return list;
        } else {
            m1985b = C7169k.m1985b(list.get(0));
            return m1985b;
        }
    }

    /* renamed from: m */
    private static final void m1974m(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        } else if (i2 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i2 + ") is less than zero.");
        } else if (i3 <= i) {
        } else {
            throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
        }
    }

    /* renamed from: n */
    public static void m1973n() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* renamed from: o */
    public static void m1972o() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
