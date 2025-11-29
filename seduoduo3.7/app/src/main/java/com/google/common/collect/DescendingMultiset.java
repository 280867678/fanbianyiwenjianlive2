package com.google.common.collect;

import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import com.google.common.collect.SortedMultisets;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class DescendingMultiset<E> extends ForwardingMultiset<E> implements SortedMultiset<E> {

    /* renamed from: a */
    public transient Comparator<? super E> f24920a;

    /* renamed from: b */
    public transient NavigableSet<E> f24921b;

    /* renamed from: c */
    public transient Set<Multiset.Entry<E>> f24922c;

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public SortedMultiset<E> mo17524a(E e, BoundType boundType) {
        return mo18483v().mo17522b((SortedMultiset<E>) e, boundType).mo17520g();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: b */
    public SortedMultiset<E> mo17522b(E e, BoundType boundType) {
        return mo18483v().mo17524a((SortedMultiset<E>) e, boundType).mo17520g();
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public Comparator<? super E> comparator() {
        Comparator<? super E> comparator = this.f24920a;
        if (comparator != null) {
            return comparator;
        }
        Ordering f = Ordering.m17846a(mo18483v().comparator()).mo17753f();
        this.f24920a = f;
        return f;
    }

    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    public Set<Multiset.Entry<E>> entrySet() {
        Set<Multiset.Entry<E>> set = this.f24922c;
        if (set != null) {
            return set;
        }
        Set<Multiset.Entry<E>> t = m18551t();
        this.f24922c = t;
        return t;
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> firstEntry() {
        return mo18483v().lastEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: g */
    public SortedMultiset<E> mo17520g() {
        return mo18483v();
    }

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return Multisets.m17921a((Multiset) this);
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> lastEntry() {
        return mo18483v().firstEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> pollFirstEntry() {
        return mo18483v().pollLastEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> pollLastEntry() {
        return mo18483v().pollFirstEntry();
    }

    /* renamed from: t */
    public Set<Multiset.Entry<E>> m18551t() {
        return new Multisets.EntrySet<E>() { // from class: com.google.common.collect.DescendingMultiset.1EntrySetImpl
            @Override // com.google.common.collect.Multisets.EntrySet
            /* renamed from: a */
            public Multiset<E> mo17904a() {
                return DescendingMultiset.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Multiset.Entry<E>> iterator() {
                return DescendingMultiset.this.mo18550u();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return DescendingMultiset.this.mo18483v().entrySet().size();
            }
        };
    }

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return m18491r();
    }

    @Override // com.google.common.collect.ForwardingObject
    public String toString() {
        return entrySet().toString();
    }

    /* renamed from: u */
    public abstract Iterator<Multiset.Entry<E>> mo18550u();

    /* renamed from: v */
    public abstract SortedMultiset<E> mo18483v();

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public SortedMultiset<E> mo17523a(E e, BoundType boundType, E e2, BoundType boundType2) {
        return mo18483v().mo17523a(e2, boundType2, e, boundType).mo17520g();
    }

    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    /* renamed from: f */
    public NavigableSet<E> mo17521f() {
        NavigableSet<E> navigableSet = this.f24921b;
        if (navigableSet != null) {
            return navigableSet;
        }
        SortedMultisets.NavigableElementSet navigableElementSet = new SortedMultisets.NavigableElementSet(this);
        this.f24921b = navigableElementSet;
        return navigableElementSet;
    }

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) m18494a((Object[]) tArr);
    }

    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public Multiset<E> mo16793q() {
        return mo18483v();
    }
}
