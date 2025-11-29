package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.Table;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ImmutableTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {

    /* loaded from: classes2.dex */
    public static final class Builder<R, C, V> {

        /* renamed from: a */
        public final List<Table.Cell<R, C, V>> f25099a = Lists.m18202a();
    }

    /* loaded from: classes2.dex */
    static final class SerializedForm implements Serializable {
    }

    /* renamed from: a */
    public static <R, C, V> Table.Cell<R, C, V> m18317a(R r, C c, V v) {
        Preconditions.m19034a(r, "rowKey");
        Preconditions.m19034a(c, "columnKey");
        Preconditions.m19034a(v, "value");
        return Tables.m17660a(r, c, v);
    }

    @Override // com.google.common.collect.AbstractTable
    /* renamed from: c */
    public abstract ImmutableSet<Table.Cell<R, C, V>> mo17725c();

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.AbstractTable
    /* renamed from: d */
    public abstract ImmutableCollection<V> mo17655d();

    @Override // com.google.common.collect.AbstractTable
    /* renamed from: f */
    public final Iterator<V> mo18316f() {
        throw new AssertionError("should never be called");
    }

    /* renamed from: g */
    public ImmutableSet<C> m18315g() {
        return mo17648n().keySet();
    }

    /* renamed from: h */
    public ImmutableSet<R> m18314h() {
        return mo17641p().keySet();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: n */
    public abstract ImmutableMap<C, Map<R, V>> mo17648n();

    @Override // com.google.common.collect.Table
    /* renamed from: p */
    public abstract ImmutableMap<R, Map<C, V>> mo17641p();

    @Override // com.google.common.collect.AbstractTable
    /* renamed from: b */
    public final UnmodifiableIterator<Table.Cell<R, C, V>> mo17650b() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    /* renamed from: o */
    public ImmutableSet<Table.Cell<R, C, V>> mo17647o() {
        return (ImmutableSet) super.mo17647o();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }
}
