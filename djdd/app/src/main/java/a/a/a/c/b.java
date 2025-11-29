package a.a.a.c;

import a.b.a.g0;
import a.b.a.o0;
import com.ali.auth.third.login.LoginConstants;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: SafeIterableMap.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a  reason: collision with root package name */
    private d<K, V> f97a;

    /* renamed from: b  reason: collision with root package name */
    private d<K, V> f98b;

    /* renamed from: c  reason: collision with root package name */
    private WeakHashMap<g<K, V>, Boolean> f99c = new WeakHashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private int f100d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: a.a.a.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0001b<K, V> extends f<K, V> {
        C0001b(d<K, V> dVar, d<K, V> dVar2) {
            super(dVar, dVar2);
        }

        @Override // a.a.a.c.b.f
        d<K, V> b(d<K, V> dVar) {
            return dVar.f104d;
        }

        @Override // a.a.a.c.b.f
        d<K, V> c(d<K, V> dVar) {
            return dVar.f103c;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    private static class c<K, V> extends f<K, V> {
        c(d<K, V> dVar, d<K, V> dVar2) {
            super(dVar, dVar2);
        }

        @Override // a.a.a.c.b.f
        d<K, V> b(d<K, V> dVar) {
            return dVar.f103c;
        }

        @Override // a.a.a.c.b.f
        d<K, V> c(d<K, V> dVar) {
            return dVar.f104d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static class d<K, V> implements Map.Entry<K, V> {
        @g0

        /* renamed from: a  reason: collision with root package name */
        final K f101a;
        @g0

        /* renamed from: b  reason: collision with root package name */
        final V f102b;

        /* renamed from: c  reason: collision with root package name */
        d<K, V> f103c;

        /* renamed from: d  reason: collision with root package name */
        d<K, V> f104d;

        d(@g0 K k2, @g0 V v) {
            this.f101a = k2;
            this.f102b = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f101a.equals(dVar.f101a) && this.f102b.equals(dVar.f102b);
        }

        @Override // java.util.Map.Entry
        @g0
        public K getKey() {
            return this.f101a;
        }

        @Override // java.util.Map.Entry
        @g0
        public V getValue() {
            return this.f102b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f101a + LoginConstants.EQUAL + this.f102b;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    private class e implements Iterator<Map.Entry<K, V>>, g<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private d<K, V> f105a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f106b;

        private e() {
            this.f106b = true;
        }

        @Override // a.a.a.c.b.g
        public void a(@g0 d<K, V> dVar) {
            d<K, V> dVar2 = this.f105a;
            if (dVar == dVar2) {
                this.f105a = dVar2.f104d;
                this.f106b = this.f105a == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f106b) {
                return b.this.f97a != null;
            }
            d<K, V> dVar = this.f105a;
            return (dVar == null || dVar.f103c == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (this.f106b) {
                this.f106b = false;
                this.f105a = b.this.f97a;
            } else {
                d<K, V> dVar = this.f105a;
                this.f105a = dVar != null ? dVar.f103c : null;
            }
            return this.f105a;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    private static abstract class f<K, V> implements Iterator<Map.Entry<K, V>>, g<K, V> {

        /* renamed from: a  reason: collision with root package name */
        d<K, V> f108a;

        /* renamed from: b  reason: collision with root package name */
        d<K, V> f109b;

        f(d<K, V> dVar, d<K, V> dVar2) {
            this.f108a = dVar2;
            this.f109b = dVar;
        }

        @Override // a.a.a.c.b.g
        public void a(@g0 d<K, V> dVar) {
            if (this.f108a == dVar && dVar == this.f109b) {
                this.f109b = null;
                this.f108a = null;
            }
            d<K, V> dVar2 = this.f108a;
            if (dVar2 == dVar) {
                this.f108a = b(dVar2);
            }
            if (this.f109b == dVar) {
                this.f109b = a();
            }
        }

        abstract d<K, V> b(d<K, V> dVar);

        abstract d<K, V> c(d<K, V> dVar);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f109b != null;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            d<K, V> dVar = this.f109b;
            this.f109b = a();
            return dVar;
        }

        private d<K, V> a() {
            d<K, V> dVar = this.f109b;
            d<K, V> dVar2 = this.f108a;
            if (dVar == dVar2 || dVar2 == null) {
                return null;
            }
            return c(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public interface g<K, V> {
        void a(@g0 d<K, V> dVar);
    }

    public V b(@g0 K k2, @g0 V v) {
        d<K, V> a2 = a((b<K, V>) k2);
        if (a2 != null) {
            return a2.f102b;
        }
        a(k2, v);
        return null;
    }

    public Map.Entry<K, V> c() {
        return this.f98b;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        c cVar = new c(this.f98b, this.f97a);
        this.f99c.put(cVar, false);
        return cVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return !it.hasNext() && !it2.hasNext();
    }

    @Override // java.lang.Iterable
    @g0
    public Iterator<Map.Entry<K, V>> iterator() {
        C0001b bVar = new C0001b(this.f97a, this.f98b);
        this.f99c.put(bVar, false);
        return bVar;
    }

    public V remove(@g0 K k2) {
        d<K, V> a2 = a((b<K, V>) k2);
        if (a2 == null) {
            return null;
        }
        this.f100d--;
        if (!this.f99c.isEmpty()) {
            for (g<K, V> gVar : this.f99c.keySet()) {
                gVar.a(a2);
            }
        }
        d<K, V> dVar = a2.f104d;
        if (dVar != null) {
            dVar.f103c = a2.f103c;
        } else {
            this.f97a = a2.f103c;
        }
        d<K, V> dVar2 = a2.f103c;
        if (dVar2 != null) {
            dVar2.f104d = a2.f104d;
        } else {
            this.f98b = a2.f104d;
        }
        a2.f103c = null;
        a2.f104d = null;
        return a2.f102b;
    }

    public int size() {
        return this.f100d;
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

    protected d<K, V> a(K k2) {
        d<K, V> dVar = this.f97a;
        while (dVar != null && !dVar.f101a.equals(k2)) {
            dVar = dVar.f103c;
        }
        return dVar;
    }

    public b<K, V>.e b() {
        b<K, V>.e eVar = new e();
        this.f99c.put(eVar, false);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d<K, V> a(@g0 K k2, @g0 V v) {
        d<K, V> dVar = new d<>(k2, v);
        this.f100d++;
        d<K, V> dVar2 = this.f98b;
        if (dVar2 == null) {
            this.f97a = dVar;
            this.f98b = this.f97a;
            return dVar;
        }
        dVar2.f103c = dVar;
        dVar.f104d = dVar2;
        this.f98b = dVar;
        return dVar;
    }

    public Map.Entry<K, V> a() {
        return this.f97a;
    }
}
