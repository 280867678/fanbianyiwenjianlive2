package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.Maps;
import java.util.Comparator;
import java.util.SortedMap;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingSortedMap<K, V> extends ForwardingMap<K, V> implements SortedMap<K, V> {

    @Beta
    /* loaded from: classes2.dex */
    protected class StandardKeySet extends Maps.SortedKeySet<K, V> {
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return mo16793q().comparator();
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return mo16793q().firstKey();
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> headMap(K k) {
        return mo16793q().headMap(k);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return mo16793q().lastKey();
    }

    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract SortedMap<K, V> mo16793q();

    @Override // java.util.SortedMap
    public SortedMap<K, V> subMap(K k, K k2) {
        return mo16793q().subMap(k, k2);
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> tailMap(K k) {
        return mo16793q().tailMap(k);
    }
}
