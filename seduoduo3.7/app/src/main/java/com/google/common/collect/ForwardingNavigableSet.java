package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class ForwardingNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E> {

    @Beta
    /* loaded from: classes2.dex */
    protected class StandardDescendingSet extends Sets.DescendingSet<E> {
    }

    /* renamed from: b */
    public SortedSet<E> m18487b(E e, E e2) {
        return subSet(e, true, e2, false);
    }

    /* renamed from: c */
    public SortedSet<E> m18486c(E e) {
        return headSet(e, false);
    }

    @Override // java.util.NavigableSet
    public E ceiling(E e) {
        return mo16793q().ceiling(e);
    }

    /* renamed from: d */
    public SortedSet<E> m18485d(E e) {
        return tailSet(e, true);
    }

    @Override // java.util.NavigableSet
    public Iterator<E> descendingIterator() {
        return mo16793q().descendingIterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> descendingSet() {
        return mo16793q().descendingSet();
    }

    @Override // java.util.NavigableSet
    public E floor(E e) {
        return mo16793q().floor(e);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> headSet(E e, boolean z) {
        return mo16793q().headSet(e, z);
    }

    @Override // java.util.NavigableSet
    public E higher(E e) {
        return mo16793q().higher(e);
    }

    @Override // java.util.NavigableSet
    public E lower(E e) {
        return mo16793q().lower(e);
    }

    @Override // java.util.NavigableSet
    public E pollFirst() {
        return mo16793q().pollFirst();
    }

    @Override // java.util.NavigableSet
    public E pollLast() {
        return mo16793q().pollLast();
    }

    @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract NavigableSet<E> mo16793q();

    @Override // java.util.NavigableSet
    public NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2) {
        return mo16793q().subSet(e, z, e2, z2);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> tailSet(E e, boolean z) {
        return mo16793q().tailSet(e, z);
    }
}
