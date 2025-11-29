package p421f.p425s;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.s.q */
/* loaded from: classes2.dex */
public class C7175q extends C7174p {
    /* renamed from: r */
    public static <T> boolean m1969r(Collection<? super T> collection, Iterable<? extends T> iterable) {
        C7261l.m1863e(collection, "$this$addAll");
        C7261l.m1863e(iterable, "elements");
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

    /* renamed from: s */
    public static <T> boolean m1968s(Collection<? super T> collection, T[] tArr) {
        List m2034b;
        C7261l.m1863e(collection, "$this$addAll");
        C7261l.m1863e(tArr, "elements");
        m2034b = C7163g.m2034b(tArr);
        return collection.addAll(m2034b);
    }
}
