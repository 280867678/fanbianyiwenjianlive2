package p063c.p120j.p184b.p186b;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: c.j.b.b.v */
/* loaded from: classes.dex */
public final class C2775v {
    /* renamed from: a */
    private static <E> Collection<E> m17143a(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : C2781y.m17120g(iterable.iterator());
    }

    /* renamed from: b */
    public static <T> T m17142b(Iterable<T> iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return (T) m17141c(list);
        }
        return (T) C2776w.m17132g(iterable.iterator());
    }

    /* renamed from: c */
    private static <T> T m17141c(List<T> list) {
        return list.get(list.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Object[] m17140d(Iterable<?> iterable) {
        return m17143a(iterable).toArray();
    }

    /* renamed from: e */
    public static String m17139e(Iterable<?> iterable) {
        return C2776w.m17128k(iterable.iterator());
    }
}
