package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.SortedLists;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public final class ImmutableRangeSet<C extends Comparable> extends AbstractRangeSet<C> implements Serializable {

    /* renamed from: a */
    public static final ImmutableRangeSet<Comparable<?>> f25058a = new ImmutableRangeSet<>(ImmutableList.m18412o());

    /* renamed from: b */
    public static final ImmutableRangeSet<Comparable<?>> f25059b = new ImmutableRangeSet<>(ImmutableList.m18417b(Range.m17821b()));

    /* renamed from: c */
    public final transient ImmutableList<Range<C>> f25060c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class AsSet extends ImmutableSortedSet<C> {

        /* renamed from: e */
        public final DiscreteDomain<C> f25064e;

        /* renamed from: f */
        public transient Integer f25065f;

        public AsSet(DiscreteDomain<C> discreteDomain) {
            super(Ordering.m17845b());
            this.f25064e = discreteDomain;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSortedSet
        /* renamed from: b */
        public /* bridge */ /* synthetic */ ImmutableSortedSet mo17771b(Object obj, boolean z) {
            return m18370b((AsSet) ((Comparable) obj), z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return ImmutableRangeSet.this.m18712a((ImmutableRangeSet) ((Comparable) obj));
            } catch (ClassCastException unused) {
                return false;
            }
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return ImmutableRangeSet.this.f25060c.mo17728m();
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        /* renamed from: r */
        public ImmutableSortedSet<C> mo17762r() {
            return new DescendingImmutableSortedSet(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer num = this.f25065f;
            if (num == null) {
                long j = 0;
                UnmodifiableIterator it = ImmutableRangeSet.this.f25060c.iterator();
                while (it.hasNext()) {
                    j += ContiguousSet.m18585a((Range) it.next(), (DiscreteDomain) this.f25064e).size();
                    if (j >= 2147483647L) {
                        break;
                    }
                }
                num = Integer.valueOf(Ints.m17124b(j));
                this.f25065f = num;
            }
            return num.intValue();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return ImmutableRangeSet.this.f25060c.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSortedSet
        /* renamed from: a */
        public /* bridge */ /* synthetic */ ImmutableSortedSet mo17773a(Object obj, boolean z) {
            return m18372a((AsSet) ((Comparable) obj), z);
        }

        /* renamed from: b */
        public ImmutableSortedSet<C> m18370b(C c, boolean z) {
            return m18373a(Range.m17824a((Comparable) c, BoundType.m18688a(z)));
        }

        @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
        public UnmodifiableIterator<C> descendingIterator() {
            return new AbstractIterator<C>() { // from class: com.google.common.collect.ImmutableRangeSet.AsSet.2

                /* renamed from: c */
                public final Iterator<Range<C>> f25068c;

                /* renamed from: d */
                public Iterator<C> f25069d = Iterators.m18289a();

                {
                    this.f25068c = ImmutableRangeSet.this.f25060c.mo18408p().iterator();
                }

                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public C mo17275a() {
                    while (!this.f25069d.hasNext()) {
                        if (!this.f25068c.hasNext()) {
                            return (C) m18746c();
                        }
                        this.f25069d = ContiguousSet.m18585a((Range) this.f25068c.next(), AsSet.this.f25064e).descendingIterator();
                    }
                    return this.f25069d.next();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public UnmodifiableIterator<C> iterator() {
            return new AbstractIterator<C>() { // from class: com.google.common.collect.ImmutableRangeSet.AsSet.1

                /* renamed from: c */
                public final Iterator<Range<C>> f25066c;

                /* renamed from: d */
                public Iterator<C> f25067d = Iterators.m18289a();

                {
                    this.f25066c = ImmutableRangeSet.this.f25060c.iterator();
                }

                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public C mo17275a() {
                    while (!this.f25067d.hasNext()) {
                        if (!this.f25066c.hasNext()) {
                            return (C) m18746c();
                        }
                        this.f25067d = ContiguousSet.m18585a((Range) this.f25066c.next(), AsSet.this.f25064e).iterator();
                    }
                    return this.f25067d.next();
                }
            };
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSortedSet
        /* renamed from: a */
        public /* bridge */ /* synthetic */ ImmutableSortedSet mo17772a(Object obj, boolean z, Object obj2, boolean z2) {
            return m18371a((boolean) ((Comparable) obj), z, (boolean) ((Comparable) obj2), z2);
        }

        /* renamed from: a */
        public ImmutableSortedSet<C> m18373a(Range<C> range) {
            return ImmutableRangeSet.this.m18378b(range).m18381a(this.f25064e);
        }

        /* renamed from: a */
        public ImmutableSortedSet<C> m18372a(C c, boolean z) {
            return m18373a(Range.m17817b(c, BoundType.m18688a(z)));
        }

        /* renamed from: a */
        public ImmutableSortedSet<C> m18371a(C c, boolean z, C c2, boolean z2) {
            if (z || z2 || Range.m17822a(c, c2) != 0) {
                return m18373a(Range.m17823a(c, BoundType.m18688a(z), c2, BoundType.m18688a(z2)));
            }
            return ImmutableSortedSet.m18321q();
        }
    }

    /* loaded from: classes2.dex */
    private static class AsSetSerializedForm<C extends Comparable> implements Serializable {
    }

    /* loaded from: classes2.dex */
    public static class Builder<C extends Comparable<?>> {

        /* renamed from: a */
        public final List<Range<C>> f25070a = Lists.m18202a();
    }

    /* loaded from: classes2.dex */
    private final class ComplementRanges extends ImmutableList<Range<C>> {

        /* renamed from: c */
        public final boolean f25071c;

        /* renamed from: d */
        public final boolean f25072d;

        /* renamed from: e */
        public final int f25073e;
        public final /* synthetic */ ImmutableRangeSet this$0;

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25073e;
        }

        @Override // java.util.List
        public Range<C> get(int i) {
            Cut<C> cut;
            Cut<C> cut2;
            Preconditions.m19038a(i, this.f25073e);
            if (this.f25071c) {
                cut = i == 0 ? Cut.m18575d() : ((Range) this.this$0.f25060c.get(i - 1)).f25445c;
            } else {
                cut = ((Range) this.this$0.f25060c.get(i)).f25445c;
            }
            if (!this.f25072d || i != this.f25073e - 1) {
                cut2 = ((Range) this.this$0.f25060c.get(i + (!this.f25071c ? 1 : 0))).f25444b;
            } else {
                cut2 = Cut.m18576c();
            }
            return Range.m17828a((Cut) cut, (Cut) cut2);
        }
    }

    /* loaded from: classes2.dex */
    private static final class SerializedForm<C extends Comparable> implements Serializable {
    }

    public ImmutableRangeSet(ImmutableList<Range<C>> immutableList) {
        this.f25060c = immutableList;
    }

    /* renamed from: d */
    public static <C extends Comparable> ImmutableRangeSet<C> m18376d() {
        return f25058a;
    }

    /* renamed from: c */
    public boolean m18377c() {
        return this.f25060c.isEmpty();
    }

    /* renamed from: e */
    public Range<C> m18375e() {
        if (!this.f25060c.isEmpty()) {
            Cut<C> cut = this.f25060c.get(0).f25444b;
            ImmutableList<Range<C>> immutableList = this.f25060c;
            return Range.m17828a((Cut) cut, (Cut) immutableList.get(immutableList.size() - 1).f25445c);
        }
        throw new NoSuchElementException();
    }

    /* renamed from: a */
    public final ImmutableList<Range<C>> m18379a(final Range<C> range) {
        int i;
        if (this.f25060c.isEmpty() || range.m17811e()) {
            return ImmutableList.m18412o();
        }
        if (range.m17826a(m18375e())) {
            return this.f25060c;
        }
        final int a = range.m17816c() ? SortedLists.m17722a(this.f25060c, Range.m17804j(), range.f25444b, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : 0;
        if (range.m17813d()) {
            i = SortedLists.m17722a(this.f25060c, Range.m17809f(), range.f25445c, SortedLists.KeyPresentBehavior.FIRST_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        } else {
            i = this.f25060c.size();
        }
        final int i2 = i - a;
        if (i2 == 0) {
            return ImmutableList.m18412o();
        }
        return (ImmutableList<Range<C>>) new ImmutableList<Range<C>>() { // from class: com.google.common.collect.ImmutableRangeSet.1
            @Override // com.google.common.collect.ImmutableCollection
            /* renamed from: m */
            public boolean mo17728m() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return i2;
            }

            @Override // java.util.List
            public Range<C> get(int i3) {
                Preconditions.m19038a(i3, i2);
                return (i3 == 0 || i3 == i2 + (-1)) ? ((Range) ImmutableRangeSet.this.f25060c.get(i3 + a)).m17819b(range) : (Range) ImmutableRangeSet.this.f25060c.get(i3 + a);
            }
        };
    }

    @Override // com.google.common.collect.AbstractRangeSet
    /* renamed from: b */
    public Range<C> mo17536b(C c) {
        int a = SortedLists.m17721a(this.f25060c, Range.m17809f(), Cut.m18577b(c), Ordering.m17845b(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (a == -1) {
            return null;
        }
        Range<C> range = this.f25060c.get(a);
        if (range.m17812d(c)) {
            return range;
        }
        return null;
    }

    @Override // com.google.common.collect.RangeSet
    /* renamed from: b */
    public ImmutableSet<Range<C>> mo17547b() {
        if (this.f25060c.isEmpty()) {
            return ImmutableSet.m18356q();
        }
        return new RegularImmutableSortedSet(this.f25060c, Range.m17805i());
    }

    /* renamed from: b */
    public ImmutableRangeSet<C> m18378b(Range<C> range) {
        if (!m18377c()) {
            Range<C> e = m18375e();
            if (range.m17826a(e)) {
                return this;
            }
            if (range.m17815c(e)) {
                return new ImmutableRangeSet<>(m18379a(range));
            }
        }
        return m18376d();
    }

    /* renamed from: a */
    public ImmutableSortedSet<C> m18381a(DiscreteDomain<C> discreteDomain) {
        Preconditions.m19035a(discreteDomain);
        if (m18377c()) {
            return ImmutableSortedSet.m18321q();
        }
        Range<C> a = m18375e().m17827a(discreteDomain);
        if (a.m17816c()) {
            if (!a.m17813d()) {
                try {
                    discreteDomain.mo18535b();
                } catch (NoSuchElementException unused) {
                    throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
                }
            }
            return new AsSet(discreteDomain);
        }
        throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
    }
}
