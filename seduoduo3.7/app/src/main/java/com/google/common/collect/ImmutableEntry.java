package com.google.common.collect;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class ImmutableEntry<K, V> extends AbstractMapEntry<K, V> implements Serializable {

    /* renamed from: a */
    public final K f25002a;

    /* renamed from: b */
    public final V f25003b;

    public ImmutableEntry(K k, V v) {
        this.f25002a = k;
        this.f25003b = v;
    }

    @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
    public final K getKey() {
        return this.f25002a;
    }

    @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
    public final V getValue() {
        return this.f25003b;
    }

    @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
