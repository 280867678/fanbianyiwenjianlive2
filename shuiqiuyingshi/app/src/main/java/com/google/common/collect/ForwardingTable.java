package com.google.common.collect;

import com.google.common.collect.Table;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class ForwardingTable<R, C, V> extends ForwardingObject implements Table<R, C, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: delegate */
    public abstract Table<R, C, V> mo1315delegate();

    @Override // com.google.common.collect.Table
    /* renamed from: cellSet */
    public Set<Table.Cell<R, C, V>> mo889cellSet() {
        return mo1315delegate().mo889cellSet();
    }

    @Override // com.google.common.collect.Table
    public void clear() {
        mo1315delegate().clear();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: column */
    public Map<R, V> mo1065column(C c) {
        return mo1315delegate().mo1065column(c);
    }

    @Override // com.google.common.collect.Table
    /* renamed from: columnKeySet */
    public Set<C> mo891columnKeySet() {
        return mo1315delegate().mo891columnKeySet();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: columnMap */
    public Map<C, Map<R, V>> mo1071columnMap() {
        return mo1315delegate().mo1071columnMap();
    }

    @Override // com.google.common.collect.Table
    public boolean contains(Object obj, Object obj2) {
        return mo1315delegate().contains(obj, obj2);
    }

    @Override // com.google.common.collect.Table
    public boolean containsColumn(Object obj) {
        return mo1315delegate().containsColumn(obj);
    }

    @Override // com.google.common.collect.Table
    public boolean containsRow(Object obj) {
        return mo1315delegate().containsRow(obj);
    }

    @Override // com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        return mo1315delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.Table
    public V get(Object obj, Object obj2) {
        return mo1315delegate().get(obj, obj2);
    }

    @Override // com.google.common.collect.Table
    public boolean isEmpty() {
        return mo1315delegate().isEmpty();
    }

    @Override // com.google.common.collect.Table
    public V put(R r, C c, V v) {
        return mo1315delegate().put(r, c, v);
    }

    @Override // com.google.common.collect.Table
    public void putAll(Table<? extends R, ? extends C, ? extends V> table) {
        mo1315delegate().putAll(table);
    }

    @Override // com.google.common.collect.Table
    public V remove(Object obj, Object obj2) {
        return mo1315delegate().remove(obj, obj2);
    }

    @Override // com.google.common.collect.Table
    /* renamed from: row */
    public Map<C, V> mo1129row(R r) {
        return mo1315delegate().mo1129row(r);
    }

    @Override // com.google.common.collect.Table
    /* renamed from: rowKeySet */
    public Set<R> mo1130rowKeySet() {
        return mo1315delegate().mo1130rowKeySet();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: rowMap */
    public Map<R, Map<C, V>> mo1131rowMap() {
        return mo1315delegate().mo1131rowMap();
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return mo1315delegate().size();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: values */
    public Collection<V> mo898values() {
        return mo1315delegate().mo898values();
    }

    @Override // com.google.common.collect.Table
    public boolean equals(Object obj) {
        return obj == this || mo1315delegate().equals(obj);
    }

    @Override // com.google.common.collect.Table
    public int hashCode() {
        return mo1315delegate().hashCode();
    }
}
