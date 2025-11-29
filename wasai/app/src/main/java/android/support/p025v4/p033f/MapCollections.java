package android.support.p025v4.p033f;

import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.f.h */
/* loaded from: classes.dex */
public abstract class MapCollections<K, V> {

    /* renamed from: b */
    MapCollections<K, V>.C0353b f2063b;

    /* renamed from: c */
    MapCollections<K, V>.C0354c f2064c;

    /* renamed from: d */
    MapCollections<K, V>.C0356e f2065d;

    /* renamed from: a */
    protected abstract int mo24289a();

    /* renamed from: a */
    protected abstract int mo24285a(Object obj);

    /* renamed from: a */
    protected abstract Object mo24287a(int i, int i2);

    /* renamed from: a */
    protected abstract V mo24286a(int i, V v);

    /* renamed from: a */
    protected abstract void mo24288a(int i);

    /* renamed from: a */
    protected abstract void mo24284a(K k, V v);

    /* renamed from: b */
    protected abstract int mo24278b(Object obj);

    /* renamed from: b */
    protected abstract Map<K, V> mo24280b();

    /* renamed from: c */
    protected abstract void mo24276c();

    /* compiled from: MapCollections.java */
    /* renamed from: android.support.v4.f.h$a */
    /* loaded from: classes.dex */
    final class C0352a<T> implements Iterator<T> {

        /* renamed from: a */
        final int f2066a;

        /* renamed from: b */
        int f2067b;

        /* renamed from: c */
        int f2068c;

        /* renamed from: d */
        boolean f2069d = false;

        C0352a(int i) {
            this.f2066a = i;
            this.f2067b = MapCollections.this.mo24289a();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2068c < this.f2067b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) MapCollections.this.mo24287a(this.f2068c, this.f2066a);
                this.f2068c++;
                this.f2069d = true;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f2069d) {
                this.f2068c--;
                this.f2067b--;
                this.f2069d = false;
                MapCollections.this.mo24288a(this.f2068c);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: android.support.v4.f.h$d */
    /* loaded from: classes.dex */
    final class C0355d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a */
        int f2073a;

        /* renamed from: c */
        boolean f2075c = false;

        /* renamed from: b */
        int f2074b = -1;

        C0355d() {
            this.f2073a = MapCollections.this.mo24289a() - 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2074b < this.f2073a;
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (hasNext()) {
                this.f2074b++;
                this.f2075c = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f2075c) {
                MapCollections.this.mo24288a(this.f2074b);
                this.f2074b--;
                this.f2073a--;
                this.f2075c = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f2075c) {
                return (K) MapCollections.this.mo24287a(this.f2074b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f2075c) {
                return (V) MapCollections.this.mo24287a(this.f2074b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f2075c) {
                return (V) MapCollections.this.mo24286a(this.f2074b, (int) v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f2075c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else if (!(obj instanceof Map.Entry)) {
                return false;
            } else {
                Map.Entry entry = (Map.Entry) obj;
                return ContainerHelpers.m24316a(entry.getKey(), MapCollections.this.mo24287a(this.f2074b, 0)) && ContainerHelpers.m24316a(entry.getValue(), MapCollections.this.mo24287a(this.f2074b, 1));
            }
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.f2075c) {
                int i = 0;
                Object a = MapCollections.this.mo24287a(this.f2074b, 0);
                Object a2 = MapCollections.this.mo24287a(this.f2074b, 1);
                int hashCode = a == null ? 0 : a.hashCode();
                if (a2 != null) {
                    i = a2.hashCode();
                }
                return hashCode ^ i;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + ContainerUtils.KEY_VALUE_DELIMITER + getValue();
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: android.support.v4.f.h$b */
    /* loaded from: classes.dex */
    final class C0353b implements Set<Map.Entry<K, V>> {
        C0353b() {
        }

        /* renamed from: a */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int a = MapCollections.this.mo24289a();
            Iterator<? extends Map.Entry<K, V>> it2 = collection.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                MapCollections.this.mo24284a((MapCollections) entry.getKey(), entry.getValue());
            }
            return a != MapCollections.this.mo24289a();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            MapCollections.this.mo24276c();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int a = MapCollections.this.mo24285a(entry.getKey());
            if (a < 0) {
                return false;
            }
            return ContainerHelpers.m24316a(MapCollections.this.mo24287a(a, 1), entry.getValue());
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!contains(it2.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return MapCollections.this.mo24289a() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C0355d();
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
            return MapCollections.this.mo24289a();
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
            return MapCollections.m24282a((Set) this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int a = MapCollections.this.mo24289a() - 1; a >= 0; a--) {
                Object a2 = MapCollections.this.mo24287a(a, 0);
                Object a3 = MapCollections.this.mo24287a(a, 1);
                i += (a2 == null ? 0 : a2.hashCode()) ^ (a3 == null ? 0 : a3.hashCode());
            }
            return i;
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: android.support.v4.f.h$c */
    /* loaded from: classes.dex */
    final class C0354c implements Set<K> {
        C0354c() {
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
            MapCollections.this.mo24276c();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return MapCollections.this.mo24285a(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return MapCollections.m24283a((Map) MapCollections.this.mo24280b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return MapCollections.this.mo24289a() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new C0352a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int a = MapCollections.this.mo24285a(obj);
            if (a < 0) {
                return false;
            }
            MapCollections.this.mo24288a(a);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return MapCollections.m24277b(MapCollections.this.mo24280b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return MapCollections.m24275c(MapCollections.this.mo24280b(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return MapCollections.this.mo24289a();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return MapCollections.this.m24279b(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapCollections.this.m24281a(tArr, 0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return MapCollections.m24282a((Set) this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int a = MapCollections.this.mo24289a() - 1; a >= 0; a--) {
                Object a2 = MapCollections.this.mo24287a(a, 0);
                i += a2 == null ? 0 : a2.hashCode();
            }
            return i;
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: android.support.v4.f.h$e */
    /* loaded from: classes.dex */
    final class C0356e implements Collection<V> {
        C0356e() {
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
            MapCollections.this.mo24276c();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return MapCollections.this.mo24278b(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!contains(it2.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return MapCollections.this.mo24289a() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new C0352a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int b = MapCollections.this.mo24278b(obj);
            if (b < 0) {
                return false;
            }
            MapCollections.this.mo24288a(b);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int a = MapCollections.this.mo24289a();
            int i = 0;
            boolean z = false;
            while (i < a) {
                if (collection.contains(MapCollections.this.mo24287a(i, 1))) {
                    MapCollections.this.mo24288a(i);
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
            int a = MapCollections.this.mo24289a();
            int i = 0;
            boolean z = false;
            while (i < a) {
                if (!collection.contains(MapCollections.this.mo24287a(i, 1))) {
                    MapCollections.this.mo24288a(i);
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
            return MapCollections.this.mo24289a();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return MapCollections.this.m24279b(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapCollections.this.m24281a(tArr, 1);
        }
    }

    /* renamed from: a */
    public static <K, V> boolean m24283a(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!map.containsKey(it2.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static <K, V> boolean m24277b(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            map.remove(it2.next());
        }
        return size != map.size();
    }

    /* renamed from: c */
    public static <K, V> boolean m24275c(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (!collection.contains(it2.next())) {
                it2.remove();
            }
        }
        return size != map.size();
    }

    /* renamed from: b */
    public Object[] m24279b(int i) {
        int a = mo24289a();
        Object[] objArr = new Object[a];
        for (int i2 = 0; i2 < a; i2++) {
            objArr[i2] = mo24287a(i2, i);
        }
        return objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T> T[] m24281a(T[] tArr, int i) {
        int a = mo24289a();
        if (tArr.length < a) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), a));
        }
        for (int i2 = 0; i2 < a; i2++) {
            tArr[i2] = mo24287a(i2, i);
        }
        if (tArr.length > a) {
            tArr[a] = null;
        }
        return tArr;
    }

    /* renamed from: a */
    public static <T> boolean m24282a(Set<T> set, Object obj) {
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
    public Set<Map.Entry<K, V>> m24274d() {
        if (this.f2063b == null) {
            this.f2063b = new C0353b();
        }
        return this.f2063b;
    }

    /* renamed from: e */
    public Set<K> m24273e() {
        if (this.f2064c == null) {
            this.f2064c = new C0354c();
        }
        return this.f2064c;
    }

    /* renamed from: f */
    public Collection<V> m24272f() {
        if (this.f2065d == null) {
            this.f2065d = new C0356e();
        }
        return this.f2065d;
    }
}
