package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.Table;
import java.util.Map;

@GwtCompatible
/* loaded from: classes2.dex */
public class SingletonImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {

    /* renamed from: c */
    public final R f25533c;

    /* renamed from: d */
    public final C f25534d;

    /* renamed from: e */
    public final V f25535e;

    @Override // com.google.common.collect.Table
    public int size() {
        return 1;
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    /* renamed from: c */
    public ImmutableSet<Table.Cell<R, C, V>> mo17725c() {
        return ImmutableSet.m18359b(ImmutableTable.m18317a(this.f25533c, this.f25534d, this.f25535e));
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    /* renamed from: d */
    public ImmutableCollection<V> mo17655d() {
        return ImmutableSet.m18359b(this.f25535e);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* renamed from: n */
    public ImmutableMap<C, Map<R, V>> mo17648n() {
        return ImmutableMap.m18402a(this.f25534d, ImmutableMap.m18402a(this.f25533c, this.f25535e));
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* renamed from: p */
    public ImmutableMap<R, Map<C, V>> mo17641p() {
        return ImmutableMap.m18402a(this.f25533c, ImmutableMap.m18402a(this.f25534d, this.f25535e));
    }
}
