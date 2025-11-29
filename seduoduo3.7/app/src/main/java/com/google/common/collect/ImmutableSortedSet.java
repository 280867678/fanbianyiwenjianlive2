package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* loaded from: classes2.dex */
public abstract class ImmutableSortedSet<E> extends ImmutableSortedSetFauxverideShim<E> implements NavigableSet<E>, SortedIterable<E> {

    /* renamed from: c */
    public final transient Comparator<? super E> f25096c;
    @GwtIncompatible

    /* renamed from: d */
    public transient ImmutableSortedSet<E> f25097d;

    /* loaded from: classes2.dex */
    private static class SerializedForm<E> implements Serializable {
    }

    public ImmutableSortedSet(Comparator<? super E> comparator) {
        this.f25096c = comparator;
    }

    /* renamed from: a */
    public static <E> RegularImmutableSortedSet<E> m18325a(Comparator<? super E> comparator) {
        if (Ordering.m17845b().equals(comparator)) {
            return (RegularImmutableSortedSet<E>) RegularImmutableSortedSet.f25493e;
        }
        return new RegularImmutableSortedSet<>(ImmutableList.m18412o(), comparator);
    }

    /* renamed from: q */
    public static <E> ImmutableSortedSet<E> m18321q() {
        return RegularImmutableSortedSet.f25493e;
    }

    /* renamed from: a */
    public abstract ImmutableSortedSet<E> mo17773a(E e, boolean z);

    /* renamed from: a */
    public abstract ImmutableSortedSet<E> mo17772a(E e, boolean z, E e2, boolean z2);

    /* renamed from: b */
    public int m18322b(Object obj, Object obj2) {
        return m18323a((Comparator<?>) this.f25096c, obj, obj2);
    }

    /* renamed from: b */
    public abstract ImmutableSortedSet<E> mo17771b(E e, boolean z);

    @GwtIncompatible
    public E ceiling(E e) {
        return (E) Iterables.m18304a(tailSet((ImmutableSortedSet<E>) e, true), (Object) null);
    }

    @Override // java.util.SortedSet, com.google.common.collect.SortedIterable
    public Comparator<? super E> comparator() {
        return this.f25096c;
    }

    @GwtIncompatible
    public abstract UnmodifiableIterator<E> descendingIterator();

    public E first() {
        return iterator().next();
    }

    @GwtIncompatible
    public E floor(E e) {
        return (E) Iterators.m18261c(headSet((ImmutableSortedSet<E>) e, true).descendingIterator(), (Object) null);
    }

    @GwtIncompatible
    public E higher(E e) {
        return (E) Iterables.m18304a(tailSet((ImmutableSortedSet<E>) e, false), (Object) null);
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    public E last() {
        return descendingIterator().next();
    }

    @GwtIncompatible
    public E lower(E e) {
        return (E) Iterators.m18261c(headSet((ImmutableSortedSet<E>) e, false).descendingIterator(), (Object) null);
    }

    @Override // java.util.NavigableSet
    @GwtIncompatible
    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @GwtIncompatible
    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    @GwtIncompatible
    /* renamed from: r */
    public abstract ImmutableSortedSet<E> mo17762r();

    @GwtIncompatible
    public ImmutableSortedSet<E> descendingSet() {
        ImmutableSortedSet<E> immutableSortedSet = this.f25097d;
        if (immutableSortedSet != null) {
            return immutableSortedSet;
        }
        ImmutableSortedSet<E> r = mo17762r();
        this.f25097d = r;
        r.f25097d = this;
        return r;
    }

    public ImmutableSortedSet<E> headSet(E e) {
        return headSet((ImmutableSortedSet<E>) e, false);
    }

    public ImmutableSortedSet<E> subSet(E e, E e2) {
        return subSet((boolean) e, true, (boolean) e2, false);
    }

    public ImmutableSortedSet<E> tailSet(E e) {
        return tailSet((ImmutableSortedSet<E>) e, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <E> ImmutableSortedSet<E> m18324a(Comparator<? super E> comparator, int i, E... eArr) {
        if (i == 0) {
            return m18325a(comparator);
        }
        ObjectArrays.m17888a((Object[]) eArr, i);
        Arrays.sort(eArr, 0, i, comparator);
        int i2 = 1;
        for (int i3 = 1; i3 < i; i3++) {
            Object obj = (Object) eArr[i3];
            if (comparator.compare(obj, (Object) eArr[i2 - 1]) != 0) {
                i2++;
                eArr[i2] = obj;
            }
        }
        Arrays.fill(eArr, i2, i, (Object) null);
        if (i2 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i2);
        }
        return new RegularImmutableSortedSet(ImmutableList.m18415b(eArr, i2), comparator);
    }

    @GwtIncompatible
    public ImmutableSortedSet<E> headSet(E e, boolean z) {
        Preconditions.m19035a(e);
        return mo17773a((ImmutableSortedSet<E>) e, z);
    }

    @GwtIncompatible
    public ImmutableSortedSet<E> subSet(E e, boolean z, E e2, boolean z2) {
        Preconditions.m19035a(e);
        Preconditions.m19035a(e2);
        Preconditions.m19032a(this.f25096c.compare(e, e2) <= 0);
        return mo17772a(e, z, e2, z2);
    }

    @GwtIncompatible
    public ImmutableSortedSet<E> tailSet(E e, boolean z) {
        Preconditions.m19035a(e);
        return mo17771b((ImmutableSortedSet<E>) e, z);
    }

    /* loaded from: classes2.dex */
    public static final class Builder<E> extends ImmutableSet.Builder<E> {

        /* renamed from: f */
        public final Comparator<? super E> f25098f;

        @Override // com.google.common.collect.ImmutableSet.Builder, com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public Builder<E> mo18319a(E e) {
            super.mo18319a((Builder<E>) e);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.Builder, com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public Builder<E> mo18318a(Iterator<? extends E> it) {
            super.mo18318a((Iterator) it);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.Builder
        /* renamed from: a */
        public ImmutableSortedSet<E> mo18320a() {
            ImmutableSortedSet<E> a = ImmutableSortedSet.m18324a(this.f25098f, this.f25000b, this.f24999a);
            this.f25000b = a.size();
            this.f25001c = true;
            return a;
        }
    }

    /* renamed from: a */
    public static int m18323a(Comparator<?> comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }
}
