package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes6.dex */
public interface ListMultimap<K, V> extends Multimap<K, V> {
    @Override // 
    /* renamed from: asMap */
    Map<K, Collection<V>> mo1136asMap();

    @Override // 
    boolean equals(@NullableDecl Object obj);

    @Override // 
    /* renamed from: get */
    List<V> mo1139get(@NullableDecl K k);

    @Override // 
    /* renamed from: removeAll */
    List<V> mo1122removeAll(@NullableDecl Object obj);

    @Override // 
    /* renamed from: replaceValues */
    List<V> mo1123replaceValues(K k, Iterable<? extends V> iterable);
}
