package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes6.dex */
public abstract class ForwardingMultimap<K, V> extends ForwardingObject implements Multimap<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: delegate */
    public abstract Multimap<K, V> mo1315delegate();

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    /* renamed from: asMap */
    public Map<K, Collection<V>> mo1136asMap() {
        return mo1315delegate().mo1136asMap();
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        mo1315delegate().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsEntry(@NullableDecl Object obj, @NullableDecl Object obj2) {
        return mo1315delegate().containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(@NullableDecl Object obj) {
        return mo1315delegate().containsKey(obj);
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsValue(@NullableDecl Object obj) {
        return mo1315delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.Multimap
    /* renamed from: entries */
    public Collection<Map.Entry<K, V>> mo1112entries() {
        return mo1315delegate().mo1112entries();
    }

    /* renamed from: get */
    public Collection<V> mo1139get(@NullableDecl K k) {
        return mo1315delegate().mo1139get(k);
    }

    @Override // com.google.common.collect.Multimap
    public boolean isEmpty() {
        return mo1315delegate().isEmpty();
    }

    @Override // com.google.common.collect.Multimap
    /* renamed from: keys */
    public Multiset<K> mo790keys() {
        return mo1315delegate().mo790keys();
    }

    @Override // com.google.common.collect.Multimap
    /* renamed from: keySet */
    public Set<K> mo1140keySet() {
        return mo1315delegate().mo1140keySet();
    }

    @Override // com.google.common.collect.Multimap
    public boolean put(K k, V v) {
        return mo1315delegate().put(k, v);
    }

    @Override // com.google.common.collect.Multimap
    public boolean putAll(K k, Iterable<? extends V> iterable) {
        return mo1315delegate().putAll(k, iterable);
    }

    @Override // com.google.common.collect.Multimap
    public boolean putAll(Multimap<? extends K, ? extends V> multimap) {
        return mo1315delegate().putAll(multimap);
    }

    @Override // com.google.common.collect.Multimap
    public boolean remove(@NullableDecl Object obj, @NullableDecl Object obj2) {
        return mo1315delegate().remove(obj, obj2);
    }

    /* renamed from: removeAll */
    public Collection<V> mo1122removeAll(@NullableDecl Object obj) {
        return mo1315delegate().mo1122removeAll(obj);
    }

    /* renamed from: replaceValues */
    public Collection<V> mo1123replaceValues(K k, Iterable<? extends V> iterable) {
        return mo1315delegate().mo1123replaceValues(k, iterable);
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return mo1315delegate().size();
    }

    @Override // com.google.common.collect.Multimap
    /* renamed from: values */
    public Collection<V> mo911values() {
        return mo1315delegate().mo911values();
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public boolean equals(@NullableDecl Object obj) {
        return obj == this || mo1315delegate().equals(obj);
    }

    @Override // com.google.common.collect.Multimap
    public int hashCode() {
        return mo1315delegate().hashCode();
    }
}
