package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.Table;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingTable<R, C, V> extends ForwardingObject implements Table<R, C, V> {
    @Override // com.google.common.collect.Table
    public void clear() {
        mo16793q().clear();
    }

    @Override // com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        return mo16793q().containsValue(obj);
    }

    @Override // com.google.common.collect.Table
    public boolean equals(Object obj) {
        return obj == this || mo16793q().equals(obj);
    }

    @Override // com.google.common.collect.Table
    public int hashCode() {
        return mo16793q().hashCode();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: n */
    public Map<C, Map<R, V>> mo17648n() {
        return mo16793q().mo17648n();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: o */
    public Set<Table.Cell<R, C, V>> mo17647o() {
        return mo16793q().mo17647o();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: p */
    public Map<R, Map<C, V>> mo17641p() {
        return mo16793q().mo17641p();
    }

    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Table<R, C, V> mo16793q();

    @Override // com.google.common.collect.Table
    public int size() {
        return mo16793q().size();
    }

    @Override // com.google.common.collect.Table
    public Collection<V> values() {
        return mo16793q().values();
    }
}
