package androidx.collection;

import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class MapCollections<K, V> {
    @Nullable

    /* renamed from: a */
    public MapCollections<K, V>.EntrySet f1553a;
    @Nullable

    /* renamed from: b */
    public MapCollections<K, V>.KeySet f1554b;
    @Nullable

    /* renamed from: c */
    public MapCollections<K, V>.ValuesCollection f1555c;

    /* loaded from: classes.dex */
    final class ArrayIterator<T> implements Iterator<T> {

        /* renamed from: a */
        public final int f1556a;

        /* renamed from: b */
        public int f1557b;

        /* renamed from: c */
        public int f1558c;

        /* renamed from: d */
        public boolean f1559d = false;

        public ArrayIterator(int i) {
            this.f1556a = i;
            this.f1557b = MapCollections.this.mo41436c();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1558c < this.f1557b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) MapCollections.this.mo41447a(this.f1558c, this.f1556a);
                this.f1558c++;
                this.f1559d = true;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f1559d) {
                this.f1558c--;
                this.f1557b--;
                this.f1559d = false;
                MapCollections.this.mo41448a(this.f1558c);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes.dex */
    final class EntrySet implements Set<Map.Entry<K, V>> {
        public EntrySet() {
        }

        /* renamed from: a */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int c = MapCollections.this.mo41436c();
            for (Map.Entry<K, V> entry : collection) {
                MapCollections.this.mo41444a((MapCollections) entry.getKey(), (K) entry.getValue());
            }
            return c != MapCollections.this.mo41436c();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            MapCollections.this.mo41449a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int a = MapCollections.this.mo41445a(entry.getKey());
            if (a < 0) {
                return false;
            }
            return ContainerHelpers.m41475a(MapCollections.this.mo41447a(a, 1), entry.getValue());
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return MapCollections.m41442a((Set) this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int c = MapCollections.this.mo41436c() - 1; c >= 0; c--) {
                Object a = MapCollections.this.mo41447a(c, 0);
                Object a2 = MapCollections.this.mo41447a(c, 1);
                i += (a == null ? 0 : a.hashCode()) ^ (a2 == null ? 0 : a2.hashCode());
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return MapCollections.this.mo41436c() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new MapIterator();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return MapCollections.this.mo41436c();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes.dex */
    final class KeySet implements Set<K> {
        public KeySet() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            MapCollections.this.mo41449a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return MapCollections.this.mo41445a(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return MapCollections.m41443a((Map) MapCollections.this.mo41440b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return MapCollections.m41442a((Set) this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int c = MapCollections.this.mo41436c() - 1; c >= 0; c--) {
                Object a = MapCollections.this.mo41447a(c, 0);
                i += a == null ? 0 : a.hashCode();
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return MapCollections.this.mo41436c() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new ArrayIterator(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int a = MapCollections.this.mo41445a(obj);
            if (a < 0) {
                return false;
            }
            MapCollections.this.mo41448a(a);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return MapCollections.m41437b(MapCollections.this.mo41440b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return MapCollections.m41435c(MapCollections.this.mo41440b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return MapCollections.this.mo41436c();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return MapCollections.this.m41439b(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapCollections.this.m41441a(tArr, 0);
        }
    }

    /* loaded from: classes.dex */
    final class MapIterator implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a */
        public int f1560a;

        /* renamed from: c */
        public boolean f1562c = false;

        /* renamed from: b */
        public int f1561b = -1;

        public MapIterator() {
            this.f1560a = MapCollections.this.mo41436c() - 1;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f1562c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else if (!(obj instanceof Map.Entry)) {
                return false;
            } else {
                Map.Entry entry = (Map.Entry) obj;
                return ContainerHelpers.m41475a(entry.getKey(), MapCollections.this.mo41447a(this.f1561b, 0)) && ContainerHelpers.m41475a(entry.getValue(), MapCollections.this.mo41447a(this.f1561b, 1));
            }
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f1562c) {
                return (K) MapCollections.this.mo41447a(this.f1561b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f1562c) {
                return (V) MapCollections.this.mo41447a(this.f1561b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1561b < this.f1560a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.f1562c) {
                int i = 0;
                Object a = MapCollections.this.mo41447a(this.f1561b, 0);
                Object a2 = MapCollections.this.mo41447a(this.f1561b, 1);
                int hashCode = a == null ? 0 : a.hashCode();
                if (a2 != null) {
                    i = a2.hashCode();
                }
                return hashCode ^ i;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f1562c) {
                MapCollections.this.mo41448a(this.f1561b);
                this.f1561b--;
                this.f1560a--;
                this.f1562c = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f1562c) {
                return (V) MapCollections.this.mo41446a(this.f1561b, (int) v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (hasNext()) {
                this.f1561b++;
                this.f1562c = true;
                return this;
            }
            throw new NoSuchElementException();
        }
    }

    /* loaded from: classes.dex */
    final class ValuesCollection implements Collection<V> {
        public ValuesCollection() {
        }

        @Override // java.util.Collection
        public boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            MapCollections.this.mo41449a();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return MapCollections.this.mo41438b(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return MapCollections.this.mo41436c() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new ArrayIterator(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int b = MapCollections.this.mo41438b(obj);
            if (b < 0) {
                return false;
            }
            MapCollections.this.mo41448a(b);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int c = MapCollections.this.mo41436c();
            int i = 0;
            boolean z = false;
            while (i < c) {
                if (collection.contains(MapCollections.this.mo41447a(i, 1))) {
                    MapCollections.this.mo41448a(i);
                    i--;
                    c--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int c = MapCollections.this.mo41436c();
            int i = 0;
            boolean z = false;
            while (i < c) {
                if (!collection.contains(MapCollections.this.mo41447a(i, 1))) {
                    MapCollections.this.mo41448a(i);
                    i--;
                    c--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return MapCollections.this.mo41436c();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return MapCollections.this.m41439b(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapCollections.this.m41441a(tArr, 1);
        }
    }

    /* renamed from: a */
    public static <K, V> boolean m41443a(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static <K, V> boolean m41437b(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    /* renamed from: c */
    public static <K, V> boolean m41435c(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    /* renamed from: a */
    public abstract int mo41445a(Object obj);

    /* renamed from: a */
    public abstract Object mo41447a(int i, int i2);

    /* renamed from: a */
    public abstract V mo41446a(int i, V v);

    /* renamed from: a */
    public abstract void mo41449a();

    /* renamed from: a */
    public abstract void mo41448a(int i);

    /* renamed from: a */
    public abstract void mo41444a(K k, V v);

    /* renamed from: b */
    public abstract int mo41438b(Object obj);

    /* renamed from: b */
    public abstract Map<K, V> mo41440b();

    /* renamed from: c */
    public abstract int mo41436c();

    /* renamed from: d */
    public Set<Map.Entry<K, V>> m41434d() {
        if (this.f1553a == null) {
            this.f1553a = new EntrySet();
        }
        return this.f1553a;
    }

    /* renamed from: e */
    public Set<K> m41433e() {
        if (this.f1554b == null) {
            this.f1554b = new KeySet();
        }
        return this.f1554b;
    }

    /* renamed from: f */
    public Collection<V> m41432f() {
        if (this.f1555c == null) {
            this.f1555c = new ValuesCollection();
        }
        return this.f1555c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T> T[] m41441a(T[] tArr, int i) {
        int c = mo41436c();
        if (tArr.length < c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), c));
        }
        for (int i2 = 0; i2 < c; i2++) {
            tArr[i2] = mo41447a(i2, i);
        }
        if (tArr.length > c) {
            tArr[c] = null;
        }
        return tArr;
    }

    /* renamed from: b */
    public Object[] m41439b(int i) {
        int c = mo41436c();
        Object[] objArr = new Object[c];
        for (int i2 = 0; i2 < c; i2++) {
            objArr[i2] = mo41447a(i2, i);
        }
        return objArr;
    }

    /* renamed from: a */
    public static <T> boolean m41442a(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}
