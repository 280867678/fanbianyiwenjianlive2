package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public final class TreeRangeMap<K extends Comparable, V> implements RangeMap<K, V> {

    /* renamed from: a */
    public static final RangeMap f25633a = new RangeMap() { // from class: com.google.common.collect.TreeRangeMap.1
        @Override // com.google.common.collect.RangeMap
        /* renamed from: b */
        public Map<Range, Object> mo17552b() {
            return Collections.emptyMap();
        }
    };

    /* renamed from: b */
    public final NavigableMap<Cut<K>, RangeMapEntry<K, V>> f25634b = Maps.m18022f();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class AsMapOfRanges extends Maps.IteratorBasedAbstractMap<Range<K>, V> {

        /* renamed from: a */
        public final Iterable<Map.Entry<Range<K>, V>> f25635a;

        public AsMapOfRanges(Iterable<RangeMapEntry<K, V>> iterable) {
            this.f25635a = iterable;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* renamed from: a */
        public Iterator<Map.Entry<Range<K>, V>> mo17535a() {
            return this.f25635a.iterator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            if (!(obj instanceof Range)) {
                return null;
            }
            Range range = (Range) obj;
            RangeMapEntry rangeMapEntry = (RangeMapEntry) TreeRangeMap.this.f25634b.get(range.f25444b);
            if (rangeMapEntry == null || !rangeMapEntry.getKey().equals(range)) {
                return null;
            }
            return (V) rangeMapEntry.getValue();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return TreeRangeMap.this.f25634b.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class RangeMapEntry<K extends Comparable, V> extends AbstractMapEntry<Range<K>, V> {

        /* renamed from: a */
        public final Range<K> f25636a;

        /* renamed from: b */
        public final V f25637b;

        public RangeMapEntry(Cut<K> cut, Cut<K> cut2, V v) {
            this(Range.m17828a((Cut) cut, (Cut) cut2), v);
        }

        /* renamed from: b */
        public Cut<K> m17556b() {
            return this.f25636a.f25444b;
        }

        /* renamed from: c */
        public Cut<K> m17555c() {
            return this.f25636a.f25445c;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V getValue() {
            return this.f25637b;
        }

        public RangeMapEntry(Range<K> range, V v) {
            this.f25636a = range;
            this.f25637b = v;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Range<K> getKey() {
            return this.f25636a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SubRangeMap implements RangeMap<K, V> {

        /* renamed from: a */
        public final Range<K> f25638a;
        public final /* synthetic */ TreeRangeMap this$0;

        /* renamed from: com.google.common.collect.TreeRangeMap$SubRangeMap$1 */
        /* loaded from: classes2.dex */
        public class C37301 extends TreeRangeMap<K, V>.SubRangeMap.SubRangeMapAsMap {
            public final /* synthetic */ SubRangeMap this$1;

            @Override // com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap
            /* renamed from: a */
            public Iterator<Map.Entry<Range<K>, V>> mo17551a() {
                if (this.this$1.f25638a.m17811e()) {
                    return Iterators.m18289a();
                }
                final Iterator<V> it = this.this$1.this$0.f25634b.headMap(this.this$1.f25638a.f25445c, false).descendingMap().values().iterator();
                return new AbstractIterator<Map.Entry<Range<K>, V>>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.1.1
                    @Override // com.google.common.collect.AbstractIterator
                    /* renamed from: a */
                    public Map.Entry<Range<K>, V> mo17275a() {
                        if (!it.hasNext()) {
                            return (Map.Entry) m18746c();
                        }
                        RangeMapEntry rangeMapEntry = (RangeMapEntry) it.next();
                        if (rangeMapEntry.m17555c().mo18573a((Cut<K>) C37301.this.this$1.f25638a.f25444b) <= 0) {
                            return (Map.Entry) m18746c();
                        }
                        return Maps.m18065a(rangeMapEntry.getKey().m17819b(C37301.this.this$1.f25638a), rangeMapEntry.getValue());
                    }
                };
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class SubRangeMapAsMap extends AbstractMap<Range<K>, V> {
            public SubRangeMapAsMap() {
            }

            @Override // java.util.AbstractMap, java.util.Map
            public void clear() {
                SubRangeMap.this.m17554a();
            }

            @Override // java.util.AbstractMap, java.util.Map
            public boolean containsKey(Object obj) {
                return get(obj) != null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set<Map.Entry<Range<K>, V>> entrySet() {
                return new Maps.EntrySet<Range<K>, V>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.2
                    @Override // com.google.common.collect.Maps.EntrySet
                    /* renamed from: a */
                    public Map<Range<K>, V> mo17548a() {
                        return SubRangeMapAsMap.this;
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean isEmpty() {
                        return !iterator().hasNext();
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                    public Iterator<Map.Entry<Range<K>, V>> iterator() {
                        return SubRangeMapAsMap.this.mo17551a();
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean retainAll(Collection<?> collection) {
                        return SubRangeMapAsMap.this.m17550a(Predicates.m19011a(Predicates.m19005a((Collection) collection)));
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public int size() {
                        return Iterators.m18253h(iterator());
                    }
                };
            }

            @Override // java.util.AbstractMap, java.util.Map
            public V get(Object obj) {
                RangeMapEntry rangeMapEntry;
                try {
                    if (obj instanceof Range) {
                        Range range = (Range) obj;
                        if (SubRangeMap.this.f25638a.m17826a(range) && !range.m17811e()) {
                            if (range.f25444b.mo18573a((Cut) SubRangeMap.this.f25638a.f25444b) == 0) {
                                Map.Entry floorEntry = SubRangeMap.this.this$0.f25634b.floorEntry(range.f25444b);
                                rangeMapEntry = floorEntry != null ? (RangeMapEntry) floorEntry.getValue() : null;
                            } else {
                                rangeMapEntry = (RangeMapEntry) SubRangeMap.this.this$0.f25634b.get(range.f25444b);
                            }
                            if (rangeMapEntry != null && rangeMapEntry.getKey().m17815c(SubRangeMap.this.f25638a) && rangeMapEntry.getKey().m17819b(SubRangeMap.this.f25638a).equals(range)) {
                                return (V) rangeMapEntry.getValue();
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set<Range<K>> keySet() {
                return new Maps.KeySet<Range<K>, V>(this) { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.1
                    @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean remove(Object obj) {
                        return SubRangeMapAsMap.this.remove(obj) != null;
                    }

                    @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean retainAll(Collection<?> collection) {
                        return SubRangeMapAsMap.this.m17550a(Predicates.m19010a(Predicates.m19011a(Predicates.m19005a((Collection) collection)), Maps.m18074a()));
                    }
                };
            }

            @Override // java.util.AbstractMap, java.util.Map
            public V remove(Object obj) {
                V v = (V) get(obj);
                if (v == null) {
                    return null;
                }
                SubRangeMap.this.this$0.m17558a((Range) obj);
                return v;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Collection<V> values() {
                return new Maps.Values<Range<K>, V>(this) { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.4
                    @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                    public boolean removeAll(Collection<?> collection) {
                        return SubRangeMapAsMap.this.m17550a(Predicates.m19010a(Predicates.m19005a((Collection) collection), Maps.m18021g()));
                    }

                    @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                    public boolean retainAll(Collection<?> collection) {
                        return SubRangeMapAsMap.this.m17550a(Predicates.m19010a(Predicates.m19011a(Predicates.m19005a((Collection) collection)), Maps.m18021g()));
                    }
                };
            }

            /* renamed from: a */
            public final boolean m17550a(Predicate<? super Map.Entry<Range<K>, V>> predicate) {
                ArrayList<Range<K>> a = Lists.m18202a();
                for (Map.Entry<Range<K>, V> entry : entrySet()) {
                    if (predicate.apply(entry)) {
                        a.add(entry.getKey());
                    }
                }
                for (Range<K> range : a) {
                    SubRangeMap.this.this$0.m17558a(range);
                }
                return !a.isEmpty();
            }

            /* renamed from: a */
            public Iterator<Map.Entry<Range<K>, V>> mo17551a() {
                if (SubRangeMap.this.f25638a.m17811e()) {
                    return Iterators.m18289a();
                }
                final Iterator<V> it = SubRangeMap.this.this$0.f25634b.tailMap((Cut) MoreObjects.m19061a(SubRangeMap.this.this$0.f25634b.floorKey(SubRangeMap.this.f25638a.f25444b), SubRangeMap.this.f25638a.f25444b), true).values().iterator();
                return new AbstractIterator<Map.Entry<Range<K>, V>>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.3
                    @Override // com.google.common.collect.AbstractIterator
                    /* renamed from: a */
                    public Map.Entry<Range<K>, V> mo17275a() {
                        while (it.hasNext()) {
                            RangeMapEntry rangeMapEntry = (RangeMapEntry) it.next();
                            if (rangeMapEntry.m17556b().mo18573a((Cut<K>) SubRangeMap.this.f25638a.f25445c) >= 0) {
                                return (Map.Entry) m18746c();
                            }
                            if (rangeMapEntry.m17555c().mo18573a((Cut<K>) SubRangeMap.this.f25638a.f25444b) > 0) {
                                return Maps.m18065a(rangeMapEntry.getKey().m17819b(SubRangeMap.this.f25638a), rangeMapEntry.getValue());
                            }
                        }
                        return (Map.Entry) m18746c();
                    }
                };
            }
        }

        @Override // com.google.common.collect.RangeMap
        /* renamed from: b */
        public Map<Range<K>, V> mo17552b() {
            return new SubRangeMapAsMap();
        }

        public boolean equals(Object obj) {
            if (obj instanceof RangeMap) {
                return mo17552b().equals(((RangeMap) obj).mo17552b());
            }
            return false;
        }

        public int hashCode() {
            return mo17552b().hashCode();
        }

        public String toString() {
            return mo17552b().toString();
        }

        /* renamed from: a */
        public void m17554a() {
            this.this$0.m17558a(this.f25638a);
        }
    }

    @Override // com.google.common.collect.RangeMap
    /* renamed from: b */
    public Map<Range<K>, V> mo17552b() {
        return new AsMapOfRanges(this.f25634b.values());
    }

    public boolean equals(Object obj) {
        if (obj instanceof RangeMap) {
            return mo17552b().equals(((RangeMap) obj).mo17552b());
        }
        return false;
    }

    public int hashCode() {
        return mo17552b().hashCode();
    }

    public String toString() {
        return this.f25634b.values().toString();
    }

    /* renamed from: a */
    public final void m17559a(Cut<K> cut, Cut<K> cut2, V v) {
        this.f25634b.put(cut, new RangeMapEntry(cut, cut2, v));
    }

    /* renamed from: a */
    public void m17558a(Range<K> range) {
        if (!range.m17811e()) {
            Map.Entry<Cut<K>, RangeMapEntry<K, V>> lowerEntry = this.f25634b.lowerEntry(range.f25444b);
            if (lowerEntry != null) {
                RangeMapEntry<K, V> value = lowerEntry.getValue();
                if (value.m17555c().mo18573a(range.f25444b) > 0) {
                    if (value.m17555c().mo18573a(range.f25445c) > 0) {
                        m17559a(range.f25445c, value.m17555c(), lowerEntry.getValue().getValue());
                    }
                    m17559a(value.m17556b(), range.f25444b, lowerEntry.getValue().getValue());
                }
            }
            Map.Entry<Cut<K>, RangeMapEntry<K, V>> lowerEntry2 = this.f25634b.lowerEntry(range.f25445c);
            if (lowerEntry2 != null) {
                RangeMapEntry<K, V> value2 = lowerEntry2.getValue();
                if (value2.m17555c().mo18573a(range.f25445c) > 0) {
                    m17559a(range.f25445c, value2.m17555c(), lowerEntry2.getValue().getValue());
                }
            }
            this.f25634b.subMap(range.f25444b, range.f25445c).clear();
        }
    }
}
