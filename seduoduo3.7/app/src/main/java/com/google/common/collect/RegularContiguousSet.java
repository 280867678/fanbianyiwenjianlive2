package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Set;

/* loaded from: classes2.dex */
public final class RegularContiguousSet<C extends Comparable> extends ContiguousSet<C> {

    /* renamed from: f */
    public final Range<C> f25450f;

    @GwtIncompatible
    /* loaded from: classes2.dex */
    private static final class SerializedForm<C extends Comparable> implements Serializable {
    }

    public RegularContiguousSet(Range<C> range, DiscreteDomain<C> discreteDomain) {
        super(discreteDomain);
        this.f25450f = range;
    }

    /* renamed from: c */
    public static boolean m17793c(Comparable<?> comparable, Comparable<?> comparable2) {
        return comparable2 != null && Range.m17822a(comparable, comparable2) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ContiguousSet, com.google.common.collect.ImmutableSortedSet
    /* renamed from: a */
    public /* bridge */ /* synthetic */ ImmutableSortedSet mo17773a(Object obj, boolean z) {
        return mo17795b((RegularContiguousSet<C>) ((Comparable) obj), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return this.f25450f.m17812d((Comparable) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        return Collections2.m18673a((Collection<?>) this, collection);
    }

    @Override // com.google.common.collect.ContiguousSet
    /* renamed from: d */
    public ContiguousSet<C> mo17771b(C c, boolean z) {
        return m17797a(Range.m17824a((Comparable) c, BoundType.m18688a(z)));
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RegularContiguousSet) {
            RegularContiguousSet regularContiguousSet = (RegularContiguousSet) obj;
            if (this.f24898e.equals(regularContiguousSet.f24898e)) {
                return first().equals(regularContiguousSet.first()) && last().equals(regularContiguousSet.last());
            }
        }
        return super.equals(obj);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.m17746a((Set<?>) this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: m */
    public boolean mo17728m() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet
    /* renamed from: o */
    public ImmutableList<C> mo17727o() {
        if (this.f24898e.f24923a) {
            return new ImmutableAsList<C>() { // from class: com.google.common.collect.RegularContiguousSet.3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.List
                public C get(int i) {
                    Preconditions.m19038a(i, size());
                    RegularContiguousSet regularContiguousSet = RegularContiguousSet.this;
                    return (C) regularContiguousSet.f24898e.mo18540a((DiscreteDomain<C>) regularContiguousSet.first(), i);
                }

                @Override // com.google.common.collect.ImmutableAsList
                /* renamed from: q */
                public ImmutableSortedSet<C> mo17787q() {
                    return RegularContiguousSet.this;
                }
            };
        }
        return super.mo17727o();
    }

    @Override // com.google.common.collect.ContiguousSet
    /* renamed from: s */
    public Range<C> mo17791s() {
        BoundType boundType = BoundType.CLOSED;
        return m17798a(boundType, boundType);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        long a = this.f24898e.mo18539a(first(), last());
        if (a >= 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return ((int) a) + 1;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @GwtIncompatible
    public UnmodifiableIterator<C> descendingIterator() {
        return new AbstractSequentialIterator<C>(last()) { // from class: com.google.common.collect.RegularContiguousSet.2

            /* renamed from: b */
            public final C f25452b;

            {
                this.f25452b = (C) RegularContiguousSet.this.first();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.AbstractSequentialIterator
            /* renamed from: a */
            public /* bridge */ /* synthetic */ Object mo17788a(Object obj) {
                return m17789a((C36742) ((Comparable) obj));
            }

            /* renamed from: a */
            public C m17789a(C c) {
                if (RegularContiguousSet.m17793c(c, this.f25452b)) {
                    return null;
                }
                return RegularContiguousSet.this.f24898e.mo18534b(c);
            }
        };
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public C first() {
        return this.f25450f.f25444b.mo18564c(this.f24898e);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public UnmodifiableIterator<C> iterator() {
        return new AbstractSequentialIterator<C>(first()) { // from class: com.google.common.collect.RegularContiguousSet.1

            /* renamed from: b */
            public final C f25451b;

            {
                this.f25451b = (C) RegularContiguousSet.this.last();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.AbstractSequentialIterator
            /* renamed from: a */
            public /* bridge */ /* synthetic */ Object mo17788a(Object obj) {
                return m17790a((C36731) ((Comparable) obj));
            }

            /* renamed from: a */
            public C m17790a(C c) {
                if (RegularContiguousSet.m17793c(c, this.f25451b)) {
                    return null;
                }
                return RegularContiguousSet.this.f24898e.mo18541a(c);
            }
        };
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public C last() {
        return this.f25450f.f25445c.mo18566b(this.f24898e);
    }

    /* renamed from: a */
    public final ContiguousSet<C> m17797a(Range<C> range) {
        return this.f25450f.m17815c(range) ? ContiguousSet.m18585a((Range) this.f25450f.m17819b(range), (DiscreteDomain) this.f24898e) : new EmptyContiguousSet(this.f24898e);
    }

    @Override // com.google.common.collect.ContiguousSet
    /* renamed from: b */
    public ContiguousSet<C> mo17795b(C c, boolean z) {
        return m17797a(Range.m17817b(c, BoundType.m18688a(z)));
    }

    @Override // com.google.common.collect.ContiguousSet
    /* renamed from: b */
    public ContiguousSet<C> mo17772a(C c, boolean z, C c2, boolean z2) {
        if (c.compareTo(c2) != 0 || z || z2) {
            return m17797a(Range.m17823a(c, BoundType.m18688a(z), c2, BoundType.m18688a(z2)));
        }
        return new EmptyContiguousSet(this.f24898e);
    }

    /* renamed from: a */
    public Range<C> m17798a(BoundType boundType, BoundType boundType2) {
        return Range.m17828a((Cut) this.f25450f.f25444b.mo18569a(boundType, this.f24898e), (Cut) this.f25450f.f25445c.mo18567b(boundType2, this.f24898e));
    }
}
