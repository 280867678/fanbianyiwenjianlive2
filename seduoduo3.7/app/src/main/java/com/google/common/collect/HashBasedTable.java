package com.google.common.collect;

import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public class HashBasedTable<R, C, V> extends StandardTable<R, C, V> {

    /* loaded from: classes2.dex */
    private static class Factory<C, V> implements Supplier<Map<C, V>>, Serializable {

        /* renamed from: a */
        public final int f24965a;

        @Override // com.google.common.base.Supplier
        public Map<C, V> get() {
            return Maps.m18043b(this.f24965a);
        }
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable
    /* renamed from: a */
    public boolean mo17705a(Object obj, Object obj2) {
        return super.mo17705a(obj, obj2);
    }

    @Override // com.google.common.collect.StandardTable
    /* renamed from: b */
    public boolean mo17702b(Object obj) {
        return super.mo17702b(obj);
    }

    @Override // com.google.common.collect.StandardTable
    /* renamed from: c */
    public boolean mo17699c(Object obj) {
        return super.mo17699c(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable
    /* renamed from: b */
    public V mo17701b(Object obj, Object obj2) {
        return (V) super.mo17701b(obj, obj2);
    }

    @Override // com.google.common.collect.StandardTable
    /* renamed from: c */
    public V mo17698c(Object obj, Object obj2) {
        return (V) super.mo17698c(obj, obj2);
    }
}
