package tencent.p092c9;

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
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.c9.d */
/* loaded from: classes.dex */
public abstract class AbstractMapBasedMultimap<K, V> extends AbstractMultimap<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* renamed from: d */
    public transient Map<K, Collection<V>> f6668d;

    /* renamed from: e */
    public transient int f6669e;

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$a */
    /* loaded from: classes.dex */
    public class C1285a extends AbstractMapBasedMultimap<K, V>.AbstractC1289c<V> {
        public C1285a(AbstractMapBasedMultimap dVar) {
            super();
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$b */
    /* loaded from: classes.dex */
    public class C1286b extends AbstractC1302e0<K, Collection<V>> {

        /* renamed from: c */
        public final transient Map<K, Collection<V>> f6670c;

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: tencent.c9.d$b$a */
        /* loaded from: classes.dex */
        public class C1287a extends AbstractC1283b0<K, Collection<V>> {
            public C1287a() {
            }

            @Override // tencent.p092c9.AbstractC1283b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                Set<Map.Entry<K, Collection<V>>> entrySet = C1286b.this.f6670c.entrySet();
                Objects.requireNonNull(entrySet);
                try {
                    return entrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return new C1288b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                Collection<V> collection;
                if (!contains(obj)) {
                    return false;
                }
                AbstractMapBasedMultimap dVar = AbstractMapBasedMultimap.this;
                Object key = ((Map.Entry) obj).getKey();
                Map<K, Collection<V>> map = dVar.f6668d;
                Objects.requireNonNull(map);
                try {
                    collection = map.remove(key);
                } catch (ClassCastException | NullPointerException unused) {
                    collection = null;
                }
                Collection<V> collection2 = collection;
                if (collection2 == null) {
                    return true;
                }
                int size = collection2.size();
                collection2.clear();
                dVar.f6669e -= size;
                return true;
            }
        }

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: tencent.c9.d$b$b */
        /* loaded from: classes.dex */
        public class C1288b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* renamed from: a */
            public final Iterator<Map.Entry<K, Collection<V>>> f6671a;
            @NullableDecl

            /* renamed from: b */
            public Collection<V> f6672b;

            public C1288b() {
                this.f6671a = C1286b.this.f6670c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f6671a.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry<K, Collection<V>> next = this.f6671a.next();
                this.f6672b = next.getValue();
                return C1286b.this.m9470a(next);
            }

            @Override // java.util.Iterator
            public void remove() {
                AnimatorSetCompat.m2328n(this.f6672b != null);
                this.f6671a.remove();
                AbstractMapBasedMultimap.this.f6669e -= this.f6672b.size();
                this.f6672b.clear();
                this.f6672b = null;
            }
        }

        public C1286b(Map<K, Collection<V>> map) {
            this.f6670c = map;
        }

        /* renamed from: a */
        public Map.Entry<K, Collection<V>> m9470a(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return new ImmutableEntry(key, AbstractMapBasedMultimap.this.mo9471i(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            Map<K, Collection<V>> map = this.f6670c;
            AbstractMapBasedMultimap dVar = AbstractMapBasedMultimap.this;
            if (map == dVar.f6668d) {
                dVar.clear();
                return;
            }
            C1288b bVar = new C1288b();
            while (bVar.hasNext()) {
                bVar.next();
                bVar.remove();
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            Map<K, Collection<V>> map = this.f6670c;
            Objects.requireNonNull(map);
            try {
                return map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(@NullableDecl Object obj) {
            return this == obj || this.f6670c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Collection<V> collection;
            Map<K, Collection<V>> map = this.f6670c;
            Objects.requireNonNull(map);
            try {
                collection = map.get(obj);
            } catch (ClassCastException | NullPointerException unused) {
                collection = null;
            }
            Collection<V> collection2 = collection;
            if (collection2 == null) {
                return null;
            }
            return AbstractMapBasedMultimap.this.mo9471i(obj, collection2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f6670c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            AbstractMapBasedMultimap dVar = AbstractMapBasedMultimap.this;
            Set<K> set = dVar.f6689a;
            if (set != null) {
                return set;
            }
            Set<K> d = dVar.mo9398d();
            dVar.f6689a = d;
            return d;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            Collection<V> remove = this.f6670c.remove(obj);
            if (remove == null) {
                return null;
            }
            Collection<V> h = AbstractMapBasedMultimap.this.mo9453h();
            h.addAll(remove);
            AbstractMapBasedMultimap.this.f6669e -= remove.size();
            remove.clear();
            return h;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f6670c.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f6670c.toString();
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$c */
    /* loaded from: classes.dex */
    public abstract class AbstractC1289c<T> implements Iterator<T> {

        /* renamed from: a */
        public final Iterator<Map.Entry<K, Collection<V>>> f6673a;
        @NullableDecl

        /* renamed from: b */
        public K f6674b = null;
        @MonotonicNonNullDecl

        /* renamed from: c */
        public Collection<V> f6675c = null;

        /* renamed from: d */
        public Iterator<V> f6676d = EnumC1337z.INSTANCE;

        public AbstractC1289c() {
            this.f6673a = AbstractMapBasedMultimap.this.f6668d.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6673a.hasNext() || this.f6676d.hasNext();
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            if (!this.f6676d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f6673a.next();
                this.f6674b = next.getKey();
                Collection<V> value = next.getValue();
                this.f6675c = value;
                this.f6676d = value.iterator();
            }
            return this.f6676d.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f6676d.remove();
            if (this.f6675c.isEmpty()) {
                this.f6673a.remove();
            }
            AbstractMapBasedMultimap.m9472g(AbstractMapBasedMultimap.this);
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$d */
    /* loaded from: classes.dex */
    public class C1290d extends C1284c0<K, Collection<V>> {

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: tencent.c9.d$d$a */
        /* loaded from: classes.dex */
        public class C1291a implements Iterator<K> {
            @NullableDecl

            /* renamed from: a */
            public Map.Entry<K, Collection<V>> f6677a;

            /* renamed from: b */
            public final /* synthetic */ Iterator f6678b;

            public C1291a(Iterator it) {
                this.f6678b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f6678b.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f6678b.next();
                this.f6677a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                AnimatorSetCompat.m2328n(this.f6677a != null);
                Collection<V> value = this.f6677a.getValue();
                this.f6678b.remove();
                AbstractMapBasedMultimap.this.f6669e -= value.size();
                value.clear();
                this.f6677a = null;
            }
        }

        public C1290d(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Iterator<K> it = iterator();
            while (true) {
                C1291a aVar = (C1291a) it;
                if (aVar.hasNext()) {
                    aVar.next();
                    aVar.remove();
                } else {
                    return;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.f6667a.keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@NullableDecl Object obj) {
            return this == obj || this.f6667a.keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.f6667a.keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new C1291a(this.f6667a.entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int i;
            Collection collection = (Collection) this.f6667a.remove(obj);
            if (collection != null) {
                i = collection.size();
                collection.clear();
                AbstractMapBasedMultimap.this.f6669e -= i;
            } else {
                i = 0;
            }
            return i > 0;
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$e */
    /* loaded from: classes.dex */
    public class C1292e extends AbstractMapBasedMultimap<K, V>.C1295h implements NavigableMap<K, Collection<V>> {
        public C1292e(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // tencent.p092c9.AbstractMapBasedMultimap.C1295h
        /* renamed from: b */
        public SortedSet mo9465b() {
            return new C1293f(mo9463d());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k) {
            Map.Entry<K, Collection<V>> ceilingEntry = mo9463d().ceilingEntry(k);
            if (ceilingEntry == null) {
                return null;
            }
            return m9470a(ceilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            return mo9463d().ceilingKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return ((C1292e) descendingMap()).navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new C1292e(mo9463d().descendingMap());
        }

        /* renamed from: e */
        public NavigableSet<K> keySet() {
            SortedSet<K> sortedSet = this.f6679d;
            if (sortedSet == null) {
                sortedSet = mo9465b();
                this.f6679d = sortedSet;
            }
            return (NavigableSet) sortedSet;
        }

        /* renamed from: f */
        public Map.Entry<K, Collection<V>> m9468f(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> h = AbstractMapBasedMultimap.this.mo9453h();
            h.addAll(next.getValue());
            it.remove();
            K key = next.getKey();
            Objects.requireNonNull((AbstractListMultimap) AbstractMapBasedMultimap.this);
            return new ImmutableEntry(key, Collections.unmodifiableList((List) h));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> firstEntry = mo9463d().firstEntry();
            if (firstEntry == null) {
                return null;
            }
            return m9470a(firstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k) {
            Map.Entry<K, Collection<V>> floorEntry = mo9463d().floorEntry(k);
            if (floorEntry == null) {
                return null;
            }
            return m9470a(floorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            return mo9463d().floorKey(k);
        }

        /* renamed from: g */
        public NavigableMap<K, Collection<V>> mo9463d() {
            return (NavigableMap) ((SortedMap) this.f6670c);
        }

        @Override // tencent.p092c9.AbstractMapBasedMultimap.C1295h, java.util.SortedMap, java.util.NavigableMap
        public SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k) {
            Map.Entry<K, Collection<V>> higherEntry = mo9463d().higherEntry(k);
            if (higherEntry == null) {
                return null;
            }
            return m9470a(higherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            return mo9463d().higherKey(k);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> lastEntry = mo9463d().lastEntry();
            if (lastEntry == null) {
                return null;
            }
            return m9470a(lastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k) {
            Map.Entry<K, Collection<V>> lowerEntry = mo9463d().lowerEntry(k);
            if (lowerEntry == null) {
                return null;
            }
            return m9470a(lowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            return mo9463d().lowerKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return m9468f(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return m9468f(((AbstractC1302e0) descendingMap()).entrySet().iterator());
        }

        @Override // tencent.p092c9.AbstractMapBasedMultimap.C1295h, java.util.SortedMap, java.util.NavigableMap
        public SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // tencent.p092c9.AbstractMapBasedMultimap.C1295h, java.util.SortedMap, java.util.NavigableMap
        public SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k, boolean z) {
            return new C1292e(mo9463d().headMap(k, z));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k, boolean z, K k2, boolean z2) {
            return new C1292e(mo9463d().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k, boolean z) {
            return new C1292e(mo9463d().tailMap(k, z));
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$f */
    /* loaded from: classes.dex */
    public class C1293f extends AbstractMapBasedMultimap<K, V>.C1296i implements NavigableSet<K> {
        public C1293f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k) {
            return mo9462f().ceilingKey(k);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return ((C1290d) descendingSet()).iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new C1293f(mo9462f().descendingMap());
        }

        @Override // java.util.NavigableSet
        public K floor(K k) {
            return mo9462f().floorKey(k);
        }

        /* renamed from: g */
        public NavigableMap<K, Collection<V>> mo9462f() {
            return (NavigableMap) ((SortedMap) this.f6667a);
        }

        @Override // tencent.p092c9.AbstractMapBasedMultimap.C1296i, java.util.SortedSet, java.util.NavigableSet
        public SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        public K higher(K k) {
            return mo9462f().higherKey(k);
        }

        @Override // java.util.NavigableSet
        public K lower(K k) {
            return mo9462f().lowerKey(k);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            C1290d.C1291a aVar = (C1290d.C1291a) iterator();
            if (!aVar.hasNext()) {
                return null;
            }
            K k = (K) aVar.next();
            aVar.remove();
            return k;
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            C1290d.C1291a aVar = (C1290d.C1291a) descendingIterator();
            if (!aVar.hasNext()) {
                return null;
            }
            K k = (K) aVar.next();
            aVar.remove();
            return k;
        }

        @Override // tencent.p092c9.AbstractMapBasedMultimap.C1296i, java.util.SortedSet, java.util.NavigableSet
        public SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // tencent.p092c9.AbstractMapBasedMultimap.C1296i, java.util.SortedSet, java.util.NavigableSet
        public SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k, boolean z) {
            return new C1293f(mo9462f().headMap(k, z));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k, boolean z, K k2, boolean z2) {
            return new C1293f(mo9462f().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k, boolean z) {
            return new C1293f(mo9462f().tailMap(k, z));
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$g */
    /* loaded from: classes.dex */
    public class C1294g extends AbstractMapBasedMultimap<K, V>.C1299k implements RandomAccess {
        public C1294g(@NullableDecl AbstractMapBasedMultimap dVar, K k, @NullableDecl List<V> list, AbstractMapBasedMultimap<K, V>.C1297j jVar) {
            super(k, list, jVar);
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$h */
    /* loaded from: classes.dex */
    public class C1295h extends AbstractMapBasedMultimap<K, V>.C1286b implements SortedMap<K, Collection<V>> {
        @MonotonicNonNullDecl

        /* renamed from: d */
        public SortedSet<K> f6679d;

        public C1295h(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        /* renamed from: b */
        public SortedSet<K> mo9465b() {
            return new C1296i(mo9463d());
        }

        /* renamed from: c */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f6679d;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> b = mo9465b();
            this.f6679d = b;
            return b;
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return mo9463d().comparator();
        }

        /* renamed from: d */
        public SortedMap<K, Collection<V>> mo9463d() {
            return (SortedMap) this.f6670c;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo9463d().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k) {
            return new C1295h(mo9463d().headMap(k));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo9463d().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k, K k2) {
            return new C1295h(mo9463d().subMap(k, k2));
        }

        public SortedMap<K, Collection<V>> tailMap(K k) {
            return new C1295h(mo9463d().tailMap(k));
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$i */
    /* loaded from: classes.dex */
    public class C1296i extends AbstractMapBasedMultimap<K, V>.C1290d implements SortedSet<K> {
        public C1296i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return mo9462f().comparator();
        }

        /* renamed from: f */
        public SortedMap<K, Collection<V>> mo9462f() {
            return (SortedMap) this.f6667a;
        }

        @Override // java.util.SortedSet
        public K first() {
            return mo9462f().firstKey();
        }

        public SortedSet<K> headSet(K k) {
            return new C1296i(mo9462f().headMap(k));
        }

        @Override // java.util.SortedSet
        public K last() {
            return mo9462f().lastKey();
        }

        public SortedSet<K> subSet(K k, K k2) {
            return new C1296i(mo9462f().subMap(k, k2));
        }

        public SortedSet<K> tailSet(K k) {
            return new C1296i(mo9462f().tailMap(k));
        }
    }

    public AbstractMapBasedMultimap(Map<K, Collection<V>> map) {
        AnimatorSetCompat.m2346e(map.isEmpty());
        this.f6668d = map;
    }

    /* renamed from: f */
    public static /* synthetic */ int m9473f(AbstractMapBasedMultimap dVar) {
        int i = dVar.f6669e;
        dVar.f6669e = i + 1;
        return i;
    }

    /* renamed from: g */
    public static /* synthetic */ int m9472g(AbstractMapBasedMultimap dVar) {
        int i = dVar.f6669e;
        dVar.f6669e = i - 1;
        return i;
    }

    @Override // tencent.p092c9.Multimap
    public void clear() {
        for (Collection<V> collection : this.f6668d.values()) {
            collection.clear();
        }
        this.f6668d.clear();
        this.f6669e = 0;
    }

    @Override // tencent.p092c9.AbstractMultimap
    /* renamed from: e */
    public Iterator<V> mo9397e() {
        return new C1285a(this);
    }

    /* renamed from: h */
    public abstract Collection<V> mo9453h();

    /* renamed from: i */
    public abstract Collection<V> mo9471i(@NullableDecl K k, Collection<V> collection);

    @Override // tencent.p092c9.Multimap
    public int size() {
        return this.f6669e;
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$k */
    /* loaded from: classes.dex */
    public class C1299k extends AbstractMapBasedMultimap<K, V>.C1297j implements List<V> {

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: tencent.c9.d$k$a */
        /* loaded from: classes.dex */
        public class C1300a extends AbstractMapBasedMultimap<K, V>.C1297j.C1298a implements ListIterator<V> {
            public C1300a() {
                super();
            }

            @Override // java.util.ListIterator
            public void add(V v) {
                boolean isEmpty = C1299k.this.isEmpty();
                m9457b().add(v);
                AbstractMapBasedMultimap.m9473f(AbstractMapBasedMultimap.this);
                if (isEmpty) {
                    C1299k.this.m9461f();
                }
            }

            /* renamed from: b */
            public final ListIterator<V> m9457b() {
                m9458a();
                return (ListIterator) this.f6684a;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m9457b().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m9457b().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return m9457b().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m9457b().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v) {
                m9457b().set(v);
            }

            public C1300a(int i) {
                super(((List) C1299k.this.f6681b).listIterator(i));
            }
        }

        public C1299k(@NullableDecl K k, List<V> list, @NullableDecl AbstractMapBasedMultimap<K, V>.C1297j jVar) {
            super(k, list, jVar);
        }

        @Override // java.util.List
        public void add(int i, V v) {
            m9460g();
            boolean isEmpty = this.f6681b.isEmpty();
            ((List) this.f6681b).add(i, v);
            AbstractMapBasedMultimap.m9473f(AbstractMapBasedMultimap.this);
            if (isEmpty) {
                m9461f();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = ((List) this.f6681b).addAll(i, collection);
            if (addAll) {
                int size2 = this.f6681b.size();
                AbstractMapBasedMultimap dVar = AbstractMapBasedMultimap.this;
                dVar.f6669e = (size2 - size) + dVar.f6669e;
                if (size == 0) {
                    m9461f();
                }
            }
            return addAll;
        }

        @Override // java.util.List
        public V get(int i) {
            m9460g();
            return (V) ((List) this.f6681b).get(i);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m9460g();
            return ((List) this.f6681b).indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m9460g();
            return ((List) this.f6681b).lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            m9460g();
            return new C1300a();
        }

        @Override // java.util.List
        public V remove(int i) {
            m9460g();
            V v = (V) ((List) this.f6681b).remove(i);
            AbstractMapBasedMultimap.m9472g(AbstractMapBasedMultimap.this);
            m9459h();
            return v;
        }

        @Override // java.util.List
        public V set(int i, V v) {
            m9460g();
            return (V) ((List) this.f6681b).set(i, v);
        }

        @Override // java.util.List
        public List<V> subList(int i, int i2) {
            m9460g();
            AbstractMapBasedMultimap dVar = AbstractMapBasedMultimap.this;
            K k = this.f6680a;
            List subList = ((List) this.f6681b).subList(i, i2);
            AbstractMapBasedMultimap<K, V>.C1297j jVar = this.f6682c;
            if (jVar == null) {
                jVar = this;
            }
            Objects.requireNonNull(dVar);
            return subList instanceof RandomAccess ? new C1294g(dVar, k, subList, jVar) : new C1299k(k, subList, jVar);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i) {
            m9460g();
            return new C1300a(i);
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: tencent.c9.d$j */
    /* loaded from: classes.dex */
    public class C1297j extends AbstractCollection<V> {
        @NullableDecl

        /* renamed from: a */
        public final K f6680a;

        /* renamed from: b */
        public Collection<V> f6681b;
        @NullableDecl

        /* renamed from: c */
        public final AbstractMapBasedMultimap<K, V>.C1297j f6682c;
        @NullableDecl

        /* renamed from: d */
        public final Collection<V> f6683d;

        public C1297j(@NullableDecl K k, Collection<V> collection, @NullableDecl AbstractMapBasedMultimap<K, V>.C1297j jVar) {
            this.f6680a = k;
            this.f6681b = collection;
            this.f6682c = jVar;
            this.f6683d = jVar == null ? null : jVar.f6681b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v) {
            m9460g();
            boolean isEmpty = this.f6681b.isEmpty();
            boolean add = this.f6681b.add(v);
            if (add) {
                AbstractMapBasedMultimap.m9473f(AbstractMapBasedMultimap.this);
                if (isEmpty) {
                    m9461f();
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
            boolean addAll = this.f6681b.addAll(collection);
            if (addAll) {
                int size2 = this.f6681b.size();
                AbstractMapBasedMultimap dVar = AbstractMapBasedMultimap.this;
                dVar.f6669e = (size2 - size) + dVar.f6669e;
                if (size == 0) {
                    m9461f();
                }
            }
            return addAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size != 0) {
                this.f6681b.clear();
                AbstractMapBasedMultimap.this.f6669e -= size;
                m9459h();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m9460g();
            return this.f6681b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            m9460g();
            return this.f6681b.containsAll(collection);
        }

        @Override // java.util.Collection
        public boolean equals(@NullableDecl Object obj) {
            if (obj == this) {
                return true;
            }
            m9460g();
            return this.f6681b.equals(obj);
        }

        /* renamed from: f */
        public void m9461f() {
            AbstractMapBasedMultimap<K, V>.C1297j jVar = this.f6682c;
            if (jVar != null) {
                jVar.m9461f();
            } else {
                AbstractMapBasedMultimap.this.f6668d.put(this.f6680a, this.f6681b);
            }
        }

        /* renamed from: g */
        public void m9460g() {
            Collection<V> collection;
            AbstractMapBasedMultimap<K, V>.C1297j jVar = this.f6682c;
            if (jVar != null) {
                jVar.m9460g();
                if (this.f6682c.f6681b != this.f6683d) {
                    throw new ConcurrentModificationException();
                }
            } else if (this.f6681b.isEmpty() && (collection = AbstractMapBasedMultimap.this.f6668d.get(this.f6680a)) != null) {
                this.f6681b = collection;
            }
        }

        /* renamed from: h */
        public void m9459h() {
            AbstractMapBasedMultimap<K, V>.C1297j jVar = this.f6682c;
            if (jVar != null) {
                jVar.m9459h();
            } else if (this.f6681b.isEmpty()) {
                AbstractMapBasedMultimap.this.f6668d.remove(this.f6680a);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            m9460g();
            return this.f6681b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            m9460g();
            return new C1298a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m9460g();
            boolean remove = this.f6681b.remove(obj);
            if (remove) {
                AbstractMapBasedMultimap.m9472g(AbstractMapBasedMultimap.this);
                m9459h();
            }
            return remove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean removeAll = this.f6681b.removeAll(collection);
            if (removeAll) {
                int size2 = this.f6681b.size();
                AbstractMapBasedMultimap dVar = AbstractMapBasedMultimap.this;
                dVar.f6669e = (size2 - size) + dVar.f6669e;
                m9459h();
            }
            return removeAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Objects.requireNonNull(collection);
            int size = size();
            boolean retainAll = this.f6681b.retainAll(collection);
            if (retainAll) {
                int size2 = this.f6681b.size();
                AbstractMapBasedMultimap dVar = AbstractMapBasedMultimap.this;
                dVar.f6669e = (size2 - size) + dVar.f6669e;
                m9459h();
            }
            return retainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m9460g();
            return this.f6681b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m9460g();
            return this.f6681b.toString();
        }

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: tencent.c9.d$j$a */
        /* loaded from: classes.dex */
        public class C1298a implements Iterator<V> {

            /* renamed from: a */
            public final Iterator<V> f6684a;

            /* renamed from: b */
            public final Collection<V> f6685b;

            public C1298a() {
                Iterator<V> it;
                Collection<V> collection = C1297j.this.f6681b;
                this.f6685b = collection;
                if (collection instanceof List) {
                    it = ((List) collection).listIterator();
                } else {
                    it = collection.iterator();
                }
                this.f6684a = it;
            }

            /* renamed from: a */
            public void m9458a() {
                C1297j.this.m9460g();
                if (C1297j.this.f6681b != this.f6685b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m9458a();
                return this.f6684a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                m9458a();
                return this.f6684a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f6684a.remove();
                AbstractMapBasedMultimap.m9472g(AbstractMapBasedMultimap.this);
                C1297j.this.m9459h();
            }

            public C1298a(Iterator<V> it) {
                this.f6685b = C1297j.this.f6681b;
                this.f6684a = it;
            }
        }
    }
}
