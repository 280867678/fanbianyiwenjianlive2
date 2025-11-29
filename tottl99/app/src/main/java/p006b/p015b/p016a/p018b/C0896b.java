package p006b.p015b.p016a.p018b;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: b.b.a.b.b */
/* loaded from: classes.dex */
public class C0896b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a */
    C0899c<K, V> f4848a;

    /* renamed from: b */
    private C0899c<K, V> f4849b;

    /* renamed from: c */
    private WeakHashMap<AbstractC0902f<K, V>, Boolean> f4850c = new WeakHashMap<>();

    /* renamed from: d */
    private int f4851d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.b.a.b.b$a */
    /* loaded from: classes.dex */
    public static class C0897a<K, V> extends AbstractC0901e<K, V> {
        C0897a(C0899c<K, V> c0899c, C0899c<K, V> c0899c2) {
            super(c0899c, c0899c2);
        }

        @Override // p006b.p015b.p016a.p018b.C0896b.AbstractC0901e
        /* renamed from: b */
        C0899c<K, V> mo5240b(C0899c<K, V> c0899c) {
            return c0899c.f4855d;
        }

        @Override // p006b.p015b.p016a.p018b.C0896b.AbstractC0901e
        /* renamed from: c */
        C0899c<K, V> mo5241c(C0899c<K, V> c0899c) {
            return c0899c.f4854c;
        }
    }

    /* renamed from: b.b.a.b.b$b */
    /* loaded from: classes.dex */
    private static class C0898b<K, V> extends AbstractC0901e<K, V> {
        C0898b(C0899c<K, V> c0899c, C0899c<K, V> c0899c2) {
            super(c0899c, c0899c2);
        }

        @Override // p006b.p015b.p016a.p018b.C0896b.AbstractC0901e
        /* renamed from: b */
        C0899c<K, V> mo5240b(C0899c<K, V> c0899c) {
            return c0899c.f4854c;
        }

        @Override // p006b.p015b.p016a.p018b.C0896b.AbstractC0901e
        /* renamed from: c */
        C0899c<K, V> mo5241c(C0899c<K, V> c0899c) {
            return c0899c.f4855d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.b.a.b.b$c */
    /* loaded from: classes.dex */
    public static class C0899c<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        final K f4852a;

        /* renamed from: b */
        final V f4853b;

        /* renamed from: c */
        C0899c<K, V> f4854c;

        /* renamed from: d */
        C0899c<K, V> f4855d;

        C0899c(K k, V v) {
            this.f4852a = k;
            this.f4853b = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0899c)) {
                return false;
            }
            C0899c c0899c = (C0899c) obj;
            return this.f4852a.equals(c0899c.f4852a) && this.f4853b.equals(c0899c.f4853b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f4852a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f4853b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f4852a.hashCode() ^ this.f4853b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f4852a + "=" + this.f4853b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.b.a.b.b$d */
    /* loaded from: classes.dex */
    public class C0900d implements Iterator<Map.Entry<K, V>>, AbstractC0902f<K, V> {

        /* renamed from: a */
        private C0899c<K, V> f4856a;

        /* renamed from: b */
        private boolean f4857b = true;

        C0900d() {
        }

        @Override // p006b.p015b.p016a.p018b.C0896b.AbstractC0902f
        /* renamed from: a */
        public void mo5248a(C0899c<K, V> c0899c) {
            C0899c<K, V> c0899c2 = this.f4856a;
            if (c0899c == c0899c2) {
                C0899c<K, V> c0899c3 = c0899c2.f4855d;
                this.f4856a = c0899c3;
                this.f4857b = c0899c3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public Map.Entry<K, V> next() {
            C0899c<K, V> c0899c;
            if (this.f4857b) {
                this.f4857b = false;
                c0899c = C0896b.this.f4848a;
            } else {
                C0899c<K, V> c0899c2 = this.f4856a;
                c0899c = c0899c2 != null ? c0899c2.f4854c : null;
            }
            this.f4856a = c0899c;
            return this.f4856a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f4857b) {
                return C0896b.this.f4848a != null;
            }
            C0899c<K, V> c0899c = this.f4856a;
            return (c0899c == null || c0899c.f4854c == null) ? false : true;
        }
    }

    /* renamed from: b.b.a.b.b$e */
    /* loaded from: classes.dex */
    private static abstract class AbstractC0901e<K, V> implements Iterator<Map.Entry<K, V>>, AbstractC0902f<K, V> {

        /* renamed from: a */
        C0899c<K, V> f4859a;

        /* renamed from: b */
        C0899c<K, V> f4860b;

        AbstractC0901e(C0899c<K, V> c0899c, C0899c<K, V> c0899c2) {
            this.f4859a = c0899c2;
            this.f4860b = c0899c;
        }

        /* renamed from: e */
        private C0899c<K, V> m5055e() {
            C0899c<K, V> c0899c = this.f4860b;
            C0899c<K, V> c0899c2 = this.f4859a;
            if (c0899c == c0899c2 || c0899c2 == null) {
                return null;
            }
            return mo5241c(c0899c);
        }

        @Override // p006b.p015b.p016a.p018b.C0896b.AbstractC0902f
        /* renamed from: a */
        public void mo5248a(C0899c<K, V> c0899c) {
            if (this.f4859a == c0899c && c0899c == this.f4860b) {
                this.f4860b = null;
                this.f4859a = null;
            }
            C0899c<K, V> c0899c2 = this.f4859a;
            if (c0899c2 == c0899c) {
                this.f4859a = mo5240b(c0899c2);
            }
            if (this.f4860b == c0899c) {
                this.f4860b = m5055e();
            }
        }

        /* renamed from: b */
        abstract C0899c<K, V> mo5240b(C0899c<K, V> c0899c);

        /* renamed from: c */
        abstract C0899c<K, V> mo5241c(C0899c<K, V> c0899c);

        @Override // java.util.Iterator
        /* renamed from: d */
        public Map.Entry<K, V> next() {
            C0899c<K, V> c0899c = this.f4860b;
            this.f4860b = m5055e();
            return c0899c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4860b != null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.b.a.b.b$f */
    /* loaded from: classes.dex */
    public interface AbstractC0902f<K, V> {
        /* renamed from: a */
        void mo5248a(C0899c<K, V> c0899c);
    }

    /* renamed from: b */
    public Map.Entry<K, V> mo5230b() {
        return this.f4848a;
    }

    /* renamed from: c */
    protected C0899c<K, V> mo5225c(K k) {
        C0899c<K, V> c0899c = this.f4848a;
        while (c0899c != null && !c0899c.f4852a.equals(k)) {
            c0899c = c0899c.f4854c;
        }
        return c0899c;
    }

    /* renamed from: d */
    public C0896b<K, V>.C0900d mo5231d() {
        C0896b<K, V>.C0900d c0900d = new C0900d();
        this.f4850c.put(c0900d, Boolean.FALSE);
        return c0900d;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0898b c0898b = new C0898b(this.f4849b, this.f4848a);
        this.f4850c.put(c0898b, Boolean.FALSE);
        return c0898b;
    }

    /* renamed from: e */
    public Map.Entry<K, V> mo5233e() {
        return this.f4849b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0896b)) {
            return false;
        }
        C0896b c0896b = (C0896b) obj;
        if (size() != c0896b.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = c0896b.iterator();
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
    public C0899c<K, V> mo5235f(K k, V v) {
        C0899c<K, V> c0899c = new C0899c<>(k, v);
        this.f4851d++;
        C0899c<K, V> c0899c2 = this.f4849b;
        if (c0899c2 == null) {
            this.f4848a = c0899c;
        } else {
            c0899c2.f4854c = c0899c;
            c0899c.f4855d = c0899c2;
        }
        this.f4849b = c0899c;
        return c0899c;
    }

    /* renamed from: g */
    public V mo5227g(K k, V v) {
        C0899c<K, V> mo5225c = mo5225c(k);
        if (mo5225c != null) {
            return mo5225c.f4853b;
        }
        mo5235f(k, v);
        return null;
    }

    /* renamed from: h */
    public V mo5228h(K k) {
        C0899c<K, V> mo5225c = mo5225c(k);
        if (mo5225c == null) {
            return null;
        }
        this.f4851d--;
        if (!this.f4850c.isEmpty()) {
            for (AbstractC0902f<K, V> abstractC0902f : this.f4850c.keySet()) {
                abstractC0902f.mo5248a(mo5225c);
            }
        }
        C0899c<K, V> c0899c = mo5225c.f4855d;
        C0899c<K, V> c0899c2 = mo5225c.f4854c;
        if (c0899c != null) {
            c0899c.f4854c = c0899c2;
        } else {
            this.f4848a = c0899c2;
        }
        C0899c<K, V> c0899c3 = mo5225c.f4854c;
        if (c0899c3 != null) {
            c0899c3.f4855d = c0899c;
        } else {
            this.f4849b = c0899c;
        }
        mo5225c.f4854c = null;
        mo5225c.f4855d = null;
        return mo5225c.f4853b;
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
        C0897a c0897a = new C0897a(this.f4848a, this.f4849b);
        this.f4850c.put(c0897a, Boolean.FALSE);
        return c0897a;
    }

    public int size() {
        return this.f4851d;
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
