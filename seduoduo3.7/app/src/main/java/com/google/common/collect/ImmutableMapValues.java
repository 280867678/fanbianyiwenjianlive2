package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ImmutableMapValues<K, V> extends ImmutableCollection<V> {

    /* renamed from: b */
    public final ImmutableMap<K, V> f25026b;

    @GwtIncompatible
    /* loaded from: classes2.dex */
    private static class SerializedForm<V> implements Serializable {
    }

    public ImmutableMapValues(ImmutableMap<K, V> immutableMap) {
        this.f25026b = immutableMap;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return obj != null && Iterators.m18278a(iterator(), obj);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: e */
    public ImmutableList<V> mo17766e() {
        final ImmutableList<Map.Entry<K, V>> e = this.f25026b.entrySet().mo17766e();
        return new ImmutableList<V>() { // from class: com.google.common.collect.ImmutableMapValues.2
            @Override // java.util.List
            public V get(int i) {
                return (V) ((Map.Entry) e.get(i)).getValue();
            }

            @Override // com.google.common.collect.ImmutableCollection
            /* renamed from: m */
            public boolean mo17728m() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return e.size();
            }
        };
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: m */
    public boolean mo17728m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f25026b.size();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public UnmodifiableIterator<V> iterator() {
        return new UnmodifiableIterator<V>() { // from class: com.google.common.collect.ImmutableMapValues.1

            /* renamed from: a */
            public final UnmodifiableIterator<Map.Entry<K, V>> f25027a;

            {
                this.f25027a = ImmutableMapValues.this.f25026b.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f25027a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                return this.f25027a.next().getValue();
            }
        };
    }
}
