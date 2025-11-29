package p063c.p118i.p182b.p184b;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: c.i.b.b.v */
/* loaded from: classes.dex */
public final class C2733v {
    /* renamed from: a */
    private static <E> Collection<E> m13404a(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : C2739y.m13427g(iterable.iterator());
    }

    /* renamed from: b */
    public static <T> T m13405b(Iterable<T> iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return (T) m13406c(list);
        }
        return (T) C2734w.m13415g(iterable.iterator());
    }

    /* renamed from: c */
    private static <T> T m13406c(List<T> list) {
        return list.get(list.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Object[] m13407d(Iterable<?> iterable) {
        return m13404a(iterable).toArray();
    }

    /* renamed from: e */
    public static String m13408e(Iterable<?> iterable) {
        return C2734w.m13419k(iterable.iterator());
    }
}
