package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MutableCollections.kt */
/* loaded from: classes2.dex */
public class p extends o {
    public static <T> boolean a(Iterable<? extends T> iterable, wt<? super T, Boolean> wtVar) {
        h.b(iterable, "$this$retainAll");
        h.b(wtVar, "predicate");
        return a(iterable, wtVar, false);
    }

    private static final <T> boolean a(Iterable<? extends T> iterable, wt<? super T, Boolean> wtVar, boolean z) {
        Iterator<? extends T> it2 = iterable.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            if (wtVar.invoke((T) it2.next()).booleanValue() == z) {
                it2.remove();
                z2 = true;
            }
        }
        return z2;
    }
}
