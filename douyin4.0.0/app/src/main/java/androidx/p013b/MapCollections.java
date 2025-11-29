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
    MapCollections<K, V>.C0291b f1804b;
    @Nullable

    /* renamed from: c */
    MapCollections<K, V>.C0292c f1805c;
    @Nullable

    /* renamed from: d */
    MapCollections<K, V>.C0294e f1806d;

    /* renamed from: a */
    protected abstract int mo42227a();

    /* renamed from: a */
    protected abstract int mo42223a(Object obj);

    /* renamed from: a */
    protected abstract Object mo42225a(int i, int i2);

    /* renamed from: a */
    protected abstract V mo42224a(int i, V v);

    /* renamed from: a */
    protected abstract void mo42226a(int i);

    /* renamed from: a */
    protected abstract void mo42222a(K k, V v);

    /* renamed from: b */
    protected abstract int mo42216b(Object obj);

    /* renamed from: b */
    protected abstract Map<K, V> mo42218b();

    /* renamed from: c */
    protected abstract void mo42214c();

    /* compiled from: MapCollections.java */
    /* renamed from: androidx.b.h$a */
    /* loaded from: classes.dex */
    final class C0290a<T> implements Iterator<T> {

        /* renamed from: a */
        final int f1807a;

        /* renamed from: b */
        int f1808b;

        /* renamed from: c */
        int f1809c;

        /* renamed from: d */
        boolean f1810d = false;

        C0290a(int i) {
            this.f1807a = i;
            this.f1808b = MapCollections.this.mo42227a();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1809c < this.f1808b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) MapCollections.this.mo42225a(this.f1809c, this.f1807a);
                this.f1809c++;
                this.f1810d = true;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f1810d) {
                this.f1809c--;
                this.f1808b--;
                this.f1810d = false;
                MapCollections.this.mo42226a(this.f1809c);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: androidx.b.h$d */
    /* loaded from: classes.dex */
    final class C0293d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a */
        int f1814a;

        /* renamed from: c */
        boolean f1816c = false;

        /* renamed from: b */
        int f1815b = -1;

        C0293d() {
            this.f1814a = MapCollections.this.mo42227a() - 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1815b < this.f1814a;
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (hasNext()) {
                this.f1815b++;
                this.f1816c = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f1816c) {
                MapCollections.this.mo42226a(this.f1815b);
                this.f1815b--;
                this.f1814a--;
                this.f1816c = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f1816c) {
                return (K) MapCollections.this.mo42225a(this.f1815b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f1816c) {
                return (V) MapCollections.this.mo42225a(this.f1815b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f1816c) {
                return (V) MapCollections.this.mo42224a(this.f1815b, (int) v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f1816c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else if (!(obj instanceof Map.Entry)) {
                return false;
            } else {
                Map.Entry entry = (Map.Entry) obj;
                return ContainerHelpers.m42272a(entry.getKey(), MapCollections.this.mo42225a(this.f1815b, 0)) && ContainerHelpers.m42272a(entry.getValue(), MapCollections.this.mo42225a(this.f1815b, 1));
            }
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.f1816c) {
                int i = 0;
                Object a = MapCollections.this.mo42225a(this.f1815b, 0);
                Object a2 = MapCollections.this.mo42225a(this.f1815b, 1);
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
    final class C0291b implements Set<Map.Entry<K, V>> {
        C0291b() {
        }

        /* renamed from: a */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int a = MapCollections.this.mo42227a();
            Iterator<? extends Map.Entry<K, V>> it = collection.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                MapCollections.this.mo42222a((MapCollections) entry.getKey(), entry.getValue());
            }
            return a != MapCollections.this.mo42227a();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            MapCollections.this.mo42214c();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int a = MapCollections.this.mo42223a(entry.getKey());
            if (a < 0) {
                return false;
            }
            return ContainerHelpers.m42272a(MapCollections.this.mo42225a(a, 1), entry.getValue());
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
            return MapCollections.this.mo42227a() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C0293d();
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
            return MapCollections.this.mo42227a();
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
            return MapCollections.m42220a((Set) this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int a = MapCollections.this.mo42227a() - 1; a >= 0; a--) {
                Object a2 = MapCollections.this.mo42225a(a, 0);
                Object a3 = MapCollections.this.mo42225a(a, 1);
                i += (a2 == null ? 0 : a2.hashCode()) ^ (a3 == null ? 0 : a3.hashCode());
            }
            return i;
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: androidx.b.h$c */
    /* loaded from: classes.dex */
    final class C0292c implements Set<K> {
        C0292c() {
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
            MapCollections.this.mo42214c();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return MapCollections.this.mo42223a(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return MapCollections.m42221a((Map) MapCollections.this.mo42218b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return MapCollections.this.mo42227a() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new C0290a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int a = MapCollections.this.mo42223a(obj);
            if (a < 0) {
                return false;
            }
            MapCollections.this.mo42226a(a);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return MapCollections.m42215b(MapCollections.this.mo42218b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return MapCollections.m42213c(MapCollections.this.mo42218b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return MapCollections.this.mo42227a();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return MapCollections.this.m42217b(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapCollections.this.m42219a(tArr, 0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return MapCollections.m42220a((Set) this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int a = MapCollections.this.mo42227a() - 1; a >= 0; a--) {
                Object a2 = MapCollections.this.mo42225a(a, 0);
                i += a2 == null ? 0 : a2.hashCode();
            }
            return i;
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: androidx.b.h$e */
    /* loaded from: classes.dex */
    final class C0294e implements Collection<V> {
        C0294e() {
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
            MapCollections.this.mo42214c();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return MapCollections.this.mo42216b(obj) >= 0;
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
            return MapCollections.this.mo42227a() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new C0290a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int b = MapCollections.this.mo42216b(obj);
            if (b < 0) {
                return false;
            }
            MapCollections.this.mo42226a(b);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int a = MapCollections.this.mo42227a();
            int i = 0;
            boolean z = false;
            while (i < a) {
                if (collection.contains(MapCollections.this.mo42225a(i, 1))) {
                    MapCollections.this.mo42226a(i);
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
            int a = MapCollections.this.mo42227a();
            int i = 0;
            boolean z = false;
            while (i < a) {
                if (!collection.contains(MapCollections.this.mo42225a(i, 1))) {
                    MapCollections.this.mo42226a(i);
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
            return MapCollections.this.mo42227a();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return MapCollections.this.m42217b(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapCollections.this.m42219a(tArr, 1);
        }
    }

    /* renamed from: a */
    public static <K, V> boolean m42221a(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static <K, V> boolean m42215b(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    /* renamed from: c */
    public static <K, V> boolean m42213c(Map<K, V> map, Collection<?> collection) {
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
    public Object[] m42217b(int i) {
        int a = mo42227a();
        Object[] objArr = new Object[a];
        for (int i2 = 0; i2 < a; i2++) {
            objArr[i2] = mo42225a(i2, i);
        }
        return objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T> T[] m42219a(T[] tArr, int i) {
        int a = mo42227a();
        if (tArr.length < a) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), a));
        }
        for (int i2 = 0; i2 < a; i2++) {
            tArr[i2] = mo42225a(i2, i);
        }
        if (tArr.length > a) {
            tArr[a] = null;
        }
        return tArr;
    }

    /* renamed from: a */
    public static <T> boolean m42220a(Set<T> set, Object obj) {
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
    public Set<Map.Entry<K, V>> m42212d() {
        if (this.f1804b == null) {
            this.f1804b = new C0291b();
        }
        return this.f1804b;
    }

    /* renamed from: e */
    public Set<K> m42211e() {
        if (this.f1805c == null) {
            this.f1805c = new C0292c();
        }
        return this.f1805c;
    }

    /* renamed from: f */
    public Collection<V> m42210f() {
        if (this.f1806d == null) {
            this.f1806d = new C0294e();
        }
        return this.f1806d;
    }
}
