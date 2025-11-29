package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.collect.Table;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes2.dex */
public final class Synchronized {

    /* loaded from: classes2.dex */
    private static class SynchronizedAsMap<K, V> extends SynchronizedMap<K, Collection<V>> {

        /* renamed from: f */
        public transient Set<Map.Entry<K, Collection<V>>> f25570f;

        /* renamed from: g */
        public transient Collection<Collection<V>> f25571g;

        public SynchronizedAsMap(Map<K, Collection<V>> map, Object obj) {
            super(map, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public boolean containsValue(Object obj) {
            return values().contains(obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<Map.Entry<K, Collection<V>>> entrySet() {
            Set<Map.Entry<K, Collection<V>>> set;
            synchronized (this.f25589b) {
                if (this.f25570f == null) {
                    this.f25570f = new SynchronizedAsMapEntries(mo17665e().entrySet(), this.f25589b);
                }
                set = this.f25570f;
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Collection<Collection<V>> values() {
            Collection<Collection<V>> collection;
            synchronized (this.f25589b) {
                if (this.f25571g == null) {
                    this.f25571g = new SynchronizedAsMapValues(mo17665e().values(), this.f25589b);
                }
                collection = this.f25571g;
            }
            return collection;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Collection<V> get(Object obj) {
            Collection<V> d;
            synchronized (this.f25589b) {
                Collection collection = (Collection) super.get(obj);
                d = collection == null ? null : Synchronized.m17671d(collection, this.f25589b);
            }
            return d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SynchronizedAsMapValues<V> extends SynchronizedCollection<Collection<V>> {
        public SynchronizedAsMapValues(Collection<Collection<V>> collection, Object obj) {
            super(collection, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Collection<V>> iterator() {
            return new TransformedIterator<Collection<V>, Collection<V>>(super.iterator()) { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapValues.1
                @Override // com.google.common.collect.TransformedIterator
                /* renamed from: a */
                public /* bridge */ /* synthetic */ Object mo17646a(Object obj) {
                    return m17669a((Collection) ((Collection) obj));
                }

                /* renamed from: a */
                public Collection<V> m17669a(Collection<V> collection) {
                    return Synchronized.m17671d(collection, SynchronizedAsMapValues.this.f25589b);
                }
            };
        }
    }

    @VisibleForTesting
    /* loaded from: classes2.dex */
    static class SynchronizedBiMap<K, V> extends SynchronizedMap<K, V> implements BiMap<K, V>, Serializable {

        /* renamed from: f */
        public transient Set<V> f25573f;

        /* renamed from: g */
        public transient BiMap<V, K> f25574g;

        public SynchronizedBiMap(BiMap<K, V> biMap, Object obj, BiMap<V, K> biMap2) {
            super(biMap, obj);
            this.f25574g = biMap2;
        }

        @Override // com.google.common.collect.BiMap
        /* renamed from: h */
        public BiMap<V, K> mo17668h() {
            BiMap<V, K> biMap;
            synchronized (this.f25589b) {
                if (this.f25574g == null) {
                    this.f25574g = new SynchronizedBiMap(mo17665e().mo17668h(), this.f25589b, this);
                }
                biMap = this.f25574g;
            }
            return biMap;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public BiMap<K, V> mo17665e() {
            return (BiMap) super.mo17665e();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<V> values() {
            Set<V> set;
            synchronized (this.f25589b) {
                if (this.f25573f == null) {
                    this.f25573f = Synchronized.m17675b((Set) mo17665e().values(), this.f25589b);
                }
                set = this.f25573f;
            }
            return set;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes2.dex */
    public static class SynchronizedCollection<E> extends SynchronizedObject implements Collection<E> {
        @Override // java.util.Collection
        public boolean add(E e) {
            boolean add;
            synchronized (this.f25589b) {
                add = mo17665e().add(e);
            }
            return add;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            boolean addAll;
            synchronized (this.f25589b) {
                addAll = mo17665e().addAll(collection);
            }
            return addAll;
        }

        @Override // java.util.Collection
        public void clear() {
            synchronized (this.f25589b) {
                mo17665e().clear();
            }
        }

        public boolean contains(Object obj) {
            boolean contains;
            synchronized (this.f25589b) {
                contains = mo17665e().contains(obj);
            }
            return contains;
        }

        public boolean containsAll(Collection<?> collection) {
            boolean containsAll;
            synchronized (this.f25589b) {
                containsAll = mo17665e().containsAll(collection);
            }
            return containsAll;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public Collection<E> mo17665e() {
            return (Collection) super.mo17665e();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            boolean isEmpty;
            synchronized (this.f25589b) {
                isEmpty = mo17665e().isEmpty();
            }
            return isEmpty;
        }

        public Iterator<E> iterator() {
            return mo17665e().iterator();
        }

        public boolean remove(Object obj) {
            boolean remove;
            synchronized (this.f25589b) {
                remove = mo17665e().remove(obj);
            }
            return remove;
        }

        public boolean removeAll(Collection<?> collection) {
            boolean removeAll;
            synchronized (this.f25589b) {
                removeAll = mo17665e().removeAll(collection);
            }
            return removeAll;
        }

        public boolean retainAll(Collection<?> collection) {
            boolean retainAll;
            synchronized (this.f25589b) {
                retainAll = mo17665e().retainAll(collection);
            }
            return retainAll;
        }

        @Override // java.util.Collection
        public int size() {
            int size;
            synchronized (this.f25589b) {
                size = mo17665e().size();
            }
            return size;
        }

        public Object[] toArray() {
            Object[] array;
            synchronized (this.f25589b) {
                array = mo17665e().toArray();
            }
            return array;
        }

        public SynchronizedCollection(Collection<E> collection, Object obj) {
            super(collection, obj);
        }

        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            synchronized (this.f25589b) {
                tArr2 = (T[]) mo17665e().toArray(tArr);
            }
            return tArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GwtIncompatible
    /* loaded from: classes2.dex */
    public static class SynchronizedEntry<K, V> extends SynchronizedObject implements Map.Entry<K, V> {
        public SynchronizedEntry(Map.Entry<K, V> entry, Object obj) {
            super(entry, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public Map.Entry<K, V> mo17665e() {
            return (Map.Entry) super.mo17665e();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            boolean equals;
            synchronized (this.f25589b) {
                equals = mo17665e().equals(obj);
            }
            return equals;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            K key;
            synchronized (this.f25589b) {
                key = mo17665e().getKey();
            }
            return key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            V value;
            synchronized (this.f25589b) {
                value = mo17665e().getValue();
            }
            return value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int hashCode;
            synchronized (this.f25589b) {
                hashCode = mo17665e().hashCode();
            }
            return hashCode;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V value;
            synchronized (this.f25589b) {
                value = mo17665e().setValue(v);
            }
            return value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SynchronizedList<E> extends SynchronizedCollection<E> implements List<E> {
        public SynchronizedList(List<E> list, Object obj) {
            super(list, obj);
        }

        @Override // java.util.List
        public void add(int i, E e) {
            synchronized (this.f25589b) {
                mo17665e().add(i, e);
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<? extends E> collection) {
            boolean addAll;
            synchronized (this.f25589b) {
                addAll = mo17665e().addAll(i, collection);
            }
            return addAll;
        }

        @Override // java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            boolean equals;
            if (obj == this) {
                return true;
            }
            synchronized (this.f25589b) {
                equals = mo17665e().equals(obj);
            }
            return equals;
        }

        @Override // java.util.List
        public E get(int i) {
            E e;
            synchronized (this.f25589b) {
                e = mo17665e().get(i);
            }
            return e;
        }

        @Override // java.util.Collection, java.util.List
        public int hashCode() {
            int hashCode;
            synchronized (this.f25589b) {
                hashCode = mo17665e().hashCode();
            }
            return hashCode;
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int indexOf;
            synchronized (this.f25589b) {
                indexOf = mo17665e().indexOf(obj);
            }
            return indexOf;
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int lastIndexOf;
            synchronized (this.f25589b) {
                lastIndexOf = mo17665e().lastIndexOf(obj);
            }
            return lastIndexOf;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator() {
            return mo17665e().listIterator();
        }

        @Override // java.util.List
        public E remove(int i) {
            E remove;
            synchronized (this.f25589b) {
                remove = mo17665e().remove(i);
            }
            return remove;
        }

        @Override // java.util.List
        public E set(int i, E e) {
            E e2;
            synchronized (this.f25589b) {
                e2 = mo17665e().set(i, e);
            }
            return e2;
        }

        @Override // java.util.List
        public List<E> subList(int i, int i2) {
            List<E> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17677b((List) mo17665e().subList(i, i2), this.f25589b);
            }
            return b;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public List<E> mo17665e() {
            return (List) super.mo17665e();
        }

        @Override // java.util.List
        public ListIterator<E> listIterator(int i) {
            return mo17665e().listIterator(i);
        }
    }

    /* loaded from: classes2.dex */
    private static class SynchronizedListMultimap<K, V> extends SynchronizedMultimap<K, V> implements ListMultimap<K, V> {
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        /* renamed from: b */
        public List<V> mo17666b(Object obj) {
            List<V> b;
            synchronized (this.f25589b) {
                b = mo17665e().mo17666b(obj);
            }
            return b;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public ListMultimap<K, V> mo17665e() {
            return (ListMultimap) super.mo17665e();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public List<V> get(K k) {
            List<V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17677b((List) mo17665e().get((ListMultimap<K, V>) k), this.f25589b);
            }
            return b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SynchronizedMap<K, V> extends SynchronizedObject implements Map<K, V> {

        /* renamed from: c */
        public transient Set<K> f25575c;

        /* renamed from: d */
        public transient Collection<V> f25576d;

        /* renamed from: e */
        public transient Set<Map.Entry<K, V>> f25577e;

        public SynchronizedMap(Map<K, V> map, Object obj) {
            super(map, obj);
        }

        @Override // java.util.Map
        public void clear() {
            synchronized (this.f25589b) {
                mo17665e().clear();
            }
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            boolean containsKey;
            synchronized (this.f25589b) {
                containsKey = mo17665e().containsKey(obj);
            }
            return containsKey;
        }

        public boolean containsValue(Object obj) {
            boolean containsValue;
            synchronized (this.f25589b) {
                containsValue = mo17665e().containsValue(obj);
            }
            return containsValue;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public Map<K, V> mo17665e() {
            return (Map) super.mo17665e();
        }

        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set;
            synchronized (this.f25589b) {
                if (this.f25577e == null) {
                    this.f25577e = Synchronized.m17675b((Set) mo17665e().entrySet(), this.f25589b);
                }
                set = this.f25577e;
            }
            return set;
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            boolean equals;
            if (obj == this) {
                return true;
            }
            synchronized (this.f25589b) {
                equals = mo17665e().equals(obj);
            }
            return equals;
        }

        public V get(Object obj) {
            V v;
            synchronized (this.f25589b) {
                v = mo17665e().get(obj);
            }
            return v;
        }

        @Override // java.util.Map
        public int hashCode() {
            int hashCode;
            synchronized (this.f25589b) {
                hashCode = mo17665e().hashCode();
            }
            return hashCode;
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            boolean isEmpty;
            synchronized (this.f25589b) {
                isEmpty = mo17665e().isEmpty();
            }
            return isEmpty;
        }

        @Override // java.util.Map
        public Set<K> keySet() {
            Set<K> set;
            synchronized (this.f25589b) {
                if (this.f25575c == null) {
                    this.f25575c = Synchronized.m17675b((Set) mo17665e().keySet(), this.f25589b);
                }
                set = this.f25575c;
            }
            return set;
        }

        @Override // java.util.Map
        public V put(K k, V v) {
            V put;
            synchronized (this.f25589b) {
                put = mo17665e().put(k, v);
            }
            return put;
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            synchronized (this.f25589b) {
                mo17665e().putAll(map);
            }
        }

        @Override // java.util.Map
        public V remove(Object obj) {
            V remove;
            synchronized (this.f25589b) {
                remove = mo17665e().remove(obj);
            }
            return remove;
        }

        @Override // java.util.Map
        public int size() {
            int size;
            synchronized (this.f25589b) {
                size = mo17665e().size();
            }
            return size;
        }

        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.f25589b) {
                if (this.f25576d == null) {
                    this.f25576d = Synchronized.m17673c(mo17665e().values(), this.f25589b);
                }
                collection = this.f25576d;
            }
            return collection;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SynchronizedMultimap<K, V> extends SynchronizedObject implements Multimap<K, V> {

        /* renamed from: c */
        public transient Set<K> f25578c;

        /* renamed from: d */
        public transient Collection<V> f25579d;

        /* renamed from: e */
        public transient Collection<Map.Entry<K, V>> f25580e;

        /* renamed from: f */
        public transient Map<K, Collection<V>> f25581f;

        @Override // com.google.common.collect.Multimap
        /* renamed from: a */
        public boolean mo17667a(Object obj, Object obj2) {
            boolean a;
            synchronized (this.f25589b) {
                a = mo17665e().mo17667a(obj, obj2);
            }
            return a;
        }

        /* renamed from: b */
        public Collection<V> mo17666b(Object obj) {
            Collection<V> b;
            synchronized (this.f25589b) {
                b = mo17665e().mo17666b(obj);
            }
            return b;
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            synchronized (this.f25589b) {
                mo17665e().clear();
            }
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(Object obj) {
            boolean containsKey;
            synchronized (this.f25589b) {
                containsKey = mo17665e().containsKey(obj);
            }
            return containsKey;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public Multimap<K, V> mo17665e() {
            return (Multimap) super.mo17665e();
        }

        @Override // com.google.common.collect.Multimap
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection;
            synchronized (this.f25589b) {
                if (this.f25580e == null) {
                    this.f25580e = Synchronized.m17671d(mo17665e().entries(), this.f25589b);
                }
                collection = this.f25580e;
            }
            return collection;
        }

        @Override // com.google.common.collect.Multimap
        public boolean equals(Object obj) {
            boolean equals;
            if (obj == this) {
                return true;
            }
            synchronized (this.f25589b) {
                equals = mo17665e().equals(obj);
            }
            return equals;
        }

        public Collection<V> get(K k) {
            Collection<V> d;
            synchronized (this.f25589b) {
                d = Synchronized.m17671d(mo17665e().get(k), this.f25589b);
            }
            return d;
        }

        @Override // com.google.common.collect.Multimap
        public int hashCode() {
            int hashCode;
            synchronized (this.f25589b) {
                hashCode = mo17665e().hashCode();
            }
            return hashCode;
        }

        @Override // com.google.common.collect.Multimap
        /* renamed from: i */
        public Map<K, Collection<V>> mo17630i() {
            Map<K, Collection<V>> map;
            synchronized (this.f25589b) {
                if (this.f25581f == null) {
                    this.f25581f = new SynchronizedAsMap(mo17665e().mo17630i(), this.f25589b);
                }
                map = this.f25581f;
            }
            return map;
        }

        @Override // com.google.common.collect.Multimap
        public boolean isEmpty() {
            boolean isEmpty;
            synchronized (this.f25589b) {
                isEmpty = mo17665e().isEmpty();
            }
            return isEmpty;
        }

        @Override // com.google.common.collect.Multimap
        public Set<K> keySet() {
            Set<K> set;
            synchronized (this.f25589b) {
                if (this.f25578c == null) {
                    this.f25578c = Synchronized.m17672c((Set) mo17665e().keySet(), this.f25589b);
                }
                set = this.f25578c;
            }
            return set;
        }

        @Override // com.google.common.collect.Multimap
        public boolean put(K k, V v) {
            boolean put;
            synchronized (this.f25589b) {
                put = mo17665e().put(k, v);
            }
            return put;
        }

        @Override // com.google.common.collect.Multimap
        public boolean remove(Object obj, Object obj2) {
            boolean remove;
            synchronized (this.f25589b) {
                remove = mo17665e().remove(obj, obj2);
            }
            return remove;
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            int size;
            synchronized (this.f25589b) {
                size = mo17665e().size();
            }
            return size;
        }

        @Override // com.google.common.collect.Multimap
        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.f25589b) {
                if (this.f25579d == null) {
                    this.f25579d = Synchronized.m17673c(mo17665e().values(), this.f25589b);
                }
                collection = this.f25579d;
            }
            return collection;
        }
    }

    /* loaded from: classes2.dex */
    private static class SynchronizedMultiset<E> extends SynchronizedCollection<E> implements Multiset<E> {

        /* renamed from: c */
        public transient Set<E> f25582c;

        /* renamed from: d */
        public transient Set<Multiset.Entry<E>> f25583d;

        @Override // com.google.common.collect.Multiset
        /* renamed from: a */
        public int mo17621a(Object obj) {
            int a;
            synchronized (this.f25589b) {
                a = mo17665e().mo17621a(obj);
            }
            return a;
        }

        @Override // com.google.common.collect.Multiset
        /* renamed from: b */
        public int mo17613b(Object obj, int i) {
            int b;
            synchronized (this.f25589b) {
                b = mo17665e().mo17613b(obj, i);
            }
            return b;
        }

        @Override // com.google.common.collect.Multiset
        /* renamed from: c */
        public int mo17611c(E e, int i) {
            int c;
            synchronized (this.f25589b) {
                c = mo17665e().mo17611c(e, i);
            }
            return c;
        }

        @Override // com.google.common.collect.Multiset
        public Set<Multiset.Entry<E>> entrySet() {
            Set<Multiset.Entry<E>> set;
            synchronized (this.f25589b) {
                if (this.f25583d == null) {
                    this.f25583d = Synchronized.m17672c((Set) mo17665e().entrySet(), this.f25589b);
                }
                set = this.f25583d;
            }
            return set;
        }

        @Override // java.util.Collection, com.google.common.collect.Multiset
        public boolean equals(Object obj) {
            boolean equals;
            if (obj == this) {
                return true;
            }
            synchronized (this.f25589b) {
                equals = mo17665e().equals(obj);
            }
            return equals;
        }

        @Override // com.google.common.collect.Multiset
        /* renamed from: f */
        public Set<E> mo17521f() {
            Set<E> set;
            synchronized (this.f25589b) {
                if (this.f25582c == null) {
                    this.f25582c = Synchronized.m17672c((Set) mo17665e().mo17521f(), this.f25589b);
                }
                set = this.f25582c;
            }
            return set;
        }

        @Override // java.util.Collection, com.google.common.collect.Multiset
        public int hashCode() {
            int hashCode;
            synchronized (this.f25589b) {
                hashCode = mo17665e().hashCode();
            }
            return hashCode;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public Multiset<E> mo17665e() {
            return (Multiset) super.mo17665e();
        }

        @Override // com.google.common.collect.Multiset
        /* renamed from: a */
        public int mo17620a(E e, int i) {
            int a;
            synchronized (this.f25589b) {
                a = mo17665e().mo17620a(e, i);
            }
            return a;
        }

        @Override // com.google.common.collect.Multiset
        /* renamed from: a */
        public boolean mo17619a(E e, int i, int i2) {
            boolean a;
            synchronized (this.f25589b) {
                a = mo17665e().mo17619a(e, i, i2);
            }
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class SynchronizedObject implements Serializable {

        /* renamed from: a */
        public final Object f25588a;

        /* renamed from: b */
        public final Object f25589b;

        public SynchronizedObject(Object obj, Object obj2) {
            Preconditions.m19035a(obj);
            this.f25588a = obj;
            this.f25589b = obj2 == null ? this : obj2;
        }

        /* renamed from: e */
        public Object mo17665e() {
            return this.f25588a;
        }

        public String toString() {
            String obj;
            synchronized (this.f25589b) {
                obj = this.f25588a.toString();
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
        @Override // java.util.Queue
        public E element() {
            E element;
            synchronized (this.f25589b) {
                element = mo17665e().element();
            }
            return element;
        }

        @Override // java.util.Queue
        public boolean offer(E e) {
            boolean offer;
            synchronized (this.f25589b) {
                offer = mo17665e().offer(e);
            }
            return offer;
        }

        @Override // java.util.Queue
        public E peek() {
            E peek;
            synchronized (this.f25589b) {
                peek = mo17665e().peek();
            }
            return peek;
        }

        @Override // java.util.Queue
        public E poll() {
            E poll;
            synchronized (this.f25589b) {
                poll = mo17665e().poll();
            }
            return poll;
        }

        @Override // java.util.Queue
        public E remove() {
            E remove;
            synchronized (this.f25589b) {
                remove = mo17665e().remove();
            }
            return remove;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public Queue<E> mo17665e() {
            return (Queue) super.mo17665e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SynchronizedRandomAccessList<E> extends SynchronizedList<E> implements RandomAccess {
        public SynchronizedRandomAccessList(List<E> list, Object obj) {
            super(list, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class SynchronizedSet<E> extends SynchronizedCollection<E> implements Set<E> {
        public SynchronizedSet(Set<E> set, Object obj) {
            super(set, obj);
        }

        public boolean equals(Object obj) {
            boolean equals;
            if (obj == this) {
                return true;
            }
            synchronized (this.f25589b) {
                equals = mo17665e().equals(obj);
            }
            return equals;
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int hashCode;
            synchronized (this.f25589b) {
                hashCode = mo17665e().hashCode();
            }
            return hashCode;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public Set<E> mo17665e() {
            return (Set) super.mo17665e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SynchronizedSetMultimap<K, V> extends SynchronizedMultimap<K, V> implements SetMultimap<K, V> {

        /* renamed from: g */
        public transient Set<Map.Entry<K, V>> f25590g;

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        /* renamed from: b */
        public Set<V> mo17666b(Object obj) {
            Set<V> b;
            synchronized (this.f25589b) {
                b = mo17665e().mo17666b(obj);
            }
            return b;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public SetMultimap<K, V> mo17665e() {
            return (SetMultimap) super.mo17665e();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap
        public Set<Map.Entry<K, V>> entries() {
            Set<Map.Entry<K, V>> set;
            synchronized (this.f25589b) {
                if (this.f25590g == null) {
                    this.f25590g = Synchronized.m17675b((Set) mo17665e().entries(), this.f25589b);
                }
                set = this.f25590g;
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public Set<V> get(K k) {
            Set<V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17675b((Set) mo17665e().get((SetMultimap<K, V>) k), this.f25589b);
            }
            return b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class SynchronizedSortedMap<K, V> extends SynchronizedMap<K, V> implements SortedMap<K, V> {
        public SynchronizedSortedMap(SortedMap<K, V> sortedMap, Object obj) {
            super(sortedMap, obj);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            Comparator<? super K> comparator;
            synchronized (this.f25589b) {
                comparator = mo17665e().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            K firstKey;
            synchronized (this.f25589b) {
                firstKey = mo17665e().firstKey();
            }
            return firstKey;
        }

        public SortedMap<K, V> headMap(K k) {
            SortedMap<K, V> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17680a((SortedMap) mo17665e().headMap(k), this.f25589b);
            }
            return a;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            K lastKey;
            synchronized (this.f25589b) {
                lastKey = mo17665e().lastKey();
            }
            return lastKey;
        }

        public SortedMap<K, V> subMap(K k, K k2) {
            SortedMap<K, V> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17680a((SortedMap) mo17665e().subMap(k, k2), this.f25589b);
            }
            return a;
        }

        public SortedMap<K, V> tailMap(K k) {
            SortedMap<K, V> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17680a((SortedMap) mo17665e().tailMap(k), this.f25589b);
            }
            return a;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public SortedMap<K, V> mo17665e() {
            return (SortedMap) super.mo17665e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class SynchronizedTable<R, C, V> extends SynchronizedObject implements Table<R, C, V> {
        @Override // com.google.common.collect.Table
        public void clear() {
            synchronized (this.f25589b) {
                mo17665e().clear();
            }
        }

        @Override // com.google.common.collect.Table
        public boolean containsValue(Object obj) {
            boolean containsValue;
            synchronized (this.f25589b) {
                containsValue = mo17665e().containsValue(obj);
            }
            return containsValue;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public Table<R, C, V> mo17665e() {
            return (Table) super.mo17665e();
        }

        @Override // com.google.common.collect.Table
        public boolean equals(Object obj) {
            boolean equals;
            if (this == obj) {
                return true;
            }
            synchronized (this.f25589b) {
                equals = mo17665e().equals(obj);
            }
            return equals;
        }

        @Override // com.google.common.collect.Table
        public int hashCode() {
            int hashCode;
            synchronized (this.f25589b) {
                hashCode = mo17665e().hashCode();
            }
            return hashCode;
        }

        @Override // com.google.common.collect.Table
        /* renamed from: n */
        public Map<C, Map<R, V>> mo17648n() {
            Map<C, Map<R, V>> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17684a(Maps.m18059a((Map) mo17665e().mo17648n(), (Function) new Function<Map<R, V>, Map<R, V>>() { // from class: com.google.common.collect.Synchronized.SynchronizedTable.2
                    /* renamed from: a */
                    public Map<R, V> apply(Map<R, V> map) {
                        return Synchronized.m17684a(map, SynchronizedTable.this.f25589b);
                    }
                }), this.f25589b);
            }
            return a;
        }

        @Override // com.google.common.collect.Table
        /* renamed from: o */
        public Set<Table.Cell<R, C, V>> mo17647o() {
            Set<Table.Cell<R, C, V>> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17675b((Set) mo17665e().mo17647o(), this.f25589b);
            }
            return b;
        }

        @Override // com.google.common.collect.Table
        /* renamed from: p */
        public Map<R, Map<C, V>> mo17641p() {
            Map<R, Map<C, V>> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17684a(Maps.m18059a((Map) mo17665e().mo17641p(), (Function) new Function<Map<C, V>, Map<C, V>>() { // from class: com.google.common.collect.Synchronized.SynchronizedTable.1
                    /* renamed from: a */
                    public Map<C, V> apply(Map<C, V> map) {
                        return Synchronized.m17684a(map, SynchronizedTable.this.f25589b);
                    }
                }), this.f25589b);
            }
            return a;
        }

        @Override // com.google.common.collect.Table
        public int size() {
            int size;
            synchronized (this.f25589b) {
                size = mo17665e().size();
            }
            return size;
        }

        @Override // com.google.common.collect.Table
        public Collection<V> values() {
            Collection<V> c;
            synchronized (this.f25589b) {
                c = Synchronized.m17673c(mo17665e().values(), this.f25589b);
            }
            return c;
        }
    }

    /* renamed from: c */
    public static <E> Collection<E> m17673c(Collection<E> collection, Object obj) {
        return new SynchronizedCollection(collection, obj);
    }

    /* renamed from: d */
    public static <E> Collection<E> m17671d(Collection<E> collection, Object obj) {
        if (collection instanceof SortedSet) {
            return m17674b((SortedSet) collection, obj);
        }
        if (collection instanceof Set) {
            return m17675b((Set) collection, obj);
        }
        if (collection instanceof List) {
            return m17677b((List) collection, obj);
        }
        return m17673c(collection, obj);
    }

    /* loaded from: classes2.dex */
    private static final class SynchronizedDeque<E> extends SynchronizedQueue<E> implements Deque<E> {
        @Override // java.util.Deque
        public void addFirst(E e) {
            synchronized (this.f25589b) {
                mo17665e().addFirst(e);
            }
        }

        @Override // java.util.Deque
        public void addLast(E e) {
            synchronized (this.f25589b) {
                mo17665e().addLast(e);
            }
        }

        @Override // java.util.Deque
        public Iterator<E> descendingIterator() {
            Iterator<E> descendingIterator;
            synchronized (this.f25589b) {
                descendingIterator = mo17665e().descendingIterator();
            }
            return descendingIterator;
        }

        @Override // java.util.Deque
        public E getFirst() {
            E first;
            synchronized (this.f25589b) {
                first = mo17665e().getFirst();
            }
            return first;
        }

        @Override // java.util.Deque
        public E getLast() {
            E last;
            synchronized (this.f25589b) {
                last = mo17665e().getLast();
            }
            return last;
        }

        @Override // java.util.Deque
        public boolean offerFirst(E e) {
            boolean offerFirst;
            synchronized (this.f25589b) {
                offerFirst = mo17665e().offerFirst(e);
            }
            return offerFirst;
        }

        @Override // java.util.Deque
        public boolean offerLast(E e) {
            boolean offerLast;
            synchronized (this.f25589b) {
                offerLast = mo17665e().offerLast(e);
            }
            return offerLast;
        }

        @Override // java.util.Deque
        public E peekFirst() {
            E peekFirst;
            synchronized (this.f25589b) {
                peekFirst = mo17665e().peekFirst();
            }
            return peekFirst;
        }

        @Override // java.util.Deque
        public E peekLast() {
            E peekLast;
            synchronized (this.f25589b) {
                peekLast = mo17665e().peekLast();
            }
            return peekLast;
        }

        @Override // java.util.Deque
        public E pollFirst() {
            E pollFirst;
            synchronized (this.f25589b) {
                pollFirst = mo17665e().pollFirst();
            }
            return pollFirst;
        }

        @Override // java.util.Deque
        public E pollLast() {
            E pollLast;
            synchronized (this.f25589b) {
                pollLast = mo17665e().pollLast();
            }
            return pollLast;
        }

        @Override // java.util.Deque
        public E pop() {
            E pop;
            synchronized (this.f25589b) {
                pop = mo17665e().pop();
            }
            return pop;
        }

        @Override // java.util.Deque
        public void push(E e) {
            synchronized (this.f25589b) {
                mo17665e().push(e);
            }
        }

        @Override // java.util.Deque
        public E removeFirst() {
            E removeFirst;
            synchronized (this.f25589b) {
                removeFirst = mo17665e().removeFirst();
            }
            return removeFirst;
        }

        @Override // java.util.Deque
        public boolean removeFirstOccurrence(Object obj) {
            boolean removeFirstOccurrence;
            synchronized (this.f25589b) {
                removeFirstOccurrence = mo17665e().removeFirstOccurrence(obj);
            }
            return removeFirstOccurrence;
        }

        @Override // java.util.Deque
        public E removeLast() {
            E removeLast;
            synchronized (this.f25589b) {
                removeLast = mo17665e().removeLast();
            }
            return removeLast;
        }

        @Override // java.util.Deque
        public boolean removeLastOccurrence(Object obj) {
            boolean removeLastOccurrence;
            synchronized (this.f25589b) {
                removeLastOccurrence = mo17665e().removeLastOccurrence(obj);
            }
            return removeLastOccurrence;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedQueue, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public Deque<E> mo17665e() {
            return (Deque) super.mo17665e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @GwtIncompatible
    @VisibleForTesting
    /* loaded from: classes2.dex */
    public static class SynchronizedNavigableMap<K, V> extends SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {

        /* renamed from: f */
        public transient NavigableSet<K> f25584f;

        /* renamed from: g */
        public transient NavigableMap<K, V> f25585g;

        /* renamed from: h */
        public transient NavigableSet<K> f25586h;

        public SynchronizedNavigableMap(NavigableMap<K, V> navigableMap, Object obj) {
            super(navigableMap, obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> ceilingEntry(K k) {
            Map.Entry<K, V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17676b(mo17665e().ceilingEntry(k), this.f25589b);
            }
            return b;
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            K ceilingKey;
            synchronized (this.f25589b) {
                ceilingKey = mo17665e().ceilingKey(k);
            }
            return ceilingKey;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            synchronized (this.f25589b) {
                if (this.f25584f == null) {
                    NavigableSet<K> a = Synchronized.m17682a((NavigableSet) mo17665e().descendingKeySet(), this.f25589b);
                    this.f25584f = a;
                    return a;
                }
                return this.f25584f;
            }
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            synchronized (this.f25589b) {
                if (this.f25585g == null) {
                    NavigableMap<K, V> a = Synchronized.m17683a((NavigableMap) mo17665e().descendingMap(), this.f25589b);
                    this.f25585g = a;
                    return a;
                }
                return this.f25585g;
            }
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> firstEntry() {
            Map.Entry<K, V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17676b(mo17665e().firstEntry(), this.f25589b);
            }
            return b;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> floorEntry(K k) {
            Map.Entry<K, V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17676b(mo17665e().floorEntry(k), this.f25589b);
            }
            return b;
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            K floorKey;
            synchronized (this.f25589b) {
                floorKey = mo17665e().floorKey(k);
            }
            return floorKey;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K k, boolean z) {
            NavigableMap<K, V> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17683a((NavigableMap) mo17665e().headMap(k, z), this.f25589b);
            }
            return a;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> higherEntry(K k) {
            Map.Entry<K, V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17676b(mo17665e().higherEntry(k), this.f25589b);
            }
            return b;
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            K higherKey;
            synchronized (this.f25589b) {
                higherKey = mo17665e().higherKey(k);
            }
            return higherKey;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lastEntry() {
            Map.Entry<K, V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17676b(mo17665e().lastEntry(), this.f25589b);
            }
            return b;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lowerEntry(K k) {
            Map.Entry<K, V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17676b(mo17665e().lowerEntry(k), this.f25589b);
            }
            return b;
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            K lowerKey;
            synchronized (this.f25589b) {
                lowerKey = mo17665e().lowerKey(k);
            }
            return lowerKey;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            synchronized (this.f25589b) {
                if (this.f25586h == null) {
                    NavigableSet<K> a = Synchronized.m17682a((NavigableSet) mo17665e().navigableKeySet(), this.f25589b);
                    this.f25586h = a;
                    return a;
                }
                return this.f25586h;
            }
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> pollFirstEntry() {
            Map.Entry<K, V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17676b(mo17665e().pollFirstEntry(), this.f25589b);
            }
            return b;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> pollLastEntry() {
            Map.Entry<K, V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17676b(mo17665e().pollLastEntry(), this.f25589b);
            }
            return b;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K k, boolean z, K k2, boolean z2) {
            NavigableMap<K, V> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17683a((NavigableMap) mo17665e().subMap(k, z, k2, z2), this.f25589b);
            }
            return a;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K k, boolean z) {
            NavigableMap<K, V> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17683a((NavigableMap) mo17665e().tailMap(k, z), this.f25589b);
            }
            return a;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public NavigableMap<K, V> mo17665e() {
            return (NavigableMap) super.mo17665e();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(K k) {
            return headMap(k, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(K k, K k2) {
            return subMap(k, true, k2, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(K k) {
            return tailMap(k, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class SynchronizedSortedSet<E> extends SynchronizedSet<E> implements SortedSet<E> {
        public SynchronizedSortedSet(SortedSet<E> sortedSet, Object obj) {
            super(sortedSet, obj);
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            Comparator<? super E> comparator;
            synchronized (this.f25589b) {
                comparator = mo17665e().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedSet
        public E first() {
            E first;
            synchronized (this.f25589b) {
                first = mo17665e().first();
            }
            return first;
        }

        public SortedSet<E> headSet(E e) {
            SortedSet<E> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17674b((SortedSet) mo17665e().headSet(e), this.f25589b);
            }
            return b;
        }

        @Override // java.util.SortedSet
        public E last() {
            E last;
            synchronized (this.f25589b) {
                last = mo17665e().last();
            }
            return last;
        }

        public SortedSet<E> subSet(E e, E e2) {
            SortedSet<E> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17674b((SortedSet) mo17665e().subSet(e, e2), this.f25589b);
            }
            return b;
        }

        public SortedSet<E> tailSet(E e) {
            SortedSet<E> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17674b((SortedSet) mo17665e().tailSet(e), this.f25589b);
            }
            return b;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public SortedSet<E> mo17665e() {
            return (SortedSet) super.mo17665e();
        }
    }

    /* loaded from: classes2.dex */
    private static class SynchronizedSortedSetMultimap<K, V> extends SynchronizedSetMultimap<K, V> implements SortedSetMultimap<K, V> {
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        /* renamed from: b */
        public SortedSet<V> mo17666b(Object obj) {
            SortedSet<V> b;
            synchronized (this.f25589b) {
                b = mo17665e().mo17666b(obj);
            }
            return b;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public SortedSetMultimap<K, V> mo17665e() {
            return (SortedSetMultimap) super.mo17665e();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public SortedSet<V> get(K k) {
            SortedSet<V> b;
            synchronized (this.f25589b) {
                b = Synchronized.m17674b((SortedSet) mo17665e().get((SortedSetMultimap<K, V>) k), this.f25589b);
            }
            return b;
        }
    }

    @VisibleForTesting
    /* renamed from: b */
    public static <E> Set<E> m17675b(Set<E> set, Object obj) {
        return new SynchronizedSet(set, obj);
    }

    /* renamed from: c */
    public static <E> Set<E> m17672c(Set<E> set, Object obj) {
        if (set instanceof SortedSet) {
            return m17674b((SortedSet) set, obj);
        }
        return m17675b((Set) set, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SynchronizedAsMapEntries<K, V> extends SynchronizedSet<Map.Entry<K, Collection<V>>> {
        public SynchronizedAsMapEntries(Set<Map.Entry<K, Collection<V>>> set, Object obj) {
            super(set, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            boolean a;
            synchronized (this.f25589b) {
                a = Maps.m18063a((Collection) mo17665e(), obj);
            }
            return a;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            boolean a;
            synchronized (this.f25589b) {
                a = Collections2.m18673a((Collection<?>) mo17665e(), collection);
            }
            return a;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            boolean a;
            if (obj == this) {
                return true;
            }
            synchronized (this.f25589b) {
                a = Sets.m17744a(mo17665e(), obj);
            }
            return a;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, Collection<V>>> iterator() {
            return new TransformedIterator<Map.Entry<K, Collection<V>>, Map.Entry<K, Collection<V>>>(super.iterator()) { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapEntries.1
                @Override // com.google.common.collect.TransformedIterator
                /* renamed from: a */
                public /* bridge */ /* synthetic */ Object mo17646a(Object obj) {
                    return m17670a((Map.Entry) ((Map.Entry) obj));
                }

                /* renamed from: a */
                public Map.Entry<K, Collection<V>> m17670a(final Map.Entry<K, Collection<V>> entry) {
                    return new ForwardingMapEntry<K, Collection<V>>() { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapEntries.1.1
                        @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
                        public Collection<V> getValue() {
                            return Synchronized.m17671d((Collection) entry.getValue(), SynchronizedAsMapEntries.this.f25589b);
                        }

                        @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
                        /* renamed from: q */
                        public Map.Entry<K, Collection<V>> mo16793q() {
                            return entry;
                        }
                    };
                }
            };
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean b;
            synchronized (this.f25589b) {
                b = Maps.m18040b(mo17665e(), obj);
            }
            return b;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            boolean a;
            synchronized (this.f25589b) {
                a = Iterators.m18277a((Iterator<?>) mo17665e().iterator(), collection);
            }
            return a;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            boolean b;
            synchronized (this.f25589b) {
                b = Iterators.m18268b((Iterator<?>) mo17665e().iterator(), collection);
            }
            return b;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            Object[] a;
            synchronized (this.f25589b) {
                a = ObjectArrays.m17891a(mo17665e());
            }
            return a;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            synchronized (this.f25589b) {
                tArr2 = (T[]) ObjectArrays.m17890a((Collection<?>) mo17665e(), (Object[]) tArr);
            }
            return tArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @GwtIncompatible
    @VisibleForTesting
    /* loaded from: classes2.dex */
    public static class SynchronizedNavigableSet<E> extends SynchronizedSortedSet<E> implements NavigableSet<E> {

        /* renamed from: c */
        public transient NavigableSet<E> f25587c;

        public SynchronizedNavigableSet(NavigableSet<E> navigableSet, Object obj) {
            super(navigableSet, obj);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e) {
            E ceiling;
            synchronized (this.f25589b) {
                ceiling = mo17665e().ceiling(e);
            }
            return ceiling;
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return mo17665e().descendingIterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            synchronized (this.f25589b) {
                if (this.f25587c == null) {
                    NavigableSet<E> a = Synchronized.m17682a((NavigableSet) mo17665e().descendingSet(), this.f25589b);
                    this.f25587c = a;
                    return a;
                }
                return this.f25587c;
            }
        }

        @Override // java.util.NavigableSet
        public E floor(E e) {
            E floor;
            synchronized (this.f25589b) {
                floor = mo17665e().floor(e);
            }
            return floor;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E e, boolean z) {
            NavigableSet<E> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17682a((NavigableSet) mo17665e().headSet(e, z), this.f25589b);
            }
            return a;
        }

        @Override // java.util.NavigableSet
        public E higher(E e) {
            E higher;
            synchronized (this.f25589b) {
                higher = mo17665e().higher(e);
            }
            return higher;
        }

        @Override // java.util.NavigableSet
        public E lower(E e) {
            E lower;
            synchronized (this.f25589b) {
                lower = mo17665e().lower(e);
            }
            return lower;
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            E pollFirst;
            synchronized (this.f25589b) {
                pollFirst = mo17665e().pollFirst();
            }
            return pollFirst;
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            E pollLast;
            synchronized (this.f25589b) {
                pollLast = mo17665e().pollLast();
            }
            return pollLast;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2) {
            NavigableSet<E> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17682a((NavigableSet) mo17665e().subSet(e, z, e2, z2), this.f25589b);
            }
            return a;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E e, boolean z) {
            NavigableSet<E> a;
            synchronized (this.f25589b) {
                a = Synchronized.m17682a((NavigableSet) mo17665e().tailSet(e, z), this.f25589b);
            }
            return a;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* renamed from: e */
        public NavigableSet<E> mo17665e() {
            return (NavigableSet) super.mo17665e();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> headSet(E e) {
            return headSet(e, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> tailSet(E e) {
            return tailSet(e, true);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> subSet(E e, E e2) {
            return subSet(e, true, e2, false);
        }
    }

    /* renamed from: b */
    public static <E> SortedSet<E> m17674b(SortedSet<E> sortedSet, Object obj) {
        return new SynchronizedSortedSet(sortedSet, obj);
    }

    /* renamed from: b */
    public static <E> List<E> m17677b(List<E> list, Object obj) {
        return list instanceof RandomAccess ? new SynchronizedRandomAccessList(list, obj) : new SynchronizedList(list, obj);
    }

    @GwtIncompatible
    /* renamed from: b */
    public static <K, V> Map.Entry<K, V> m17676b(Map.Entry<K, V> entry, Object obj) {
        if (entry == null) {
            return null;
        }
        return new SynchronizedEntry(entry, obj);
    }

    @VisibleForTesting
    /* renamed from: a */
    public static <K, V> Map<K, V> m17684a(Map<K, V> map, Object obj) {
        return new SynchronizedMap(map, obj);
    }

    /* renamed from: a */
    public static <K, V> SortedMap<K, V> m17680a(SortedMap<K, V> sortedMap, Object obj) {
        return new SynchronizedSortedMap(sortedMap, obj);
    }

    @GwtIncompatible
    /* renamed from: a */
    public static <E> NavigableSet<E> m17682a(NavigableSet<E> navigableSet, Object obj) {
        return new SynchronizedNavigableSet(navigableSet, obj);
    }

    @GwtIncompatible
    /* renamed from: a */
    public static <K, V> NavigableMap<K, V> m17683a(NavigableMap<K, V> navigableMap, Object obj) {
        return new SynchronizedNavigableMap(navigableMap, obj);
    }
}
