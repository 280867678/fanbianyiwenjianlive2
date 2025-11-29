package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.collect.SortedMultisets;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* loaded from: classes2.dex */
public abstract class AbstractSortedMultiset<E> extends AbstractMultiset<E> implements SortedMultiset<E> {
    @GwtTransient

    /* renamed from: c */
    public final Comparator<? super E> f24808c;

    /* renamed from: d */
    public transient SortedMultiset<E> f24809d;

    public AbstractSortedMultiset() {
        this(Ordering.m17845b());
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public SortedMultiset<E> mo17523a(E e, BoundType boundType, E e2, BoundType boundType2) {
        Preconditions.m19035a(boundType);
        Preconditions.m19035a(boundType2);
        return mo17522b((AbstractSortedMultiset<E>) e, boundType).mo17524a((SortedMultiset<E>) e2, boundType2);
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public Comparator<? super E> comparator() {
        return this.f24808c;
    }

    public Iterator<E> descendingIterator() {
        return Multisets.m17921a((Multiset) mo17520g());
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> firstEntry() {
        Iterator<Multiset.Entry<E>> m = mo17607m();
        if (m.hasNext()) {
            return m.next();
        }
        return null;
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: g */
    public SortedMultiset<E> mo17520g() {
        SortedMultiset<E> sortedMultiset = this.f24809d;
        if (sortedMultiset != null) {
            return sortedMultiset;
        }
        SortedMultiset<E> n = m18711n();
        this.f24809d = n;
        return n;
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> lastEntry() {
        Iterator<Multiset.Entry<E>> o = mo17606o();
        if (o.hasNext()) {
            return o.next();
        }
        return null;
    }

    /* renamed from: n */
    public SortedMultiset<E> m18711n() {
        return new DescendingMultiset<E>() { // from class: com.google.common.collect.AbstractSortedMultiset.1DescendingMultisetImpl
            @Override // com.google.common.collect.DescendingMultiset, com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<E> iterator() {
                return AbstractSortedMultiset.this.descendingIterator();
            }

            @Override // com.google.common.collect.DescendingMultiset
            /* renamed from: u */
            public Iterator<Multiset.Entry<E>> mo18550u() {
                return AbstractSortedMultiset.this.mo17606o();
            }

            @Override // com.google.common.collect.DescendingMultiset
            /* renamed from: v */
            public SortedMultiset<E> mo18483v() {
                return AbstractSortedMultiset.this;
            }
        };
    }

    /* renamed from: o */
    public abstract Iterator<Multiset.Entry<E>> mo17606o();

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> pollFirstEntry() {
        Iterator<Multiset.Entry<E>> m = mo17607m();
        if (!m.hasNext()) {
            return null;
        }
        Multiset.Entry<E> next = m.next();
        Multiset.Entry<E> a = Multisets.m17912a(next.mo17603b(), next.getCount());
        m.remove();
        return a;
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> pollLastEntry() {
        Iterator<Multiset.Entry<E>> o = mo17606o();
        if (!o.hasNext()) {
            return null;
        }
        Multiset.Entry<E> next = o.next();
        Multiset.Entry<E> a = Multisets.m17912a(next.mo17603b(), next.getCount());
        o.remove();
        return a;
    }

    public AbstractSortedMultiset(Comparator<? super E> comparator) {
        Preconditions.m19035a(comparator);
        this.f24808c = comparator;
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: e */
    public NavigableSet<E> mo17903e() {
        return new SortedMultisets.NavigableElementSet(this);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: f */
    public NavigableSet<E> mo17521f() {
        return (NavigableSet) super.mo17521f();
    }
}
