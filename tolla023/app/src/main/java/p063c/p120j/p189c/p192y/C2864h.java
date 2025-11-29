package p063c.p120j.p189c.p192y;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* renamed from: c.j.c.y.h */
/* loaded from: classes.dex */
public final class C2864h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a */
    private static final Comparator<Comparable> f12313a = new C2865a();

    /* renamed from: b */
    Comparator<? super K> f12314b;

    /* renamed from: c */
    C2871e<K, V> f12315c;

    /* renamed from: d */
    int f12316d;

    /* renamed from: e */
    int f12317e;

    /* renamed from: f */
    final C2871e<K, V> f12318f;

    /* renamed from: g */
    private C2864h<K, V>.C2866b f12319g;

    /* renamed from: h */
    private C2864h<K, V>.C2868c f12320h;

    /* renamed from: c.j.c.y.h$a */
    /* loaded from: classes.dex */
    static class C2865a implements Comparator<Comparable> {
        C2865a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* renamed from: c.j.c.y.h$b */
    /* loaded from: classes.dex */
    class C2866b extends AbstractSet<Map.Entry<K, V>> {

        /* renamed from: c.j.c.y.h$b$a */
        /* loaded from: classes.dex */
        class C2867a extends C2864h<K, V>.AbstractC2870d<Map.Entry<K, V>> {
            C2867a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b */
            public Map.Entry<K, V> next() {
                return m16931a();
            }
        }

        C2866b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2864h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C2864h.this.m16941c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C2867a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C2871e<K, V> m16941c;
            if ((obj instanceof Map.Entry) && (m16941c = C2864h.this.m16941c((Map.Entry) obj)) != null) {
                C2864h.this.m16938f(m16941c, true);
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2864h.this.f12316d;
        }
    }

    /* renamed from: c.j.c.y.h$c */
    /* loaded from: classes.dex */
    final class C2868c extends AbstractSet<K> {

        /* renamed from: c.j.c.y.h$c$a */
        /* loaded from: classes.dex */
        class C2869a extends C2864h<K, V>.AbstractC2870d<K> {
            C2869a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return m16931a().f12334f;
            }
        }

        C2868c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2864h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C2864h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new C2869a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C2864h.this.m16937g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2864h.this.f12316d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.c.y.h$d */
    /* loaded from: classes.dex */
    public abstract class AbstractC2870d<T> implements Iterator<T> {

        /* renamed from: a */
        C2871e<K, V> f12325a;

        /* renamed from: b */
        C2871e<K, V> f12326b = null;

        /* renamed from: c */
        int f12327c;

        AbstractC2870d() {
            this.f12325a = C2864h.this.f12318f.f12332d;
            this.f12327c = C2864h.this.f12317e;
        }

        /* renamed from: a */
        final C2871e<K, V> m16931a() {
            C2871e<K, V> c2871e = this.f12325a;
            C2864h c2864h = C2864h.this;
            if (c2871e != c2864h.f12318f) {
                if (c2864h.f12317e != this.f12327c) {
                    throw new ConcurrentModificationException();
                }
                this.f12325a = c2871e.f12332d;
                this.f12326b = c2871e;
                return c2871e;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f12325a != C2864h.this.f12318f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C2871e<K, V> c2871e = this.f12326b;
            if (c2871e != null) {
                C2864h.this.m16938f(c2871e, true);
                this.f12326b = null;
                this.f12327c = C2864h.this.f12317e;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.c.y.h$e */
    /* loaded from: classes.dex */
    public static final class C2871e<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        C2871e<K, V> f12329a;

        /* renamed from: b */
        C2871e<K, V> f12330b;

        /* renamed from: c */
        C2871e<K, V> f12331c;

        /* renamed from: d */
        C2871e<K, V> f12332d;

        /* renamed from: e */
        C2871e<K, V> f12333e;

        /* renamed from: f */
        final K f12334f;

        /* renamed from: g */
        V f12335g;

        /* renamed from: h */
        int f12336h;

        C2871e() {
            this.f12334f = null;
            this.f12333e = this;
            this.f12332d = this;
        }

        C2871e(C2871e<K, V> c2871e, K k, C2871e<K, V> c2871e2, C2871e<K, V> c2871e3) {
            this.f12329a = c2871e;
            this.f12334f = k;
            this.f12336h = 1;
            this.f12332d = c2871e2;
            this.f12333e = c2871e3;
            c2871e3.f12332d = this;
            c2871e2.f12333e = this;
        }

        /* renamed from: a */
        public C2871e<K, V> m16930a() {
            C2871e<K, V> c2871e = this;
            for (C2871e<K, V> c2871e2 = this.f12330b; c2871e2 != null; c2871e2 = c2871e2.f12330b) {
                c2871e = c2871e2;
            }
            return c2871e;
        }

        /* renamed from: b */
        public C2871e<K, V> m16929b() {
            C2871e<K, V> c2871e = this;
            for (C2871e<K, V> c2871e2 = this.f12331c; c2871e2 != null; c2871e2 = c2871e2.f12331c) {
                c2871e = c2871e2;
            }
            return c2871e;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k = this.f12334f;
                if (k == null) {
                    if (entry.getKey() != null) {
                        return false;
                    }
                } else if (!k.equals(entry.getKey())) {
                    return false;
                }
                V v = this.f12335g;
                Object value = entry.getValue();
                if (v == null) {
                    if (value != null) {
                        return false;
                    }
                } else if (!v.equals(value)) {
                    return false;
                }
                return true;
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f12334f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f12335g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f12334f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.f12335g;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f12335g;
            this.f12335g = v;
            return v2;
        }

        public String toString() {
            return this.f12334f + "=" + this.f12335g;
        }
    }

    public C2864h() {
        this(f12313a);
    }

    public C2864h(Comparator<? super K> comparator) {
        this.f12316d = 0;
        this.f12317e = 0;
        this.f12318f = new C2871e<>();
        this.f12314b = comparator == null ? f12313a : comparator;
    }

    /* renamed from: a */
    private boolean m16943a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: e */
    private void m16939e(C2871e<K, V> c2871e, boolean z) {
        while (c2871e != null) {
            C2871e<K, V> c2871e2 = c2871e.f12330b;
            C2871e<K, V> c2871e3 = c2871e.f12331c;
            int i = 0;
            int i2 = c2871e2 != null ? c2871e2.f12336h : 0;
            int i3 = c2871e3 != null ? c2871e3.f12336h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                C2871e<K, V> c2871e4 = c2871e3.f12330b;
                C2871e<K, V> c2871e5 = c2871e3.f12331c;
                int i5 = c2871e5 != null ? c2871e5.f12336h : 0;
                if (c2871e4 != null) {
                    i = c2871e4.f12336h;
                }
                int i6 = i - i5;
                if (i6 != -1 && (i6 != 0 || z)) {
                    m16934j(c2871e3);
                }
                m16935i(c2871e);
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                C2871e<K, V> c2871e6 = c2871e2.f12330b;
                C2871e<K, V> c2871e7 = c2871e2.f12331c;
                int i7 = c2871e7 != null ? c2871e7.f12336h : 0;
                if (c2871e6 != null) {
                    i = c2871e6.f12336h;
                }
                int i8 = i - i7;
                if (i8 != 1 && (i8 != 0 || z)) {
                    m16935i(c2871e2);
                }
                m16934j(c2871e);
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                c2871e.f12336h = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                c2871e.f12336h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            c2871e = c2871e.f12329a;
        }
    }

    /* renamed from: h */
    private void m16936h(C2871e<K, V> c2871e, C2871e<K, V> c2871e2) {
        C2871e<K, V> c2871e3 = c2871e.f12329a;
        c2871e.f12329a = null;
        if (c2871e2 != null) {
            c2871e2.f12329a = c2871e3;
        }
        if (c2871e3 == null) {
            this.f12315c = c2871e2;
        } else if (c2871e3.f12330b == c2871e) {
            c2871e3.f12330b = c2871e2;
        } else {
            c2871e3.f12331c = c2871e2;
        }
    }

    /* renamed from: i */
    private void m16935i(C2871e<K, V> c2871e) {
        C2871e<K, V> c2871e2 = c2871e.f12330b;
        C2871e<K, V> c2871e3 = c2871e.f12331c;
        C2871e<K, V> c2871e4 = c2871e3.f12330b;
        C2871e<K, V> c2871e5 = c2871e3.f12331c;
        c2871e.f12331c = c2871e4;
        if (c2871e4 != null) {
            c2871e4.f12329a = c2871e;
        }
        m16936h(c2871e, c2871e3);
        c2871e3.f12330b = c2871e;
        c2871e.f12329a = c2871e3;
        int i = 0;
        int max = Math.max(c2871e2 != null ? c2871e2.f12336h : 0, c2871e4 != null ? c2871e4.f12336h : 0) + 1;
        c2871e.f12336h = max;
        if (c2871e5 != null) {
            i = c2871e5.f12336h;
        }
        c2871e3.f12336h = Math.max(max, i) + 1;
    }

    /* renamed from: j */
    private void m16934j(C2871e<K, V> c2871e) {
        C2871e<K, V> c2871e2 = c2871e.f12330b;
        C2871e<K, V> c2871e3 = c2871e.f12331c;
        C2871e<K, V> c2871e4 = c2871e2.f12330b;
        C2871e<K, V> c2871e5 = c2871e2.f12331c;
        c2871e.f12330b = c2871e5;
        if (c2871e5 != null) {
            c2871e5.f12329a = c2871e;
        }
        m16936h(c2871e, c2871e2);
        c2871e2.f12331c = c2871e;
        c2871e.f12329a = c2871e2;
        int i = 0;
        int max = Math.max(c2871e3 != null ? c2871e3.f12336h : 0, c2871e5 != null ? c2871e5.f12336h : 0) + 1;
        c2871e.f12336h = max;
        if (c2871e4 != null) {
            i = c2871e4.f12336h;
        }
        c2871e2.f12336h = Math.max(max, i) + 1;
    }

    /* renamed from: b */
    C2871e<K, V> m16942b(K k, boolean z) {
        int i;
        C2871e<K, V> c2871e;
        Comparator<? super K> comparator = this.f12314b;
        C2871e<K, V> c2871e2 = this.f12315c;
        if (c2871e2 != null) {
            Comparable comparable = comparator == f12313a ? (Comparable) k : null;
            while (true) {
                Object obj = (K) c2871e2.f12334f;
                i = comparable != null ? comparable.compareTo(obj) : comparator.compare(k, obj);
                if (i == 0) {
                    return c2871e2;
                }
                C2871e<K, V> c2871e3 = i < 0 ? c2871e2.f12330b : c2871e2.f12331c;
                if (c2871e3 == null) {
                    break;
                }
                c2871e2 = c2871e3;
            }
        } else {
            i = 0;
        }
        if (!z) {
            return null;
        }
        C2871e<K, V> c2871e4 = this.f12318f;
        if (c2871e2 != null) {
            c2871e = new C2871e<>(c2871e2, k, c2871e4, c2871e4.f12333e);
            if (i < 0) {
                c2871e2.f12330b = c2871e;
            } else {
                c2871e2.f12331c = c2871e;
            }
            m16939e(c2871e2, true);
        } else if (comparator == f12313a && !(k instanceof Comparable)) {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        } else {
            c2871e = new C2871e<>(c2871e2, k, c2871e4, c2871e4.f12333e);
            this.f12315c = c2871e;
        }
        this.f12316d++;
        this.f12317e++;
        return c2871e;
    }

    /* renamed from: c */
    C2871e<K, V> m16941c(Map.Entry<?, ?> entry) {
        C2871e<K, V> m16940d = m16940d(entry.getKey());
        if (m16940d != null && m16943a(m16940d.f12335g, entry.getValue())) {
            return m16940d;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f12315c = null;
        this.f12316d = 0;
        this.f12317e++;
        C2871e<K, V> c2871e = this.f12318f;
        c2871e.f12333e = c2871e;
        c2871e.f12332d = c2871e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m16940d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    C2871e<K, V> m16940d(Object obj) {
        if (obj != 0) {
            try {
                return m16942b(obj, false);
            } catch (ClassCastException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C2864h<K, V>.C2866b c2866b = this.f12319g;
        if (c2866b != null) {
            return c2866b;
        }
        C2864h<K, V>.C2866b c2866b2 = new C2866b();
        this.f12319g = c2866b2;
        return c2866b2;
    }

    /* renamed from: f */
    void m16938f(C2871e<K, V> c2871e, boolean z) {
        int i;
        if (z) {
            C2871e<K, V> c2871e2 = c2871e.f12333e;
            c2871e2.f12332d = c2871e.f12332d;
            c2871e.f12332d.f12333e = c2871e2;
        }
        C2871e<K, V> c2871e3 = c2871e.f12330b;
        C2871e<K, V> c2871e4 = c2871e.f12331c;
        C2871e<K, V> c2871e5 = c2871e.f12329a;
        int i2 = 0;
        if (c2871e3 == null || c2871e4 == null) {
            if (c2871e3 != null) {
                m16936h(c2871e, c2871e3);
                c2871e.f12330b = null;
            } else if (c2871e4 != null) {
                m16936h(c2871e, c2871e4);
                c2871e.f12331c = null;
            } else {
                m16936h(c2871e, null);
            }
            m16939e(c2871e5, false);
            this.f12316d--;
            this.f12317e++;
            return;
        }
        C2871e<K, V> m16929b = c2871e3.f12336h > c2871e4.f12336h ? c2871e3.m16929b() : c2871e4.m16930a();
        m16938f(m16929b, false);
        C2871e<K, V> c2871e6 = c2871e.f12330b;
        if (c2871e6 != null) {
            i = c2871e6.f12336h;
            m16929b.f12330b = c2871e6;
            c2871e6.f12329a = m16929b;
            c2871e.f12330b = null;
        } else {
            i = 0;
        }
        C2871e<K, V> c2871e7 = c2871e.f12331c;
        if (c2871e7 != null) {
            i2 = c2871e7.f12336h;
            m16929b.f12331c = c2871e7;
            c2871e7.f12329a = m16929b;
            c2871e.f12331c = null;
        }
        m16929b.f12336h = Math.max(i, i2) + 1;
        m16936h(c2871e, m16929b);
    }

    /* renamed from: g */
    C2871e<K, V> m16937g(Object obj) {
        C2871e<K, V> m16940d = m16940d(obj);
        if (m16940d != null) {
            m16938f(m16940d, true);
        }
        return m16940d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C2871e<K, V> m16940d = m16940d(obj);
        if (m16940d != null) {
            return m16940d.f12335g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        C2864h<K, V>.C2868c c2868c = this.f12320h;
        if (c2868c != null) {
            return c2868c;
        }
        C2864h<K, V>.C2868c c2868c2 = new C2868c();
        this.f12320h = c2868c2;
        return c2868c2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        Objects.requireNonNull(k, "key == null");
        C2871e<K, V> m16942b = m16942b(k, true);
        V v2 = m16942b.f12335g;
        m16942b.f12335g = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C2871e<K, V> m16937g = m16937g(obj);
        if (m16937g != null) {
            return m16937g.f12335g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f12316d;
    }
}
