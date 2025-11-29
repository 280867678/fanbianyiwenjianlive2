package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class RegularImmutableSortedSet<E> extends ImmutableSortedSet<E> {

    /* renamed from: e */
    public static final RegularImmutableSortedSet<Comparable> f25493e = new RegularImmutableSortedSet<>(ImmutableList.m18412o(), Ordering.m17845b());
    @VisibleForTesting

    /* renamed from: f */
    public final transient ImmutableList<E> f25494f;

    public RegularImmutableSortedSet(ImmutableList<E> immutableList, Comparator<? super E> comparator) {
        super(comparator);
        this.f25494f = immutableList;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: a */
    public int mo17729a(Object[] objArr, int i) {
        return this.f25494f.mo17729a(objArr, i);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: b */
    public ImmutableSortedSet<E> mo17771b(E e, boolean z) {
        return m17770c(m17767d(e, z), size());
    }

    /* renamed from: c */
    public final int m17769c(Object obj) throws ClassCastException {
        return Collections.binarySearch(this.f25494f, obj, m17761s());
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E ceiling(E e) {
        int d = m17767d(e, true);
        if (d == size()) {
            return null;
        }
        return this.f25494f.get(d);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return m17769c(obj) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).mo17521f();
        }
        if (!SortedIterables.m17724a(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        UnmodifiableIterator<E> it = iterator();
        Iterator<?> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        E next2 = it.next();
        while (true) {
            try {
                int b = m18322b(next2, next);
                if (b < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (b == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (b > 0) {
                    break;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* renamed from: d */
    public int m17767d(E e, boolean z) {
        ImmutableList<E> immutableList = this.f25494f;
        Preconditions.m19035a(e);
        int binarySearch = Collections.binarySearch(immutableList, e, comparator());
        return binarySearch >= 0 ? z ? binarySearch : binarySearch + 1 : ~binarySearch;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    /* renamed from: e */
    public ImmutableList<E> mo17766e() {
        return this.f25494f;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034 A[Catch: ClassCastException | NoSuchElementException -> 0x0046, TryCatch #0 {ClassCastException | NoSuchElementException -> 0x0046, blocks: (B:17:0x002a, B:18:0x002e, B:20:0x0034, B:22:0x003e), top: B:29:0x002a }] */
    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof java.util.Set
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.util.Set r6 = (java.util.Set) r6
            int r1 = r5.size()
            int r3 = r6.size()
            if (r1 == r3) goto L17
            return r2
        L17:
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L1e
            return r0
        L1e:
            java.util.Comparator<? super E> r1 = r5.f25096c
            boolean r1 = com.google.common.collect.SortedIterables.m17724a(r1, r6)
            if (r1 == 0) goto L47
            java.util.Iterator r6 = r6.iterator()
            com.google.common.collect.UnmodifiableIterator r1 = r5.iterator()     // Catch: java.lang.Throwable -> L46
        L2e:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L46
            if (r3 == 0) goto L45
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L46
            java.lang.Object r4 = r6.next()     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L44
            int r3 = r5.m18322b(r3, r4)     // Catch: java.lang.Throwable -> L46
            if (r3 == 0) goto L2e
        L44:
            return r2
        L45:
            return r0
        L46:
            return r2
        L47:
            boolean r6 = r5.containsAll(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.RegularImmutableSortedSet.equals(java.lang.Object):boolean");
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public E first() {
        if (!isEmpty()) {
            return this.f25494f.get(0);
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E floor(E e) {
        int c = m17768c((RegularImmutableSortedSet<E>) e, true) - 1;
        if (c == -1) {
            return null;
        }
        return this.f25494f.get(c);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: h */
    public Object[] mo17765h() {
        return this.f25494f.mo17765h();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E higher(E e) {
        int d = m17767d(e, false);
        if (d == size()) {
            return null;
        }
        return this.f25494f.get(d);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: i */
    public int mo17764i() {
        return this.f25494f.mo17764i();
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            int binarySearch = Collections.binarySearch(this.f25494f, obj, m17761s());
            if (binarySearch >= 0) {
                return binarySearch;
            }
            return -1;
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: j */
    public int mo17763j() {
        return this.f25494f.mo17763j();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public E last() {
        if (!isEmpty()) {
            return this.f25494f.get(size() - 1);
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E lower(E e) {
        int c = m17768c((RegularImmutableSortedSet<E>) e, false) - 1;
        if (c == -1) {
            return null;
        }
        return this.f25494f.get(c);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: m */
    public boolean mo17728m() {
        return this.f25494f.mo17728m();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: r */
    public ImmutableSortedSet<E> mo17762r() {
        Comparator reverseOrder = Collections.reverseOrder(this.f25096c);
        if (isEmpty()) {
            return ImmutableSortedSet.m18325a(reverseOrder);
        }
        return new RegularImmutableSortedSet(this.f25494f.mo18408p(), reverseOrder);
    }

    /* renamed from: s */
    public Comparator<Object> m17761s() {
        return this.f25096c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f25494f.size();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: a */
    public ImmutableSortedSet<E> mo17773a(E e, boolean z) {
        return m17770c(0, m17768c((RegularImmutableSortedSet<E>) e, z));
    }

    /* renamed from: c */
    public int m17768c(E e, boolean z) {
        ImmutableList<E> immutableList = this.f25494f;
        Preconditions.m19035a(e);
        int binarySearch = Collections.binarySearch(immutableList, e, comparator());
        return binarySearch >= 0 ? z ? binarySearch + 1 : binarySearch : ~binarySearch;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @GwtIncompatible
    public UnmodifiableIterator<E> descendingIterator() {
        return this.f25494f.mo18408p().iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public UnmodifiableIterator<E> iterator() {
        return this.f25494f.iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: a */
    public ImmutableSortedSet<E> mo17772a(E e, boolean z, E e2, boolean z2) {
        return mo17771b((RegularImmutableSortedSet<E>) e, z).mo17773a((ImmutableSortedSet<E>) e2, z2);
    }

    /* renamed from: c */
    public RegularImmutableSortedSet<E> m17770c(int i, int i2) {
        if (i == 0 && i2 == size()) {
            return this;
        }
        if (i < i2) {
            return new RegularImmutableSortedSet<>(this.f25494f.subList(i, i2), this.f25096c);
        }
        return ImmutableSortedSet.m18325a(this.f25096c);
    }
}
