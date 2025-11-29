package p426f.p430s;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p426f.p431t.C7529b;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7626c;

/* renamed from: f.s.l */
/* loaded from: classes2.dex */
public class C7512l extends C7511k {
    /* renamed from: c */
    public static <T> ArrayList<T> m2104c(T... tArr) {
        C7603l.m1980e(tArr, "elements");
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new C7497c(tArr, true));
    }

    /* renamed from: d */
    public static final <T> Collection<T> m2103d(T[] tArr) {
        C7603l.m1980e(tArr, "$this$asCollection");
        return new C7497c(tArr, false);
    }

    /* renamed from: e */
    public static final <T extends Comparable<? super T>> int m2102e(List<? extends T> list, T t, int i, int i2) {
        int m2041a;
        C7603l.m1980e(list, "$this$binarySearch");
        m2093n(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            m2041a = C7529b.m2041a(list.get(i4), t);
            if (m2041a < 0) {
                i = i4 + 1;
            } else if (m2041a <= 0) {
                return i4;
            } else {
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    /* renamed from: f */
    public static /* synthetic */ int m2101f(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return m2102e(list, comparable, i, i2);
    }

    /* renamed from: g */
    public static <T> List<T> m2100g() {
        return C7523v.f29914a;
    }

    /* renamed from: h */
    public static C7626c m2099h(Collection<?> collection) {
        C7603l.m1980e(collection, "$this$indices");
        return new C7626c(0, collection.size() - 1);
    }

    /* renamed from: i */
    public static <T> int m2098i(List<? extends T> list) {
        C7603l.m1980e(list, "$this$lastIndex");
        return list.size() - 1;
    }

    /* renamed from: j */
    public static <T> List<T> m2097j(T... tArr) {
        List<T> m2100g;
        List<T> m2158b;
        C7603l.m1980e(tArr, "elements");
        if (tArr.length > 0) {
            m2158b = C7505g.m2158b(tArr);
            return m2158b;
        }
        m2100g = m2100g();
        return m2100g;
    }

    /* renamed from: k */
    public static <T> List<T> m2096k(T... tArr) {
        C7603l.m1980e(tArr, "elements");
        return C7507h.m2148j(tArr);
    }

    /* renamed from: l */
    public static <T> List<T> m2095l(T... tArr) {
        C7603l.m1980e(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new C7497c(tArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static <T> List<T> m2094m(List<? extends T> list) {
        List<T> m2100g;
        List<T> m2105b;
        C7603l.m1980e(list, "$this$optimizeReadOnlyList");
        int size = list.size();
        if (size == 0) {
            m2100g = m2100g();
            return m2100g;
        } else if (size != 1) {
            return list;
        } else {
            m2105b = C7511k.m2105b(list.get(0));
            return m2105b;
        }
    }

    /* renamed from: n */
    private static final void m2093n(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        } else if (i2 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i2 + ") is less than zero.");
        } else if (i3 <= i) {
        } else {
            throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
        }
    }

    /* renamed from: o */
    public static void m2092o() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* renamed from: p */
    public static void m2091p() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
