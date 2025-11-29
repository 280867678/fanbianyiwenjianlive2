package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ImmutableEnumMap<K extends Enum<K>, V> extends ImmutableMap.IteratorBasedImmutableMap<K, V> {

    /* renamed from: e */
    public final transient EnumMap<K, V> f25004e;

    /* loaded from: classes2.dex */
    private static class EnumSerializedForm<K extends Enum<K>, V> implements Serializable {
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f25004e.containsKey(obj);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ImmutableEnumMap) {
            obj = ((ImmutableEnumMap) obj).f25004e;
        }
        return this.f25004e.equals(obj);
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: g */
    public boolean mo17780g() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        return this.f25004e.get(obj);
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: i */
    public UnmodifiableIterator<K> mo18397i() {
        return Iterators.m18251j(this.f25004e.keySet().iterator());
    }

    @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
    /* renamed from: l */
    public UnmodifiableIterator<Map.Entry<K, V>> mo18392l() {
        return Maps.m18039b(this.f25004e.entrySet().iterator());
    }

    @Override // java.util.Map
    public int size() {
        return this.f25004e.size();
    }
}
