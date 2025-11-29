package p426f.p430s;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.s.q */
/* loaded from: classes2.dex */
public class C7517q extends C7516p {
    /* renamed from: t */
    public static <T> boolean m2087t(Collection<? super T> collection, Iterable<? extends T> iterable) {
        C7603l.m1980e(collection, "$this$addAll");
        C7603l.m1980e(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        boolean z = false;
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (collection.add((T) it.next())) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: u */
    public static <T> boolean m2086u(Collection<? super T> collection, T[] tArr) {
        List m2158b;
        C7603l.m1980e(collection, "$this$addAll");
        C7603l.m1980e(tArr, "elements");
        m2158b = C7505g.m2158b(tArr);
        return collection.addAll(m2158b);
    }
}
