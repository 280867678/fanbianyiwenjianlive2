package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes6.dex */
public interface Multimap<K, V> {
    /* renamed from: asMap */
    Map<K, Collection<V>> mo1136asMap();

    void clear();

    boolean containsEntry(@NullableDecl Object obj, @NullableDecl Object obj2);

    boolean containsKey(@NullableDecl Object obj);

    boolean containsValue(@NullableDecl Object obj);

    /* renamed from: entries */
    Collection<Map.Entry<K, V>> mo1112entries();

    boolean equals(@NullableDecl Object obj);

    /* renamed from: get */
    Collection<V> mo1139get(@NullableDecl K k);

    int hashCode();

    boolean isEmpty();

    /* renamed from: keySet */
    Set<K> mo1140keySet();

    /* renamed from: keys */
    Multiset<K> mo790keys();

    boolean put(@NullableDecl K k, @NullableDecl V v);

    boolean putAll(Multimap<? extends K, ? extends V> multimap);

    boolean putAll(@NullableDecl K k, Iterable<? extends V> iterable);

    boolean remove(@NullableDecl Object obj, @NullableDecl Object obj2);

    /* renamed from: removeAll */
    Collection<V> mo1122removeAll(@NullableDecl Object obj);

    /* renamed from: replaceValues */
    Collection<V> mo1123replaceValues(@NullableDecl K k, Iterable<? extends V> iterable);

    int size();

    /* renamed from: values */
    Collection<V> mo911values();
}
