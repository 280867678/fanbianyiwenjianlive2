package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Converter;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.MapDifference;
import com.google.common.collect.Sets;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes2.dex */
public final class Maps {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class AbstractFilteredMap<K, V> extends ViewCachingAbstractMap<K, V> {

        /* renamed from: d */
        public final Map<K, V> f25296d;

        /* renamed from: e */
        public final Predicate<? super Map.Entry<K, V>> f25297e;

        public AbstractFilteredMap(Map<K, V> map, Predicate<? super Map.Entry<K, V>> predicate) {
            this.f25296d = map;
            this.f25297e = predicate;
        }

        /* renamed from: a */
        public boolean m18016a(Object obj, V v) {
            return this.f25297e.apply(Maps.m18065a(obj, v));
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: c */
        public Collection<V> mo17690c() {
            return new FilteredMapValues(this, this.f25296d, this.f25297e);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f25296d.containsKey(obj) && m18016a(obj, this.f25296d.get(obj));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            V v = this.f25296d.get(obj);
            if (v == null || !m18016a(obj, v)) {
                return null;
            }
            return v;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return entrySet().isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k, V v) {
            Preconditions.m19032a(m18016a(k, v));
            return this.f25296d.put(k, v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                Preconditions.m19032a(m18016a(entry.getKey(), entry.getValue()));
            }
            this.f25296d.putAll(map);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            if (containsKey(obj)) {
                return this.f25296d.remove(obj);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class AsMapView<K, V> extends ViewCachingAbstractMap<K, V> {

        /* renamed from: d */
        public final Set<K> f25298d;

        /* renamed from: e */
        public final Function<? super K, V> f25299e;

        public AsMapView(Set<K> set, Function<? super K, V> function) {
            Preconditions.m19035a(set);
            this.f25298d = set;
            Preconditions.m19035a(function);
            this.f25299e = function;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: a */
        public Set<Map.Entry<K, V>> mo17688a() {
            return new EntrySet<K, V>() { // from class: com.google.common.collect.Maps.AsMapView.1EntrySetImpl
                @Override // com.google.common.collect.Maps.EntrySet
                /* renamed from: a */
                public Map<K, V> mo17548a() {
                    return AsMapView.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<Map.Entry<K, V>> iterator() {
                    return Maps.m18034b((Set) AsMapView.this.mo18000d(), (Function) AsMapView.this.f25299e);
                }
            };
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: b */
        public Set<K> mo17691b() {
            return Maps.m18035b(mo18000d());
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: c */
        public Collection<V> mo17690c() {
            return Collections2.m18676a((Collection) this.f25298d, (Function) this.f25299e);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            mo18000d().clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return mo18000d().contains(obj);
        }

        /* renamed from: d */
        public Set<K> mo18000d() {
            return this.f25298d;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            if (Collections2.m18674a(mo18000d(), obj)) {
                return this.f25299e.apply(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            if (mo18000d().remove(obj)) {
                return this.f25299e.apply(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return mo18000d().size();
        }
    }

    /* loaded from: classes2.dex */
    private static final class BiMapConverter<A, B> extends Converter<A, B> implements Serializable {

        /* renamed from: b */
        public final BiMap<A, B> f25300b;

        /* renamed from: a */
        public static <X, Y> Y m18015a(BiMap<X, Y> biMap, X x) {
            Y y = biMap.get(x);
            Preconditions.m19026a(y != null, "No non-null mapping present for input: %s", x);
            return y;
        }

        @Override // com.google.common.base.Converter
        /* renamed from: d */
        public A mo17090d(B b) {
            return (A) m18015a(this.f25300b.mo17668h(), b);
        }

        @Override // com.google.common.base.Converter
        /* renamed from: e */
        public B mo17089e(A a) {
            return (B) m18015a(this.f25300b, a);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof BiMapConverter) {
                return this.f25300b.equals(((BiMapConverter) obj).f25300b);
            }
            return false;
        }

        public int hashCode() {
            return this.f25300b.hashCode();
        }

        public String toString() {
            return "Maps.asConverter(" + this.f25300b + ")";
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    static abstract class DescendingMap<K, V> extends ForwardingMap<K, V> implements NavigableMap<K, V> {

        /* renamed from: a */
        public transient Comparator<? super K> f25301a;

        /* renamed from: b */
        public transient Set<Map.Entry<K, V>> f25302b;

        /* renamed from: c */
        public transient NavigableSet<K> f25303c;

        /* renamed from: a */
        public static <T> Ordering<T> m18014a(Comparator<T> comparator) {
            return Ordering.m17846a(comparator).mo17753f();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> ceilingEntry(K k) {
            return mo18011u().floorEntry(k);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            return mo18011u().floorKey(k);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            Comparator<? super K> comparator = this.f25301a;
            if (comparator != null) {
                return comparator;
            }
            Comparator<? super K> comparator2 = mo18011u().comparator();
            if (comparator2 == null) {
                comparator2 = Ordering.m17845b();
            }
            Ordering a = m18014a(comparator2);
            this.f25301a = a;
            return a;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return mo18011u().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return mo18011u();
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f25302b;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> s = m18013s();
            this.f25302b = s;
            return s;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> firstEntry() {
            return mo18011u().lastEntry();
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo18011u().lastKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> floorEntry(K k) {
            return mo18011u().ceilingEntry(k);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            return mo18011u().ceilingKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K k, boolean z) {
            return mo18011u().tailMap(k, z).descendingMap();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> higherEntry(K k) {
            return mo18011u().lowerEntry(k);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            return mo18011u().lowerKey(k);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lastEntry() {
            return mo18011u().firstEntry();
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo18011u().firstKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lowerEntry(K k) {
            return mo18011u().higherEntry(k);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            return mo18011u().higherKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            NavigableSet<K> navigableSet = this.f25303c;
            if (navigableSet != null) {
                return navigableSet;
            }
            NavigableKeySet navigableKeySet = new NavigableKeySet(this);
            this.f25303c = navigableKeySet;
            return navigableKeySet;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> pollFirstEntry() {
            return mo18011u().pollLastEntry();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> pollLastEntry() {
            return mo18011u().pollFirstEntry();
        }

        /* renamed from: s */
        public Set<Map.Entry<K, V>> m18013s() {
            return new EntrySet<K, V>() { // from class: com.google.common.collect.Maps.DescendingMap.1EntrySetImpl
                @Override // com.google.common.collect.Maps.EntrySet
                /* renamed from: a */
                public Map<K, V> mo17548a() {
                    return DescendingMap.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<Map.Entry<K, V>> iterator() {
                    return DescendingMap.this.mo18012t();
                }
            };
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K k, boolean z, K k2, boolean z2) {
            return mo18011u().subMap(k2, z2, k, z).descendingMap();
        }

        /* renamed from: t */
        public abstract Iterator<Map.Entry<K, V>> mo18012t();

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K k, boolean z) {
            return mo18011u().headMap(k, z).descendingMap();
        }

        @Override // com.google.common.collect.ForwardingObject
        public String toString() {
            return m18489r();
        }

        /* renamed from: u */
        public abstract NavigableMap<K, V> mo18011u();

        @Override // com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
        public Collection<V> values() {
            return new Values(this);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> headMap(K k) {
            return headMap(k, false);
        }

        @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public final Map<K, V> mo16793q() {
            return mo18011u();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> subMap(K k, K k2) {
            return subMap(k, true, k2, false);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> tailMap(K k) {
            return tailMap(k, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum EntryFunction implements Function<Map.Entry<?, ?>, Object> {
        KEY { // from class: com.google.common.collect.Maps.EntryFunction.1
            /* renamed from: a */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        },
        VALUE { // from class: com.google.common.collect.Maps.EntryFunction.2
            /* renamed from: a */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }
    }

    /* loaded from: classes2.dex */
    static abstract class EntrySet<K, V> extends Sets.ImprovedAbstractSet<Map.Entry<K, V>> {
        /* renamed from: a */
        public abstract Map<K, V> mo17548a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo17548a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object c = Maps.m18029c(mo17548a(), key);
            if (Objects.m19052a(c, entry.getValue())) {
                return c != null || mo17548a().containsKey(key);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo17548a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj)) {
                return mo17548a().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                Preconditions.m19035a(collection);
                return super.removeAll(collection);
            } catch (UnsupportedOperationException unused) {
                return Sets.m17742a((Set<?>) this, collection.iterator());
            }
        }

        @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                Preconditions.m19035a(collection);
                return super.retainAll(collection);
            } catch (UnsupportedOperationException unused) {
                HashSet a = Sets.m17750a(collection.size());
                for (Object obj : collection) {
                    if (contains(obj)) {
                        a.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo17548a().keySet().retainAll(a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo17548a().size();
        }
    }

    /* loaded from: classes2.dex */
    public interface EntryTransformer<K, V1, V2> {
        /* renamed from: a */
        V2 mo17924a(K k, V1 v1);
    }

    /* loaded from: classes2.dex */
    static final class FilteredEntryBiMap<K, V> extends FilteredEntryMap<K, V> implements BiMap<K, V> {

        /* renamed from: g */
        public final BiMap<V, K> f25307g;

        /* renamed from: com.google.common.collect.Maps$FilteredEntryBiMap$1 */
        /* loaded from: classes2.dex */
        public final class C36351 implements Predicate<Map.Entry<V, K>> {

            /* renamed from: a */
            public final /* synthetic */ Predicate f25308a;

            /* renamed from: a */
            public boolean apply(Map.Entry<V, K> entry) {
                return this.f25308a.apply(Maps.m18065a(entry.getValue(), entry.getKey()));
            }
        }

        @Override // com.google.common.collect.BiMap
        /* renamed from: h */
        public BiMap<V, K> mo17668h() {
            return this.f25307g;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
        public Set<V> values() {
            return this.f25307g.keySet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class FilteredEntryMap<K, V> extends AbstractFilteredMap<K, V> {

        /* renamed from: f */
        public final Set<Map.Entry<K, V>> f25309f;

        /* loaded from: classes2.dex */
        class KeySet extends KeySet<K, V> {
            public KeySet() {
                super(FilteredEntryMap.this);
            }

            @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!FilteredEntryMap.this.containsKey(obj)) {
                    return false;
                }
                FilteredEntryMap.this.f25296d.remove(obj);
                return true;
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                FilteredEntryMap filteredEntryMap = FilteredEntryMap.this;
                return FilteredEntryMap.m18007a(filteredEntryMap.f25296d, filteredEntryMap.f25297e, collection);
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                FilteredEntryMap filteredEntryMap = FilteredEntryMap.this;
                return FilteredEntryMap.m18006b(filteredEntryMap.f25296d, filteredEntryMap.f25297e, collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return Lists.m18198a(iterator()).toArray();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public <T> T[] toArray(T[] tArr) {
                return (T[]) Lists.m18198a(iterator()).toArray(tArr);
            }
        }

        public FilteredEntryMap(Map<K, V> map, Predicate<? super Map.Entry<K, V>> predicate) {
            super(map, predicate);
            this.f25309f = Sets.m17745a((Set) map.entrySet(), (Predicate) this.f25297e);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: a */
        public Set<Map.Entry<K, V>> mo17688a() {
            return new EntrySet();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: b */
        public Set<K> mo17691b() {
            return new KeySet();
        }

        /* loaded from: classes2.dex */
        private class EntrySet extends ForwardingSet<Map.Entry<K, V>> {
            public EntrySet() {
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new TransformedIterator<Map.Entry<K, V>, Map.Entry<K, V>>(FilteredEntryMap.this.f25309f.iterator()) { // from class: com.google.common.collect.Maps.FilteredEntryMap.EntrySet.1
                    @Override // com.google.common.collect.TransformedIterator
                    /* renamed from: a */
                    public /* bridge */ /* synthetic */ Object mo17646a(Object obj) {
                        return m18005a((Map.Entry) ((Map.Entry) obj));
                    }

                    /* renamed from: a */
                    public Map.Entry<K, V> m18005a(final Map.Entry<K, V> entry) {
                        return new ForwardingMapEntry<K, V>() { // from class: com.google.common.collect.Maps.FilteredEntryMap.EntrySet.1.1
                            @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
                            public V setValue(V v) {
                                Preconditions.m19032a(FilteredEntryMap.this.m18016a(getKey(), v));
                                return (V) super.setValue(v);
                            }

                            @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
                            /* renamed from: q */
                            public Map.Entry<K, V> mo16793q() {
                                return entry;
                            }
                        };
                    }
                };
            }

            @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
            /* renamed from: q */
            public Set<Map.Entry<K, V>> mo16793q() {
                return FilteredEntryMap.this.f25309f;
            }
        }

        /* renamed from: a */
        public static <K, V> boolean m18007a(Map<K, V> map, Predicate<? super Map.Entry<K, V>> predicate, Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (predicate.apply(next) && collection.contains(next.getKey())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        /* renamed from: b */
        public static <K, V> boolean m18006b(Map<K, V> map, Predicate<? super Map.Entry<K, V>> predicate, Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (predicate.apply(next) && !collection.contains(next.getKey())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GwtIncompatible
    /* loaded from: classes2.dex */
    public static class FilteredEntryNavigableMap<K, V> extends AbstractNavigableMap<K, V> {

        /* renamed from: a */
        public final NavigableMap<K, V> f25311a;

        /* renamed from: b */
        public final Predicate<? super Map.Entry<K, V>> f25312b;

        /* renamed from: c */
        public final Map<K, V> f25313c;

        public FilteredEntryNavigableMap(NavigableMap<K, V> navigableMap, Predicate<? super Map.Entry<K, V>> predicate) {
            Preconditions.m19035a(navigableMap);
            this.f25311a = navigableMap;
            this.f25312b = predicate;
            this.f25313c = new FilteredEntryMap(navigableMap, predicate);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f25313c.clear();
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return this.f25311a.comparator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f25313c.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return Maps.m18054a((NavigableMap) this.f25311a.descendingMap(), (Predicate) this.f25312b);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<Map.Entry<K, V>> entrySet() {
            return this.f25313c.entrySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            return this.f25313c.get(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K k, boolean z) {
            return Maps.m18054a((NavigableMap) this.f25311a.headMap(k, z), (Predicate) this.f25312b);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return !Iterables.m18308a((Iterable) this.f25311a.entrySet(), (Predicate) this.f25312b);
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return new NavigableKeySet<K, V>(this) { // from class: com.google.common.collect.Maps.FilteredEntryNavigableMap.1
                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(Collection<?> collection) {
                    return FilteredEntryMap.m18007a(FilteredEntryNavigableMap.this.f25311a, FilteredEntryNavigableMap.this.f25312b, collection);
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection<?> collection) {
                    return FilteredEntryMap.m18006b(FilteredEntryNavigableMap.this.f25311a, FilteredEntryNavigableMap.this.f25312b, collection);
                }
            };
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public Map.Entry<K, V> pollFirstEntry() {
            return (Map.Entry) Iterables.m18293c(this.f25311a.entrySet(), this.f25312b);
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public Map.Entry<K, V> pollLastEntry() {
            return (Map.Entry) Iterables.m18293c(this.f25311a.descendingMap().entrySet(), this.f25312b);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k, V v) {
            return this.f25313c.put(k, v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            this.f25313c.putAll(map);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            return this.f25313c.remove(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f25313c.size();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K k, boolean z, K k2, boolean z2) {
            return Maps.m18054a((NavigableMap) this.f25311a.subMap(k, z, k2, z2), (Predicate) this.f25312b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K k, boolean z) {
            return Maps.m18054a((NavigableMap) this.f25311a.tailMap(k, z), (Predicate) this.f25312b);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Collection<V> values() {
            return new FilteredMapValues(this, this.f25311a, this.f25312b);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* renamed from: a */
        public Iterator<Map.Entry<K, V>> mo17535a() {
            return Iterators.m18270b((Iterator) this.f25311a.entrySet().iterator(), (Predicate) this.f25312b);
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        /* renamed from: b */
        public Iterator<Map.Entry<K, V>> mo17530b() {
            return Iterators.m18270b((Iterator) this.f25311a.descendingMap().entrySet().iterator(), (Predicate) this.f25312b);
        }
    }

    /* loaded from: classes2.dex */
    private static class FilteredEntrySortedMap<K, V> extends FilteredEntryMap<K, V> implements SortedMap<K, V> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class SortedKeySet extends FilteredEntryMap<K, V>.KeySet implements SortedSet<K> {
            public SortedKeySet() {
                super();
            }

            @Override // java.util.SortedSet
            public Comparator<? super K> comparator() {
                return FilteredEntrySortedMap.this.m18002d().comparator();
            }

            @Override // java.util.SortedSet
            public K first() {
                return (K) FilteredEntrySortedMap.this.firstKey();
            }

            @Override // java.util.SortedSet
            public SortedSet<K> headSet(K k) {
                return (SortedSet) FilteredEntrySortedMap.this.headMap(k).keySet();
            }

            @Override // java.util.SortedSet
            public K last() {
                return (K) FilteredEntrySortedMap.this.lastKey();
            }

            @Override // java.util.SortedSet
            public SortedSet<K> subSet(K k, K k2) {
                return (SortedSet) FilteredEntrySortedMap.this.subMap(k, k2).keySet();
            }

            @Override // java.util.SortedSet
            public SortedSet<K> tailSet(K k) {
                return (SortedSet) FilteredEntrySortedMap.this.tailMap(k).keySet();
            }
        }

        public FilteredEntrySortedMap(SortedMap<K, V> sortedMap, Predicate<? super Map.Entry<K, V>> predicate) {
            super(sortedMap, predicate);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return m18002d().comparator();
        }

        /* renamed from: d */
        public SortedMap<K, V> m18002d() {
            return (SortedMap) this.f25296d;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return keySet().iterator().next();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> headMap(K k) {
            return new FilteredEntrySortedMap(m18002d().headMap(k), this.f25297e);
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            SortedMap<K, V> d = m18002d();
            while (true) {
                K lastKey = d.lastKey();
                if (m18016a(lastKey, this.f25296d.get(lastKey))) {
                    return lastKey;
                }
                d = m18002d().headMap(lastKey);
            }
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> subMap(K k, K k2) {
            return new FilteredEntrySortedMap(m18002d().subMap(k, k2), this.f25297e);
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> tailMap(K k) {
            return new FilteredEntrySortedMap(m18002d().tailMap(k), this.f25297e);
        }

        @Override // com.google.common.collect.Maps.FilteredEntryMap, com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: b */
        public SortedSet<K> mo17691b() {
            return new SortedKeySet();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public SortedSet<K> keySet() {
            return (SortedSet) super.keySet();
        }
    }

    /* loaded from: classes2.dex */
    private static class FilteredKeyMap<K, V> extends AbstractFilteredMap<K, V> {

        /* renamed from: f */
        public final Predicate<? super K> f25314f;

        public FilteredKeyMap(Map<K, V> map, Predicate<? super K> predicate, Predicate<? super Map.Entry<K, V>> predicate2) {
            super(map, predicate2);
            this.f25314f = predicate;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: a */
        public Set<Map.Entry<K, V>> mo17688a() {
            return Sets.m17745a((Set) this.f25296d.entrySet(), (Predicate) this.f25297e);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: b */
        public Set<K> mo17691b() {
            return Sets.m17745a(this.f25296d.keySet(), this.f25314f);
        }

        @Override // com.google.common.collect.Maps.AbstractFilteredMap, java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f25296d.containsKey(obj) && this.f25314f.apply(obj);
        }
    }

    /* loaded from: classes2.dex */
    private static final class FilteredMapValues<K, V> extends Values<K, V> {

        /* renamed from: b */
        public final Map<K, V> f25315b;

        /* renamed from: c */
        public final Predicate<? super Map.Entry<K, V>> f25316c;

        public FilteredMapValues(Map<K, V> map, Map<K, V> map2, Predicate<? super Map.Entry<K, V>> predicate) {
            super(map);
            this.f25315b = map2;
            this.f25316c = predicate;
        }

        @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            Iterator<Map.Entry<K, V>> it = this.f25315b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.f25316c.apply(next) && Objects.m19052a(next.getValue(), obj)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = this.f25315b.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.f25316c.apply(next) && collection.contains(next.getValue())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = this.f25315b.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.f25316c.apply(next) && !collection.contains(next.getValue())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return Lists.m18198a(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) Lists.m18198a(iterator()).toArray(tArr);
        }
    }

    /* loaded from: classes2.dex */
    static abstract class IteratorBasedAbstractMap<K, V> extends AbstractMap<K, V> {
        /* renamed from: a */
        public abstract Iterator<Map.Entry<K, V>> mo17535a();

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            Iterators.m18272b(mo17535a());
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<Map.Entry<K, V>> entrySet() {
            return new EntrySet<K, V>() { // from class: com.google.common.collect.Maps.IteratorBasedAbstractMap.1
                @Override // com.google.common.collect.Maps.EntrySet
                /* renamed from: a */
                public Map<K, V> mo17548a() {
                    return IteratorBasedAbstractMap.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<Map.Entry<K, V>> iterator() {
                    return IteratorBasedAbstractMap.this.mo17535a();
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class KeySet<K, V> extends Sets.ImprovedAbstractSet<K> {

        /* renamed from: a */
        public final Map<K, V> f25317a;

        public KeySet(Map<K, V> map) {
            Preconditions.m19035a(map);
            this.f25317a = map;
        }

        /* renamed from: a */
        public Map<K, V> mo17999a() {
            return this.f25317a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo17999a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return mo17999a().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo17999a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return Maps.m18062a(mo17999a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            mo17999a().remove(obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo17999a().size();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class MapDifferenceImpl<K, V> implements MapDifference<K, V> {

        /* renamed from: a */
        public final Map<K, V> f25318a;

        /* renamed from: b */
        public final Map<K, V> f25319b;

        /* renamed from: c */
        public final Map<K, V> f25320c;

        /* renamed from: d */
        public final Map<K, MapDifference.ValueDifference<V>> f25321d;

        @Override // com.google.common.collect.MapDifference
        /* renamed from: a */
        public Map<K, V> mo17998a() {
            return this.f25319b;
        }

        @Override // com.google.common.collect.MapDifference
        /* renamed from: b */
        public Map<K, V> mo17997b() {
            return this.f25318a;
        }

        @Override // com.google.common.collect.MapDifference
        /* renamed from: c */
        public Map<K, MapDifference.ValueDifference<V>> mo17996c() {
            return this.f25321d;
        }

        @Override // com.google.common.collect.MapDifference
        /* renamed from: d */
        public Map<K, V> mo17995d() {
            return this.f25320c;
        }

        /* renamed from: e */
        public boolean m18001e() {
            return this.f25318a.isEmpty() && this.f25319b.isEmpty() && this.f25321d.isEmpty();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MapDifference)) {
                return false;
            }
            MapDifference mapDifference = (MapDifference) obj;
            return mo17997b().equals(mapDifference.mo17997b()) && mo17998a().equals(mapDifference.mo17998a()) && mo17995d().equals(mapDifference.mo17995d()) && mo17996c().equals(mapDifference.mo17996c());
        }

        public int hashCode() {
            return Objects.m19051a(mo17997b(), mo17998a(), mo17995d(), mo17996c());
        }

        public String toString() {
            if (m18001e()) {
                return "equal";
            }
            StringBuilder sb = new StringBuilder("not equal");
            if (!this.f25318a.isEmpty()) {
                sb.append(": only on left=");
                sb.append(this.f25318a);
            }
            if (!this.f25319b.isEmpty()) {
                sb.append(": only on right=");
                sb.append(this.f25319b);
            }
            if (!this.f25321d.isEmpty()) {
                sb.append(": value differences=");
                sb.append(this.f25321d);
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GwtIncompatible
    /* loaded from: classes2.dex */
    public static final class NavigableAsMapView<K, V> extends AbstractNavigableMap<K, V> {

        /* renamed from: a */
        public final NavigableSet<K> f25322a;

        /* renamed from: b */
        public final Function<? super K, V> f25323b;

        public NavigableAsMapView(NavigableSet<K> navigableSet, Function<? super K, V> function) {
            Preconditions.m19035a(navigableSet);
            this.f25322a = navigableSet;
            Preconditions.m19035a(function);
            this.f25323b = function;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* renamed from: a */
        public Iterator<Map.Entry<K, V>> mo17535a() {
            return Maps.m18034b((Set) this.f25322a, (Function) this.f25323b);
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        /* renamed from: b */
        public Iterator<Map.Entry<K, V>> mo17530b() {
            return descendingMap().entrySet().iterator();
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f25322a.clear();
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return this.f25322a.comparator();
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return Maps.m18051a((NavigableSet) this.f25322a.descendingSet(), (Function) this.f25323b);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            if (Collections2.m18674a(this.f25322a, obj)) {
                return this.f25323b.apply(obj);
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K k, boolean z) {
            return Maps.m18051a((NavigableSet) this.f25322a.headSet(k, z), (Function) this.f25323b);
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return Maps.m18036b((NavigableSet) this.f25322a);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f25322a.size();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K k, boolean z, K k2, boolean z2) {
            return Maps.m18051a((NavigableSet) this.f25322a.subSet(k, z, k2, z2), (Function) this.f25323b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K k, boolean z) {
            return Maps.m18051a((NavigableSet) this.f25322a.tailSet(k, z), (Function) this.f25323b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @GwtIncompatible
    /* loaded from: classes2.dex */
    public static class NavigableKeySet<K, V> extends SortedKeySet<K, V> implements NavigableSet<K> {
        public NavigableKeySet(NavigableMap<K, V> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k) {
            return mo17999a().ceilingKey(k);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return mo17999a().descendingKeySet();
        }

        @Override // java.util.NavigableSet
        public K floor(K k) {
            return mo17999a().floorKey(k);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k, boolean z) {
            return mo17999a().headMap(k, z).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public K higher(K k) {
            return mo17999a().higherKey(k);
        }

        @Override // java.util.NavigableSet
        public K lower(K k) {
            return mo17999a().lowerKey(k);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) Maps.m18038b(mo17999a().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) Maps.m18038b(mo17999a().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k, boolean z, K k2, boolean z2) {
            return mo17999a().subMap(k, z, k2, z2).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k, boolean z) {
            return mo17999a().tailMap(k, z).navigableKeySet();
        }

        @Override // com.google.common.collect.Maps.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> headSet(K k) {
            return headSet(k, false);
        }

        @Override // com.google.common.collect.Maps.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> subSet(K k, K k2) {
            return subSet(k, true, k2, false);
        }

        @Override // com.google.common.collect.Maps.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> tailSet(K k) {
            return tailSet(k, true);
        }

        @Override // com.google.common.collect.Maps.SortedKeySet, com.google.common.collect.Maps.KeySet
        /* renamed from: a */
        public NavigableMap<K, V> mo17999a() {
            return (NavigableMap) this.f25317a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SortedAsMapView<K, V> extends AsMapView<K, V> implements SortedMap<K, V> {
        public SortedAsMapView(SortedSet<K> sortedSet, Function<? super K, V> function) {
            super(sortedSet, function);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return mo18000d().comparator();
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo18000d().first();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> headMap(K k) {
            return Maps.m18045a((SortedSet) mo18000d().headSet(k), (Function) this.f25299e);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return Maps.m18033b((SortedSet) mo18000d());
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo18000d().last();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> subMap(K k, K k2) {
            return Maps.m18045a((SortedSet) mo18000d().subSet(k, k2), (Function) this.f25299e);
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> tailMap(K k) {
            return Maps.m18045a((SortedSet) mo18000d().tailSet(k), (Function) this.f25299e);
        }

        @Override // com.google.common.collect.Maps.AsMapView
        /* renamed from: d */
        public SortedSet<K> mo18000d() {
            return (SortedSet) super.mo18000d();
        }
    }

    /* loaded from: classes2.dex */
    static class SortedKeySet<K, V> extends KeySet<K, V> implements SortedSet<K> {
        public SortedKeySet(SortedMap<K, V> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return mo17999a().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return mo17999a().firstKey();
        }

        public SortedSet<K> headSet(K k) {
            return new SortedKeySet(mo17999a().headMap(k));
        }

        @Override // java.util.SortedSet
        public K last() {
            return mo17999a().lastKey();
        }

        public SortedSet<K> subSet(K k, K k2) {
            return new SortedKeySet(mo17999a().subMap(k, k2));
        }

        public SortedSet<K> tailSet(K k) {
            return new SortedKeySet(mo17999a().tailMap(k));
        }

        @Override // com.google.common.collect.Maps.KeySet
        /* renamed from: a */
        public SortedMap<K, V> mo17999a() {
            return (SortedMap) super.mo17999a();
        }
    }

    /* loaded from: classes2.dex */
    static class SortedMapDifferenceImpl<K, V> extends MapDifferenceImpl<K, V> implements SortedMapDifference<K, V> {
        @Override // com.google.common.collect.Maps.MapDifferenceImpl, com.google.common.collect.MapDifference
        /* renamed from: a */
        public SortedMap<K, V> mo17998a() {
            return (SortedMap) super.mo17998a();
        }

        @Override // com.google.common.collect.Maps.MapDifferenceImpl, com.google.common.collect.MapDifference
        /* renamed from: b */
        public SortedMap<K, V> mo17997b() {
            return (SortedMap) super.mo17997b();
        }

        @Override // com.google.common.collect.Maps.MapDifferenceImpl, com.google.common.collect.MapDifference
        /* renamed from: c */
        public SortedMap<K, MapDifference.ValueDifference<V>> mo17996c() {
            return (SortedMap) super.mo17996c();
        }

        @Override // com.google.common.collect.Maps.MapDifferenceImpl, com.google.common.collect.MapDifference
        /* renamed from: d */
        public SortedMap<K, V> mo17995d() {
            return (SortedMap) super.mo17995d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class TransformedEntriesMap<K, V1, V2> extends IteratorBasedAbstractMap<K, V2> {

        /* renamed from: a */
        public final Map<K, V1> f25324a;

        /* renamed from: b */
        public final EntryTransformer<? super K, ? super V1, V2> f25325b;

        public TransformedEntriesMap(Map<K, V1> map, EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
            Preconditions.m19035a(map);
            this.f25324a = map;
            Preconditions.m19035a(entryTransformer);
            this.f25325b = entryTransformer;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* renamed from: a */
        public Iterator<Map.Entry<K, V2>> mo17535a() {
            return Iterators.m18281a((Iterator) this.f25324a.entrySet().iterator(), Maps.m18069a(this.f25325b));
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f25324a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f25324a.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V2 get(Object obj) {
            V1 v1 = this.f25324a.get(obj);
            if (v1 != null || this.f25324a.containsKey(obj)) {
                return this.f25325b.mo17924a(obj, v1);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.f25324a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V2 remove(Object obj) {
            if (this.f25324a.containsKey(obj)) {
                return this.f25325b.mo17924a(obj, (V1) this.f25324a.remove(obj));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f25324a.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V2> values() {
            return new Values(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GwtIncompatible
    /* loaded from: classes2.dex */
    public static class TransformedEntriesNavigableMap<K, V1, V2> extends TransformedEntriesSortedMap<K, V1, V2> implements NavigableMap<K, V2> {
        public TransformedEntriesNavigableMap(NavigableMap<K, V1> navigableMap, EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
            super(navigableMap, entryTransformer);
        }

        /* renamed from: a */
        public final Map.Entry<K, V2> m17994a(Map.Entry<K, V1> entry) {
            if (entry == null) {
                return null;
            }
            return Maps.m18067a((EntryTransformer) this.f25325b, (Map.Entry) entry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V2> ceilingEntry(K k) {
            return m17994a(mo17993b().ceilingEntry(k));
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            return mo17993b().ceilingKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return mo17993b().descendingKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> descendingMap() {
            return Maps.m18053a((NavigableMap) mo17993b().descendingMap(), (EntryTransformer) this.f25325b);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V2> firstEntry() {
            return m17994a(mo17993b().firstEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V2> floorEntry(K k) {
            return m17994a(mo17993b().floorEntry(k));
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            return mo17993b().floorKey(k);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V2> higherEntry(K k) {
            return m17994a(mo17993b().higherEntry(k));
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            return mo17993b().higherKey(k);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V2> lastEntry() {
            return m17994a(mo17993b().lastEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V2> lowerEntry(K k) {
            return m17994a(mo17993b().lowerEntry(k));
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            return mo17993b().lowerKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return mo17993b().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V2> pollFirstEntry() {
            return m17994a(mo17993b().pollFirstEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V2> pollLastEntry() {
            return m17994a(mo17993b().pollLastEntry());
        }

        @Override // com.google.common.collect.Maps.TransformedEntriesSortedMap
        /* renamed from: b */
        public NavigableMap<K, V1> mo17993b() {
            return (NavigableMap) super.mo17993b();
        }

        @Override // com.google.common.collect.Maps.TransformedEntriesSortedMap, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, V2> headMap(K k) {
            return headMap(k, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> subMap(K k, boolean z, K k2, boolean z2) {
            return Maps.m18053a((NavigableMap) mo17993b().subMap(k, z, k2, z2), (EntryTransformer) this.f25325b);
        }

        @Override // com.google.common.collect.Maps.TransformedEntriesSortedMap, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, V2> tailMap(K k) {
            return tailMap(k, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> headMap(K k, boolean z) {
            return Maps.m18053a((NavigableMap) mo17993b().headMap(k, z), (EntryTransformer) this.f25325b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> tailMap(K k, boolean z) {
            return Maps.m18053a((NavigableMap) mo17993b().tailMap(k, z), (EntryTransformer) this.f25325b);
        }

        @Override // com.google.common.collect.Maps.TransformedEntriesSortedMap, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, V2> subMap(K k, K k2) {
            return subMap(k, true, k2, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class TransformedEntriesSortedMap<K, V1, V2> extends TransformedEntriesMap<K, V1, V2> implements SortedMap<K, V2> {
        public TransformedEntriesSortedMap(SortedMap<K, V1> sortedMap, EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
            super(sortedMap, entryTransformer);
        }

        /* renamed from: b */
        public SortedMap<K, V1> mo17993b() {
            return (SortedMap) this.f25324a;
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return mo17993b().comparator();
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo17993b().firstKey();
        }

        public SortedMap<K, V2> headMap(K k) {
            return Maps.m18047a((SortedMap) mo17993b().headMap(k), (EntryTransformer) this.f25325b);
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo17993b().lastKey();
        }

        public SortedMap<K, V2> subMap(K k, K k2) {
            return Maps.m18047a((SortedMap) mo17993b().subMap(k, k2), (EntryTransformer) this.f25325b);
        }

        public SortedMap<K, V2> tailMap(K k) {
            return Maps.m18047a((SortedMap) mo17993b().tailMap(k), (EntryTransformer) this.f25325b);
        }
    }

    /* loaded from: classes2.dex */
    private static class UnmodifiableBiMap<K, V> extends ForwardingMap<K, V> implements BiMap<K, V>, Serializable {

        /* renamed from: a */
        public final Map<K, V> f25326a;

        /* renamed from: b */
        public final BiMap<? extends K, ? extends V> f25327b;

        /* renamed from: c */
        public BiMap<V, K> f25328c;

        /* renamed from: d */
        public transient Set<V> f25329d;

        public UnmodifiableBiMap(BiMap<? extends K, ? extends V> biMap, BiMap<V, K> biMap2) {
            this.f25326a = Collections.unmodifiableMap(biMap);
            this.f25327b = biMap;
            this.f25328c = biMap2;
        }

        @Override // com.google.common.collect.BiMap
        /* renamed from: h */
        public BiMap<V, K> mo17668h() {
            BiMap<V, K> biMap = this.f25328c;
            if (biMap != null) {
                return biMap;
            }
            UnmodifiableBiMap unmodifiableBiMap = new UnmodifiableBiMap(this.f25327b.mo17668h(), this);
            this.f25328c = unmodifiableBiMap;
            return unmodifiableBiMap;
        }

        @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Map<K, V> mo16793q() {
            return this.f25326a;
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
        public Set<V> values() {
            Set<V> set = this.f25329d;
            if (set != null) {
                return set;
            }
            Set<V> unmodifiableSet = Collections.unmodifiableSet(this.f25327b.values());
            this.f25329d = unmodifiableSet;
            return unmodifiableSet;
        }
    }

    /* loaded from: classes2.dex */
    static class UnmodifiableEntries<K, V> extends ForwardingCollection<Map.Entry<K, V>> {

        /* renamed from: a */
        public final Collection<Map.Entry<K, V>> f25330a;

        public UnmodifiableEntries(Collection<Map.Entry<K, V>> collection) {
            this.f25330a = collection;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return Maps.m18039b(this.f25330a.iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m18491r();
        }

        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Collection<Map.Entry<K, V>> mo16793q() {
            return this.f25330a;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) m18494a(tArr);
        }
    }

    /* loaded from: classes2.dex */
    static class UnmodifiableEntrySet<K, V> extends UnmodifiableEntries<K, V> implements Set<Map.Entry<K, V>> {
        public UnmodifiableEntrySet(Set<Map.Entry<K, V>> set) {
            super(set);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.m17744a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.m17746a((Set<?>) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @GwtIncompatible
    /* loaded from: classes2.dex */
    public static class UnmodifiableNavigableMap<K, V> extends ForwardingSortedMap<K, V> implements NavigableMap<K, V>, Serializable {

        /* renamed from: a */
        public final NavigableMap<K, ? extends V> f25331a;

        /* renamed from: b */
        public transient UnmodifiableNavigableMap<K, V> f25332b;

        public UnmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap) {
            this.f25331a = navigableMap;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> ceilingEntry(K k) {
            return Maps.m18026d(this.f25331a.ceilingEntry(k));
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            return this.f25331a.ceilingKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return Sets.m17748a((NavigableSet) this.f25331a.descendingKeySet());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            UnmodifiableNavigableMap<K, V> unmodifiableNavigableMap = this.f25332b;
            if (unmodifiableNavigableMap != null) {
                return unmodifiableNavigableMap;
            }
            UnmodifiableNavigableMap<K, V> unmodifiableNavigableMap2 = new UnmodifiableNavigableMap<>(this.f25331a.descendingMap(), this);
            this.f25332b = unmodifiableNavigableMap2;
            return unmodifiableNavigableMap2;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> firstEntry() {
            return Maps.m18026d(this.f25331a.firstEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> floorEntry(K k) {
            return Maps.m18026d(this.f25331a.floorEntry(k));
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            return this.f25331a.floorKey(k);
        }

        @Override // com.google.common.collect.ForwardingSortedMap, java.util.SortedMap
        public SortedMap<K, V> headMap(K k) {
            return headMap(k, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> higherEntry(K k) {
            return Maps.m18026d(this.f25331a.higherEntry(k));
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            return this.f25331a.higherKey(k);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lastEntry() {
            return Maps.m18026d(this.f25331a.lastEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lowerEntry(K k) {
            return Maps.m18026d(this.f25331a.lowerEntry(k));
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            return this.f25331a.lowerKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return Sets.m17748a((NavigableSet) this.f25331a.navigableKeySet());
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> pollFirstEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> pollLastEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingSortedMap, java.util.SortedMap
        public SortedMap<K, V> subMap(K k, K k2) {
            return subMap(k, true, k2, false);
        }

        @Override // com.google.common.collect.ForwardingSortedMap, java.util.SortedMap
        public SortedMap<K, V> tailMap(K k) {
            return tailMap(k, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K k, boolean z) {
            return Maps.m18055a((NavigableMap) this.f25331a.headMap(k, z));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K k, boolean z, K k2, boolean z2) {
            return Maps.m18055a((NavigableMap) this.f25331a.subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K k, boolean z) {
            return Maps.m18055a((NavigableMap) this.f25331a.tailMap(k, z));
        }

        public UnmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap, UnmodifiableNavigableMap<K, V> unmodifiableNavigableMap) {
            this.f25331a = navigableMap;
            this.f25332b = unmodifiableNavigableMap;
        }

        @Override // com.google.common.collect.ForwardingSortedMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public SortedMap<K, V> mo16793q() {
            return Collections.unmodifiableSortedMap(this.f25331a);
        }
    }

    /* loaded from: classes2.dex */
    static class ValueDifferenceImpl<V> implements MapDifference.ValueDifference<V> {

        /* renamed from: a */
        public final V f25333a;

        /* renamed from: b */
        public final V f25334b;

        @Override // com.google.common.collect.MapDifference.ValueDifference
        /* renamed from: a */
        public V mo17992a() {
            return this.f25333a;
        }

        @Override // com.google.common.collect.MapDifference.ValueDifference
        /* renamed from: b */
        public V mo17991b() {
            return this.f25334b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MapDifference.ValueDifference)) {
                return false;
            }
            MapDifference.ValueDifference valueDifference = (MapDifference.ValueDifference) obj;
            return Objects.m19052a(this.f25333a, valueDifference.mo17992a()) && Objects.m19052a(this.f25334b, valueDifference.mo17991b());
        }

        public int hashCode() {
            return Objects.m19051a(this.f25333a, this.f25334b);
        }

        public String toString() {
            return "(" + this.f25333a + ", " + this.f25334b + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class Values<K, V> extends AbstractCollection<V> {

        /* renamed from: a */
        public final Map<K, V> f25335a;

        public Values(Map<K, V> map) {
            Preconditions.m19035a(map);
            this.f25335a = map;
        }

        /* renamed from: a */
        public final Map<K, V> m17990a() {
            return this.f25335a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m17990a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return m17990a().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m17990a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return Maps.m18031c(m17990a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : m17990a().entrySet()) {
                    if (Objects.m19052a(obj, entry.getValue())) {
                        m17990a().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            try {
                Preconditions.m19035a(collection);
                return super.removeAll(collection);
            } catch (UnsupportedOperationException unused) {
                HashSet b = Sets.m17739b();
                for (Map.Entry<K, V> entry : m17990a().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        b.add(entry.getKey());
                    }
                }
                return m17990a().keySet().removeAll(b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                Preconditions.m19035a(collection);
                return super.retainAll(collection);
            } catch (UnsupportedOperationException unused) {
                HashSet b = Sets.m17739b();
                for (Map.Entry<K, V> entry : m17990a().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        b.add(entry.getKey());
                    }
                }
                return m17990a().keySet().retainAll(b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m17990a().size();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @GwtCompatible
    /* loaded from: classes2.dex */
    public static abstract class ViewCachingAbstractMap<K, V> extends AbstractMap<K, V> {

        /* renamed from: a */
        public transient Set<Map.Entry<K, V>> f25336a;

        /* renamed from: b */
        public transient Set<K> f25337b;

        /* renamed from: c */
        public transient Collection<V> f25338c;

        /* renamed from: a */
        public abstract Set<Map.Entry<K, V>> mo17688a();

        /* renamed from: b */
        public Set<K> mo17691b() {
            return new KeySet(this);
        }

        /* renamed from: c */
        public Collection<V> mo17690c() {
            return new Values(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f25336a;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> a = mo17688a();
            this.f25336a = a;
            return a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            Set<K> set = this.f25337b;
            if (set != null) {
                return set;
            }
            Set<K> b = mo17691b();
            this.f25337b = b;
            return b;
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
        public Collection<V> values() {
            Collection<V> collection = this.f25338c;
            if (collection != null) {
                return collection;
            }
            Collection<V> c = mo17690c();
            this.f25338c = c;
            return c;
        }
    }

    /* renamed from: b */
    public static <K, V> LinkedHashMap<K, V> m18043b(int i) {
        return new LinkedHashMap<>(m18073a(i));
    }

    /* renamed from: c */
    public static <K, V> Iterator<V> m18031c(Iterator<Map.Entry<K, V>> it) {
        return new TransformedIterator<Map.Entry<K, V>, V>(it) { // from class: com.google.common.collect.Maps.2
            @Override // com.google.common.collect.TransformedIterator
            /* renamed from: a */
            public /* bridge */ /* synthetic */ Object mo17646a(Object obj) {
                return m18017a((Map.Entry<K, Object>) obj);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [V, java.lang.Object] */
            /* renamed from: a */
            public V m18017a(Map.Entry<K, V> entry) {
                return entry.getValue();
            }
        };
    }

    /* renamed from: d */
    public static <K, V> IdentityHashMap<K, V> m18027d() {
        return new IdentityHashMap<>();
    }

    /* renamed from: e */
    public static <K, V> LinkedHashMap<K, V> m18024e() {
        return new LinkedHashMap<>();
    }

    /* renamed from: f */
    public static <K extends Comparable, V> TreeMap<K, V> m18022f() {
        return new TreeMap<>();
    }

    /* renamed from: g */
    public static <V> Function<Map.Entry<?, V>, V> m18021g() {
        return EntryFunction.VALUE;
    }

    /* renamed from: b */
    public static <K, V> ConcurrentMap<K, V> m18044b() {
        return new ConcurrentHashMap();
    }

    /* renamed from: c */
    public static <K, V> HashMap<K, V> m18032c() {
        return new HashMap<>();
    }

    /* renamed from: d */
    public static <K, V> Map.Entry<K, V> m18026d(Map.Entry<K, ? extends V> entry) {
        if (entry == null) {
            return null;
        }
        return m18030c(entry);
    }

    /* renamed from: e */
    public static <V> V m18023e(Map.Entry<?, V> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    /* renamed from: b */
    public static <K, V> Iterator<Map.Entry<K, V>> m18034b(Set<K> set, final Function<? super K, V> function) {
        return new TransformedIterator<K, Map.Entry<K, V>>(set.iterator()) { // from class: com.google.common.collect.Maps.3
            @Override // com.google.common.collect.TransformedIterator
            /* renamed from: a */
            public Map.Entry<K, V> mo17646a(K k) {
                return Maps.m18065a(k, function.apply(k));
            }
        };
    }

    /* renamed from: c */
    public static <K, V> Set<Map.Entry<K, V>> m18028c(Set<Map.Entry<K, V>> set) {
        return new UnmodifiableEntrySet(Collections.unmodifiableSet(set));
    }

    /* renamed from: d */
    public static <V> V m18025d(Map<?, V> map, Object obj) {
        Preconditions.m19035a(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static <E> Set<E> m18035b(final Set<E> set) {
        return new ForwardingSet<E>() { // from class: com.google.common.collect.Maps.4
            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
            public boolean add(E e) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
            public boolean addAll(Collection<? extends E> collection) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
            /* renamed from: q */
            public Set<E> mo16793q() {
                return set;
            }
        };
    }

    /* renamed from: c */
    public static <K, V> Map.Entry<K, V> m18030c(final Map.Entry<? extends K, ? extends V> entry) {
        Preconditions.m19035a(entry);
        return new AbstractMapEntry<K, V>() { // from class: com.google.common.collect.Maps.7
            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, K] */
            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
            public K getKey() {
                return entry.getKey();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [V, java.lang.Object] */
            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
            public V getValue() {
                return entry.getValue();
            }
        };
    }

    /* renamed from: a */
    public static <K> Function<Map.Entry<K, ?>, K> m18074a() {
        return EntryFunction.KEY;
    }

    /* renamed from: b */
    public static <E> SortedSet<E> m18033b(final SortedSet<E> sortedSet) {
        return new ForwardingSortedSet<E>() { // from class: com.google.common.collect.Maps.5
            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
            public boolean add(E e) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
            public boolean addAll(Collection<? extends E> collection) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet<E> headSet(E e) {
                return Maps.m18033b(super.headSet(e));
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet<E> subSet(E e, E e2) {
                return Maps.m18033b(super.subSet(e, e2));
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet<E> tailSet(E e) {
                return Maps.m18033b(super.tailSet(e));
            }

            @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
            /* renamed from: q */
            public SortedSet<E> mo16793q() {
                return sortedSet;
            }
        };
    }

    /* renamed from: a */
    public static <K, V> Iterator<K> m18062a(Iterator<Map.Entry<K, V>> it) {
        return new TransformedIterator<Map.Entry<K, V>, K>(it) { // from class: com.google.common.collect.Maps.1
            @Override // com.google.common.collect.TransformedIterator
            /* renamed from: a */
            public /* bridge */ /* synthetic */ Object mo17646a(Object obj) {
                return m18020a((Map.Entry<Object, V>) obj);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, K] */
            /* renamed from: a */
            public K m18020a(Map.Entry<K, V> entry) {
                return entry.getKey();
            }
        };
    }

    @GwtIncompatible
    /* renamed from: b */
    public static <E> NavigableSet<E> m18036b(final NavigableSet<E> navigableSet) {
        return new ForwardingNavigableSet<E>() { // from class: com.google.common.collect.Maps.6
            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
            public boolean add(E e) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
            public boolean addAll(Collection<? extends E> collection) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
            public NavigableSet<E> descendingSet() {
                return Maps.m18036b(super.descendingSet());
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet<E> headSet(E e) {
                return Maps.m18033b(super.headSet(e));
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet<E> subSet(E e, E e2) {
                return Maps.m18033b(super.subSet(e, e2));
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet<E> tailSet(E e) {
                return Maps.m18033b(super.tailSet(e));
            }

            @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
            public NavigableSet<E> headSet(E e, boolean z) {
                return Maps.m18036b(super.headSet(e, z));
            }

            @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
            public NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2) {
                return Maps.m18036b(super.subSet(e, z, e2, z2));
            }

            @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
            public NavigableSet<E> tailSet(E e, boolean z) {
                return Maps.m18036b(super.tailSet(e, z));
            }

            @Override // com.google.common.collect.ForwardingNavigableSet, com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
            /* renamed from: q */
            public NavigableSet<E> mo16793q() {
                return navigableSet;
            }
        };
    }

    /* renamed from: c */
    public static <V> V m18029c(Map<?, V> map, Object obj) {
        Preconditions.m19035a(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static int m18073a(int i) {
        if (i < 3) {
            CollectPreconditions.m18684a(i, "expectedSize");
            return i + 1;
        } else if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        } else {
            return Integer.MAX_VALUE;
        }
    }

    /* renamed from: b */
    public static <K, V> UnmodifiableIterator<Map.Entry<K, V>> m18039b(final Iterator<Map.Entry<K, V>> it) {
        return new UnmodifiableIterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.Maps.8
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                return Maps.m18030c((Map.Entry) it.next());
            }
        };
    }

    /* renamed from: a */
    public static <K, V> Map<K, V> m18049a(Set<K> set, Function<? super K, V> function) {
        return new AsMapView(set, function);
    }

    /* renamed from: b */
    public static <K, V1, V2> Function<Map.Entry<K, V1>, V2> m18041b(final EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
        Preconditions.m19035a(entryTransformer);
        return new Function<Map.Entry<K, V1>, V2>() { // from class: com.google.common.collect.Maps.11
            /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, V2] */
            /* renamed from: a */
            public V2 apply(Map.Entry<K, V1> entry) {
                return EntryTransformer.this.mo17924a(entry.getKey(), entry.getValue());
            }
        };
    }

    /* renamed from: a */
    public static <K, V> SortedMap<K, V> m18045a(SortedSet<K> sortedSet, Function<? super K, V> function) {
        return new SortedAsMapView(sortedSet, function);
    }

    @GwtIncompatible
    /* renamed from: a */
    public static <K, V> NavigableMap<K, V> m18051a(NavigableSet<K> navigableSet, Function<? super K, V> function) {
        return new NavigableAsMapView(navigableSet, function);
    }

    /* renamed from: b */
    public static <V> Predicate<Map.Entry<?, V>> m18042b(Predicate<? super V> predicate) {
        return Predicates.m19010a(predicate, m18021g());
    }

    /* renamed from: a */
    public static <K, V> Map.Entry<K, V> m18065a(K k, V v) {
        return new ImmutableEntry(k, v);
    }

    /* renamed from: b */
    public static boolean m18037b(Map<?, ?> map, Object obj) {
        Preconditions.m19035a(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static <K, V1, V2> Map<K, V2> m18059a(Map<K, V1> map, Function<? super V1, V2> function) {
        return m18057a((Map) map, m18072a(function));
    }

    /* renamed from: a */
    public static <K, V1, V2> SortedMap<K, V2> m18048a(SortedMap<K, V1> sortedMap, Function<? super V1, V2> function) {
        return m18047a((SortedMap) sortedMap, m18072a(function));
    }

    /* renamed from: b */
    public static <K, V> boolean m18040b(Collection<Map.Entry<K, V>> collection, Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        return collection.remove(m18030c((Map.Entry) obj));
    }

    /* renamed from: a */
    public static <K, V1, V2> Map<K, V2> m18057a(Map<K, V1> map, EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
        return new TransformedEntriesMap(map, entryTransformer);
    }

    /* renamed from: a */
    public static <K, V1, V2> SortedMap<K, V2> m18047a(SortedMap<K, V1> sortedMap, EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
        return new TransformedEntriesSortedMap(sortedMap, entryTransformer);
    }

    /* renamed from: b */
    public static <K> K m18038b(Map.Entry<K, ?> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    @GwtIncompatible
    /* renamed from: a */
    public static <K, V1, V2> NavigableMap<K, V2> m18053a(NavigableMap<K, V1> navigableMap, EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
        return new TransformedEntriesNavigableMap(navigableMap, entryTransformer);
    }

    /* renamed from: a */
    public static <K, V1, V2> EntryTransformer<K, V1, V2> m18072a(final Function<? super V1, V2> function) {
        Preconditions.m19035a(function);
        return new EntryTransformer<K, V1, V2>() { // from class: com.google.common.collect.Maps.9
            /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, V2] */
            @Override // com.google.common.collect.Maps.EntryTransformer
            /* renamed from: a */
            public V2 mo17924a(K k, V1 v1) {
                return Function.this.apply(v1);
            }
        };
    }

    /* renamed from: a */
    public static <K, V1, V2> Function<V1, V2> m18068a(final EntryTransformer<? super K, V1, V2> entryTransformer, final K k) {
        Preconditions.m19035a(entryTransformer);
        return new Function<V1, V2>() { // from class: com.google.common.collect.Maps.10
            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, V2] */
            @Override // com.google.common.base.Function
            public V2 apply(V1 v1) {
                return EntryTransformer.this.mo17924a(k, v1);
            }
        };
    }

    /* renamed from: a */
    public static <V2, K, V1> Map.Entry<K, V2> m18067a(final EntryTransformer<? super K, ? super V1, V2> entryTransformer, final Map.Entry<K, V1> entry) {
        Preconditions.m19035a(entryTransformer);
        Preconditions.m19035a(entry);
        return new AbstractMapEntry<K, V2>() { // from class: com.google.common.collect.Maps.12
            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, K] */
            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
            public K getKey() {
                return entry.getKey();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, V2] */
            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
            public V2 getValue() {
                return entryTransformer.mo17924a(entry.getKey(), entry.getValue());
            }
        };
    }

    /* renamed from: a */
    public static <K, V1, V2> Function<Map.Entry<K, V1>, Map.Entry<K, V2>> m18069a(final EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
        Preconditions.m19035a(entryTransformer);
        return new Function<Map.Entry<K, V1>, Map.Entry<K, V2>>() { // from class: com.google.common.collect.Maps.13
            /* renamed from: a */
            public Map.Entry<K, V2> apply(Map.Entry<K, V1> entry) {
                return Maps.m18067a(EntryTransformer.this, (Map.Entry) entry);
            }
        };
    }

    /* renamed from: a */
    public static <K> Predicate<Map.Entry<K, ?>> m18071a(Predicate<? super K> predicate) {
        return Predicates.m19010a(predicate, m18074a());
    }

    /* renamed from: a */
    public static <K, V> Map<K, V> m18058a(Map<K, V> map, Predicate<? super K> predicate) {
        Preconditions.m19035a(predicate);
        Predicate a = m18071a(predicate);
        if (map instanceof AbstractFilteredMap) {
            return m18070a((AbstractFilteredMap) map, a);
        }
        Preconditions.m19035a(map);
        return new FilteredKeyMap(map, predicate, a);
    }

    @GwtIncompatible
    /* renamed from: a */
    public static <K, V> NavigableMap<K, V> m18054a(NavigableMap<K, V> navigableMap, Predicate<? super Map.Entry<K, V>> predicate) {
        Preconditions.m19035a(predicate);
        if (navigableMap instanceof FilteredEntryNavigableMap) {
            return m18066a((FilteredEntryNavigableMap) navigableMap, (Predicate) predicate);
        }
        Preconditions.m19035a(navigableMap);
        return new FilteredEntryNavigableMap(navigableMap, predicate);
    }

    /* renamed from: a */
    public static <K, V> Map<K, V> m18070a(AbstractFilteredMap<K, V> abstractFilteredMap, Predicate<? super Map.Entry<K, V>> predicate) {
        return new FilteredEntryMap(abstractFilteredMap.f25296d, Predicates.m19009a(abstractFilteredMap.f25297e, predicate));
    }

    @GwtIncompatible
    /* renamed from: a */
    public static <K, V> NavigableMap<K, V> m18066a(FilteredEntryNavigableMap<K, V> filteredEntryNavigableMap, Predicate<? super Map.Entry<K, V>> predicate) {
        return new FilteredEntryNavigableMap(filteredEntryNavigableMap.f25311a, Predicates.m19009a(filteredEntryNavigableMap.f25312b, predicate));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @GwtIncompatible
    /* renamed from: a */
    public static <K, V> NavigableMap<K, V> m18055a(NavigableMap<K, ? extends V> navigableMap) {
        Preconditions.m19035a(navigableMap);
        return navigableMap instanceof UnmodifiableNavigableMap ? navigableMap : new UnmodifiableNavigableMap(navigableMap);
    }

    /* renamed from: a */
    public static <K, V> boolean m18063a(Collection<Map.Entry<K, V>> collection, Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        return collection.contains(m18030c((Map.Entry) obj));
    }

    /* renamed from: a */
    public static boolean m18056a(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* renamed from: a */
    public static String m18060a(Map<?, ?> map) {
        StringBuilder a = Collections2.m18679a(map.size());
        a.append('{');
        boolean z = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z) {
                a.append(", ");
            }
            z = false;
            a.append(entry.getKey());
            a.append('=');
            a.append(entry.getValue());
        }
        a.append('}');
        return a.toString();
    }

    /* renamed from: a */
    public static <E> ImmutableMap<E, Integer> m18064a(Collection<E> collection) {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(collection.size());
        int i = 0;
        for (E e : collection) {
            i++;
            builder.mo18335a(e, Integer.valueOf(i));
        }
        return builder.mo18338a();
    }
}
