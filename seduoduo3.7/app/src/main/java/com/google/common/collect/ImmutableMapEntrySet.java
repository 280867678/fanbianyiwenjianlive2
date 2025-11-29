package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class ImmutableMapEntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

    @GwtIncompatible
    /* loaded from: classes2.dex */
    private static class EntrySetSerializedForm<K, V> implements Serializable {
    }

    /* loaded from: classes2.dex */
    static final class RegularEntrySet<K, V> extends ImmutableMapEntrySet<K, V> {

        /* renamed from: c */
        public final transient ImmutableMap<K, V> f25023c;

        /* renamed from: d */
        public final transient ImmutableList<Map.Entry<K, V>> f25024d;

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: a */
        public int mo17729a(Object[] objArr, int i) {
            return this.f25024d.mo17729a(objArr, i);
        }

        @Override // com.google.common.collect.ImmutableSet
        /* renamed from: o */
        public ImmutableList<Map.Entry<K, V>> mo17727o() {
            return this.f25024d;
        }

        @Override // com.google.common.collect.ImmutableMapEntrySet
        /* renamed from: r */
        public ImmutableMap<K, V> mo18339r() {
            return this.f25023c;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public UnmodifiableIterator<Map.Entry<K, V>> iterator() {
            return this.f25024d.iterator();
        }
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        V v = mo18339r().get(entry.getKey());
        return v != null && v.equals(entry.getValue());
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return mo18339r().hashCode();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: m */
    public boolean mo17728m() {
        return mo18339r().mo17780g();
    }

    @Override // com.google.common.collect.ImmutableSet
    @GwtIncompatible
    /* renamed from: p */
    public boolean mo17726p() {
        return mo18339r().mo18393f();
    }

    /* renamed from: r */
    public abstract ImmutableMap<K, V> mo18339r();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return mo18339r().size();
    }
}
