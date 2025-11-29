package tencent.p643u;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: tencent.u.g */
/* loaded from: classes.dex */
public abstract class MapCollections<K, V> {

    /* renamed from: a */
    public MapCollections<K, V>.C5540b f20917a;

    /* renamed from: b */
    public MapCollections<K, V>.C5541c f20918b;

    /* renamed from: c */
    public MapCollections<K, V>.C5543e f20919c;

    /* compiled from: MapCollections.java */
    /* renamed from: tencent.u.g$a */
    /* loaded from: classes.dex */
    public final class C5539a<T> implements Iterator<T> {

        /* renamed from: a */
        public final int f20920a;

        /* renamed from: b */
        public int f20921b;

        /* renamed from: c */
        public int f20922c;

        /* renamed from: d */
        public boolean f20923d = false;

        public C5539a(int i) {
            this.f20920a = i;
            this.f20921b = MapCollections.this.mo3247d();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20922c < this.f20921b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) MapCollections.this.mo3249b(this.f20922c, this.f20920a);
                this.f20922c++;
                this.f20923d = true;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f20923d) {
                int i = this.f20922c - 1;
                this.f20922c = i;
                this.f20921b--;
                this.f20923d = false;
                MapCollections.this.mo3243h(i);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: tencent.u.g$b */
    /* loaded from: classes.dex */
    public final class C5540b implements Set<Map.Entry<K, V>> {
        public C5540b() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int d = MapCollections.this.mo3247d();
            for (Map.Entry<K, V> entry : collection) {
                MapCollections.this.mo3244g(entry.getKey(), entry.getValue());
            }
            return d != MapCollections.this.mo3247d();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            MapCollections.this.mo3250a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int e = MapCollections.this.mo3246e(entry.getKey());
            if (e < 0) {
                return false;
            }
            return ContainerHelpers.m3270c(MapCollections.this.mo3249b(e, 1), entry.getValue());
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
            return MapCollections.m3241j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int d = MapCollections.this.mo3247d() - 1; d >= 0; d--) {
                Object b = MapCollections.this.mo3249b(d, 0);
                Object b2 = MapCollections.this.mo3249b(d, 1);
                i += (b == null ? 0 : b.hashCode()) ^ (b2 == null ? 0 : b2.hashCode());
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return MapCollections.this.mo3247d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C5542d();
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
            return MapCollections.this.mo3247d();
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

    /* compiled from: MapCollections.java */
    /* renamed from: tencent.u.g$c */
    /* loaded from: classes.dex */
    public final class C5541c implements Set<K> {
        public C5541c() {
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
            MapCollections.this.mo3250a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return MapCollections.this.mo3246e(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Map<K, V> c = MapCollections.this.mo3248c();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!c.containsKey(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return MapCollections.m3241j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int d = MapCollections.this.mo3247d() - 1; d >= 0; d--) {
                Object b = MapCollections.this.mo3249b(d, 0);
                i += b == null ? 0 : b.hashCode();
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return MapCollections.this.mo3247d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new C5539a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int e = MapCollections.this.mo3246e(obj);
            if (e < 0) {
                return false;
            }
            MapCollections.this.mo3243h(e);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Map<K, V> c = MapCollections.this.mo3248c();
            int size = c.size();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                c.remove(it.next());
            }
            return size != c.size();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return MapCollections.m3240k(MapCollections.this.mo3248c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return MapCollections.this.mo3247d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return MapCollections.this.m3239l(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapCollections.this.m3238m(tArr, 0);
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: tencent.u.g$d */
    /* loaded from: classes.dex */
    public final class C5542d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a */
        public int f20924a;

        /* renamed from: c */
        public boolean f20926c = false;

        /* renamed from: b */
        public int f20925b = -1;

        public C5542d() {
            this.f20924a = MapCollections.this.mo3247d() - 1;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f20926c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else if (!(obj instanceof Map.Entry)) {
                return false;
            } else {
                Map.Entry entry = (Map.Entry) obj;
                return ContainerHelpers.m3270c(entry.getKey(), MapCollections.this.mo3249b(this.f20925b, 0)) && ContainerHelpers.m3270c(entry.getValue(), MapCollections.this.mo3249b(this.f20925b, 1));
            }
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f20926c) {
                return (K) MapCollections.this.mo3249b(this.f20925b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f20926c) {
                return (V) MapCollections.this.mo3249b(this.f20925b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20925b < this.f20924a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.f20926c) {
                int i = 0;
                Object b = MapCollections.this.mo3249b(this.f20925b, 0);
                Object b2 = MapCollections.this.mo3249b(this.f20925b, 1);
                int hashCode = b == null ? 0 : b.hashCode();
                if (b2 != null) {
                    i = b2.hashCode();
                }
                return hashCode ^ i;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext()) {
                this.f20925b++;
                this.f20926c = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f20926c) {
                MapCollections.this.mo3243h(this.f20925b);
                this.f20925b--;
                this.f20924a--;
                this.f20926c = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f20926c) {
                return (V) MapCollections.this.mo3242i(this.f20925b, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* compiled from: MapCollections.java */
    /* renamed from: tencent.u.g$e */
    /* loaded from: classes.dex */
    public final class C5543e implements Collection<V> {
        public C5543e() {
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
            MapCollections.this.mo3250a();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return MapCollections.this.mo3245f(obj) >= 0;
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
            return MapCollections.this.mo3247d() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new C5539a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int f = MapCollections.this.mo3245f(obj);
            if (f < 0) {
                return false;
            }
            MapCollections.this.mo3243h(f);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int d = MapCollections.this.mo3247d();
            int i = 0;
            boolean z = false;
            while (i < d) {
                if (collection.contains(MapCollections.this.mo3249b(i, 1))) {
                    MapCollections.this.mo3243h(i);
                    i--;
                    d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int d = MapCollections.this.mo3247d();
            int i = 0;
            boolean z = false;
            while (i < d) {
                if (!collection.contains(MapCollections.this.mo3249b(i, 1))) {
                    MapCollections.this.mo3243h(i);
                    i--;
                    d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return MapCollections.this.mo3247d();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return MapCollections.this.m3239l(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapCollections.this.m3238m(tArr, 1);
        }
    }

    /* renamed from: j */
    public static <T> boolean m3241j(Set<T> set, Object obj) {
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

    /* renamed from: k */
    public static <K, V> boolean m3240k(Map<K, V> map, Collection<?> collection) {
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
    public abstract void mo3250a();

    /* renamed from: b */
    public abstract Object mo3249b(int i, int i2);

    /* renamed from: c */
    public abstract Map<K, V> mo3248c();

    /* renamed from: d */
    public abstract int mo3247d();

    /* renamed from: e */
    public abstract int mo3246e(Object obj);

    /* renamed from: f */
    public abstract int mo3245f(Object obj);

    /* renamed from: g */
    public abstract void mo3244g(K k, V v);

    /* renamed from: h */
    public abstract void mo3243h(int i);

    /* renamed from: i */
    public abstract V mo3242i(int i, V v);

    /* renamed from: l */
    public Object[] m3239l(int i) {
        int d = mo3247d();
        Object[] objArr = new Object[d];
        for (int i2 = 0; i2 < d; i2++) {
            objArr[i2] = mo3249b(i2, i);
        }
        return objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public <T> T[] m3238m(T[] tArr, int i) {
        int d = mo3247d();
        if (tArr.length < d) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), d));
        }
        for (int i2 = 0; i2 < d; i2++) {
            tArr[i2] = mo3249b(i2, i);
        }
        if (tArr.length > d) {
            tArr[d] = null;
        }
        return tArr;
    }
}
