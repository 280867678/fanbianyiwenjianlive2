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
public abstract class AbstractC0941f<K, V> {

    /* renamed from: a */
    AbstractC0941f<K, V>.C0943b f4902a;

    /* renamed from: b */
    AbstractC0941f<K, V>.C0944c f4903b;

    /* renamed from: c */
    AbstractC0941f<K, V>.C0946e f4904c;

    /* renamed from: b.d.f$a */
    /* loaded from: classes.dex */
    final class C0942a<T> implements Iterator<T> {

        /* renamed from: a */
        final int f4905a;

        /* renamed from: b */
        int f4906b;

        /* renamed from: c */
        int f4907c;

        /* renamed from: d */
        boolean f4908d = false;

        C0942a(int i) {
            this.f4905a = i;
            this.f4906b = AbstractC0941f.this.mo23598d();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4907c < this.f4906b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) AbstractC0941f.this.mo23600b(this.f4907c, this.f4905a);
                this.f4907c++;
                this.f4908d = true;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f4908d) {
                int i = this.f4907c - 1;
                this.f4907c = i;
                this.f4906b--;
                this.f4908d = false;
                AbstractC0941f.this.mo23594h(i);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: b.d.f$b */
    /* loaded from: classes.dex */
    final class C0943b implements Set<Map.Entry<K, V>> {
        C0943b() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int mo23598d = AbstractC0941f.this.mo23598d();
            for (Map.Entry<K, V> entry : collection) {
                AbstractC0941f.this.mo23595g(entry.getKey(), entry.getValue());
            }
            return mo23598d != AbstractC0941f.this.mo23598d();
        }

        @Override // java.util.Set, java.util.Collection
        /* renamed from: b */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            AbstractC0941f.this.mo23601a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int mo23597e = AbstractC0941f.this.mo23597e(entry.getKey());
            if (mo23597e >= 0) {
                return C0938c.m23625c(AbstractC0941f.this.mo23600b(mo23597e, 1), entry.getValue());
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
            return AbstractC0941f.m23591k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int mo23598d = AbstractC0941f.this.mo23598d() - 1; mo23598d >= 0; mo23598d--) {
                Object mo23600b = AbstractC0941f.this.mo23600b(mo23598d, 0);
                Object mo23600b2 = AbstractC0941f.this.mo23600b(mo23598d, 1);
                i += (mo23600b == null ? 0 : mo23600b.hashCode()) ^ (mo23600b2 == null ? 0 : mo23600b2.hashCode());
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC0941f.this.mo23598d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C0945d();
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
            return AbstractC0941f.this.mo23598d();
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
    final class C0944c implements Set<K> {
        C0944c() {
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
            AbstractC0941f.this.mo23601a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC0941f.this.mo23597e(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return AbstractC0941f.m23592j(AbstractC0941f.this.mo23599c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return AbstractC0941f.m23591k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int mo23598d = AbstractC0941f.this.mo23598d() - 1; mo23598d >= 0; mo23598d--) {
                Object mo23600b = AbstractC0941f.this.mo23600b(mo23598d, 0);
                i += mo23600b == null ? 0 : mo23600b.hashCode();
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC0941f.this.mo23598d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new C0942a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int mo23597e = AbstractC0941f.this.mo23597e(obj);
            if (mo23597e >= 0) {
                AbstractC0941f.this.mo23594h(mo23597e);
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return AbstractC0941f.m23587o(AbstractC0941f.this.mo23599c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return AbstractC0941f.m23586p(AbstractC0941f.this.mo23599c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return AbstractC0941f.this.mo23598d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return AbstractC0941f.this.m23585q(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC0941f.this.m23584r(tArr, 0);
        }
    }

    /* renamed from: b.d.f$d */
    /* loaded from: classes.dex */
    final class C0945d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a */
        int f4912a;

        /* renamed from: c */
        boolean f4914c = false;

        /* renamed from: b */
        int f4913b = -1;

        C0945d() {
            this.f4912a = AbstractC0941f.this.mo23598d() - 1;
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (hasNext()) {
                this.f4913b++;
                this.f4914c = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this.f4914c) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return C0938c.m23625c(entry.getKey(), AbstractC0941f.this.mo23600b(this.f4913b, 0)) && C0938c.m23625c(entry.getValue(), AbstractC0941f.this.mo23600b(this.f4913b, 1));
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f4914c) {
                return (K) AbstractC0941f.this.mo23600b(this.f4913b, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f4914c) {
                return (V) AbstractC0941f.this.mo23600b(this.f4913b, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4913b < this.f4912a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.f4914c) {
                int i = 0;
                Object mo23600b = AbstractC0941f.this.mo23600b(this.f4913b, 0);
                Object mo23600b2 = AbstractC0941f.this.mo23600b(this.f4913b, 1);
                int hashCode = mo23600b == null ? 0 : mo23600b.hashCode();
                if (mo23600b2 != null) {
                    i = mo23600b2.hashCode();
                }
                return hashCode ^ i;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f4914c) {
                AbstractC0941f.this.mo23594h(this.f4913b);
                this.f4913b--;
                this.f4912a--;
                this.f4914c = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f4914c) {
                return (V) AbstractC0941f.this.mo23593i(this.f4913b, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* renamed from: b.d.f$e */
    /* loaded from: classes.dex */
    final class C0946e implements Collection<V> {
        C0946e() {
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
            AbstractC0941f.this.mo23601a();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC0941f.this.mo23596f(obj) >= 0;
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
            return AbstractC0941f.this.mo23598d() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new C0942a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int mo23596f = AbstractC0941f.this.mo23596f(obj);
            if (mo23596f >= 0) {
                AbstractC0941f.this.mo23594h(mo23596f);
                return true;
            }
            return false;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int mo23598d = AbstractC0941f.this.mo23598d();
            int i = 0;
            boolean z = false;
            while (i < mo23598d) {
                if (collection.contains(AbstractC0941f.this.mo23600b(i, 1))) {
                    AbstractC0941f.this.mo23594h(i);
                    i--;
                    mo23598d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int mo23598d = AbstractC0941f.this.mo23598d();
            int i = 0;
            boolean z = false;
            while (i < mo23598d) {
                if (!collection.contains(AbstractC0941f.this.mo23600b(i, 1))) {
                    AbstractC0941f.this.mo23594h(i);
                    i--;
                    mo23598d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return AbstractC0941f.this.mo23598d();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return AbstractC0941f.this.m23585q(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC0941f.this.m23584r(tArr, 1);
        }
    }

    /* renamed from: j */
    public static <K, V> boolean m23592j(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public static <T> boolean m23591k(Set<T> set, Object obj) {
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
    public static <K, V> boolean m23587o(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    /* renamed from: p */
    public static <K, V> boolean m23586p(Map<K, V> map, Collection<?> collection) {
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
    protected abstract void mo23601a();

    /* renamed from: b */
    protected abstract Object mo23600b(int i, int i2);

    /* renamed from: c */
    protected abstract Map<K, V> mo23599c();

    /* renamed from: d */
    protected abstract int mo23598d();

    /* renamed from: e */
    protected abstract int mo23597e(Object obj);

    /* renamed from: f */
    protected abstract int mo23596f(Object obj);

    /* renamed from: g */
    protected abstract void mo23595g(K k, V v);

    /* renamed from: h */
    protected abstract void mo23594h(int i);

    /* renamed from: i */
    protected abstract V mo23593i(int i, V v);

    /* renamed from: l */
    public Set<Map.Entry<K, V>> m23590l() {
        if (this.f4902a == null) {
            this.f4902a = new C0943b();
        }
        return this.f4902a;
    }

    /* renamed from: m */
    public Set<K> m23589m() {
        if (this.f4903b == null) {
            this.f4903b = new C0944c();
        }
        return this.f4903b;
    }

    /* renamed from: n */
    public Collection<V> m23588n() {
        if (this.f4904c == null) {
            this.f4904c = new C0946e();
        }
        return this.f4904c;
    }

    /* renamed from: q */
    public Object[] m23585q(int i) {
        int mo23598d = mo23598d();
        Object[] objArr = new Object[mo23598d];
        for (int i2 = 0; i2 < mo23598d; i2++) {
            objArr[i2] = mo23600b(i2, i);
        }
        return objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public <T> T[] m23584r(T[] tArr, int i) {
        int mo23598d = mo23598d();
        if (tArr.length < mo23598d) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), mo23598d));
        }
        for (int i2 = 0; i2 < mo23598d; i2++) {
            tArr[i2] = mo23600b(i2, i);
        }
        if (tArr.length > mo23598d) {
            tArr[mo23598d] = null;
        }
        return tArr;
    }
}
