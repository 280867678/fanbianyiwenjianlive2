package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* loaded from: classes2.dex */
public final class SortedMultisets {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class ElementSet<E> extends Multisets.ElementSet<E> implements SortedSet<E> {

        /* renamed from: a */
        public final SortedMultiset<E> f25546a;

        public ElementSet(SortedMultiset<E> sortedMultiset) {
            this.f25546a = sortedMultiset;
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return mo17713a().comparator();
        }

        @Override // java.util.SortedSet
        public E first() {
            return (E) SortedMultisets.m17714d(mo17713a().firstEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(E e) {
            return mo17713a().mo17524a((SortedMultiset<E>) e, BoundType.OPEN).mo17521f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return Multisets.m17911a(mo17713a().entrySet().iterator());
        }

        @Override // java.util.SortedSet
        public E last() {
            return (E) SortedMultisets.m17714d(mo17713a().lastEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(E e, E e2) {
            return mo17713a().mo17523a(e, BoundType.CLOSED, e2, BoundType.OPEN).mo17521f();
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(E e) {
            return mo17713a().mo17522b((SortedMultiset<E>) e, BoundType.CLOSED).mo17521f();
        }

        @Override // com.google.common.collect.Multisets.ElementSet
        /* renamed from: a */
        public final SortedMultiset<E> mo17713a() {
            return this.f25546a;
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    static class NavigableElementSet<E> extends ElementSet<E> implements NavigableSet<E> {
        public NavigableElementSet(SortedMultiset<E> sortedMultiset) {
            super(sortedMultiset);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e) {
            return (E) SortedMultisets.m17715c(mo17713a().mo17522b((SortedMultiset<E>) e, BoundType.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return new NavigableElementSet(mo17713a().mo17520g());
        }

        @Override // java.util.NavigableSet
        public E floor(E e) {
            return (E) SortedMultisets.m17715c(mo17713a().mo17524a((SortedMultiset<E>) e, BoundType.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E e, boolean z) {
            return new NavigableElementSet(mo17713a().mo17524a((SortedMultiset<E>) e, BoundType.m18688a(z)));
        }

        @Override // java.util.NavigableSet
        public E higher(E e) {
            return (E) SortedMultisets.m17715c(mo17713a().mo17522b((SortedMultiset<E>) e, BoundType.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        public E lower(E e) {
            return (E) SortedMultisets.m17715c(mo17713a().mo17524a((SortedMultiset<E>) e, BoundType.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            return (E) SortedMultisets.m17715c(mo17713a().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            return (E) SortedMultisets.m17715c(mo17713a().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2) {
            return new NavigableElementSet(mo17713a().mo17523a(e, BoundType.m18688a(z), e2, BoundType.m18688a(z2)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E e, boolean z) {
            return new NavigableElementSet(mo17713a().mo17522b((SortedMultiset<E>) e, BoundType.m18688a(z)));
        }
    }

    /* renamed from: c */
    public static <E> E m17715c(Multiset.Entry<E> entry) {
        if (entry == null) {
            return null;
        }
        return entry.mo17603b();
    }

    /* renamed from: d */
    public static <E> E m17714d(Multiset.Entry<E> entry) {
        if (entry != null) {
            return entry.mo17603b();
        }
        throw new NoSuchElementException();
    }
}
