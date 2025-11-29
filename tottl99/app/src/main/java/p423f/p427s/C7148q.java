package p423f.p427s;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.s.q */
/* loaded from: classes2.dex */
public class C7148q extends C7147p {
    /* renamed from: r */
    public static <T> boolean m30497r(Collection<? super T> collection, Iterable<? extends T> iterable) {
        C7234l.m30617e(collection, "$this$addAll");
        C7234l.m30617e(iterable, "elements");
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
    public static <T> boolean m30498s(Collection<? super T> collection, T[] tArr) {
        List m30432b;
        C7234l.m30617e(collection, "$this$addAll");
        C7234l.m30617e(tArr, "elements");
        m30432b = C7136g.m30432b(tArr);
        return collection.addAll(m30432b);
    }
}
