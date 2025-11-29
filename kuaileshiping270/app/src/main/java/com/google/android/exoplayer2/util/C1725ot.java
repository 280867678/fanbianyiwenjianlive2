package com.google.android.exoplayer2.util;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.ot */
/* loaded from: classes5.dex */
public class C1725ot extends C1688nt {
    public static final <T> boolean OooOO0o(Collection<? super T> collection, Iterable<? extends T> iterable) {
        C1907tw.OooO0o0(collection, "$this$addAll");
        C1907tw.OooO0o0(iterable, "elements");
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
}
