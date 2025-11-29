package com.google.common.collect;

import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import java.util.Comparator;
import java.util.NavigableSet;

/* loaded from: classes2.dex */
public final class UnmodifiableSortedMultiset<E> extends Multisets.UnmodifiableMultiset<E> implements SortedMultiset<E> {

    /* renamed from: d */
    public transient UnmodifiableSortedMultiset<E> f25674d;

    public UnmodifiableSortedMultiset(SortedMultiset<E> sortedMultiset) {
        super(sortedMultiset);
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public SortedMultiset<E> mo17524a(E e, BoundType boundType) {
        return Multisets.m17914a((SortedMultiset) mo16793q().mo17524a((SortedMultiset<E>) e, boundType));
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: b */
    public SortedMultiset<E> mo17522b(E e, BoundType boundType) {
        return Multisets.m17914a((SortedMultiset) mo16793q().mo17522b((SortedMultiset<E>) e, boundType));
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public Comparator<? super E> comparator() {
        return mo16793q().comparator();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> firstEntry() {
        return mo16793q().firstEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: g */
    public SortedMultiset<E> mo17520g() {
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset = this.f25674d;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset<>(mo16793q().mo17520g());
        unmodifiableSortedMultiset2.f25674d = this;
        this.f25674d = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> lastEntry() {
        return mo16793q().lastEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public SortedMultiset<E> mo17523a(E e, BoundType boundType, E e2, BoundType boundType2) {
        return Multisets.m17914a((SortedMultiset) mo16793q().mo17523a(e, boundType, e2, boundType2));
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    /* renamed from: f */
    public NavigableSet<E> mo17521f() {
        return (NavigableSet) super.mo17521f();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset
    /* renamed from: t */
    public NavigableSet<E> mo17519t() {
        return Sets.m17748a((NavigableSet) mo16793q().mo17521f());
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public SortedMultiset<E> mo16793q() {
        return (SortedMultiset) super.mo16793q();
    }
}
