package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes6.dex */
public interface Table<R, C, V> {

    /* loaded from: classes6.dex */
    public interface Cell<R, C, V> {
        boolean equals(@NullableDecl Object obj);

        @NullableDecl
        C getColumnKey();

        @NullableDecl
        R getRowKey();

        @NullableDecl
        V getValue();

        int hashCode();
    }

    /* renamed from: cellSet */
    Set<Cell<R, C, V>> mo889cellSet();

    void clear();

    /* renamed from: column */
    Map<R, V> mo1065column(C c);

    /* renamed from: columnKeySet */
    Set<C> mo891columnKeySet();

    /* renamed from: columnMap */
    Map<C, Map<R, V>> mo1071columnMap();

    boolean contains(@NullableDecl Object obj, @NullableDecl Object obj2);

    boolean containsColumn(@NullableDecl Object obj);

    boolean containsRow(@NullableDecl Object obj);

    boolean containsValue(@NullableDecl Object obj);

    boolean equals(@NullableDecl Object obj);

    V get(@NullableDecl Object obj, @NullableDecl Object obj2);

    int hashCode();

    boolean isEmpty();

    @NullableDecl
    V put(R r, C c, V v);

    void putAll(Table<? extends R, ? extends C, ? extends V> table);

    @NullableDecl
    V remove(@NullableDecl Object obj, @NullableDecl Object obj2);

    /* renamed from: row */
    Map<C, V> mo1129row(R r);

    /* renamed from: rowKeySet */
    Set<R> mo1130rowKeySet();

    /* renamed from: rowMap */
    Map<R, Map<C, V>> mo1131rowMap();

    int size();

    /* renamed from: values */
    Collection<V> mo898values();
}
