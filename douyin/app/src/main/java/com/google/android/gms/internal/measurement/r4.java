package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class r4<K> implements Iterator<Map.Entry<K, Object>> {
    private Iterator<Map.Entry<K, Object>> o0;

    public r4(Iterator<Map.Entry<K, Object>> it) {
        this.o0 = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.o0.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.o0.next();
        return next.getValue() instanceof n4 ? new o4(next) : next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.o0.remove();
    }
}
