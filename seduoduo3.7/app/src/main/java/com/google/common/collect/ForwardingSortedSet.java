package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.SortedSet;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingSortedSet<E> extends ForwardingSet<E> implements SortedSet<E> {
    @Override // java.util.SortedSet
    public Comparator<? super E> comparator() {
        return mo16793q().comparator();
    }

    @Override // java.util.SortedSet
    public E first() {
        return mo16793q().first();
    }

    @Override // java.util.SortedSet
    public SortedSet<E> headSet(E e) {
        return mo16793q().headSet(e);
    }

    @Override // java.util.SortedSet
    public E last() {
        return mo16793q().last();
    }

    @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract SortedSet<E> mo16793q();

    @Override // java.util.SortedSet
    public SortedSet<E> subSet(E e, E e2) {
        return mo16793q().subSet(e, e2);
    }

    @Override // java.util.SortedSet
    public SortedSet<E> tailSet(E e) {
        return mo16793q().tailSet(e);
    }
}
