package p006b.p020d;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.d.f */
/* loaded from: classes.dex */
public abstract class AbstractC0933f<K, V> {

    /* renamed from: a */
    AbstractC0933f<K, V>.C0935b f4917a;

    /* renamed from: b */
    AbstractC0933f<K, V>.C0936c f4918b;

    /* renamed from: c */
    AbstractC0933f<K, V>.C0938e f4919c;

    /* renamed from: b.d.f$a */
    /* loaded from: classes.dex */
    final class C0934a<T> implements Iterator<T> {

        /* renamed from: a */
        final int f4920a;

        /* renamed from: b */
        int f4921b;

        /* renamed from: c */
        int f4922c;

        /* renamed from: d */
        boolean f4923d = false;

        C0934a(int i) {
            this.f4920a = i;
            this.f4921b = AbstractC0933f.this.mo22553d();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4922c < this.f4921b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) AbstractC0933f.this.mo22555b(this.f4922c, this.f4920a);
                this.f4922c++;
                this.f4923d = true;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f4923d) {
                int i = this.f4922c - 1;
                this.f4922c = i;
                this.f4921b--;
                this.f4923d = false;
                AbstractC0933f.this.mo22549h(i);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: b.d.f$b */
    /* loaded from: classes.dex */
    final class C0935b implements Set<Map.Entry<K, V>> {
        C0935b() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int mo22553d = AbstractC0933f.this.mo22553d();
            for (Map.Entry<K, V> entry : collection) {
                AbstractC0933f.this.mo22550g(entry.getKey(), entry.getValue());
            }
            return mo22553d != AbstractC0933f.this.mo22553d();
        }

        @Override // java.util.Set, java.util.Collection
        /* renamed from: b */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            AbstractC0933f.this.mo22556a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int mo22552e = AbstractC0933f.this.mo22552e(entry.getKey());
            if (mo22552e >= 0) {
                return C0930c.m22580c(AbstractC0933f.this.mo22555b(mo22552e, 1), entry.getValue());
            }
            return false;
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
            return AbstractC0933f.m22546k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int mo22553d = AbstractC0933f.this.mo22553d() - 1; mo22553d >= 0; mo22553d--) {
                Object mo22555b = AbstractC0933f.this.mo22555b(mo22553d, 0);
                Object mo22555b2 = AbstractC0933f.this.mo22555b(mo22553d, 1);
                i += (mo22555b == null ? 0 : mo22555b.hashCode()) ^ (mo22555b2 == null ? 0 : mo22555b2.hashCode());
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC0933f.this.mo22553d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C0937d();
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
            return AbstractC0933f.this.mo22553d();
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

    /* renamed from: b.d.f$c */
    /* loaded from: classes.dex */
    final class C0936c implements Set<K> {
        C0936c() {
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
            AbstractC0933f.this.mo22556a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC0933f.this.mo22552e(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return AbstractC0933f.m22547j(AbstractC0933f.this.mo22554c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return AbstractC0933f.m22546k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int mo22553d = AbstractC0933f.this.mo22553d() - 1; mo22553d >= 0; mo22553d--) {
                Object mo22555b = AbstractC0933f.this.mo22555b(mo22553d, 0);
                i += mo22555b == null ? 0 : mo22555b.hashCode();
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC0933f.this.mo22553d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new C0934a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int mo22552e = AbstractC0933f.this.mo22552e(obj);
            if (mo22552e >= 0) {
                AbstractC0933f.this.mo22549h(mo22552e);
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return AbstractC0933f.m22542o(AbstractC0933f.this.mo22554c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return AbstractC0933f.m22541p(AbstractC0933f.this.mo22554c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return AbstractC0933f.this.mo22553d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return AbstractC0933f.this.m22540q(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC0933f.this.m22539r(tArr, 0);
        }
    }

    /* renamed from: b.d.f$d */
    /* loaded from: classes.dex */
    final class C0937d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a */
        int f4927a;

        /* renamed from: c */
        boolean f4929c = false;

        /* renamed from: b */
        int f4928b = -1;

        C0937d() {
            this.f4927a = AbstractC0933f.this.mo22553d() - 1;
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (hasNext()) {
                this.f4928b++;
                this.f4929c = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this.f4929c) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return C0930c.m22580c(entry.getKey(), AbstractC0933f.this.mo22555b(this.f4928b, 0)) && C0930c.m22580c(entry.getValue(), AbstractC0933f.this.mo22555b(this.f4928b, 1));
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f4929c) {
                return (K) AbstractC0933f.this.mo22555b(this.f4928b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f4929c) {
                return (V) AbstractC0933f.this.mo22555b(this.f4928b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4928b < this.f4927a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.f4929c) {
                int i = 0;
                Object mo22555b = AbstractC0933f.this.mo22555b(this.f4928b, 0);
                Object mo22555b2 = AbstractC0933f.this.mo22555b(this.f4928b, 1);
                int hashCode = mo22555b == null ? 0 : mo22555b.hashCode();
                if (mo22555b2 != null) {
                    i = mo22555b2.hashCode();
                }
                return hashCode ^ i;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f4929c) {
                AbstractC0933f.this.mo22549h(this.f4928b);
                this.f4928b--;
                this.f4927a--;
                this.f4929c = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f4929c) {
                return (V) AbstractC0933f.this.mo22548i(this.f4928b, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* renamed from: b.d.f$e */
    /* loaded from: classes.dex */
    final class C0938e implements Collection<V> {
        C0938e() {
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
            AbstractC0933f.this.mo22556a();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC0933f.this.mo22551f(obj) >= 0;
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
            return AbstractC0933f.this.mo22553d() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new C0934a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int mo22551f = AbstractC0933f.this.mo22551f(obj);
            if (mo22551f >= 0) {
                AbstractC0933f.this.mo22549h(mo22551f);
                return true;
            }
            return false;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int mo22553d = AbstractC0933f.this.mo22553d();
            int i = 0;
            boolean z = false;
            while (i < mo22553d) {
                if (collection.contains(AbstractC0933f.this.mo22555b(i, 1))) {
                    AbstractC0933f.this.mo22549h(i);
                    i--;
                    mo22553d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int mo22553d = AbstractC0933f.this.mo22553d();
            int i = 0;
            boolean z = false;
            while (i < mo22553d) {
                if (!collection.contains(AbstractC0933f.this.mo22555b(i, 1))) {
                    AbstractC0933f.this.mo22549h(i);
                    i--;
                    mo22553d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return AbstractC0933f.this.mo22553d();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return AbstractC0933f.this.m22540q(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC0933f.this.m22539r(tArr, 1);
        }
    }

    /* renamed from: j */
    public static <K, V> boolean m22547j(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public static <T> boolean m22546k(Set<T> set, Object obj) {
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

    /* renamed from: o */
    public static <K, V> boolean m22542o(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    /* renamed from: p */
    public static <K, V> boolean m22541p(Map<K, V> map, Collection<?> collection) {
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
    protected abstract void mo22556a();

    /* renamed from: b */
    protected abstract Object mo22555b(int i, int i2);

    /* renamed from: c */
    protected abstract Map<K, V> mo22554c();

    /* renamed from: d */
    protected abstract int mo22553d();

    /* renamed from: e */
    protected abstract int mo22552e(Object obj);

    /* renamed from: f */
    protected abstract int mo22551f(Object obj);

    /* renamed from: g */
    protected abstract void mo22550g(K k, V v);

    /* renamed from: h */
    protected abstract void mo22549h(int i);

    /* renamed from: i */
    protected abstract V mo22548i(int i, V v);

    /* renamed from: l */
    public Set<Map.Entry<K, V>> m22545l() {
        if (this.f4917a == null) {
            this.f4917a = new C0935b();
        }
        return this.f4917a;
    }

    /* renamed from: m */
    public Set<K> m22544m() {
        if (this.f4918b == null) {
            this.f4918b = new C0936c();
        }
        return this.f4918b;
    }

    /* renamed from: n */
    public Collection<V> m22543n() {
        if (this.f4919c == null) {
            this.f4919c = new C0938e();
        }
        return this.f4919c;
    }

    /* renamed from: q */
    public Object[] m22540q(int i) {
        int mo22553d = mo22553d();
        Object[] objArr = new Object[mo22553d];
        for (int i2 = 0; i2 < mo22553d; i2++) {
            objArr[i2] = mo22555b(i2, i);
        }
        return objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public <T> T[] m22539r(T[] tArr, int i) {
        int mo22553d = mo22553d();
        if (tArr.length < mo22553d) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), mo22553d));
        }
        for (int i2 = 0; i2 < mo22553d; i2++) {
            tArr[i2] = mo22555b(i2, i);
        }
        if (tArr.length > mo22553d) {
            tArr[mo22553d] = null;
        }
        return tArr;
    }
}
