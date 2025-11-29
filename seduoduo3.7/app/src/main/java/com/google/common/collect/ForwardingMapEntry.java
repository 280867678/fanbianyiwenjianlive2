package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import java.util.Map;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingMapEntry<K, V> extends ForwardingObject implements Map.Entry<K, V> {
    /* renamed from: c */
    public boolean m18488c(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.m19052a(getKey(), entry.getKey()) && Objects.m19052a(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        return mo16793q().equals(obj);
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return mo16793q().getKey();
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return mo16793q().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return mo16793q().hashCode();
    }

    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Map.Entry<K, V> mo16793q();

    public V setValue(V v) {
        return mo16793q().setValue(v);
    }
}
