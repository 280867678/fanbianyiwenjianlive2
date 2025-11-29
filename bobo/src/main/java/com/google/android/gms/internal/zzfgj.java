package com.google.android.gms.internal;

import java.util.Iterator;
import java.util.Map;

final class zzfgj<K> implements Iterator<Map.Entry<K, Object>> {
    private Iterator<Map.Entry<K, Object>> zzmmj;

    public zzfgj(Iterator<Map.Entry<K, Object>> it2) {
        this.zzmmj = it2;
    }

    public final boolean hasNext() {
        return this.zzmmj.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.zzmmj.next();
        return next.getValue() instanceof zzfgg ? new zzfgi(next) : next;
    }

    public final void remove() {
        this.zzmmj.remove();
    }
}
