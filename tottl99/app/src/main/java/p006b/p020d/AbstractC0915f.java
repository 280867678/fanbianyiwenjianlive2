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
public abstract class AbstractC0915f<K, V> {

    /* renamed from: a */
    AbstractC0915f<K, V>.C0917b f4911a;

    /* renamed from: b */
    AbstractC0915f<K, V>.C0918c f4912b;

    /* renamed from: c */
    AbstractC0915f<K, V>.C0920e f4913c;

    /* renamed from: b.d.f$a */
    /* loaded from: classes.dex */
    final class C0916a<T> implements Iterator<T> {

        /* renamed from: a */
        final int f4914a;

        /* renamed from: b */
        int f4915b;

        /* renamed from: c */
        int f4916c;

        /* renamed from: d */
        boolean f4917d = false;

        C0916a(int i) {
            this.f4914a = i;
            this.f4915b = AbstractC0915f.this.mo5263d();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4916c < this.f4915b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) AbstractC0915f.this.mo5261b(this.f4916c, this.f4914a);
                this.f4916c++;
                this.f4917d = true;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f4917d) {
                int i = this.f4916c - 1;
                this.f4916c = i;
                this.f4915b--;
                this.f4917d = false;
                AbstractC0915f.this.mo5267h(i);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: b.d.f$b */
    /* loaded from: classes.dex */
    final class C0917b implements Set<Map.Entry<K, V>> {
        C0917b() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int mo5263d = AbstractC0915f.this.mo5263d();
            for (Map.Entry<K, V> entry : collection) {
                AbstractC0915f.this.mo5266g(entry.getKey(), entry.getValue());
            }
            return mo5263d != AbstractC0915f.this.mo5263d();
        }

        @Override // java.util.Set, java.util.Collection
        /* renamed from: b */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            AbstractC0915f.this.mo5260a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int mo5264e = AbstractC0915f.this.mo5264e(entry.getKey());
            if (mo5264e >= 0) {
                return C0912c.m5091c(AbstractC0915f.this.mo5261b(mo5264e, 1), entry.getValue());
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
            return AbstractC0915f.m5116k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int mo5263d = AbstractC0915f.this.mo5263d() - 1; mo5263d >= 0; mo5263d--) {
                Object mo5261b = AbstractC0915f.this.mo5261b(mo5263d, 0);
                Object mo5261b2 = AbstractC0915f.this.mo5261b(mo5263d, 1);
                i += (mo5261b == null ? 0 : mo5261b.hashCode()) ^ (mo5261b2 == null ? 0 : mo5261b2.hashCode());
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC0915f.this.mo5263d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C0919d();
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
            return AbstractC0915f.this.mo5263d();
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
    final class C0918c implements Set<K> {
        C0918c() {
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
            AbstractC0915f.this.mo5260a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC0915f.this.mo5264e(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return AbstractC0915f.m5115j(AbstractC0915f.this.mo5262c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return AbstractC0915f.m5116k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int mo5263d = AbstractC0915f.this.mo5263d() - 1; mo5263d >= 0; mo5263d--) {
                Object mo5261b = AbstractC0915f.this.mo5261b(mo5263d, 0);
                i += mo5261b == null ? 0 : mo5261b.hashCode();
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC0915f.this.mo5263d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new C0916a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int mo5264e = AbstractC0915f.this.mo5264e(obj);
            if (mo5264e >= 0) {
                AbstractC0915f.this.mo5267h(mo5264e);
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return AbstractC0915f.m5117o(AbstractC0915f.this.mo5262c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return AbstractC0915f.m5118p(AbstractC0915f.this.mo5262c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return AbstractC0915f.this.mo5263d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return AbstractC0915f.this.mo5313q(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC0915f.this.mo5314r(tArr, 0);
        }
    }

    /* renamed from: b.d.f$d */
    /* loaded from: classes.dex */
    final class C0919d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a */
        int f4921a;

        /* renamed from: c */
        boolean f4923c = false;

        /* renamed from: b */
        int f4922b = -1;

        C0919d() {
            this.f4921a = AbstractC0915f.this.mo5263d() - 1;
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (hasNext()) {
                this.f4922b++;
                this.f4923c = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this.f4923c) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return C0912c.m5091c(entry.getKey(), AbstractC0915f.this.mo5261b(this.f4922b, 0)) && C0912c.m5091c(entry.getValue(), AbstractC0915f.this.mo5261b(this.f4922b, 1));
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f4923c) {
                return (K) AbstractC0915f.this.mo5261b(this.f4922b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f4923c) {
                return (V) AbstractC0915f.this.mo5261b(this.f4922b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4922b < this.f4921a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.f4923c) {
                int i = 0;
                Object mo5261b = AbstractC0915f.this.mo5261b(this.f4922b, 0);
                Object mo5261b2 = AbstractC0915f.this.mo5261b(this.f4922b, 1);
                int hashCode = mo5261b == null ? 0 : mo5261b.hashCode();
                if (mo5261b2 != null) {
                    i = mo5261b2.hashCode();
                }
                return hashCode ^ i;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f4923c) {
                AbstractC0915f.this.mo5267h(this.f4922b);
                this.f4922b--;
                this.f4921a--;
                this.f4923c = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f4923c) {
                return (V) AbstractC0915f.this.mo5268i(this.f4922b, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* renamed from: b.d.f$e */
    /* loaded from: classes.dex */
    final class C0920e implements Collection<V> {
        C0920e() {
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
            AbstractC0915f.this.mo5260a();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC0915f.this.mo5265f(obj) >= 0;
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
            return AbstractC0915f.this.mo5263d() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new C0916a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int mo5265f = AbstractC0915f.this.mo5265f(obj);
            if (mo5265f >= 0) {
                AbstractC0915f.this.mo5267h(mo5265f);
                return true;
            }
            return false;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int mo5263d = AbstractC0915f.this.mo5263d();
            int i = 0;
            boolean z = false;
            while (i < mo5263d) {
                if (collection.contains(AbstractC0915f.this.mo5261b(i, 1))) {
                    AbstractC0915f.this.mo5267h(i);
                    i--;
                    mo5263d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int mo5263d = AbstractC0915f.this.mo5263d();
            int i = 0;
            boolean z = false;
            while (i < mo5263d) {
                if (!collection.contains(AbstractC0915f.this.mo5261b(i, 1))) {
                    AbstractC0915f.this.mo5267h(i);
                    i--;
                    mo5263d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return AbstractC0915f.this.mo5263d();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return AbstractC0915f.this.mo5313q(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC0915f.this.mo5314r(tArr, 1);
        }
    }

    /* renamed from: j */
    public static <K, V> boolean m5115j(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public static <T> boolean m5116k(Set<T> set, Object obj) {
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
    public static <K, V> boolean m5117o(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    /* renamed from: p */
    public static <K, V> boolean m5118p(Map<K, V> map, Collection<?> collection) {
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
    protected abstract void mo5260a();

    /* renamed from: b */
    protected abstract Object mo5261b(int i, int i2);

    /* renamed from: c */
    protected abstract Map<K, V> mo5262c();

    /* renamed from: d */
    protected abstract int mo5263d();

    /* renamed from: e */
    protected abstract int mo5264e(Object obj);

    /* renamed from: f */
    protected abstract int mo5265f(Object obj);

    /* renamed from: g */
    protected abstract void mo5266g(K k, V v);

    /* renamed from: h */
    protected abstract void mo5267h(int i);

    /* renamed from: i */
    protected abstract V mo5268i(int i, V v);

    /* renamed from: l */
    public Set<Map.Entry<K, V>> mo5310l() {
        if (this.f4911a == null) {
            this.f4911a = new C0917b();
        }
        return this.f4911a;
    }

    /* renamed from: m */
    public Set<K> mo5311m() {
        if (this.f4912b == null) {
            this.f4912b = new C0918c();
        }
        return this.f4912b;
    }

    /* renamed from: n */
    public Collection<V> mo5312n() {
        if (this.f4913c == null) {
            this.f4913c = new C0920e();
        }
        return this.f4913c;
    }

    /* renamed from: q */
    public Object[] mo5313q(int i) {
        int mo5263d = mo5263d();
        Object[] objArr = new Object[mo5263d];
        for (int i2 = 0; i2 < mo5263d; i2++) {
            objArr[i2] = mo5261b(i2, i);
        }
        return objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public <T> T[] mo5314r(T[] tArr, int i) {
        int mo5263d = mo5263d();
        if (tArr.length < mo5263d) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), mo5263d));
        }
        for (int i2 = 0; i2 < mo5263d; i2++) {
            tArr[i2] = mo5261b(i2, i);
        }
        if (tArr.length > mo5263d) {
            tArr[mo5263d] = null;
        }
        return tArr;
    }
}
