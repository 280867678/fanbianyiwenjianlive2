package tencent.p092c9;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* renamed from: tencent.c9.h */
/* loaded from: classes.dex */
public final class Collections2 {
    /* renamed from: a */
    public static int m9456a(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* renamed from: b */
    public static <E> AbstractC1335w0<E> m9455b(Set<E> set, Set<?> set2) {
        Objects.requireNonNull(set, "set1");
        Objects.requireNonNull(set2, "set2");
        return new C1329u0(set, set2);
    }

    /* renamed from: c */
    public static boolean m9454c(Set<?> set, Iterator<?> it) {
        boolean z = false;
        while (it.hasNext()) {
            z |= set.remove(it.next());
        }
        return z;
    }
}
