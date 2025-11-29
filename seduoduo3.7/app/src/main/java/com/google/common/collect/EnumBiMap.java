package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.lang.Enum;

/* loaded from: classes2.dex */
public final class EnumBiMap<K extends Enum<K>, V extends Enum<V>> extends AbstractBiMap<K, V> {
    /* renamed from: a */
    public K m18531a(K k) {
        Preconditions.m19035a(k);
        return k;
    }

    /* renamed from: b */
    public V mo18529d(V v) {
        Preconditions.m19035a(v);
        return v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractBiMap
    /* renamed from: c */
    public /* bridge */ /* synthetic */ Object mo18526c(Object obj) {
        return m18531a((EnumBiMap<K, V>) ((Enum) obj));
    }
}
