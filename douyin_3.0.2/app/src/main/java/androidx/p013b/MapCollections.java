package androidx.p013b;

import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.b.h */
/* loaded from: classes.dex */
public abstract class MapCollections<K, V> {
    @Nullable

    /* renamed from: b */
    MapCollections<K, V>.C0286b f1812b;
    @Nullable

    /* renamed from: c */
    MapCollections<K, V>.C0287c f1813c;
    @Nullable

    /* renamed from: d */
    MapCollections<K, V>.C0289e f1814d;

    /* renamed from: a */
    protected abstract int mo37305a();

    /* renamed from: a */
    protected abstract int mo37301a(Object obj);

    /* renamed from: a */
    protected abstract Object mo37303a(int i, int i2);

    /* renamed from: a */
    protected abstract V mo37302a(int i, V v);

    /* renamed from: a */
    protected abstract void mo37304a(int i);

    /* renamed from: a */
    protected abstract void mo37300a(K k, V v);

    /* renamed from: b */
    protected abstract int mo37294b(Object obj);

    /* renamed from: b */
    protected abstract Map<K, V> mo37296b();

    /* renamed from: c */
    protected abstract void mo37292c();

    /* compiled from: MapCollections.java */
    /* renamed from: androidx.b.h$a */
    /* loaded from: classes.dex */
    final class C0285a<T> implements Iterator<T> {

        /* renamed from: a */
        final int f1815a;

        /* renamed from: b */
        int f1816b;

        /* renamed from: c */
        int f1817c;

        /* renamed from: d */
        boolean f1818d = false;

        C0285a(int i) {
            this.f1815a = i;
            this.f1816b = MapCollections.this.mo37305a();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1817c < this.f1816b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) MapCollections.this.mo37303a(this.f1817c, this.f1815a);
                this.f1817c++;
                this.f1818d = true;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f1818d) {
                this.f1817c--;
                this.f1816b--;
                this.f1818d = false;
                MapCollections.this.mo37304a(this.f1817c);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: androidx.b.h$d */
    /* loaded from: classes.dex */
    final class C0288d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a */
        int f1822a;

        /* renamed from: c */
        boolean f1824c = false;

        /* renamed from: b */
        int f1823b = -1;

        C0288d() {
            this.f1822a = MapCollections.this.mo37305a() - 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1823b < this.f1822a;
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (hasNext()) {
                this.f1823b++;
                this.f1824c = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f1824c) {
                MapCollections.this.mo37304a(this.f1823b);
                this.f1823b--;
                this.f1822a--;
                this.f1824c = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f1824c) {
                return (K) MapCollections.this.mo37303a(this.f1823b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f1824c) {
                return (V) MapCollections.this.mo37303a(this.f1823b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f1824c) {
                return (V) MapCollections.this.mo37302a(this.f1823b, (int) v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f1824c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else if (!(obj instanceof Map.Entry)) {
                return false;
            } else {
                Map.Entry entry = (Map.Entry) obj;
                return ContainerHelpers.m37350a(entry.getKey(), MapCollections.this.mo37303a(this.f1823b, 0)) && ContainerHelpers.m37350a(entry.getValue(), MapCollections.this.mo37303a(this.f1823b, 1));
            }
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.f1824c) {
                int i = 0;
                Object a = MapCollections.this.mo37303a(this.f1823b, 0);
                Object a2 = MapCollections.this.mo37303a(this.f1823b, 1);
                int hashCode = a == null ? 0 : a.hashCode();
                if (a2 != null) {
                    i = a2.hashCode();
                }
                return hashCode ^ i;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: androidx.b.h$b */
    /* loaded from: classes.dex */
    final class C0286b implements Set<Map.Entry<K, V>> {
        C0286b() {
        }

        /* renamed from: a */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int a = MapCollections.this.mo37305a();
            Iterator<? extends Map.Entry<K, V>> it = collection.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                MapCollections.this.mo37300a((MapCollections) entry.getKey(), entry.getValue());
            }
            return a != MapCollections.this.mo37305a();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            MapCollections.this.mo37292c();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int a = MapCollections.this.mo37301a(entry.getKey());
            if (a < 0) {
                return false;
            }
            return ContainerHelpers.m37350a(MapCollections.this.mo37303a(a, 1), entry.getValue());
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
        public boolean isEmpty() {
            return MapCollections.this.mo37305a() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C0288d();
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
            return MapCollections.this.mo37305a();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return MapCollections.m37298a((Set) this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int a = MapCollections.this.mo37305a() - 1; a >= 0; a--) {
                Object a2 = MapCollections.this.mo37303a(a, 0);
                Object a3 = MapCollections.this.mo37303a(a, 1);
                i += (a2 == null ? 0 : a2.hashCode()) ^ (a3 == null ? 0 : a3.hashCode());
            }
            return i;
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: androidx.b.h$c */
    /* loaded from: classes.dex */
    final class C0287c implements Set<K> {
        C0287c() {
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
            MapCollections.this.mo37292c();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return MapCollections.this.mo37301a(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return MapCollections.m37299a((Map) MapCollections.this.mo37296b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return MapCollections.this.mo37305a() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new C0285a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int a = MapCollections.this.mo37301a(obj);
            if (a < 0) {
                return false;
            }
            MapCollections.this.mo37304a(a);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return MapCollections.m37293b(MapCollections.this.mo37296b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return MapCollections.m37291c(MapCollections.this.mo37296b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return MapCollections.this.mo37305a();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return MapCollections.this.m37295b(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapCollections.this.m37297a(tArr, 0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return MapCollections.m37298a((Set) this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int a = MapCollections.this.mo37305a() - 1; a >= 0; a--) {
                Object a2 = MapCollections.this.mo37303a(a, 0);
                i += a2 == null ? 0 : a2.hashCode();
            }
            return i;
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: androidx.b.h$e */
    /* loaded from: classes.dex */
    final class C0289e implements Collection<V> {
        C0289e() {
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
            MapCollections.this.mo37292c();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return MapCollections.this.mo37294b(obj) >= 0;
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
            return MapCollections.this.mo37305a() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new C0285a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int b = MapCollections.this.mo37294b(obj);
            if (b < 0) {
                return false;
            }
            MapCollections.this.mo37304a(b);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int a = MapCollections.this.mo37305a();
            int i = 0;
            boolean z = false;
            while (i < a) {
                if (collection.contains(MapCollections.this.mo37303a(i, 1))) {
                    MapCollections.this.mo37304a(i);
                    i--;
                    a--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int a = MapCollections.this.mo37305a();
            int i = 0;
            boolean z = false;
            while (i < a) {
                if (!collection.contains(MapCollections.this.mo37303a(i, 1))) {
                    MapCollections.this.mo37304a(i);
                    i--;
                    a--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return MapCollections.this.mo37305a();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return MapCollections.this.m37295b(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapCollections.this.m37297a(tArr, 1);
        }
    }

    /* renamed from: a */
    public static <K, V> boolean m37299a(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static <K, V> boolean m37293b(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    /* renamed from: c */
    public static <K, V> boolean m37291c(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    /* renamed from: b */
    public Object[] m37295b(int i) {
        int a = mo37305a();
        Object[] objArr = new Object[a];
        for (int i2 = 0; i2 < a; i2++) {
            objArr[i2] = mo37303a(i2, i);
        }
        return objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T> T[] m37297a(T[] tArr, int i) {
        int a = mo37305a();
        if (tArr.length < a) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), a));
        }
        for (int i2 = 0; i2 < a; i2++) {
            tArr[i2] = mo37303a(i2, i);
        }
        if (tArr.length > a) {
            tArr[a] = null;
        }
        return tArr;
    }

    /* renamed from: a */
    public static <T> boolean m37298a(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() == set2.size()) {
                if (set.containsAll(set2)) {
                    return true;
                }
            }
            return false;
        } catch (ClassCastException unused) {
            return false;
        } catch (NullPointerException unused2) {
            return false;
        }
    }

    /* renamed from: d */
    public Set<Map.Entry<K, V>> m37290d() {
        if (this.f1812b == null) {
            this.f1812b = new C0286b();
        }
        return this.f1812b;
    }

    /* renamed from: e */
    public Set<K> m37289e() {
        if (this.f1813c == null) {
            this.f1813c = new C0287c();
        }
        return this.f1813c;
    }

    /* renamed from: f */
    public Collection<V> m37288f() {
        if (this.f1814d == null) {
            this.f1814d = new C0289e();
        }
        return this.f1814d;
    }
}
