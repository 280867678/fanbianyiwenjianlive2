package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.lang.Comparable;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C> {

    /* renamed from: e */
    public final DiscreteDomain<C> f24898e;

    public ContiguousSet(DiscreteDomain<C> discreteDomain) {
        super(Ordering.m17845b());
        this.f24898e = discreteDomain;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: a */
    public /* bridge */ /* synthetic */ ImmutableSortedSet mo17773a(Object obj, boolean z) {
        return mo17795b((ContiguousSet<C>) ((Comparable) obj), z);
    }

    /* renamed from: b */
    public abstract ContiguousSet<C> mo17795b(C c, boolean z);

    /* renamed from: b */
    public abstract ContiguousSet<C> mo17772a(C c, boolean z, C c2, boolean z2);

    @GwtIncompatible
    /* renamed from: c */
    public ContiguousSet<C> tailSet(C c, boolean z) {
        Preconditions.m19035a(c);
        return mo17771b(c, z);
    }

    /* renamed from: d */
    public abstract ContiguousSet<C> mo17771b(C c, boolean z);

    @Override // com.google.common.collect.ImmutableSortedSet
    @GwtIncompatible
    /* renamed from: r */
    public ImmutableSortedSet<C> mo17762r() {
        return new DescendingImmutableSortedSet(this);
    }

    /* renamed from: s */
    public abstract Range<C> mo17791s();

    @Override // java.util.AbstractCollection
    public String toString() {
        return mo17791s().toString();
    }

    /* renamed from: b */
    public ContiguousSet<C> m18580b(C c) {
        Preconditions.m19035a(c);
        return mo17771b(c, true);
    }

    /* renamed from: a */
    public static <C extends Comparable> ContiguousSet<C> m18585a(Range<C> range, DiscreteDomain<C> discreteDomain) {
        Preconditions.m19035a(range);
        Preconditions.m19035a(discreteDomain);
        try {
            Range<C> b = !range.m17816c() ? range.m17819b(Range.m17818b(discreteDomain.mo18532c())) : range;
            if (!range.m17813d()) {
                b = b.m17819b(Range.m17814c(discreteDomain.mo18535b()));
            }
            return b.m17811e() || Range.m17822a(range.f25444b.mo18564c(discreteDomain), range.f25445c.mo18566b(discreteDomain)) > 0 ? new EmptyContiguousSet(discreteDomain) : new RegularContiguousSet(b, discreteDomain);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public ContiguousSet<C> m18584a(C c) {
        Preconditions.m19035a(c);
        return mo17795b((ContiguousSet<C>) c, false);
    }

    @GwtIncompatible
    /* renamed from: a */
    public ContiguousSet<C> m18582a(C c, boolean z) {
        Preconditions.m19035a(c);
        return mo17795b((ContiguousSet<C>) c, z);
    }

    /* renamed from: a */
    public ContiguousSet<C> subSet(C c, C c2) {
        Preconditions.m19035a(c);
        Preconditions.m19035a(c2);
        Preconditions.m19032a(comparator().compare(c, c2) <= 0);
        return mo17772a(c, true, c2, false);
    }

    @GwtIncompatible
    /* renamed from: a */
    public ContiguousSet<C> m18581a(C c, boolean z, C c2, boolean z2) {
        Preconditions.m19035a(c);
        Preconditions.m19035a(c2);
        Preconditions.m19032a(comparator().compare(c, c2) <= 0);
        return mo17772a(c, z, c2, z2);
    }
}
