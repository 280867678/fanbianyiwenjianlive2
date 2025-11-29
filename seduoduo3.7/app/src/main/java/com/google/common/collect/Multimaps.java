package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.AbstractMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import com.google.common.collect.Sets;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes2.dex */
public final class Multimaps {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class AsMap<K, V> extends Maps.ViewCachingAbstractMap<K, Collection<V>> {

        /* renamed from: d */
        public final Multimap<K, V> f25372d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class EntrySet extends Maps.EntrySet<K, Collection<V>> {
            public EntrySet() {
            }

            @Override // com.google.common.collect.Maps.EntrySet
            /* renamed from: a */
            public Map<K, Collection<V>> mo17548a() {
                return AsMap.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return Maps.m18034b((Set) AsMap.this.f25372d.keySet(), (Function) new Function<K, Collection<V>>() { // from class: com.google.common.collect.Multimaps.AsMap.EntrySet.1
                    @Override // com.google.common.base.Function
                    public Collection<V> apply(K k) {
                        return AsMap.this.f25372d.get(k);
                    }
                });
            }

            @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                AsMap.this.m17934a(((Map.Entry) obj).getKey());
                return true;
            }
        }

        public AsMap(Multimap<K, V> multimap) {
            Preconditions.m19035a(multimap);
            this.f25372d = multimap;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f25372d.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f25372d.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f25372d.isEmpty();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.f25372d.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f25372d.keySet().size();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: a */
        public Set<Map.Entry<K, Collection<V>>> mo17688a() {
            return new EntrySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> get(Object obj) {
            if (containsKey(obj)) {
                return this.f25372d.get(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> remove(Object obj) {
            if (containsKey(obj)) {
                return this.f25372d.mo17666b(obj);
            }
            return null;
        }

        /* renamed from: a */
        public void m17934a(Object obj) {
            this.f25372d.keySet().remove(obj);
        }
    }

    /* loaded from: classes2.dex */
    private static class CustomListMultimap<K, V> extends AbstractListMultimap<K, V> {

        /* renamed from: g */
        public transient Supplier<? extends List<V>> f25373g;

        public CustomListMultimap(Map<K, Collection<V>> map, Supplier<? extends List<V>> supplier) {
            super(map);
            Preconditions.m19035a(supplier);
            this.f25373g = supplier;
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* renamed from: b */
        public Map<K, Collection<V>> mo17632b() {
            return m18734l();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* renamed from: d */
        public Set<K> mo17927d() {
            return m18733n();
        }

        @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
        /* renamed from: h */
        public List<V> mo17631h() {
            return this.f25373g.get();
        }
    }

    /* loaded from: classes2.dex */
    private static class CustomMultimap<K, V> extends AbstractMapBasedMultimap<K, V> {

        /* renamed from: g */
        public transient Supplier<? extends Collection<V>> f25374g;

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        /* renamed from: a */
        public Collection<V> mo17933a(K k, Collection<V> collection) {
            if (collection instanceof List) {
                return m18741a(k, (List) collection, null);
            }
            if (collection instanceof NavigableSet) {
                return new AbstractMapBasedMultimap.WrappedNavigableSet(k, (NavigableSet) collection, null);
            }
            if (collection instanceof SortedSet) {
                return new AbstractMapBasedMultimap.WrappedSortedSet(k, (SortedSet) collection, null);
            }
            if (collection instanceof Set) {
                return new AbstractMapBasedMultimap.WrappedSet(k, (Set) collection);
            }
            return new AbstractMapBasedMultimap.WrappedCollection(k, collection, null);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* renamed from: b */
        public Map<K, Collection<V>> mo17632b() {
            return m18734l();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        /* renamed from: c */
        public <E> Collection<E> mo17932c(Collection<E> collection) {
            if (collection instanceof NavigableSet) {
                return Sets.m17748a((NavigableSet) collection);
            }
            if (collection instanceof SortedSet) {
                return Collections.unmodifiableSortedSet((SortedSet) collection);
            }
            if (collection instanceof Set) {
                return Collections.unmodifiableSet((Set) collection);
            }
            if (collection instanceof List) {
                return Collections.unmodifiableList((List) collection);
            }
            return Collections.unmodifiableCollection(collection);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* renamed from: d */
        public Set<K> mo17927d() {
            return m18733n();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        /* renamed from: h */
        public Collection<V> mo17631h() {
            return this.f25374g.get();
        }
    }

    /* loaded from: classes2.dex */
    private static class CustomSetMultimap<K, V> extends AbstractSetMultimap<K, V> {

        /* renamed from: g */
        public transient Supplier<? extends Set<V>> f25375g;

        public CustomSetMultimap(Map<K, Collection<V>> map, Supplier<? extends Set<V>> supplier) {
            super(map);
            Preconditions.m19035a(supplier);
            this.f25375g = supplier;
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        /* renamed from: a */
        public Collection<V> mo17933a(K k, Collection<V> collection) {
            if (collection instanceof NavigableSet) {
                return new AbstractMapBasedMultimap.WrappedNavigableSet(k, (NavigableSet) collection, null);
            }
            if (collection instanceof SortedSet) {
                return new AbstractMapBasedMultimap.WrappedSortedSet(k, (SortedSet) collection, null);
            }
            return new AbstractMapBasedMultimap.WrappedSet(k, (Set) collection);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* renamed from: b */
        public Map<K, Collection<V>> mo17632b() {
            return m18734l();
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        /* renamed from: c */
        public <E> Collection<E> mo17932c(Collection<E> collection) {
            if (collection instanceof NavigableSet) {
                return Sets.m17748a((NavigableSet) collection);
            }
            if (collection instanceof SortedSet) {
                return Collections.unmodifiableSortedSet((SortedSet) collection);
            }
            return Collections.unmodifiableSet((Set) collection);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* renamed from: d */
        public Set<K> mo17927d() {
            return m18733n();
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        /* renamed from: h */
        public Set<V> mo17631h() {
            return this.f25375g.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class Entries<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        /* renamed from: a */
        public abstract Multimap<K, V> mo17931a();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo17931a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo17931a().mo17667a(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo17931a().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return mo17931a().size();
        }
    }

    /* loaded from: classes2.dex */
    static class Keys<K, V> extends AbstractMultiset<K> {

        /* renamed from: c */
        public final Multimap<K, V> f25378c;

        @Override // com.google.common.collect.Multiset
        /* renamed from: a */
        public int mo17621a(Object obj) {
            Collection collection = (Collection) Maps.m18029c(this.f25378c.mo17630i(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        /* renamed from: b */
        public int mo17613b(Object obj, int i) {
            CollectPreconditions.m18684a(i, "occurrences");
            if (i == 0) {
                return mo17621a(obj);
            }
            Collection collection = (Collection) Maps.m18029c(this.f25378c.mo17630i(), obj);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (i >= size) {
                collection.clear();
            } else {
                Iterator it = collection.iterator();
                for (int i2 = 0; i2 < i; i2++) {
                    it.next();
                    it.remove();
                }
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f25378c.clear();
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(Object obj) {
            return this.f25378c.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        /* renamed from: f */
        public Set<K> mo17521f() {
            return this.f25378c.keySet();
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: i */
        public int mo17609i() {
            return this.f25378c.mo17630i().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public Iterator<K> iterator() {
            return Maps.m18062a(this.f25378c.entries().iterator());
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: j */
        public Iterator<K> mo17608j() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: m */
        public Iterator<Multiset.Entry<K>> mo17607m() {
            return new TransformedIterator<Map.Entry<K, Collection<V>>, Multiset.Entry<K>>(this.f25378c.mo17630i().entrySet().iterator()) { // from class: com.google.common.collect.Multimaps.Keys.1
                @Override // com.google.common.collect.TransformedIterator
                /* renamed from: a */
                public /* bridge */ /* synthetic */ Object mo17646a(Object obj) {
                    return m17930a((Map.Entry) ((Map.Entry) obj));
                }

                /* renamed from: a */
                public Multiset.Entry<K> m17930a(final Map.Entry<K, Collection<V>> entry) {
                    return new Multisets.AbstractEntry<K>() { // from class: com.google.common.collect.Multimaps.Keys.1.1
                        @Override // com.google.common.collect.Multiset.Entry
                        /* renamed from: b */
                        public K mo17603b() {
                            return (K) entry.getKey();
                        }

                        @Override // com.google.common.collect.Multiset.Entry
                        public int getCount() {
                            return ((Collection) entry.getValue()).size();
                        }
                    };
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return this.f25378c.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class MapMultimap<K, V> extends AbstractMultimap<K, V> implements SetMultimap<K, V>, Serializable {

        /* renamed from: e */
        public final Map<K, V> f25380e;

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        /* renamed from: a */
        public boolean mo17667a(Object obj, Object obj2) {
            return this.f25380e.entrySet().contains(Maps.m18065a(obj, obj2));
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* renamed from: c */
        public Collection<Map.Entry<K, V>> mo17928c() {
            throw new AssertionError("unreachable");
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            this.f25380e.clear();
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(Object obj) {
            return this.f25380e.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean containsValue(Object obj) {
            return this.f25380e.containsValue(obj);
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* renamed from: d */
        public Set<K> mo17927d() {
            return this.f25380e.keySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* renamed from: e */
        public Collection<V> mo17926e() {
            return this.f25380e.values();
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* renamed from: f */
        public Iterator<Map.Entry<K, V>> mo17925f() {
            return this.f25380e.entrySet().iterator();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public int hashCode() {
            return this.f25380e.hashCode();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean put(K k, V v) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean remove(Object obj, Object obj2) {
            return this.f25380e.entrySet().remove(Maps.m18065a(obj, obj2));
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            return this.f25380e.size();
        }

        @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        /* renamed from: b */
        public Set<V> mo17666b(Object obj) {
            HashSet hashSet = new HashSet(2);
            if (!this.f25380e.containsKey(obj)) {
                return hashSet;
            }
            hashSet.add(this.f25380e.remove(obj));
            return hashSet;
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public Set<Map.Entry<K, V>> entries() {
            return this.f25380e.entrySet();
        }

        @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public Set<V> get(final K k) {
            return new Sets.ImprovedAbstractSet<V>() { // from class: com.google.common.collect.Multimaps.MapMultimap.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<V> iterator() {
                    return new Iterator<V>() { // from class: com.google.common.collect.Multimaps.MapMultimap.1.1

                        /* renamed from: a */
                        public int f25382a;

                        @Override // java.util.Iterator
                        public boolean hasNext() {
                            if (this.f25382a == 0) {
                                C36541 r0 = C36541.this;
                                if (MapMultimap.this.f25380e.containsKey(k)) {
                                    return true;
                                }
                            }
                            return false;
                        }

                        @Override // java.util.Iterator
                        public V next() {
                            if (hasNext()) {
                                this.f25382a++;
                                C36541 r0 = C36541.this;
                                return MapMultimap.this.f25380e.get(k);
                            }
                            throw new NoSuchElementException();
                        }

                        @Override // java.util.Iterator
                        public void remove() {
                            boolean z = true;
                            if (this.f25382a != 1) {
                                z = false;
                            }
                            CollectPreconditions.m18681a(z);
                            this.f25382a = -1;
                            C36541 r0 = C36541.this;
                            MapMultimap.this.f25380e.remove(k);
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return MapMultimap.this.f25380e.containsKey(k) ? 1 : 0;
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* renamed from: b */
        public Map<K, Collection<V>> mo17632b() {
            return new AsMap(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class TransformedEntriesListMultimap<K, V1, V2> extends TransformedEntriesMultimap<K, V1, V2> implements ListMultimap<K, V2> {
        public TransformedEntriesListMultimap(ListMultimap<K, V1> listMultimap, Maps.EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
            super(listMultimap, entryTransformer);
        }

        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap
        /* renamed from: a */
        public List<V2> mo17929a(K k, Collection<V1> collection) {
            return Lists.m18196a((List) collection, Maps.m18068a((Maps.EntryTransformer) this.f25384f, (Object) k));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        /* renamed from: b */
        public List<V2> mo17666b(Object obj) {
            return mo17929a((TransformedEntriesListMultimap<K, V1, V2>) obj, (Collection) this.f25383e.mo17666b(obj));
        }

        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public List<V2> get(K k) {
            return mo17929a((TransformedEntriesListMultimap<K, V1, V2>) k, (Collection) this.f25383e.get(k));
        }
    }

    /* loaded from: classes2.dex */
    private static class UnmodifiableListMultimap<K, V> extends UnmodifiableMultimap<K, V> implements ListMultimap<K, V> {
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        /* renamed from: b */
        public List<V> mo17666b(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public List<V> get(K k) {
            return Collections.unmodifiableList(mo16793q().get((ListMultimap<K, V>) k));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public ListMultimap<K, V> mo16793q() {
            return (ListMultimap) super.mo16793q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class UnmodifiableMultimap<K, V> extends ForwardingMultimap<K, V> implements Serializable {

        /* renamed from: a */
        public final Multimap<K, V> f25385a;

        /* renamed from: b */
        public transient Collection<Map.Entry<K, V>> f25386b;

        /* renamed from: c */
        public transient Set<K> f25387c;

        /* renamed from: d */
        public transient Collection<V> f25388d;

        /* renamed from: e */
        public transient Map<K, Collection<V>> f25389e;

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        /* renamed from: b */
        public Collection<V> mo17666b(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection = this.f25386b;
            if (collection != null) {
                return collection;
            }
            Collection<Map.Entry<K, V>> c = Multimaps.m17938c(this.f25385a.entries());
            this.f25386b = c;
            return c;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public Collection<V> get(K k) {
            return Multimaps.m17936d(this.f25385a.get(k));
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* renamed from: i */
        public Map<K, Collection<V>> mo17630i() {
            Map<K, Collection<V>> map = this.f25389e;
            if (map != null) {
                return map;
            }
            Map<K, Collection<V>> unmodifiableMap = Collections.unmodifiableMap(Maps.m18059a((Map) this.f25385a.mo17630i(), (Function) new Function<Collection<V>, Collection<V>>() { // from class: com.google.common.collect.Multimaps.UnmodifiableMultimap.1
                /* renamed from: a */
                public Collection<V> apply(Collection<V> collection) {
                    return Multimaps.m17936d(collection);
                }
            }));
            this.f25389e = unmodifiableMap;
            return unmodifiableMap;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public Set<K> keySet() {
            Set<K> set = this.f25387c;
            if (set != null) {
                return set;
            }
            Set<K> unmodifiableSet = Collections.unmodifiableSet(this.f25385a.keySet());
            this.f25387c = unmodifiableSet;
            return unmodifiableSet;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean put(K k, V v) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public Collection<V> values() {
            Collection<V> collection = this.f25388d;
            if (collection != null) {
                return collection;
            }
            Collection<V> unmodifiableCollection = Collections.unmodifiableCollection(this.f25385a.values());
            this.f25388d = unmodifiableCollection;
            return unmodifiableCollection;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Multimap<K, V> mo16793q() {
            return this.f25385a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class UnmodifiableSetMultimap<K, V> extends UnmodifiableMultimap<K, V> implements SetMultimap<K, V> {
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        /* renamed from: b */
        public Set<V> mo17666b(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public Set<Map.Entry<K, V>> entries() {
            return Maps.m18028c(mo16793q().entries());
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public Set<V> get(K k) {
            return Collections.unmodifiableSet(mo16793q().get((SetMultimap<K, V>) k));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public SetMultimap<K, V> mo16793q() {
            return (SetMultimap) super.mo16793q();
        }
    }

    /* renamed from: c */
    public static <K, V> SortedSetMultimap<K, V> m17937c(Map<K, Collection<V>> map, Supplier<? extends SortedSet<V>> supplier) {
        return new CustomSortedSetMultimap(map, supplier);
    }

    /* renamed from: d */
    public static <V> Collection<V> m17936d(Collection<V> collection) {
        if (collection instanceof SortedSet) {
            return Collections.unmodifiableSortedSet((SortedSet) collection);
        }
        if (collection instanceof Set) {
            return Collections.unmodifiableSet((Set) collection);
        }
        if (collection instanceof List) {
            return Collections.unmodifiableList((List) collection);
        }
        return Collections.unmodifiableCollection(collection);
    }

    /* loaded from: classes2.dex */
    private static class CustomSortedSetMultimap<K, V> extends AbstractSortedSetMultimap<K, V> {

        /* renamed from: g */
        public transient Supplier<? extends SortedSet<V>> f25376g;

        /* renamed from: h */
        public transient Comparator<? super V> f25377h;

        public CustomSortedSetMultimap(Map<K, Collection<V>> map, Supplier<? extends SortedSet<V>> supplier) {
            super(map);
            Preconditions.m19035a(supplier);
            this.f25376g = supplier;
            this.f25377h = supplier.get().comparator();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* renamed from: b */
        public Map<K, Collection<V>> mo17632b() {
            return m18734l();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* renamed from: d */
        public Set<K> mo17927d() {
            return m18733n();
        }

        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        /* renamed from: h */
        public SortedSet<V> mo17631h() {
            return this.f25376g.get();
        }
    }

    /* loaded from: classes2.dex */
    private static class UnmodifiableSortedSetMultimap<K, V> extends UnmodifiableSetMultimap<K, V> implements SortedSetMultimap<K, V> {
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        /* renamed from: b */
        public SortedSet<V> mo17666b(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public SortedSet<V> get(K k) {
            return Collections.unmodifiableSortedSet(mo16793q().get((SortedSetMultimap<K, V>) k));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public SortedSetMultimap<K, V> mo16793q() {
            return (SortedSetMultimap) super.mo16793q();
        }
    }

    /* renamed from: a */
    public static <K, V> ListMultimap<K, V> m17941a(Map<K, Collection<V>> map, Supplier<? extends List<V>> supplier) {
        return new CustomListMultimap(map, supplier);
    }

    /* renamed from: b */
    public static <K, V> SetMultimap<K, V> m17939b(Map<K, Collection<V>> map, Supplier<? extends Set<V>> supplier) {
        return new CustomSetMultimap(map, supplier);
    }

    /* renamed from: c */
    public static <K, V> Collection<Map.Entry<K, V>> m17938c(Collection<Map.Entry<K, V>> collection) {
        if (collection instanceof Set) {
            return Maps.m18028c((Set) collection);
        }
        return new Maps.UnmodifiableEntries(Collections.unmodifiableCollection(collection));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class TransformedEntriesMultimap<K, V1, V2> extends AbstractMultimap<K, V2> {

        /* renamed from: e */
        public final Multimap<K, V1> f25383e;

        /* renamed from: f */
        public final Maps.EntryTransformer<? super K, ? super V1, V2> f25384f;

        public TransformedEntriesMultimap(Multimap<K, V1> multimap, Maps.EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
            Preconditions.m19035a(multimap);
            this.f25383e = multimap;
            Preconditions.m19035a(entryTransformer);
            this.f25384f = entryTransformer;
        }

        /* renamed from: a */
        public Collection<V2> mo17929a(K k, Collection<V1> collection) {
            Function a = Maps.m18068a((Maps.EntryTransformer) this.f25384f, (Object) k);
            if (collection instanceof List) {
                return Lists.m18196a((List) collection, a);
            }
            return Collections2.m18676a(collection, a);
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* renamed from: b */
        public Map<K, Collection<V2>> mo17632b() {
            return Maps.m18057a((Map) this.f25383e.mo17630i(), (Maps.EntryTransformer) new Maps.EntryTransformer<K, Collection<V1>, Collection<V2>>() { // from class: com.google.common.collect.Multimaps.TransformedEntriesMultimap.1
                @Override // com.google.common.collect.Maps.EntryTransformer
                /* renamed from: a */
                public /* bridge */ /* synthetic */ Object mo17924a(Object obj, Object obj2) {
                    return m17923a((C36561) obj, (Collection) ((Collection) obj2));
                }

                /* renamed from: a */
                public Collection<V2> m17923a(K k, Collection<V1> collection) {
                    return TransformedEntriesMultimap.this.mo17929a((TransformedEntriesMultimap) k, (Collection) collection);
                }
            });
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* renamed from: c */
        public Collection<Map.Entry<K, V2>> mo17928c() {
            return new AbstractMultimap.Entries();
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            this.f25383e.clear();
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(Object obj) {
            return this.f25383e.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* renamed from: d */
        public Set<K> mo17927d() {
            return this.f25383e.keySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* renamed from: e */
        public Collection<V2> mo17926e() {
            return Collections2.m18676a((Collection) this.f25383e.entries(), Maps.m18041b(this.f25384f));
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* renamed from: f */
        public Iterator<Map.Entry<K, V2>> mo17925f() {
            return Iterators.m18281a((Iterator) this.f25383e.entries().iterator(), Maps.m18069a(this.f25384f));
        }

        @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public Collection<V2> get(K k) {
            return mo17929a((TransformedEntriesMultimap<K, V1, V2>) k, (Collection) this.f25383e.get(k));
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean isEmpty() {
            return this.f25383e.isEmpty();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean put(K k, V2 v2) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean remove(Object obj, Object obj2) {
            return get(obj).remove(obj2);
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            return this.f25383e.size();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        /* renamed from: b */
        public Collection<V2> mo17666b(Object obj) {
            return mo17929a((TransformedEntriesMultimap<K, V1, V2>) obj, (Collection) this.f25383e.mo17666b(obj));
        }
    }

    /* renamed from: a */
    public static <K, V1, V2> ListMultimap<K, V2> m17945a(ListMultimap<K, V1> listMultimap, Function<? super V1, V2> function) {
        Preconditions.m19035a(function);
        return m17944a((ListMultimap) listMultimap, Maps.m18072a(function));
    }

    /* renamed from: a */
    public static <K, V1, V2> ListMultimap<K, V2> m17944a(ListMultimap<K, V1> listMultimap, Maps.EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
        return new TransformedEntriesListMultimap(listMultimap, entryTransformer);
    }

    /* renamed from: a */
    public static boolean m17943a(Multimap<?, ?> multimap, Object obj) {
        if (obj == multimap) {
            return true;
        }
        if (obj instanceof Multimap) {
            return multimap.mo17630i().equals(((Multimap) obj).mo17630i());
        }
        return false;
    }
}
