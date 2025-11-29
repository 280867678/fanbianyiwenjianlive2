package p423f.p427s;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p423f.p428t.C7160b;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7256c;

/* renamed from: f.s.l */
/* loaded from: classes2.dex */
public class C7143l extends C7142k {
    /* renamed from: c */
    public static final <T> Collection<T> m30482c(T[] tArr) {
        C7234l.m30617e(tArr, "$this$asCollection");
        return new C7128c(tArr, false);
    }

    /* renamed from: d */
    public static final <T extends Comparable<? super T>> int m30483d(List<? extends T> list, T t, int i, int i2) {
        int m30543a;
        C7234l.m30617e(list, "$this$binarySearch");
        m30492m(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            m30543a = C7160b.m30543a(list.get(i4), t);
            if (m30543a < 0) {
                i = i4 + 1;
            } else if (m30543a <= 0) {
                return i4;
            } else {
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    /* renamed from: e */
    public static /* synthetic */ int m30484e(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return m30483d(list, comparable, i, i2);
    }

    /* renamed from: f */
    public static <T> List<T> m30485f() {
        return C7154v.f26307a;
    }

    /* renamed from: g */
    public static C7256c m30486g(Collection<?> collection) {
        C7234l.m30617e(collection, "$this$indices");
        return new C7256c(0, collection.size() - 1);
    }

    /* renamed from: h */
    public static <T> int m30487h(List<? extends T> list) {
        C7234l.m30617e(list, "$this$lastIndex");
        return list.size() - 1;
    }

    /* renamed from: i */
    public static <T> List<T> m30488i(T... tArr) {
        List<T> m30485f;
        List<T> m30432b;
        C7234l.m30617e(tArr, "elements");
        if (tArr.length > 0) {
            m30432b = C7136g.m30432b(tArr);
            return m30432b;
        }
        m30485f = m30485f();
        return m30485f;
    }

    /* renamed from: j */
    public static <T> List<T> m30489j(T... tArr) {
        C7234l.m30617e(tArr, "elements");
        return C7138h.m30441i(tArr);
    }

    /* renamed from: k */
    public static <T> List<T> m30490k(T... tArr) {
        C7234l.m30617e(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new C7128c(tArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static <T> List<T> m30491l(List<? extends T> list) {
        List<T> m30485f;
        List<T> m30481b;
        C7234l.m30617e(list, "$this$optimizeReadOnlyList");
        int size = list.size();
        if (size == 0) {
            m30485f = m30485f();
            return m30485f;
        } else if (size != 1) {
            return list;
        } else {
            m30481b = C7142k.m30481b(list.get(0));
            return m30481b;
        }
    }

    /* renamed from: m */
    private static final void m30492m(int i, int i2, int i3) {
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
    public static void m30493n() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* renamed from: o */
    public static void m30494o() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
