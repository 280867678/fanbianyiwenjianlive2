package p063c.p118i.p182b.p184b;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: c.i.b.b.v */
/* loaded from: classes.dex */
public final class C2751v {
    /* renamed from: a */
    private static <E> Collection<E> m16136a(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : C2757y.m16113g(iterable.iterator());
    }

    /* renamed from: b */
    public static <T> T m16135b(Iterable<T> iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return (T) m16134c(list);
        }
        return (T) C2752w.m16125g(iterable.iterator());
    }

    /* renamed from: c */
    private static <T> T m16134c(List<T> list) {
        return list.get(list.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Object[] m16133d(Iterable<?> iterable) {
        return m16136a(iterable).toArray();
    }

    /* renamed from: e */
    public static String m16132e(Iterable<?> iterable) {
        return C2752w.m16121k(iterable.iterator());
    }
}
