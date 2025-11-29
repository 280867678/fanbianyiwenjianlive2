package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMultimap;
import com.google.common.collect.Maps;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class AbstractMapBasedMultimap<K, V> extends AbstractMultimap<K, V> implements Serializable {

    /* renamed from: e */
    public transient Map<K, Collection<V>> f24778e;

    /* renamed from: f */
    public transient int f24779f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AsMap extends Maps.ViewCachingAbstractMap<K, Collection<V>> {

        /* renamed from: d */
        public final transient Map<K, Collection<V>> f24780d;

        /* loaded from: classes2.dex */
        class AsMapEntries extends Maps.EntrySet<K, Collection<V>> {
            public AsMapEntries() {
            }

            @Override // com.google.common.collect.Maps.EntrySet
            /* renamed from: a */
            public Map<K, Collection<V>> mo17548a() {
                return AsMap.this;
            }

            @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return Collections2.m18674a(AsMap.this.f24780d.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return new AsMapIterator();
            }

            @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                AbstractMapBasedMultimap.this.m18736c(((Map.Entry) obj).getKey());
                return true;
            }
        }

        /* loaded from: classes2.dex */
        class AsMapIterator implements Iterator<Map.Entry<K, Collection<V>>> {

            /* renamed from: a */
            public final Iterator<Map.Entry<K, Collection<V>>> f24781a;

            /* renamed from: b */
            public Collection<V> f24782b;

            public AsMapIterator() {
                this.f24781a = AsMap.this.f24780d.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f24781a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                CollectPreconditions.m18681a(this.f24782b != null);
                this.f24781a.remove();
                AbstractMapBasedMultimap.this.f24779f -= this.f24782b.size();
                this.f24782b.clear();
                this.f24782b = null;
            }

            @Override // java.util.Iterator
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f24781a.next();
                this.f24782b = next.getValue();
                return AsMap.this.m18732a(next);
            }
        }

        public AsMap(Map<K, Collection<V>> map) {
            this.f24780d = map;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: a */
        public Set<Map.Entry<K, Collection<V>>> mo17688a() {
            return new AsMapEntries();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f24780d == AbstractMapBasedMultimap.this.f24778e) {
                AbstractMapBasedMultimap.this.clear();
            } else {
                Iterators.m18272b(new AsMapIterator());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return Maps.m18037b((Map<?, ?>) this.f24780d, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f24780d.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f24780d.hashCode();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractMapBasedMultimap.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f24780d.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f24780d.toString();
        }

        /* renamed from: a */
        public Map.Entry<K, Collection<V>> m18732a(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return Maps.m18065a(key, AbstractMapBasedMultimap.this.mo17933a((AbstractMapBasedMultimap) key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) Maps.m18029c(this.f24780d, obj);
            if (collection == null) {
                return null;
            }
            return AbstractMapBasedMultimap.this.mo17933a((AbstractMapBasedMultimap) obj, (Collection) collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> remove(Object obj) {
            Collection<V> remove = this.f24780d.remove(obj);
            if (remove == null) {
                return null;
            }
            Collection<V> h = AbstractMapBasedMultimap.this.mo17631h();
            h.addAll(remove);
            AbstractMapBasedMultimap.this.f24779f -= remove.size();
            remove.clear();
            return h;
        }
    }

    /* loaded from: classes2.dex */
    private abstract class Itr<T> implements Iterator<T> {

        /* renamed from: a */
        public final Iterator<Map.Entry<K, Collection<V>>> f24783a;

        /* renamed from: b */
        public K f24784b = null;

        /* renamed from: c */
        public Collection<V> f24785c = null;

        /* renamed from: d */
        public Iterator<V> f24786d = Iterators.m18265c();

        public Itr() {
            this.f24783a = (Iterator<Map.Entry<K, V>>) AbstractMapBasedMultimap.this.f24778e.entrySet().iterator();
        }

        /* renamed from: a */
        public abstract T mo18731a(K k, V v);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f24783a.hasNext() || this.f24786d.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f24786d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f24783a.next();
                this.f24784b = next.getKey();
                this.f24785c = next.getValue();
                this.f24786d = this.f24785c.iterator();
            }
            return mo18731a(this.f24784b, this.f24786d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f24786d.remove();
            if (this.f24785c.isEmpty()) {
                this.f24783a.remove();
            }
            AbstractMapBasedMultimap.m18735d(AbstractMapBasedMultimap.this);
        }
    }

    /* loaded from: classes2.dex */
    private class KeySet extends Maps.KeySet<K, Collection<V>> {
        public KeySet(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Iterators.m18272b((Iterator<?>) iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return mo17999a().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || mo17999a().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return mo17999a().keySet().hashCode();
        }

        @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            final Iterator<Map.Entry<K, Collection<V>>> it = mo17999a().entrySet().iterator();
            return new Iterator<K>() { // from class: com.google.common.collect.AbstractMapBasedMultimap.KeySet.1

                /* renamed from: a */
                public Map.Entry<K, Collection<V>> f24787a;

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return it.hasNext();
                }

                @Override // java.util.Iterator
                public K next() {
                    this.f24787a = (Map.Entry) it.next();
                    return this.f24787a.getKey();
                }

                @Override // java.util.Iterator
                public void remove() {
                    CollectPreconditions.m18681a(this.f24787a != null);
                    Collection<V> value = this.f24787a.getValue();
                    it.remove();
                    AbstractMapBasedMultimap.this.f24779f -= value.size();
                    value.clear();
                    this.f24787a = null;
                }
            };
        }

        @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int i;
            Collection<V> remove = mo17999a().remove(obj);
            if (remove != null) {
                i = remove.size();
                remove.clear();
                AbstractMapBasedMultimap.this.f24779f -= i;
            } else {
                i = 0;
            }
            return i > 0;
        }
    }

    /* loaded from: classes2.dex */
    class NavigableAsMap extends AbstractMapBasedMultimap<K, V>.SortedAsMap implements NavigableMap<K, Collection<V>> {
        public NavigableAsMap(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        /* renamed from: a */
        public Map.Entry<K, Collection<V>> m18730a(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> h = AbstractMapBasedMultimap.this.mo17631h();
            h.addAll(next.getValue());
            it.remove();
            return Maps.m18065a(next.getKey(), AbstractMapBasedMultimap.this.mo17932c((Collection) h));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k) {
            Map.Entry<K, Collection<V>> ceilingEntry = mo18729d().ceilingEntry(k);
            if (ceilingEntry == null) {
                return null;
            }
            return m18732a(ceilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            return mo18729d().ceilingKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new NavigableAsMap(mo18729d().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> firstEntry = mo18729d().firstEntry();
            if (firstEntry == null) {
                return null;
            }
            return m18732a(firstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k) {
            Map.Entry<K, Collection<V>> floorEntry = mo18729d().floorEntry(k);
            if (floorEntry == null) {
                return null;
            }
            return m18732a(floorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            return mo18729d().floorKey(k);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k) {
            Map.Entry<K, Collection<V>> higherEntry = mo18729d().higherEntry(k);
            if (higherEntry == null) {
                return null;
            }
            return m18732a(higherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            return mo18729d().higherKey(k);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> lastEntry = mo18729d().lastEntry();
            if (lastEntry == null) {
                return null;
            }
            return m18732a(lastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k) {
            Map.Entry<K, Collection<V>> lowerEntry = mo18729d().lowerEntry(k);
            if (lowerEntry == null) {
                return null;
            }
            return m18732a(lowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            return mo18729d().lowerKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return m18730a(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return m18730a(descendingMap().entrySet().iterator());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap
        /* renamed from: d */
        public NavigableMap<K, Collection<V>> mo18729d() {
            return (NavigableMap) super.mo18729d();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k) {
            return headMap(k, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k, K k2) {
            return subMap(k, true, k2, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k) {
            return tailMap(k, true);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: b */
        public NavigableSet<K> mo17691b() {
            return new NavigableKeySet(mo18729d());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k, boolean z) {
            return new NavigableAsMap(mo18729d().headMap(k, z));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, com.google.common.collect.AbstractMapBasedMultimap.AsMap, com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k, boolean z, K k2, boolean z2) {
            return new NavigableAsMap(mo18729d().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k, boolean z) {
            return new NavigableAsMap(mo18729d().tailMap(k, z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class NavigableKeySet extends AbstractMapBasedMultimap<K, V>.SortedKeySet implements NavigableSet<K> {
        public NavigableKeySet(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k) {
            return mo18728i().ceilingKey(k);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new NavigableKeySet(mo18728i().descendingMap());
        }

        @Override // java.util.NavigableSet
        public K floor(K k) {
            return mo18728i().floorKey(k);
        }

        @Override // java.util.NavigableSet
        public K higher(K k) {
            return mo18728i().higherKey(k);
        }

        @Override // java.util.NavigableSet
        public K lower(K k) {
            return mo18728i().lowerKey(k);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) Iterators.m18254g(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) Iterators.m18254g(descendingIterator());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> headSet(K k) {
            return headSet(k, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet
        /* renamed from: i */
        public NavigableMap<K, Collection<V>> mo18728i() {
            return (NavigableMap) super.mo18728i();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> subSet(K k, K k2) {
            return subSet(k, true, k2, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> tailSet(K k) {
            return tailSet(k, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k, boolean z) {
            return new NavigableKeySet(mo18728i().headMap(k, z));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k, boolean z, K k2, boolean z2) {
            return new NavigableKeySet(mo18728i().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k, boolean z) {
            return new NavigableKeySet(mo18728i().tailMap(k, z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class RandomAccessWrappedList extends AbstractMapBasedMultimap<K, V>.WrappedList implements RandomAccess {
        public RandomAccessWrappedList(K k, List<V> list, AbstractMapBasedMultimap<K, V>.WrappedCollection wrappedCollection) {
            super(k, list, wrappedCollection);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SortedAsMap extends AbstractMapBasedMultimap<K, V>.AsMap implements SortedMap<K, Collection<V>> {

        /* renamed from: e */
        public SortedSet<K> f24789e;

        public SortedAsMap(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return mo18729d().comparator();
        }

        /* renamed from: d */
        public SortedMap<K, Collection<V>> mo18729d() {
            return (SortedMap) this.f24780d;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo18729d().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k) {
            return new SortedAsMap(mo18729d().headMap(k));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo18729d().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k, K k2) {
            return new SortedAsMap(mo18729d().subMap(k, k2));
        }

        public SortedMap<K, Collection<V>> tailMap(K k) {
            return new SortedAsMap(mo18729d().tailMap(k));
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: b */
        public SortedSet<K> mo17691b() {
            return new SortedKeySet(mo18729d());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.AsMap, com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f24789e;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> b = mo17691b();
            this.f24789e = b;
            return b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SortedKeySet extends AbstractMapBasedMultimap<K, V>.KeySet implements SortedSet<K> {
        public SortedKeySet(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return mo18728i().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return mo18728i().firstKey();
        }

        public SortedSet<K> headSet(K k) {
            return new SortedKeySet(mo18728i().headMap(k));
        }

        /* renamed from: i */
        public SortedMap<K, Collection<V>> mo18728i() {
            return (SortedMap) super.mo17999a();
        }

        @Override // java.util.SortedSet
        public K last() {
            return mo18728i().lastKey();
        }

        public SortedSet<K> subSet(K k, K k2) {
            return new SortedKeySet(mo18728i().subMap(k, k2));
        }

        public SortedSet<K> tailSet(K k) {
            return new SortedKeySet(mo18728i().tailMap(k));
        }
    }

    /* loaded from: classes2.dex */
    class WrappedNavigableSet extends AbstractMapBasedMultimap<K, V>.WrappedSortedSet implements NavigableSet<V> {
        public WrappedNavigableSet(K k, NavigableSet<V> navigableSet, AbstractMapBasedMultimap<K, V>.WrappedCollection wrappedCollection) {
            super(k, navigableSet, wrappedCollection);
        }

        /* renamed from: a */
        public final NavigableSet<V> m18717a(NavigableSet<V> navigableSet) {
            return new WrappedNavigableSet(this.f24790a, navigableSet, m18726e() == null ? this : m18726e());
        }

        @Override // java.util.NavigableSet
        public V ceiling(V v) {
            return mo18716m().ceiling(v);
        }

        @Override // java.util.NavigableSet
        public Iterator<V> descendingIterator() {
            return new WrappedCollection.WrappedIterator(mo18716m().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> descendingSet() {
            return m18717a(mo18716m().descendingSet());
        }

        @Override // java.util.NavigableSet
        public V floor(V v) {
            return mo18716m().floor(v);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> headSet(V v, boolean z) {
            return m18717a(mo18716m().headSet(v, z));
        }

        @Override // java.util.NavigableSet
        public V higher(V v) {
            return mo18716m().higher(v);
        }

        @Override // java.util.NavigableSet
        public V lower(V v) {
            return mo18716m().lower(v);
        }

        @Override // java.util.NavigableSet
        public V pollFirst() {
            return (V) Iterators.m18254g(iterator());
        }

        @Override // java.util.NavigableSet
        public V pollLast() {
            return (V) Iterators.m18254g(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> subSet(V v, boolean z, V v2, boolean z2) {
            return m18717a(mo18716m().subSet(v, z, v2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> tailSet(V v, boolean z) {
            return m18717a(mo18716m().tailSet(v, z));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.WrappedSortedSet
        /* renamed from: m */
        public NavigableSet<V> mo18716m() {
            return (NavigableSet) super.mo18716m();
        }
    }

    /* loaded from: classes2.dex */
    class WrappedSet extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements Set<V> {
        public WrappedSet(K k, Set<V> set) {
            super(k, set, null);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.WrappedCollection, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean a = Sets.m17743a((Set<?>) this.f24791b, collection);
            if (a) {
                int size2 = this.f24791b.size();
                AbstractMapBasedMultimap.this.f24779f += size2 - size;
                m18722k();
            }
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class WrappedSortedSet extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements SortedSet<V> {
        public WrappedSortedSet(K k, SortedSet<V> sortedSet, AbstractMapBasedMultimap<K, V>.WrappedCollection wrappedCollection) {
            super(k, sortedSet, wrappedCollection);
        }

        @Override // java.util.SortedSet
        public Comparator<? super V> comparator() {
            return mo18716m().comparator();
        }

        @Override // java.util.SortedSet
        public V first() {
            m18723j();
            return mo18716m().first();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> headSet(V v) {
            m18723j();
            return new WrappedSortedSet(m18724i(), mo18716m().headSet(v), m18726e() == null ? this : m18726e());
        }

        @Override // java.util.SortedSet
        public V last() {
            m18723j();
            return mo18716m().last();
        }

        /* renamed from: m */
        public SortedSet<V> mo18716m() {
            return (SortedSet) m18725h();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> subSet(V v, V v2) {
            m18723j();
            return new WrappedSortedSet(m18724i(), mo18716m().subSet(v, v2), m18726e() == null ? this : m18726e());
        }

        @Override // java.util.SortedSet
        public SortedSet<V> tailSet(V v) {
            m18723j();
            return new WrappedSortedSet(m18724i(), mo18716m().tailSet(v), m18726e() == null ? this : m18726e());
        }
    }

    public AbstractMapBasedMultimap(Map<K, Collection<V>> map) {
        Preconditions.m19032a(map.isEmpty());
        this.f24778e = map;
    }

    /* renamed from: c */
    public static /* synthetic */ int m18737c(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i = abstractMapBasedMultimap.f24779f;
        abstractMapBasedMultimap.f24779f = i + 1;
        return i;
    }

    /* renamed from: d */
    public static /* synthetic */ int m18735d(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i = abstractMapBasedMultimap.f24779f;
        abstractMapBasedMultimap.f24779f = i - 1;
        return i;
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        for (Collection<V> collection : this.f24778e.values()) {
            collection.clear();
        }
        this.f24778e.clear();
        this.f24779f = 0;
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return this.f24778e.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: e */
    public Collection<V> mo17926e() {
        return new AbstractMultimap.Values();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public Collection<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: f */
    public Iterator<Map.Entry<K, V>> mo17925f() {
        return new AbstractMapBasedMultimap<K, V>.Itr<Map.Entry<K, V>>() { // from class: com.google.common.collect.AbstractMapBasedMultimap.2
            @Override // com.google.common.collect.AbstractMapBasedMultimap.Itr
            /* renamed from: a */
            public Map.Entry<K, V> mo18731a(K k, V v) {
                return Maps.m18065a(k, v);
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: g */
    public Iterator<V> mo18238g() {
        return new AbstractMapBasedMultimap<K, V>.Itr<V>() { // from class: com.google.common.collect.AbstractMapBasedMultimap.1
            @Override // com.google.common.collect.AbstractMapBasedMultimap.Itr
            /* renamed from: a */
            public V mo18731a(K k, V v) {
                return v;
            }
        };
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public Collection<V> get(K k) {
        Collection<V> collection = this.f24778e.get(k);
        if (collection == null) {
            collection = mo17633a((AbstractMapBasedMultimap<K, V>) k);
        }
        return mo17933a((AbstractMapBasedMultimap<K, V>) k, (Collection) collection);
    }

    /* renamed from: h */
    public abstract Collection<V> mo17631h();

    /* renamed from: l */
    public final Map<K, Collection<V>> m18734l() {
        Map<K, Collection<V>> map = this.f24778e;
        if (map instanceof NavigableMap) {
            return new NavigableAsMap((NavigableMap) map);
        }
        if (map instanceof SortedMap) {
            return new SortedAsMap((SortedMap) map);
        }
        return new AsMap(map);
    }

    /* renamed from: n */
    public final Set<K> m18733n() {
        Map<K, Collection<V>> map = this.f24778e;
        if (map instanceof NavigableMap) {
            return new NavigableKeySet((NavigableMap) map);
        }
        if (map instanceof SortedMap) {
            return new SortedKeySet((SortedMap) map);
        }
        return new KeySet(map);
    }

    /* renamed from: o */
    public Collection<V> mo18710o() {
        return (Collection<V>) mo17932c(mo17631h());
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean put(K k, V v) {
        Collection<V> collection = this.f24778e.get(k);
        if (collection == null) {
            Collection<V> a = mo17633a((AbstractMapBasedMultimap<K, V>) k);
            if (a.add(v)) {
                this.f24779f++;
                this.f24778e.put(k, a);
                return true;
            }
            throw new AssertionError("New Collection violated the Collection spec");
        } else if (!collection.add(v)) {
            return false;
        } else {
            this.f24779f++;
            return true;
        }
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return this.f24779f;
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public Collection<V> values() {
        return super.values();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class WrappedCollection extends AbstractCollection<V> {

        /* renamed from: a */
        public final K f24790a;

        /* renamed from: b */
        public Collection<V> f24791b;

        /* renamed from: c */
        public final AbstractMapBasedMultimap<K, V>.WrappedCollection f24792c;

        /* renamed from: d */
        public final Collection<V> f24793d;

        public WrappedCollection(K k, Collection<V> collection, AbstractMapBasedMultimap<K, V>.WrappedCollection wrappedCollection) {
            this.f24790a = k;
            this.f24791b = collection;
            this.f24792c = wrappedCollection;
            this.f24793d = wrappedCollection == null ? null : wrappedCollection.m18725h();
        }

        /* renamed from: a */
        public void m18727a() {
            AbstractMapBasedMultimap<K, V>.WrappedCollection wrappedCollection = this.f24792c;
            if (wrappedCollection != null) {
                wrappedCollection.m18727a();
            } else {
                AbstractMapBasedMultimap.this.f24778e.put(this.f24790a, this.f24791b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v) {
            m18723j();
            boolean isEmpty = this.f24791b.isEmpty();
            boolean add = this.f24791b.add(v);
            if (add) {
                AbstractMapBasedMultimap.m18737c(AbstractMapBasedMultimap.this);
                if (isEmpty) {
                    m18727a();
                }
            }
            return add;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = this.f24791b.addAll(collection);
            if (addAll) {
                int size2 = this.f24791b.size();
                AbstractMapBasedMultimap.this.f24779f += size2 - size;
                if (size == 0) {
                    m18727a();
                }
            }
            return addAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size != 0) {
                this.f24791b.clear();
                AbstractMapBasedMultimap.this.f24779f -= size;
                m18722k();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m18723j();
            return this.f24791b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            m18723j();
            return this.f24791b.containsAll(collection);
        }

        /* renamed from: e */
        public AbstractMapBasedMultimap<K, V>.WrappedCollection m18726e() {
            return this.f24792c;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            m18723j();
            return this.f24791b.equals(obj);
        }

        /* renamed from: h */
        public Collection<V> m18725h() {
            return this.f24791b;
        }

        @Override // java.util.Collection
        public int hashCode() {
            m18723j();
            return this.f24791b.hashCode();
        }

        /* renamed from: i */
        public K m18724i() {
            return this.f24790a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            m18723j();
            return new WrappedIterator();
        }

        /* renamed from: j */
        public void m18723j() {
            Collection<V> collection;
            AbstractMapBasedMultimap<K, V>.WrappedCollection wrappedCollection = this.f24792c;
            if (wrappedCollection != null) {
                wrappedCollection.m18723j();
                if (this.f24792c.m18725h() != this.f24793d) {
                    throw new ConcurrentModificationException();
                }
            } else if (this.f24791b.isEmpty() && (collection = (Collection) AbstractMapBasedMultimap.this.f24778e.get(this.f24790a)) != null) {
                this.f24791b = collection;
            }
        }

        /* renamed from: k */
        public void m18722k() {
            AbstractMapBasedMultimap<K, V>.WrappedCollection wrappedCollection = this.f24792c;
            if (wrappedCollection != null) {
                wrappedCollection.m18722k();
            } else if (this.f24791b.isEmpty()) {
                AbstractMapBasedMultimap.this.f24778e.remove(this.f24790a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m18723j();
            boolean remove = this.f24791b.remove(obj);
            if (remove) {
                AbstractMapBasedMultimap.m18735d(AbstractMapBasedMultimap.this);
                m18722k();
            }
            return remove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean removeAll = this.f24791b.removeAll(collection);
            if (removeAll) {
                int size2 = this.f24791b.size();
                AbstractMapBasedMultimap.this.f24779f += size2 - size;
                m18722k();
            }
            return removeAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Preconditions.m19035a(collection);
            int size = size();
            boolean retainAll = this.f24791b.retainAll(collection);
            if (retainAll) {
                int size2 = this.f24791b.size();
                AbstractMapBasedMultimap.this.f24779f += size2 - size;
                m18722k();
            }
            return retainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m18723j();
            return this.f24791b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m18723j();
            return this.f24791b.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class WrappedIterator implements Iterator<V> {

            /* renamed from: a */
            public final Iterator<V> f24794a;

            /* renamed from: b */
            public final Collection<V> f24795b;

            public WrappedIterator() {
                this.f24795b = WrappedCollection.this.f24791b;
                this.f24794a = AbstractMapBasedMultimap.m18738b((Collection) WrappedCollection.this.f24791b);
            }

            /* renamed from: a */
            public Iterator<V> m18721a() {
                m18720c();
                return this.f24794a;
            }

            /* renamed from: c */
            public void m18720c() {
                WrappedCollection.this.m18723j();
                if (WrappedCollection.this.f24791b != this.f24795b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m18720c();
                return this.f24794a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                m18720c();
                return this.f24794a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f24794a.remove();
                AbstractMapBasedMultimap.m18735d(AbstractMapBasedMultimap.this);
                WrappedCollection.this.m18722k();
            }

            public WrappedIterator(Iterator<V> it) {
                this.f24795b = WrappedCollection.this.f24791b;
                this.f24794a = it;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class WrappedList extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements List<V> {

        /* loaded from: classes2.dex */
        private class WrappedListIterator extends AbstractMapBasedMultimap<K, V>.WrappedCollection.WrappedIterator implements ListIterator<V> {
            public WrappedListIterator() {
                super();
            }

            @Override // java.util.ListIterator
            public void add(V v) {
                boolean isEmpty = WrappedList.this.isEmpty();
                m18718d().add(v);
                AbstractMapBasedMultimap.m18737c(AbstractMapBasedMultimap.this);
                if (isEmpty) {
                    WrappedList.this.m18727a();
                }
            }

            /* renamed from: d */
            public final ListIterator<V> m18718d() {
                return (ListIterator) m18721a();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m18718d().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m18718d().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return m18718d().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m18718d().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v) {
                m18718d().set(v);
            }

            public WrappedListIterator(int i) {
                super(WrappedList.this.m18719m().listIterator(i));
            }
        }

        public WrappedList(K k, List<V> list, AbstractMapBasedMultimap<K, V>.WrappedCollection wrappedCollection) {
            super(k, list, wrappedCollection);
        }

        @Override // java.util.List
        public void add(int i, V v) {
            m18723j();
            boolean isEmpty = m18725h().isEmpty();
            m18719m().add(i, v);
            AbstractMapBasedMultimap.m18737c(AbstractMapBasedMultimap.this);
            if (isEmpty) {
                m18727a();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = m18719m().addAll(i, collection);
            if (addAll) {
                int size2 = m18725h().size();
                AbstractMapBasedMultimap.this.f24779f += size2 - size;
                if (size == 0) {
                    m18727a();
                }
            }
            return addAll;
        }

        @Override // java.util.List
        public V get(int i) {
            m18723j();
            return m18719m().get(i);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m18723j();
            return m18719m().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m18723j();
            return m18719m().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            m18723j();
            return new WrappedListIterator();
        }

        /* renamed from: m */
        public List<V> m18719m() {
            return (List) m18725h();
        }

        @Override // java.util.List
        public V remove(int i) {
            m18723j();
            V remove = m18719m().remove(i);
            AbstractMapBasedMultimap.m18735d(AbstractMapBasedMultimap.this);
            m18722k();
            return remove;
        }

        @Override // java.util.List
        public V set(int i, V v) {
            m18723j();
            return m18719m().set(i, v);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int i, int i2) {
            m18723j();
            return AbstractMapBasedMultimap.this.m18741a(m18724i(), m18719m().subList(i, i2), m18726e() == null ? this : m18726e());
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i) {
            m18723j();
            return new WrappedListIterator(i);
        }
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    /* renamed from: b */
    public Collection<V> mo17666b(Object obj) {
        Collection<V> remove = this.f24778e.remove(obj);
        if (remove == null) {
            return mo18710o();
        }
        Collection h = mo17631h();
        h.addAll(remove);
        this.f24779f -= remove.size();
        remove.clear();
        return (Collection<V>) mo17932c(h);
    }

    /* renamed from: c */
    public <E> Collection<E> mo17932c(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: d */
    public Set<K> mo17927d() {
        return new KeySet(this.f24778e);
    }

    /* renamed from: c */
    public final void m18736c(Object obj) {
        Collection collection = (Collection) Maps.m18025d(this.f24778e, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f24779f -= size;
        }
    }

    /* renamed from: a */
    public Collection<V> mo17633a(K k) {
        return mo17631h();
    }

    /* renamed from: a */
    public Collection<V> mo17933a(K k, Collection<V> collection) {
        return new WrappedCollection(k, collection, null);
    }

    /* renamed from: a */
    public final List<V> m18741a(K k, List<V> list, AbstractMapBasedMultimap<K, V>.WrappedCollection wrappedCollection) {
        return list instanceof RandomAccess ? new RandomAccessWrappedList(k, list, wrappedCollection) : new WrappedList(k, list, wrappedCollection);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: c */
    public Collection<Map.Entry<K, V>> mo17928c() {
        if (this instanceof SetMultimap) {
            return new AbstractMultimap.EntrySet();
        }
        return new AbstractMultimap.Entries();
    }

    /* renamed from: b */
    public static <E> Iterator<E> m18738b(Collection<E> collection) {
        if (collection instanceof List) {
            return ((List) collection).listIterator();
        }
        return collection.iterator();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: b */
    public Map<K, Collection<V>> mo17632b() {
        return new AsMap(this.f24778e);
    }
}
