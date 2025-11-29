package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.lang.Enum;

/* loaded from: classes2.dex */
public final class EnumHashBiMap<K extends Enum<K>, V> extends AbstractBiMap<K, V> {
    /* renamed from: a */
    public K m18528a(K k) {
        Preconditions.m19035a(k);
        return k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractBiMap
    /* renamed from: c */
    public /* bridge */ /* synthetic */ Object mo18526c(Object obj) {
        return m18528a((EnumHashBiMap<K, V>) ((Enum) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return m18527a((EnumHashBiMap<K, V>) ((Enum) obj), (Enum) obj2);
    }

    /* renamed from: a */
    public V m18527a(K k, V v) {
        return (V) super.put(k, v);
    }
}
