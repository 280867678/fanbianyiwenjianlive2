package com.amazonaws.transform;

import java.util.Map;

/* loaded from: classes2.dex */
public class MapEntry<K, V> implements Map.Entry<K, V> {

    /* renamed from: a */
    private K f9065a;

    /* renamed from: b */
    private V f9066b;

    @Override // java.util.Map.Entry
    public K getKey() {
        return this.f9065a;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.f9066b;
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        this.f9066b = v;
        return this.f9066b;
    }

    /* renamed from: a */
    public K m62081a(K k) {
        this.f9065a = k;
        return this.f9065a;
    }
}
