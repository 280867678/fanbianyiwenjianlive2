package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzim<K> implements Iterator<Map.Entry<K, Object>> {

    /* renamed from: a */
    public Iterator<Map.Entry<K, Object>> f20694a;

    public zzim(Iterator<Map.Entry<K, Object>> it) {
        this.f20694a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20694a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f20694a.next();
        return next.getValue() instanceof zzih ? new zzij(next) : next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f20694a.remove();
    }
}
