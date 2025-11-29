package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;

/* loaded from: classes2.dex */
public abstract class IndexedImmutableSet<E> extends ImmutableSet<E> {
    @Override // com.google.common.collect.ImmutableCollection
    @GwtIncompatible
    /* renamed from: a */
    public int mo17729a(Object[] objArr, int i) {
        return mo17766e().mo17729a(objArr, i);
    }

    public abstract E get(int i);

    @Override // com.google.common.collect.ImmutableSet
    /* renamed from: o */
    public ImmutableList<E> mo17727o() {
        return new ImmutableList<E>() { // from class: com.google.common.collect.IndexedImmutableSet.1
            @Override // java.util.List
            public E get(int i) {
                return (E) IndexedImmutableSet.this.get(i);
            }

            @Override // com.google.common.collect.ImmutableCollection
            /* renamed from: m */
            public boolean mo17728m() {
                return IndexedImmutableSet.this.mo17728m();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return IndexedImmutableSet.this.size();
            }
        };
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public UnmodifiableIterator<E> iterator() {
        return mo17766e().iterator();
    }
}
