package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.Multiset;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class DescendingImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {

    /* renamed from: e */
    public final transient ImmutableSortedMultiset<E> f24918e;

    public DescendingImmutableSortedMultiset(ImmutableSortedMultiset<E> immutableSortedMultiset) {
        this.f24918e = immutableSortedMultiset;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    /* renamed from: d */
    public Multiset.Entry<E> mo17775d(int i) {
        return this.f24918e.entrySet().mo17766e().mo18408p().get(i);
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> firstEntry() {
        return this.f24918e.lastEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> lastEntry() {
        return this.f24918e.firstEntry();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: m */
    public boolean mo17728m() {
        return this.f24918e.mo17728m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return this.f24918e.size();
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: a */
    public int mo17621a(Object obj) {
        return this.f24918e.mo17621a(obj);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* renamed from: b */
    public ImmutableSortedMultiset<E> mo17522b(E e, BoundType boundType) {
        return this.f24918e.mo17524a((ImmutableSortedMultiset<E>) e, boundType).mo17520g();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* renamed from: g */
    public ImmutableSortedMultiset<E> mo17520g() {
        return this.f24918e;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public ImmutableSortedMultiset<E> mo17524a(E e, BoundType boundType) {
        return this.f24918e.mo17522b((ImmutableSortedMultiset<E>) e, boundType).mo17520g();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
    /* renamed from: f */
    public ImmutableSortedSet<E> mo17521f() {
        return this.f24918e.mo17521f().descendingSet();
    }
}
