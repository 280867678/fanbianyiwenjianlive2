package p006b.p015b.p016a.p018b;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: b.b.a.b.b */
/* loaded from: classes.dex */
public class C0922b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a */
    C0925c<K, V> f4839a;

    /* renamed from: b */
    private C0925c<K, V> f4840b;

    /* renamed from: c */
    private WeakHashMap<AbstractC0928f<K, V>, Boolean> f4841c = new WeakHashMap<>();

    /* renamed from: d */
    private int f4842d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.b.a.b.b$a */
    /* loaded from: classes.dex */
    public static class C0923a<K, V> extends AbstractC0927e<K, V> {
        C0923a(C0925c<K, V> c0925c, C0925c<K, V> c0925c2) {
            super(c0925c, c0925c2);
        }

        @Override // p006b.p015b.p016a.p018b.C0922b.AbstractC0927e
        /* renamed from: b */
        C0925c<K, V> mo23642b(C0925c<K, V> c0925c) {
            return c0925c.f4846d;
        }

        @Override // p006b.p015b.p016a.p018b.C0922b.AbstractC0927e
        /* renamed from: c */
        C0925c<K, V> mo23641c(C0925c<K, V> c0925c) {
            return c0925c.f4845c;
        }
    }

    /* renamed from: b.b.a.b.b$b */
    /* loaded from: classes.dex */
    private static class C0924b<K, V> extends AbstractC0927e<K, V> {
        C0924b(C0925c<K, V> c0925c, C0925c<K, V> c0925c2) {
            super(c0925c, c0925c2);
        }

        @Override // p006b.p015b.p016a.p018b.C0922b.AbstractC0927e
        /* renamed from: b */
        C0925c<K, V> mo23642b(C0925c<K, V> c0925c) {
            return c0925c.f4845c;
        }

        @Override // p006b.p015b.p016a.p018b.C0922b.AbstractC0927e
        /* renamed from: c */
        C0925c<K, V> mo23641c(C0925c<K, V> c0925c) {
            return c0925c.f4846d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.b.a.b.b$c */
    /* loaded from: classes.dex */
    public static class C0925c<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        final K f4843a;

        /* renamed from: b */
        final V f4844b;

        /* renamed from: c */
        C0925c<K, V> f4845c;

        /* renamed from: d */
        C0925c<K, V> f4846d;

        C0925c(K k, V v) {
            this.f4843a = k;
            this.f4844b = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0925c)) {
                return false;
            }
            C0925c c0925c = (C0925c) obj;
            return this.f4843a.equals(c0925c.f4843a) && this.f4844b.equals(c0925c.f4844b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f4843a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f4844b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f4843a.hashCode() ^ this.f4844b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f4843a + "=" + this.f4844b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.b.a.b.b$d */
    /* loaded from: classes.dex */
    public class C0926d implements Iterator<Map.Entry<K, V>>, AbstractC0928f<K, V> {

        /* renamed from: a */
        private C0925c<K, V> f4847a;

        /* renamed from: b */
        private boolean f4848b = true;

        C0926d() {
        }

        @Override // p006b.p015b.p016a.p018b.C0922b.AbstractC0928f
        /* renamed from: a */
        public void mo23638a(C0925c<K, V> c0925c) {
            C0925c<K, V> c0925c2 = this.f4847a;
            if (c0925c == c0925c2) {
                C0925c<K, V> c0925c3 = c0925c2.f4846d;
                this.f4847a = c0925c3;
                this.f4848b = c0925c3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public Map.Entry<K, V> next() {
            C0925c<K, V> c0925c;
            if (this.f4848b) {
                this.f4848b = false;
                c0925c = C0922b.this.f4839a;
            } else {
                C0925c<K, V> c0925c2 = this.f4847a;
                c0925c = c0925c2 != null ? c0925c2.f4845c : null;
            }
            this.f4847a = c0925c;
            return this.f4847a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f4848b) {
                return C0922b.this.f4839a != null;
            }
            C0925c<K, V> c0925c = this.f4847a;
            return (c0925c == null || c0925c.f4845c == null) ? false : true;
        }
    }

    /* renamed from: b.b.a.b.b$e */
    /* loaded from: classes.dex */
    private static abstract class AbstractC0927e<K, V> implements Iterator<Map.Entry<K, V>>, AbstractC0928f<K, V> {

        /* renamed from: a */
        C0925c<K, V> f4850a;

        /* renamed from: b */
        C0925c<K, V> f4851b;

        AbstractC0927e(C0925c<K, V> c0925c, C0925c<K, V> c0925c2) {
            this.f4850a = c0925c2;
            this.f4851b = c0925c;
        }

        /* renamed from: e */
        private C0925c<K, V> m23639e() {
            C0925c<K, V> c0925c = this.f4851b;
            C0925c<K, V> c0925c2 = this.f4850a;
            if (c0925c == c0925c2 || c0925c2 == null) {
                return null;
            }
            return mo23641c(c0925c);
        }

        @Override // p006b.p015b.p016a.p018b.C0922b.AbstractC0928f
        /* renamed from: a */
        public void mo23638a(C0925c<K, V> c0925c) {
            if (this.f4850a == c0925c && c0925c == this.f4851b) {
                this.f4851b = null;
                this.f4850a = null;
            }
            C0925c<K, V> c0925c2 = this.f4850a;
            if (c0925c2 == c0925c) {
                this.f4850a = mo23642b(c0925c2);
            }
            if (this.f4851b == c0925c) {
                this.f4851b = m23639e();
            }
        }

        /* renamed from: b */
        abstract C0925c<K, V> mo23642b(C0925c<K, V> c0925c);

        /* renamed from: c */
        abstract C0925c<K, V> mo23641c(C0925c<K, V> c0925c);

        @Override // java.util.Iterator
        /* renamed from: d */
        public Map.Entry<K, V> next() {
            C0925c<K, V> c0925c = this.f4851b;
            this.f4851b = m23639e();
            return c0925c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4851b != null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.b.a.b.b$f */
    /* loaded from: classes.dex */
    public interface AbstractC0928f<K, V> {
        /* renamed from: a */
        void mo23638a(C0925c<K, V> c0925c);
    }

    /* renamed from: b */
    public Map.Entry<K, V> m23650b() {
        return this.f4839a;
    }

    /* renamed from: c */
    protected C0925c<K, V> mo23649c(K k) {
        C0925c<K, V> c0925c = this.f4839a;
        while (c0925c != null && !c0925c.f4843a.equals(k)) {
            c0925c = c0925c.f4845c;
        }
        return c0925c;
    }

    /* renamed from: d */
    public C0922b<K, V>.C0926d m23648d() {
        C0922b<K, V>.C0926d c0926d = new C0926d();
        this.f4841c.put(c0926d, Boolean.FALSE);
        return c0926d;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0924b c0924b = new C0924b(this.f4840b, this.f4839a);
        this.f4841c.put(c0924b, Boolean.FALSE);
        return c0924b;
    }

    /* renamed from: e */
    public Map.Entry<K, V> m23647e() {
        return this.f4840b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0922b)) {
            return false;
        }
        C0922b c0922b = (C0922b) obj;
        if (size() != c0922b.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = c0922b.iterator();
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
    public C0925c<K, V> m23646f(K k, V v) {
        C0925c<K, V> c0925c = new C0925c<>(k, v);
        this.f4842d++;
        C0925c<K, V> c0925c2 = this.f4840b;
        if (c0925c2 == null) {
            this.f4839a = c0925c;
        } else {
            c0925c2.f4845c = c0925c;
            c0925c.f4846d = c0925c2;
        }
        this.f4840b = c0925c;
        return c0925c;
    }

    /* renamed from: g */
    public V mo23645g(K k, V v) {
        C0925c<K, V> mo23649c = mo23649c(k);
        if (mo23649c != null) {
            return mo23649c.f4844b;
        }
        m23646f(k, v);
        return null;
    }

    /* renamed from: h */
    public V mo23644h(K k) {
        C0925c<K, V> mo23649c = mo23649c(k);
        if (mo23649c == null) {
            return null;
        }
        this.f4842d--;
        if (!this.f4841c.isEmpty()) {
            for (AbstractC0928f<K, V> abstractC0928f : this.f4841c.keySet()) {
                abstractC0928f.mo23638a(mo23649c);
            }
        }
        C0925c<K, V> c0925c = mo23649c.f4846d;
        C0925c<K, V> c0925c2 = mo23649c.f4845c;
        if (c0925c != null) {
            c0925c.f4845c = c0925c2;
        } else {
            this.f4839a = c0925c2;
        }
        C0925c<K, V> c0925c3 = mo23649c.f4845c;
        if (c0925c3 != null) {
            c0925c3.f4846d = c0925c;
        } else {
            this.f4840b = c0925c;
        }
        mo23649c.f4845c = null;
        mo23649c.f4846d = null;
        return mo23649c.f4844b;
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
        C0923a c0923a = new C0923a(this.f4839a, this.f4840b);
        this.f4841c.put(c0923a, Boolean.FALSE);
        return c0923a;
    }

    public int size() {
        return this.f4842d;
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
