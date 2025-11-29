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
public final class C2822h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a */
    private static final Comparator<Comparable> f12279a = new C2823a();

    /* renamed from: b */
    Comparator<? super K> f12280b;

    /* renamed from: c */
    C2829e<K, V> f12281c;

    /* renamed from: d */
    int f12282d;

    /* renamed from: e */
    int f12283e;

    /* renamed from: f */
    final C2829e<K, V> f12284f;

    /* renamed from: g */
    private C2822h<K, V>.C2824b f12285g;

    /* renamed from: h */
    private C2822h<K, V>.C2826c f12286h;

    /* renamed from: c.i.c.y.h$a */
    /* loaded from: classes.dex */
    static class C2823a implements Comparator<Comparable> {
        C2823a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* renamed from: c.i.c.y.h$b */
    /* loaded from: classes.dex */
    class C2824b extends AbstractSet<Map.Entry<K, V>> {

        /* renamed from: c.i.c.y.h$b$a */
        /* loaded from: classes.dex */
        class C2825a extends C2822h<K, V>.AbstractC2828d<Map.Entry<K, V>> {
            C2825a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b */
            public Map.Entry<K, V> next() {
                return mo10003a();
            }
        }

        C2824b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2822h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C2822h.this.mo9976c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C2825a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C2829e<K, V> mo9976c;
            if ((obj instanceof Map.Entry) && (mo9976c = C2822h.this.mo9976c((Map.Entry) obj)) != null) {
                C2822h.this.mo9981f(mo9976c, true);
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2822h.this.f12282d;
        }
    }

    /* renamed from: c.i.c.y.h$c */
    /* loaded from: classes.dex */
    final class C2826c extends AbstractSet<K> {

        /* renamed from: c.i.c.y.h$c$a */
        /* loaded from: classes.dex */
        class C2827a extends C2822h<K, V>.AbstractC2828d<K> {
            C2827a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return mo10003a().f12300f;
            }
        }

        C2826c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2822h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C2822h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new C2827a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C2822h.this.mo9982g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2822h.this.f12282d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.h$d */
    /* loaded from: classes.dex */
    public abstract class AbstractC2828d<T> implements Iterator<T> {

        /* renamed from: a */
        C2829e<K, V> f12291a;

        /* renamed from: b */
        C2829e<K, V> f12292b = null;

        /* renamed from: c */
        int f12293c;

        AbstractC2828d() {
            this.f12291a = C2822h.this.f12284f.f12298d;
            this.f12293c = C2822h.this.f12283e;
        }

        /* renamed from: a */
        final C2829e<K, V> mo10003a() {
            C2829e<K, V> c2829e = this.f12291a;
            C2822h c2822h = C2822h.this;
            if (c2829e != c2822h.f12284f) {
                if (c2822h.f12283e != this.f12293c) {
                    throw new ConcurrentModificationException();
                }
                this.f12291a = c2829e.f12298d;
                this.f12292b = c2829e;
                return c2829e;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f12291a != C2822h.this.f12284f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C2829e<K, V> c2829e = this.f12292b;
            if (c2829e != null) {
                C2822h.this.mo9981f(c2829e, true);
                this.f12292b = null;
                this.f12293c = C2822h.this.f12283e;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.c.y.h$e */
    /* loaded from: classes.dex */
    public static final class C2829e<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        C2829e<K, V> f12295a;

        /* renamed from: b */
        C2829e<K, V> f12296b;

        /* renamed from: c */
        C2829e<K, V> f12297c;

        /* renamed from: d */
        C2829e<K, V> f12298d;

        /* renamed from: e */
        C2829e<K, V> f12299e;

        /* renamed from: f */
        final K f12300f;

        /* renamed from: g */
        V f12301g;

        /* renamed from: h */
        int f12302h;

        C2829e() {
            this.f12300f = null;
            this.f12299e = this;
            this.f12298d = this;
        }

        C2829e(C2829e<K, V> c2829e, K k, C2829e<K, V> c2829e2, C2829e<K, V> c2829e3) {
            this.f12295a = c2829e;
            this.f12300f = k;
            this.f12302h = 1;
            this.f12298d = c2829e2;
            this.f12299e = c2829e3;
            c2829e3.f12298d = this;
            c2829e2.f12299e = this;
        }

        /* renamed from: a */
        public C2829e<K, V> mo10006a() {
            C2829e<K, V> c2829e = this;
            for (C2829e<K, V> c2829e2 = this.f12296b; c2829e2 != null; c2829e2 = c2829e2.f12296b) {
                c2829e = c2829e2;
            }
            return c2829e;
        }

        /* renamed from: b */
        public C2829e<K, V> mo10007b() {
            C2829e<K, V> c2829e = this;
            for (C2829e<K, V> c2829e2 = this.f12297c; c2829e2 != null; c2829e2 = c2829e2.f12297c) {
                c2829e = c2829e2;
            }
            return c2829e;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k = this.f12300f;
                if (k == null) {
                    if (entry.getKey() != null) {
                        return false;
                    }
                } else if (!k.equals(entry.getKey())) {
                    return false;
                }
                V v = this.f12301g;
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
            return this.f12300f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f12301g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f12300f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.f12301g;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f12301g;
            this.f12301g = v;
            return v2;
        }

        public String toString() {
            return this.f12300f + "=" + this.f12301g;
        }
    }

    public C2822h() {
        this(f12279a);
    }

    public C2822h(Comparator<? super K> comparator) {
        this.f12282d = 0;
        this.f12283e = 0;
        this.f12284f = new C2829e<>();
        this.f12280b = comparator == null ? f12279a : comparator;
    }

    /* renamed from: a */
    private boolean m13667a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: e */
    private void m13668e(C2829e<K, V> c2829e, boolean z) {
        while (c2829e != null) {
            C2829e<K, V> c2829e2 = c2829e.f12296b;
            C2829e<K, V> c2829e3 = c2829e.f12297c;
            int i = 0;
            int i2 = c2829e2 != null ? c2829e2.f12302h : 0;
            int i3 = c2829e3 != null ? c2829e3.f12302h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                C2829e<K, V> c2829e4 = c2829e3.f12296b;
                C2829e<K, V> c2829e5 = c2829e3.f12297c;
                int i5 = c2829e5 != null ? c2829e5.f12302h : 0;
                if (c2829e4 != null) {
                    i = c2829e4.f12302h;
                }
                int i6 = i - i5;
                if (i6 != -1 && (i6 != 0 || z)) {
                    m13671j(c2829e3);
                }
                m13670i(c2829e);
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                C2829e<K, V> c2829e6 = c2829e2.f12296b;
                C2829e<K, V> c2829e7 = c2829e2.f12297c;
                int i7 = c2829e7 != null ? c2829e7.f12302h : 0;
                if (c2829e6 != null) {
                    i = c2829e6.f12302h;
                }
                int i8 = i - i7;
                if (i8 != 1 && (i8 != 0 || z)) {
                    m13670i(c2829e2);
                }
                m13671j(c2829e);
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                c2829e.f12302h = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                c2829e.f12302h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            c2829e = c2829e.f12295a;
        }
    }

    /* renamed from: h */
    private void m13669h(C2829e<K, V> c2829e, C2829e<K, V> c2829e2) {
        C2829e<K, V> c2829e3 = c2829e.f12295a;
        c2829e.f12295a = null;
        if (c2829e2 != null) {
            c2829e2.f12295a = c2829e3;
        }
        if (c2829e3 == null) {
            this.f12281c = c2829e2;
        } else if (c2829e3.f12296b == c2829e) {
            c2829e3.f12296b = c2829e2;
        } else {
            c2829e3.f12297c = c2829e2;
        }
    }

    /* renamed from: i */
    private void m13670i(C2829e<K, V> c2829e) {
        C2829e<K, V> c2829e2 = c2829e.f12296b;
        C2829e<K, V> c2829e3 = c2829e.f12297c;
        C2829e<K, V> c2829e4 = c2829e3.f12296b;
        C2829e<K, V> c2829e5 = c2829e3.f12297c;
        c2829e.f12297c = c2829e4;
        if (c2829e4 != null) {
            c2829e4.f12295a = c2829e;
        }
        m13669h(c2829e, c2829e3);
        c2829e3.f12296b = c2829e;
        c2829e.f12295a = c2829e3;
        int i = 0;
        int max = Math.max(c2829e2 != null ? c2829e2.f12302h : 0, c2829e4 != null ? c2829e4.f12302h : 0) + 1;
        c2829e.f12302h = max;
        if (c2829e5 != null) {
            i = c2829e5.f12302h;
        }
        c2829e3.f12302h = Math.max(max, i) + 1;
    }

    /* renamed from: j */
    private void m13671j(C2829e<K, V> c2829e) {
        C2829e<K, V> c2829e2 = c2829e.f12296b;
        C2829e<K, V> c2829e3 = c2829e.f12297c;
        C2829e<K, V> c2829e4 = c2829e2.f12296b;
        C2829e<K, V> c2829e5 = c2829e2.f12297c;
        c2829e.f12296b = c2829e5;
        if (c2829e5 != null) {
            c2829e5.f12295a = c2829e;
        }
        m13669h(c2829e, c2829e2);
        c2829e2.f12297c = c2829e;
        c2829e.f12295a = c2829e2;
        int i = 0;
        int max = Math.max(c2829e3 != null ? c2829e3.f12302h : 0, c2829e5 != null ? c2829e5.f12302h : 0) + 1;
        c2829e.f12302h = max;
        if (c2829e4 != null) {
            i = c2829e4.f12302h;
        }
        c2829e2.f12302h = Math.max(max, i) + 1;
    }

    /* renamed from: b */
    C2829e<K, V> mo9975b(K k, boolean z) {
        int i;
        C2829e<K, V> c2829e;
        Comparator<? super K> comparator = this.f12280b;
        C2829e<K, V> c2829e2 = this.f12281c;
        if (c2829e2 != null) {
            Comparable comparable = comparator == f12279a ? (Comparable) k : null;
            while (true) {
                Object obj = (K) c2829e2.f12300f;
                i = comparable != null ? comparable.compareTo(obj) : comparator.compare(k, obj);
                if (i == 0) {
                    return c2829e2;
                }
                C2829e<K, V> c2829e3 = i < 0 ? c2829e2.f12296b : c2829e2.f12297c;
                if (c2829e3 == null) {
                    break;
                }
                c2829e2 = c2829e3;
            }
        } else {
            i = 0;
        }
        if (!z) {
            return null;
        }
        C2829e<K, V> c2829e4 = this.f12284f;
        if (c2829e2 != null) {
            c2829e = new C2829e<>(c2829e2, k, c2829e4, c2829e4.f12299e);
            if (i < 0) {
                c2829e2.f12296b = c2829e;
            } else {
                c2829e2.f12297c = c2829e;
            }
            m13668e(c2829e2, true);
        } else if (comparator == f12279a && !(k instanceof Comparable)) {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        } else {
            c2829e = new C2829e<>(c2829e2, k, c2829e4, c2829e4.f12299e);
            this.f12281c = c2829e;
        }
        this.f12282d++;
        this.f12283e++;
        return c2829e;
    }

    /* renamed from: c */
    C2829e<K, V> mo9976c(Map.Entry<?, ?> entry) {
        C2829e<K, V> mo9979d = mo9979d(entry.getKey());
        if (mo9979d != null && m13667a(mo9979d.f12301g, entry.getValue())) {
            return mo9979d;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f12281c = null;
        this.f12282d = 0;
        this.f12283e++;
        C2829e<K, V> c2829e = this.f12284f;
        c2829e.f12299e = c2829e;
        c2829e.f12298d = c2829e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return mo9979d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    C2829e<K, V> mo9979d(Object obj) {
        if (obj != 0) {
            try {
                return mo9975b(obj, false);
            } catch (ClassCastException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C2822h<K, V>.C2824b c2824b = this.f12285g;
        if (c2824b != null) {
            return c2824b;
        }
        C2822h<K, V>.C2824b c2824b2 = new C2824b();
        this.f12285g = c2824b2;
        return c2824b2;
    }

    /* renamed from: f */
    void mo9981f(C2829e<K, V> c2829e, boolean z) {
        int i;
        if (z) {
            C2829e<K, V> c2829e2 = c2829e.f12299e;
            c2829e2.f12298d = c2829e.f12298d;
            c2829e.f12298d.f12299e = c2829e2;
        }
        C2829e<K, V> c2829e3 = c2829e.f12296b;
        C2829e<K, V> c2829e4 = c2829e.f12297c;
        C2829e<K, V> c2829e5 = c2829e.f12295a;
        int i2 = 0;
        if (c2829e3 == null || c2829e4 == null) {
            if (c2829e3 != null) {
                m13669h(c2829e, c2829e3);
                c2829e.f12296b = null;
            } else if (c2829e4 != null) {
                m13669h(c2829e, c2829e4);
                c2829e.f12297c = null;
            } else {
                m13669h(c2829e, null);
            }
            m13668e(c2829e5, false);
            this.f12282d--;
            this.f12283e++;
            return;
        }
        C2829e<K, V> mo10007b = c2829e3.f12302h > c2829e4.f12302h ? c2829e3.mo10007b() : c2829e4.mo10006a();
        mo9981f(mo10007b, false);
        C2829e<K, V> c2829e6 = c2829e.f12296b;
        if (c2829e6 != null) {
            i = c2829e6.f12302h;
            mo10007b.f12296b = c2829e6;
            c2829e6.f12295a = mo10007b;
            c2829e.f12296b = null;
        } else {
            i = 0;
        }
        C2829e<K, V> c2829e7 = c2829e.f12297c;
        if (c2829e7 != null) {
            i2 = c2829e7.f12302h;
            mo10007b.f12297c = c2829e7;
            c2829e7.f12295a = mo10007b;
            c2829e.f12297c = null;
        }
        mo10007b.f12302h = Math.max(i, i2) + 1;
        m13669h(c2829e, mo10007b);
    }

    /* renamed from: g */
    C2829e<K, V> mo9982g(Object obj) {
        C2829e<K, V> mo9979d = mo9979d(obj);
        if (mo9979d != null) {
            mo9981f(mo9979d, true);
        }
        return mo9979d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C2829e<K, V> mo9979d = mo9979d(obj);
        if (mo9979d != null) {
            return mo9979d.f12301g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        C2822h<K, V>.C2826c c2826c = this.f12286h;
        if (c2826c != null) {
            return c2826c;
        }
        C2822h<K, V>.C2826c c2826c2 = new C2826c();
        this.f12286h = c2826c2;
        return c2826c2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        Objects.requireNonNull(k, "key == null");
        C2829e<K, V> mo9975b = mo9975b(k, true);
        V v2 = mo9975b.f12301g;
        mo9975b.f12301g = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C2829e<K, V> mo9982g = mo9982g(obj);
        if (mo9982g != null) {
            return mo9982g.f12301g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f12282d;
    }
}
