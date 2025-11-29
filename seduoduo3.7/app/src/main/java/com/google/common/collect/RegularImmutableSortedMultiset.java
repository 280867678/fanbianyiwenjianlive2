package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.primitives.Ints;
import java.util.Comparator;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class RegularImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {

    /* renamed from: e */
    public static final long[] f25487e = {0};

    /* renamed from: f */
    public static final ImmutableSortedMultiset<Comparable> f25488f = new RegularImmutableSortedMultiset(Ordering.m17845b());
    @VisibleForTesting

    /* renamed from: g */
    public final transient RegularImmutableSortedSet<E> f25489g;

    /* renamed from: h */
    public final transient long[] f25490h;

    /* renamed from: i */
    public final transient int f25491i;

    /* renamed from: j */
    public final transient int f25492j;

    public RegularImmutableSortedMultiset(Comparator<? super E> comparator) {
        this.f25489g = ImmutableSortedSet.m18325a(comparator);
        this.f25490h = f25487e;
        this.f25491i = 0;
        this.f25492j = 0;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    /* renamed from: d */
    public Multiset.Entry<E> mo17775d(int i) {
        return Multisets.m17912a(this.f25489g.mo17766e().get(i), m17774e(i));
    }

    /* renamed from: e */
    public final int m17774e(int i) {
        long[] jArr = this.f25490h;
        int i2 = this.f25491i;
        return (int) (jArr[(i2 + i) + 1] - jArr[i2 + i]);
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return mo17775d(0);
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry<E> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return mo17775d(this.f25492j - 1);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: m */
    public boolean mo17728m() {
        return this.f25491i > 0 || this.f25492j < this.f25490h.length - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        long[] jArr = this.f25490h;
        int i = this.f25491i;
        return Ints.m17124b(jArr[this.f25492j + i] - jArr[i]);
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: a */
    public int mo17621a(Object obj) {
        int indexOf = this.f25489g.indexOf(obj);
        if (indexOf >= 0) {
            return m17774e(indexOf);
        }
        return 0;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* renamed from: b */
    public ImmutableSortedMultiset<E> mo17522b(E e, BoundType boundType) {
        RegularImmutableSortedSet<E> regularImmutableSortedSet = this.f25489g;
        Preconditions.m19035a(boundType);
        return m17776a(regularImmutableSortedSet.m17767d(e, boundType == BoundType.CLOSED), this.f25492j);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public ImmutableSortedMultiset<E> mo17524a(E e, BoundType boundType) {
        RegularImmutableSortedSet<E> regularImmutableSortedSet = this.f25489g;
        Preconditions.m19035a(boundType);
        return m17776a(0, regularImmutableSortedSet.m17768c((RegularImmutableSortedSet<E>) e, boundType == BoundType.CLOSED));
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
    /* renamed from: f */
    public ImmutableSortedSet<E> mo17521f() {
        return this.f25489g;
    }

    /* renamed from: a */
    public ImmutableSortedMultiset<E> m17776a(int i, int i2) {
        Preconditions.m19021b(i, i2, this.f25492j);
        if (i == i2) {
            return ImmutableSortedMultiset.m18332a((Comparator) comparator());
        }
        return (i == 0 && i2 == this.f25492j) ? this : new RegularImmutableSortedMultiset(this.f25489g.m17770c(i, i2), this.f25490h, this.f25491i + i, i2 - i);
    }

    public RegularImmutableSortedMultiset(RegularImmutableSortedSet<E> regularImmutableSortedSet, long[] jArr, int i, int i2) {
        this.f25489g = regularImmutableSortedSet;
        this.f25490h = jArr;
        this.f25491i = i;
        this.f25492j = i2;
    }
}
