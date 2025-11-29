package p063c.p118i.p187c.p190y;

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

/* renamed from: c.i.c.y.h */
/* loaded from: classes.dex */
public final class C2840h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a */
    private static final Comparator<Comparable> f12285a = new C2841a();

    /* renamed from: b */
    Comparator<? super K> f12286b;

    /* renamed from: c */
    C2847e<K, V> f12287c;

    /* renamed from: d */
    int f12288d;

    /* renamed from: e */
    int f12289e;

    /* renamed from: f */
    final C2847e<K, V> f12290f;

    /* renamed from: g */
    private C2840h<K, V>.C2842b f12291g;

    /* renamed from: h */
    private C2840h<K, V>.C2844c f12292h;

    /* renamed from: c.i.c.y.h$a */
    /* loaded from: classes.dex */
    static class C2841a implements Comparator<Comparable> {
        C2841a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* renamed from: c.i.c.y.h$b */
    /* loaded from: classes.dex */
    class C2842b extends AbstractSet<Map.Entry<K, V>> {

        /* renamed from: c.i.c.y.h$b$a */
        /* loaded from: classes.dex */
        class C2843a extends C2840h<K, V>.AbstractC2846d<Map.Entry<K, V>> {
            C2843a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b */
            public Map.Entry<K, V> next() {
                return m15924a();
            }
        }

        C2842b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2840h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C2840h.this.m15934c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C2843a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C2847e<K, V> m15934c;
            if ((obj instanceof Map.Entry) && (m15934c = C2840h.this.m15934c((Map.Entry) obj)) != null) {
                C2840h.this.m15931f(m15934c, true);
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2840h.this.f12288d;
        }
    }

    /* renamed from: c.i.c.y.h$c */
    /* loaded from: classes.dex */
    final class C2844c extends AbstractSet<K> {

        /* renamed from: c.i.c.y.h$c$a */
        /* loaded from: classes.dex */
        class C2845a extends C2840h<K, V>.AbstractC2846d<K> {
            C2845a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return m15924a().f12306f;
            }
        }

        C2844c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2840h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C2840h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new C2845a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C2840h.this.m15930g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2840h.this.f12288d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.h$d */
    /* loaded from: classes.dex */
    public abstract class AbstractC2846d<T> implements Iterator<T> {

        /* renamed from: a */
        C2847e<K, V> f12297a;

        /* renamed from: b */
        C2847e<K, V> f12298b = null;

        /* renamed from: c */
        int f12299c;

        AbstractC2846d() {
            this.f12297a = C2840h.this.f12290f.f12304d;
            this.f12299c = C2840h.this.f12289e;
        }

        /* renamed from: a */
        final C2847e<K, V> m15924a() {
            C2847e<K, V> c2847e = this.f12297a;
            C2840h c2840h = C2840h.this;
            if (c2847e != c2840h.f12290f) {
                if (c2840h.f12289e != this.f12299c) {
                    throw new ConcurrentModificationException();
                }
                this.f12297a = c2847e.f12304d;
                this.f12298b = c2847e;
                return c2847e;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f12297a != C2840h.this.f12290f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C2847e<K, V> c2847e = this.f12298b;
            if (c2847e != null) {
                C2840h.this.m15931f(c2847e, true);
                this.f12298b = null;
                this.f12299c = C2840h.this.f12289e;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.h$e */
    /* loaded from: classes.dex */
    public static final class C2847e<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        C2847e<K, V> f12301a;

        /* renamed from: b */
        C2847e<K, V> f12302b;

        /* renamed from: c */
        C2847e<K, V> f12303c;

        /* renamed from: d */
        C2847e<K, V> f12304d;

        /* renamed from: e */
        C2847e<K, V> f12305e;

        /* renamed from: f */
        final K f12306f;

        /* renamed from: g */
        V f12307g;

        /* renamed from: h */
        int f12308h;

        C2847e() {
            this.f12306f = null;
            this.f12305e = this;
            this.f12304d = this;
        }

        C2847e(C2847e<K, V> c2847e, K k, C2847e<K, V> c2847e2, C2847e<K, V> c2847e3) {
            this.f12301a = c2847e;
            this.f12306f = k;
            this.f12308h = 1;
            this.f12304d = c2847e2;
            this.f12305e = c2847e3;
            c2847e3.f12304d = this;
            c2847e2.f12305e = this;
        }

        /* renamed from: a */
        public C2847e<K, V> m15923a() {
            C2847e<K, V> c2847e = this;
            for (C2847e<K, V> c2847e2 = this.f12302b; c2847e2 != null; c2847e2 = c2847e2.f12302b) {
                c2847e = c2847e2;
            }
            return c2847e;
        }

        /* renamed from: b */
        public C2847e<K, V> m15922b() {
            C2847e<K, V> c2847e = this;
            for (C2847e<K, V> c2847e2 = this.f12303c; c2847e2 != null; c2847e2 = c2847e2.f12303c) {
                c2847e = c2847e2;
            }
            return c2847e;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k = this.f12306f;
                if (k == null) {
                    if (entry.getKey() != null) {
                        return false;
                    }
                } else if (!k.equals(entry.getKey())) {
                    return false;
                }
                V v = this.f12307g;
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
            return this.f12306f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f12307g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f12306f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.f12307g;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f12307g;
            this.f12307g = v;
            return v2;
        }

        public String toString() {
            return this.f12306f + "=" + this.f12307g;
        }
    }

    public C2840h() {
        this(f12285a);
    }

    public C2840h(Comparator<? super K> comparator) {
        this.f12288d = 0;
        this.f12289e = 0;
        this.f12290f = new C2847e<>();
        this.f12286b = comparator == null ? f12285a : comparator;
    }

    /* renamed from: a */
    private boolean m15936a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: e */
    private void m15932e(C2847e<K, V> c2847e, boolean z) {
        while (c2847e != null) {
            C2847e<K, V> c2847e2 = c2847e.f12302b;
            C2847e<K, V> c2847e3 = c2847e.f12303c;
            int i = 0;
            int i2 = c2847e2 != null ? c2847e2.f12308h : 0;
            int i3 = c2847e3 != null ? c2847e3.f12308h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                C2847e<K, V> c2847e4 = c2847e3.f12302b;
                C2847e<K, V> c2847e5 = c2847e3.f12303c;
                int i5 = c2847e5 != null ? c2847e5.f12308h : 0;
                if (c2847e4 != null) {
                    i = c2847e4.f12308h;
                }
                int i6 = i - i5;
                if (i6 != -1 && (i6 != 0 || z)) {
                    m15927j(c2847e3);
                }
                m15928i(c2847e);
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                C2847e<K, V> c2847e6 = c2847e2.f12302b;
                C2847e<K, V> c2847e7 = c2847e2.f12303c;
                int i7 = c2847e7 != null ? c2847e7.f12308h : 0;
                if (c2847e6 != null) {
                    i = c2847e6.f12308h;
                }
                int i8 = i - i7;
                if (i8 != 1 && (i8 != 0 || z)) {
                    m15928i(c2847e2);
                }
                m15927j(c2847e);
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                c2847e.f12308h = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                c2847e.f12308h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            c2847e = c2847e.f12301a;
        }
    }

    /* renamed from: h */
    private void m15929h(C2847e<K, V> c2847e, C2847e<K, V> c2847e2) {
        C2847e<K, V> c2847e3 = c2847e.f12301a;
        c2847e.f12301a = null;
        if (c2847e2 != null) {
            c2847e2.f12301a = c2847e3;
        }
        if (c2847e3 == null) {
            this.f12287c = c2847e2;
        } else if (c2847e3.f12302b == c2847e) {
            c2847e3.f12302b = c2847e2;
        } else {
            c2847e3.f12303c = c2847e2;
        }
    }

    /* renamed from: i */
    private void m15928i(C2847e<K, V> c2847e) {
        C2847e<K, V> c2847e2 = c2847e.f12302b;
        C2847e<K, V> c2847e3 = c2847e.f12303c;
        C2847e<K, V> c2847e4 = c2847e3.f12302b;
        C2847e<K, V> c2847e5 = c2847e3.f12303c;
        c2847e.f12303c = c2847e4;
        if (c2847e4 != null) {
            c2847e4.f12301a = c2847e;
        }
        m15929h(c2847e, c2847e3);
        c2847e3.f12302b = c2847e;
        c2847e.f12301a = c2847e3;
        int i = 0;
        int max = Math.max(c2847e2 != null ? c2847e2.f12308h : 0, c2847e4 != null ? c2847e4.f12308h : 0) + 1;
        c2847e.f12308h = max;
        if (c2847e5 != null) {
            i = c2847e5.f12308h;
        }
        c2847e3.f12308h = Math.max(max, i) + 1;
    }

    /* renamed from: j */
    private void m15927j(C2847e<K, V> c2847e) {
        C2847e<K, V> c2847e2 = c2847e.f12302b;
        C2847e<K, V> c2847e3 = c2847e.f12303c;
        C2847e<K, V> c2847e4 = c2847e2.f12302b;
        C2847e<K, V> c2847e5 = c2847e2.f12303c;
        c2847e.f12302b = c2847e5;
        if (c2847e5 != null) {
            c2847e5.f12301a = c2847e;
        }
        m15929h(c2847e, c2847e2);
        c2847e2.f12303c = c2847e;
        c2847e.f12301a = c2847e2;
        int i = 0;
        int max = Math.max(c2847e3 != null ? c2847e3.f12308h : 0, c2847e5 != null ? c2847e5.f12308h : 0) + 1;
        c2847e.f12308h = max;
        if (c2847e4 != null) {
            i = c2847e4.f12308h;
        }
        c2847e2.f12308h = Math.max(max, i) + 1;
    }

    /* renamed from: b */
    C2847e<K, V> m15935b(K k, boolean z) {
        int i;
        C2847e<K, V> c2847e;
        Comparator<? super K> comparator = this.f12286b;
        C2847e<K, V> c2847e2 = this.f12287c;
        if (c2847e2 != null) {
            Comparable comparable = comparator == f12285a ? (Comparable) k : null;
            while (true) {
                Object obj = (K) c2847e2.f12306f;
                i = comparable != null ? comparable.compareTo(obj) : comparator.compare(k, obj);
                if (i == 0) {
                    return c2847e2;
                }
                C2847e<K, V> c2847e3 = i < 0 ? c2847e2.f12302b : c2847e2.f12303c;
                if (c2847e3 == null) {
                    break;
                }
                c2847e2 = c2847e3;
            }
        } else {
            i = 0;
        }
        if (!z) {
            return null;
        }
        C2847e<K, V> c2847e4 = this.f12290f;
        if (c2847e2 != null) {
            c2847e = new C2847e<>(c2847e2, k, c2847e4, c2847e4.f12305e);
            if (i < 0) {
                c2847e2.f12302b = c2847e;
            } else {
                c2847e2.f12303c = c2847e;
            }
            m15932e(c2847e2, true);
        } else if (comparator == f12285a && !(k instanceof Comparable)) {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        } else {
            c2847e = new C2847e<>(c2847e2, k, c2847e4, c2847e4.f12305e);
            this.f12287c = c2847e;
        }
        this.f12288d++;
        this.f12289e++;
        return c2847e;
    }

    /* renamed from: c */
    C2847e<K, V> m15934c(Map.Entry<?, ?> entry) {
        C2847e<K, V> m15933d = m15933d(entry.getKey());
        if (m15933d != null && m15936a(m15933d.f12307g, entry.getValue())) {
            return m15933d;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f12287c = null;
        this.f12288d = 0;
        this.f12289e++;
        C2847e<K, V> c2847e = this.f12290f;
        c2847e.f12305e = c2847e;
        c2847e.f12304d = c2847e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m15933d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    C2847e<K, V> m15933d(Object obj) {
        if (obj != 0) {
            try {
                return m15935b(obj, false);
            } catch (ClassCastException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C2840h<K, V>.C2842b c2842b = this.f12291g;
        if (c2842b != null) {
            return c2842b;
        }
        C2840h<K, V>.C2842b c2842b2 = new C2842b();
        this.f12291g = c2842b2;
        return c2842b2;
    }

    /* renamed from: f */
    void m15931f(C2847e<K, V> c2847e, boolean z) {
        int i;
        if (z) {
            C2847e<K, V> c2847e2 = c2847e.f12305e;
            c2847e2.f12304d = c2847e.f12304d;
            c2847e.f12304d.f12305e = c2847e2;
        }
        C2847e<K, V> c2847e3 = c2847e.f12302b;
        C2847e<K, V> c2847e4 = c2847e.f12303c;
        C2847e<K, V> c2847e5 = c2847e.f12301a;
        int i2 = 0;
        if (c2847e3 == null || c2847e4 == null) {
            if (c2847e3 != null) {
                m15929h(c2847e, c2847e3);
                c2847e.f12302b = null;
            } else if (c2847e4 != null) {
                m15929h(c2847e, c2847e4);
                c2847e.f12303c = null;
            } else {
                m15929h(c2847e, null);
            }
            m15932e(c2847e5, false);
            this.f12288d--;
            this.f12289e++;
            return;
        }
        C2847e<K, V> m15922b = c2847e3.f12308h > c2847e4.f12308h ? c2847e3.m15922b() : c2847e4.m15923a();
        m15931f(m15922b, false);
        C2847e<K, V> c2847e6 = c2847e.f12302b;
        if (c2847e6 != null) {
            i = c2847e6.f12308h;
            m15922b.f12302b = c2847e6;
            c2847e6.f12301a = m15922b;
            c2847e.f12302b = null;
        } else {
            i = 0;
        }
        C2847e<K, V> c2847e7 = c2847e.f12303c;
        if (c2847e7 != null) {
            i2 = c2847e7.f12308h;
            m15922b.f12303c = c2847e7;
            c2847e7.f12301a = m15922b;
            c2847e.f12303c = null;
        }
        m15922b.f12308h = Math.max(i, i2) + 1;
        m15929h(c2847e, m15922b);
    }

    /* renamed from: g */
    C2847e<K, V> m15930g(Object obj) {
        C2847e<K, V> m15933d = m15933d(obj);
        if (m15933d != null) {
            m15931f(m15933d, true);
        }
        return m15933d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C2847e<K, V> m15933d = m15933d(obj);
        if (m15933d != null) {
            return m15933d.f12307g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        C2840h<K, V>.C2844c c2844c = this.f12292h;
        if (c2844c != null) {
            return c2844c;
        }
        C2840h<K, V>.C2844c c2844c2 = new C2844c();
        this.f12292h = c2844c2;
        return c2844c2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        Objects.requireNonNull(k, "key == null");
        C2847e<K, V> m15935b = m15935b(k, true);
        V v2 = m15935b.f12307g;
        m15935b.f12307g = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C2847e<K, V> m15930g = m15930g(obj);
        if (m15930g != null) {
            return m15930g.f12307g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f12288d;
    }
}
