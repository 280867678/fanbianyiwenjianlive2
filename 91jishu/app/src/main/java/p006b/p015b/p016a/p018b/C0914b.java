package p006b.p015b.p016a.p018b;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: b.b.a.b.b */
/* loaded from: classes.dex */
public class C0914b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a */
    C0917c<K, V> f4854a;

    /* renamed from: b */
    private C0917c<K, V> f4855b;

    /* renamed from: c */
    private WeakHashMap<AbstractC0920f<K, V>, Boolean> f4856c = new WeakHashMap<>();

    /* renamed from: d */
    private int f4857d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.b.a.b.b$a */
    /* loaded from: classes.dex */
    public static class C0915a<K, V> extends AbstractC0919e<K, V> {
        C0915a(C0917c<K, V> c0917c, C0917c<K, V> c0917c2) {
            super(c0917c, c0917c2);
        }

        @Override // p006b.p015b.p016a.p018b.C0914b.AbstractC0919e
        /* renamed from: b */
        C0917c<K, V> mo22597b(C0917c<K, V> c0917c) {
            return c0917c.f4861d;
        }

        @Override // p006b.p015b.p016a.p018b.C0914b.AbstractC0919e
        /* renamed from: c */
        C0917c<K, V> mo22596c(C0917c<K, V> c0917c) {
            return c0917c.f4860c;
        }
    }

    /* renamed from: b.b.a.b.b$b */
    /* loaded from: classes.dex */
    private static class C0916b<K, V> extends AbstractC0919e<K, V> {
        C0916b(C0917c<K, V> c0917c, C0917c<K, V> c0917c2) {
            super(c0917c, c0917c2);
        }

        @Override // p006b.p015b.p016a.p018b.C0914b.AbstractC0919e
        /* renamed from: b */
        C0917c<K, V> mo22597b(C0917c<K, V> c0917c) {
            return c0917c.f4860c;
        }

        @Override // p006b.p015b.p016a.p018b.C0914b.AbstractC0919e
        /* renamed from: c */
        C0917c<K, V> mo22596c(C0917c<K, V> c0917c) {
            return c0917c.f4861d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.b.a.b.b$c */
    /* loaded from: classes.dex */
    public static class C0917c<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        final K f4858a;

        /* renamed from: b */
        final V f4859b;

        /* renamed from: c */
        C0917c<K, V> f4860c;

        /* renamed from: d */
        C0917c<K, V> f4861d;

        C0917c(K k, V v) {
            this.f4858a = k;
            this.f4859b = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0917c)) {
                return false;
            }
            C0917c c0917c = (C0917c) obj;
            return this.f4858a.equals(c0917c.f4858a) && this.f4859b.equals(c0917c.f4859b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f4858a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f4859b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f4858a.hashCode() ^ this.f4859b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f4858a + "=" + this.f4859b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.b.a.b.b$d */
    /* loaded from: classes.dex */
    public class C0918d implements Iterator<Map.Entry<K, V>>, AbstractC0920f<K, V> {

        /* renamed from: a */
        private C0917c<K, V> f4862a;

        /* renamed from: b */
        private boolean f4863b = true;

        C0918d() {
        }

        @Override // p006b.p015b.p016a.p018b.C0914b.AbstractC0920f
        /* renamed from: a */
        public void mo22593a(C0917c<K, V> c0917c) {
            C0917c<K, V> c0917c2 = this.f4862a;
            if (c0917c == c0917c2) {
                C0917c<K, V> c0917c3 = c0917c2.f4861d;
                this.f4862a = c0917c3;
                this.f4863b = c0917c3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public Map.Entry<K, V> next() {
            C0917c<K, V> c0917c;
            if (this.f4863b) {
                this.f4863b = false;
                c0917c = C0914b.this.f4854a;
            } else {
                C0917c<K, V> c0917c2 = this.f4862a;
                c0917c = c0917c2 != null ? c0917c2.f4860c : null;
            }
            this.f4862a = c0917c;
            return this.f4862a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f4863b) {
                return C0914b.this.f4854a != null;
            }
            C0917c<K, V> c0917c = this.f4862a;
            return (c0917c == null || c0917c.f4860c == null) ? false : true;
        }
    }

    /* renamed from: b.b.a.b.b$e */
    /* loaded from: classes.dex */
    private static abstract class AbstractC0919e<K, V> implements Iterator<Map.Entry<K, V>>, AbstractC0920f<K, V> {

        /* renamed from: a */
        C0917c<K, V> f4865a;

        /* renamed from: b */
        C0917c<K, V> f4866b;

        AbstractC0919e(C0917c<K, V> c0917c, C0917c<K, V> c0917c2) {
            this.f4865a = c0917c2;
            this.f4866b = c0917c;
        }

        /* renamed from: e */
        private C0917c<K, V> m22594e() {
            C0917c<K, V> c0917c = this.f4866b;
            C0917c<K, V> c0917c2 = this.f4865a;
            if (c0917c == c0917c2 || c0917c2 == null) {
                return null;
            }
            return mo22596c(c0917c);
        }

        @Override // p006b.p015b.p016a.p018b.C0914b.AbstractC0920f
        /* renamed from: a */
        public void mo22593a(C0917c<K, V> c0917c) {
            if (this.f4865a == c0917c && c0917c == this.f4866b) {
                this.f4866b = null;
                this.f4865a = null;
            }
            C0917c<K, V> c0917c2 = this.f4865a;
            if (c0917c2 == c0917c) {
                this.f4865a = mo22597b(c0917c2);
            }
            if (this.f4866b == c0917c) {
                this.f4866b = m22594e();
            }
        }

        /* renamed from: b */
        abstract C0917c<K, V> mo22597b(C0917c<K, V> c0917c);

        /* renamed from: c */
        abstract C0917c<K, V> mo22596c(C0917c<K, V> c0917c);

        @Override // java.util.Iterator
        /* renamed from: d */
        public Map.Entry<K, V> next() {
            C0917c<K, V> c0917c = this.f4866b;
            this.f4866b = m22594e();
            return c0917c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4866b != null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.b.a.b.b$f */
    /* loaded from: classes.dex */
    public interface AbstractC0920f<K, V> {
        /* renamed from: a */
        void mo22593a(C0917c<K, V> c0917c);
    }

    /* renamed from: b */
    public Map.Entry<K, V> m22605b() {
        return this.f4854a;
    }

    /* renamed from: c */
    protected C0917c<K, V> mo22604c(K k) {
        C0917c<K, V> c0917c = this.f4854a;
        while (c0917c != null && !c0917c.f4858a.equals(k)) {
            c0917c = c0917c.f4860c;
        }
        return c0917c;
    }

    /* renamed from: d */
    public C0914b<K, V>.C0918d m22603d() {
        C0914b<K, V>.C0918d c0918d = new C0918d();
        this.f4856c.put(c0918d, Boolean.FALSE);
        return c0918d;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0916b c0916b = new C0916b(this.f4855b, this.f4854a);
        this.f4856c.put(c0916b, Boolean.FALSE);
        return c0916b;
    }

    /* renamed from: e */
    public Map.Entry<K, V> m22602e() {
        return this.f4855b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0914b)) {
            return false;
        }
        C0914b c0914b = (C0914b) obj;
        if (size() != c0914b.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = c0914b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return !it.hasNext() && !it2.hasNext();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public C0917c<K, V> m22601f(K k, V v) {
        C0917c<K, V> c0917c = new C0917c<>(k, v);
        this.f4857d++;
        C0917c<K, V> c0917c2 = this.f4855b;
        if (c0917c2 == null) {
            this.f4854a = c0917c;
        } else {
            c0917c2.f4860c = c0917c;
            c0917c.f4861d = c0917c2;
        }
        this.f4855b = c0917c;
        return c0917c;
    }

    /* renamed from: g */
    public V mo22600g(K k, V v) {
        C0917c<K, V> mo22604c = mo22604c(k);
        if (mo22604c != null) {
            return mo22604c.f4859b;
        }
        m22601f(k, v);
        return null;
    }

    /* renamed from: h */
    public V mo22599h(K k) {
        C0917c<K, V> mo22604c = mo22604c(k);
        if (mo22604c == null) {
            return null;
        }
        this.f4857d--;
        if (!this.f4856c.isEmpty()) {
            for (AbstractC0920f<K, V> abstractC0920f : this.f4856c.keySet()) {
                abstractC0920f.mo22593a(mo22604c);
            }
        }
        C0917c<K, V> c0917c = mo22604c.f4861d;
        C0917c<K, V> c0917c2 = mo22604c.f4860c;
        if (c0917c != null) {
            c0917c.f4860c = c0917c2;
        } else {
            this.f4854a = c0917c2;
        }
        C0917c<K, V> c0917c3 = mo22604c.f4860c;
        if (c0917c3 != null) {
            c0917c3.f4861d = c0917c;
        } else {
            this.f4855b = c0917c;
        }
        mo22604c.f4860c = null;
        mo22604c.f4861d = null;
        return mo22604c.f4859b;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().hashCode();
        }
        return i;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        C0915a c0915a = new C0915a(this.f4854a, this.f4855b);
        this.f4856c.put(c0915a, Boolean.FALSE);
        return c0915a;
    }

    public int size() {
        return this.f4857d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
