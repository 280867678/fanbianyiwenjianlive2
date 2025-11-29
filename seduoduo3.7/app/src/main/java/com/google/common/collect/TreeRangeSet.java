package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public class TreeRangeSet<C extends Comparable<?>> extends AbstractRangeSet<C> implements Serializable {
    @VisibleForTesting

    /* renamed from: a */
    public final NavigableMap<Cut<C>, Range<C>> f25641a;

    /* renamed from: b */
    public transient Set<Range<C>> f25642b;

    /* loaded from: classes2.dex */
    final class AsRanges extends ForwardingCollection<Range<C>> implements Set<Range<C>> {

        /* renamed from: a */
        public final Collection<Range<C>> f25643a;

        public AsRanges(Collection<Range<C>> collection) {
            this.f25643a = collection;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.m17744a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.m17746a((Set<?>) this);
        }

        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Collection<Range<C>> mo16793q() {
            return this.f25643a;
        }
    }

    /* loaded from: classes2.dex */
    private final class Complement extends TreeRangeSet<C> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ComplementRangesByLowerBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {

        /* renamed from: a */
        public final NavigableMap<Cut<C>, Range<C>> f25644a;

        /* renamed from: b */
        public final NavigableMap<Cut<C>, Range<C>> f25645b;

        /* renamed from: c */
        public final Range<Cut<C>> f25646c;

        public ComplementRangesByLowerBound(NavigableMap<Cut<C>, Range<C>> navigableMap, Range<Cut<C>> range) {
            this.f25644a = navigableMap;
            this.f25645b = new RangesByUpperBound(navigableMap);
            this.f25646c = range;
        }

        /* renamed from: b */
        public NavigableMap<Cut<C>, Range<C>> tailMap(Cut<C> cut, boolean z) {
            return m17544a(Range.m17824a(cut, BoundType.m18688a(z)));
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<C>> comparator() {
            return Ordering.m17845b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.m18253h(mo17535a());
        }

        /* renamed from: a */
        public final NavigableMap<Cut<C>, Range<C>> m17544a(Range<Cut<C>> range) {
            if (!this.f25646c.m17815c(range)) {
                return ImmutableSortedMap.m18341j();
            }
            return new ComplementRangesByLowerBound(this.f25644a, range.m17819b(this.f25646c));
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        /* renamed from: b */
        public Iterator<Map.Entry<Cut<C>, Range<C>>> mo17530b() {
            Cut<C> cut;
            Cut<C> cut2;
            if (this.f25646c.m17813d()) {
                cut = this.f25646c.m17802m();
            } else {
                cut = Cut.m18576c();
            }
            final PeekingIterator f = Iterators.m18255f(this.f25645b.headMap(cut, this.f25646c.m17813d() && this.f25646c.m17803l() == BoundType.CLOSED).descendingMap().values().iterator());
            if (f.hasNext()) {
                if (((Range) f.peek()).f25445c == Cut.m18576c()) {
                    cut2 = ((Range) f.next()).f25444b;
                } else {
                    cut2 = this.f25644a.higherKey(((Range) f.peek()).f25445c);
                }
            } else if (!this.f25646c.m17812d(Cut.m18575d()) || this.f25644a.containsKey(Cut.m18575d())) {
                return Iterators.m18289a();
            } else {
                cut2 = this.f25644a.higherKey(Cut.m18575d());
            }
            final Cut cut3 = (Cut) MoreObjects.m19061a(cut2, Cut.m18576c());
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.2

                /* renamed from: c */
                public Cut<C> f25650c;

                {
                    this.f25650c = cut3;
                }

                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Map.Entry<Cut<C>, Range<C>> mo17275a() {
                    if (this.f25650c == Cut.m18575d()) {
                        return (Map.Entry) m18746c();
                    }
                    if (f.hasNext()) {
                        Range range = (Range) f.next();
                        Range a = Range.m17828a((Cut) range.f25445c, (Cut) this.f25650c);
                        this.f25650c = range.f25444b;
                        if (ComplementRangesByLowerBound.this.f25646c.f25444b.mo18563c((Cut<C>) a.f25444b)) {
                            return Maps.m18065a(a.f25444b, a);
                        }
                    } else if (ComplementRangesByLowerBound.this.f25646c.f25444b.mo18563c(Cut.m18575d())) {
                        Range a2 = Range.m17828a(Cut.m18575d(), (Cut) this.f25650c);
                        this.f25650c = Cut.m18575d();
                        return Maps.m18065a(Cut.m18575d(), a2);
                    }
                    return (Map.Entry) m18746c();
                }
            };
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Range<C> get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut<C> cut = (Cut) obj;
                    Map.Entry<Cut<C>, Range<C>> firstEntry = tailMap(cut, true).firstEntry();
                    if (firstEntry != null && firstEntry.getKey().equals(cut)) {
                        return firstEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        /* renamed from: a */
        public NavigableMap<Cut<C>, Range<C>> subMap(Cut<C> cut, boolean z, Cut<C> cut2, boolean z2) {
            return m17544a(Range.m17823a(cut, BoundType.m18688a(z), cut2, BoundType.m18688a(z2)));
        }

        /* renamed from: a */
        public NavigableMap<Cut<C>, Range<C>> headMap(Cut<C> cut, boolean z) {
            return m17544a(Range.m17817b(cut, BoundType.m18688a(z)));
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* renamed from: a */
        public Iterator<Map.Entry<Cut<C>, Range<C>>> mo17535a() {
            Collection<Range<C>> collection;
            final Cut cut;
            if (this.f25646c.m17816c()) {
                collection = this.f25645b.tailMap(this.f25646c.m17806h(), this.f25646c.m17807g() == BoundType.CLOSED).values();
            } else {
                collection = this.f25645b.values();
            }
            final PeekingIterator f = Iterators.m18255f(collection.iterator());
            if (this.f25646c.m17812d(Cut.m18575d()) && (!f.hasNext() || ((Range) f.peek()).f25444b != Cut.m18575d())) {
                cut = Cut.m18575d();
            } else if (!f.hasNext()) {
                return Iterators.m18289a();
            } else {
                cut = ((Range) f.next()).f25445c;
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.1

                /* renamed from: c */
                public Cut<C> f25647c;

                {
                    this.f25647c = cut;
                }

                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Map.Entry<Cut<C>, Range<C>> mo17275a() {
                    Range range;
                    if (ComplementRangesByLowerBound.this.f25646c.f25445c.mo18563c(this.f25647c) || this.f25647c == Cut.m18576c()) {
                        return (Map.Entry) m18746c();
                    }
                    if (f.hasNext()) {
                        Range range2 = (Range) f.next();
                        range = Range.m17828a((Cut) this.f25647c, (Cut) range2.f25444b);
                        this.f25647c = range2.f25445c;
                    } else {
                        range = Range.m17828a((Cut) this.f25647c, Cut.m18576c());
                        this.f25647c = Cut.m18576c();
                    }
                    return Maps.m18065a(range.f25444b, range);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes2.dex */
    public static final class RangesByUpperBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {

        /* renamed from: a */
        public final NavigableMap<Cut<C>, Range<C>> f25653a;

        /* renamed from: b */
        public final Range<Cut<C>> f25654b;

        public RangesByUpperBound(NavigableMap<Cut<C>, Range<C>> navigableMap) {
            this.f25653a = navigableMap;
            this.f25654b = Range.m17821b();
        }

        /* renamed from: b */
        public NavigableMap<Cut<C>, Range<C>> tailMap(Cut<C> cut, boolean z) {
            return m17539a(Range.m17824a(cut, BoundType.m18688a(z)));
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<C>> comparator() {
            return Ordering.m17845b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            if (this.f25654b.equals(Range.m17821b())) {
                return this.f25653a.isEmpty();
            }
            return !mo17535a().hasNext();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            if (this.f25654b.equals(Range.m17821b())) {
                return this.f25653a.size();
            }
            return Iterators.m18253h(mo17535a());
        }

        /* renamed from: a */
        public final NavigableMap<Cut<C>, Range<C>> m17539a(Range<Cut<C>> range) {
            if (range.m17815c(this.f25654b)) {
                return new RangesByUpperBound(this.f25653a, range.m17819b(this.f25654b));
            }
            return ImmutableSortedMap.m18341j();
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        /* renamed from: b */
        public Iterator<Map.Entry<Cut<C>, Range<C>>> mo17530b() {
            Collection<Range<C>> collection;
            if (this.f25654b.m17813d()) {
                collection = this.f25653a.headMap(this.f25654b.m17802m(), false).descendingMap().values();
            } else {
                collection = this.f25653a.descendingMap().values();
            }
            final PeekingIterator f = Iterators.m18255f(collection.iterator());
            if (f.hasNext() && this.f25654b.f25445c.mo18563c((Cut<Cut<C>>) ((Range) f.peek()).f25445c)) {
                f.next();
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.RangesByUpperBound.2
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Map.Entry<Cut<C>, Range<C>> mo17275a() {
                    if (!f.hasNext()) {
                        return (Map.Entry) m18746c();
                    }
                    Range range = (Range) f.next();
                    if (RangesByUpperBound.this.f25654b.f25444b.mo18563c((Cut<C>) range.f25445c)) {
                        return Maps.m18065a(range.f25445c, range);
                    }
                    return (Map.Entry) m18746c();
                }
            };
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Range<C> get(Object obj) {
            Map.Entry<Cut<C>, Range<C>> lowerEntry;
            if (obj instanceof Cut) {
                try {
                    Cut<C> cut = (Cut) obj;
                    if (this.f25654b.m17812d(cut) && (lowerEntry = this.f25653a.lowerEntry(cut)) != null && lowerEntry.getValue().f25445c.equals(cut)) {
                        return lowerEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        public RangesByUpperBound(NavigableMap<Cut<C>, Range<C>> navigableMap, Range<Cut<C>> range) {
            this.f25653a = navigableMap;
            this.f25654b = range;
        }

        /* renamed from: a */
        public NavigableMap<Cut<C>, Range<C>> subMap(Cut<C> cut, boolean z, Cut<C> cut2, boolean z2) {
            return m17539a(Range.m17823a(cut, BoundType.m18688a(z), cut2, BoundType.m18688a(z2)));
        }

        /* renamed from: a */
        public NavigableMap<Cut<C>, Range<C>> headMap(Cut<C> cut, boolean z) {
            return m17539a(Range.m17817b(cut, BoundType.m18688a(z)));
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* renamed from: a */
        public Iterator<Map.Entry<Cut<C>, Range<C>>> mo17535a() {
            final Iterator<Range<C>> it;
            if (!this.f25654b.m17816c()) {
                it = this.f25653a.values().iterator();
            } else {
                Map.Entry<Cut<C>, Range<C>> lowerEntry = this.f25653a.lowerEntry(this.f25654b.m17806h());
                if (lowerEntry == null) {
                    it = this.f25653a.values().iterator();
                } else if (this.f25654b.f25444b.mo18563c((Cut<Cut<C>>) lowerEntry.getValue().f25445c)) {
                    it = this.f25653a.tailMap(lowerEntry.getKey(), true).values().iterator();
                } else {
                    it = this.f25653a.tailMap(this.f25654b.m17806h(), true).values().iterator();
                }
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.RangesByUpperBound.1
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Map.Entry<Cut<C>, Range<C>> mo17275a() {
                    if (!it.hasNext()) {
                        return (Map.Entry) m18746c();
                    }
                    Range range = (Range) it.next();
                    if (RangesByUpperBound.this.f25654b.f25445c.mo18563c((Cut<C>) range.f25445c)) {
                        return (Map.Entry) m18746c();
                    }
                    return Maps.m18065a(range.f25445c, range);
                }
            };
        }
    }

    /* loaded from: classes2.dex */
    private final class SubRangeSet extends TreeRangeSet<C> {

        /* renamed from: c */
        public final Range<C> f25657c;
        public final /* synthetic */ TreeRangeSet this$0;

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet
        /* renamed from: b */
        public Range<C> mo17536b(C c) {
            Range<C> b;
            if (this.f25657c.m17812d(c) && (b = this.this$0.mo17536b(c)) != null) {
                return b.m17819b(this.f25657c);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class SubRangeSetRangesByLowerBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {

        /* renamed from: a */
        public final Range<Cut<C>> f25658a;

        /* renamed from: b */
        public final Range<C> f25659b;

        /* renamed from: c */
        public final NavigableMap<Cut<C>, Range<C>> f25660c;

        /* renamed from: d */
        public final NavigableMap<Cut<C>, Range<C>> f25661d;

        public SubRangeSetRangesByLowerBound(Range<Cut<C>> range, Range<C> range2, NavigableMap<Cut<C>, Range<C>> navigableMap) {
            Preconditions.m19035a(range);
            this.f25658a = range;
            Preconditions.m19035a(range2);
            this.f25659b = range2;
            Preconditions.m19035a(navigableMap);
            this.f25660c = navigableMap;
            this.f25661d = new RangesByUpperBound(navigableMap);
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<C>> comparator() {
            return Ordering.m17845b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.m18253h(mo17535a());
        }

        /* renamed from: a */
        public final NavigableMap<Cut<C>, Range<C>> m17532a(Range<Cut<C>> range) {
            if (!range.m17815c(this.f25658a)) {
                return ImmutableSortedMap.m18341j();
            }
            return new SubRangeSetRangesByLowerBound(this.f25658a.m17819b(range), this.f25659b, this.f25660c);
        }

        /* renamed from: b */
        public NavigableMap<Cut<C>, Range<C>> tailMap(Cut<C> cut, boolean z) {
            return m17532a(Range.m17824a(cut, BoundType.m18688a(z)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Range<C> get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut<C> cut = (Cut) obj;
                    if (this.f25658a.m17812d(cut) && cut.mo18573a(this.f25659b.f25444b) >= 0 && cut.mo18573a(this.f25659b.f25445c) < 0) {
                        if (cut.equals(this.f25659b.f25444b)) {
                            Range range = (Range) Maps.m18023e(this.f25660c.floorEntry(cut));
                            if (range != null && range.f25445c.mo18573a((Cut) this.f25659b.f25444b) > 0) {
                                return range.m17819b(this.f25659b);
                            }
                        } else {
                            Range range2 = (Range) this.f25660c.get(cut);
                            if (range2 != null) {
                                return range2.m17819b(this.f25659b);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractNavigableMap
        /* renamed from: b */
        public Iterator<Map.Entry<Cut<C>, Range<C>>> mo17530b() {
            if (this.f25659b.m17811e()) {
                return Iterators.m18289a();
            }
            Cut cut = (Cut) Ordering.m17845b().mo17754b(this.f25658a.f25445c, Cut.m18577b(this.f25659b.f25445c));
            final Iterator it = this.f25660c.headMap(cut.mo18571e(), cut.mo18561g() == BoundType.CLOSED).descendingMap().values().iterator();
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.2
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Map.Entry<Cut<C>, Range<C>> mo17275a() {
                    if (!it.hasNext()) {
                        return (Map.Entry) m18746c();
                    }
                    Range range = (Range) it.next();
                    if (SubRangeSetRangesByLowerBound.this.f25659b.f25444b.mo18573a((Cut) range.f25445c) >= 0) {
                        return (Map.Entry) m18746c();
                    }
                    Range b = range.m17819b(SubRangeSetRangesByLowerBound.this.f25659b);
                    if (SubRangeSetRangesByLowerBound.this.f25658a.m17812d(b.f25444b)) {
                        return Maps.m18065a(b.f25444b, b);
                    }
                    return (Map.Entry) m18746c();
                }
            };
        }

        /* renamed from: a */
        public NavigableMap<Cut<C>, Range<C>> subMap(Cut<C> cut, boolean z, Cut<C> cut2, boolean z2) {
            return m17532a(Range.m17823a(cut, BoundType.m18688a(z), cut2, BoundType.m18688a(z2)));
        }

        /* renamed from: a */
        public NavigableMap<Cut<C>, Range<C>> headMap(Cut<C> cut, boolean z) {
            return m17532a(Range.m17817b(cut, BoundType.m18688a(z)));
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* renamed from: a */
        public Iterator<Map.Entry<Cut<C>, Range<C>>> mo17535a() {
            final Iterator<Range<C>> it;
            if (this.f25659b.m17811e()) {
                return Iterators.m18289a();
            }
            if (this.f25658a.f25445c.mo18563c((Cut<Cut<C>>) this.f25659b.f25444b)) {
                return Iterators.m18289a();
            }
            boolean z = false;
            if (this.f25658a.f25444b.mo18563c((Cut<Cut<C>>) this.f25659b.f25444b)) {
                it = this.f25661d.tailMap(this.f25659b.f25444b, false).values().iterator();
            } else {
                NavigableMap<Cut<C>, Range<C>> navigableMap = this.f25660c;
                Cut<C> e = this.f25658a.f25444b.mo18571e();
                if (this.f25658a.m17807g() == BoundType.CLOSED) {
                    z = true;
                }
                it = navigableMap.tailMap(e, z).values().iterator();
            }
            final Cut cut = (Cut) Ordering.m17845b().mo17754b(this.f25658a.f25445c, Cut.m18577b(this.f25659b.f25445c));
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.1
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Map.Entry<Cut<C>, Range<C>> mo17275a() {
                    if (!it.hasNext()) {
                        return (Map.Entry) m18746c();
                    }
                    Range range = (Range) it.next();
                    if (cut.mo18563c((Cut) range.f25444b)) {
                        return (Map.Entry) m18746c();
                    }
                    Range b = range.m17819b(SubRangeSetRangesByLowerBound.this.f25659b);
                    return Maps.m18065a(b.f25444b, b);
                }
            };
        }
    }

    @Override // com.google.common.collect.RangeSet
    /* renamed from: b */
    public Set<Range<C>> mo17547b() {
        Set<Range<C>> set = this.f25642b;
        if (set != null) {
            return set;
        }
        AsRanges asRanges = new AsRanges(this.f25641a.values());
        this.f25642b = asRanges;
        return asRanges;
    }

    @Override // com.google.common.collect.AbstractRangeSet
    /* renamed from: b */
    public Range<C> mo17536b(C c) {
        Preconditions.m19035a(c);
        Map.Entry<Cut<C>, Range<C>> floorEntry = this.f25641a.floorEntry(Cut.m18577b(c));
        if (floorEntry == null || !floorEntry.getValue().m17812d(c)) {
            return null;
        }
        return floorEntry.getValue();
    }
}
