package android.arch.p005a.p007b;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: android.arch.a.b.b */
/* loaded from: classes.dex */
public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a */
    private C0005c<K, V> f13a;

    /* renamed from: b */
    private C0005c<K, V> f14b;

    /* renamed from: c */
    private WeakHashMap<AbstractC0008f<K, V>, Boolean> f15c = new WeakHashMap<>();

    /* renamed from: d */
    private int f16d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: android.arch.a.b.b$f */
    /* loaded from: classes.dex */
    public interface AbstractC0008f<K, V> {
        /* renamed from: a_ */
        void mo26262a_(C0005c<K, V> cVar);
    }

    /* renamed from: a */
    protected C0005c<K, V> mo26275a(K k) {
        C0005c<K, V> cVar = this.f13a;
        while (cVar != null && !cVar.f17a.equals(k)) {
            cVar = cVar.f19c;
        }
        return cVar;
    }

    /* renamed from: a */
    public V mo26274a(K k, V v) {
        C0005c<K, V> a = mo26275a((SafeIterableMap<K, V>) k);
        if (a != null) {
            return a.f18b;
        }
        m26271b(k, v);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C0005c<K, V> m26271b(K k, V v) {
        C0005c<K, V> cVar = new C0005c<>(k, v);
        this.f16d++;
        C0005c<K, V> cVar2 = this.f14b;
        if (cVar2 == null) {
            this.f13a = cVar;
            this.f14b = this.f13a;
            return cVar;
        }
        cVar2.f19c = cVar;
        cVar.f20d = cVar2;
        this.f14b = cVar;
        return cVar;
    }

    /* renamed from: b */
    public V mo26272b(K k) {
        C0005c<K, V> a = mo26275a((SafeIterableMap<K, V>) k);
        if (a == null) {
            return null;
        }
        this.f16d--;
        if (!this.f15c.isEmpty()) {
            for (AbstractC0008f<K, V> fVar : this.f15c.keySet()) {
                fVar.mo26262a_(a);
            }
        }
        if (a.f20d != null) {
            a.f20d.f19c = a.f19c;
        } else {
            this.f13a = a.f19c;
        }
        if (a.f19c != null) {
            a.f19c.f20d = a.f20d;
        } else {
            this.f14b = a.f20d;
        }
        a.f19c = null;
        a.f20d = null;
        return a.f18b;
    }

    /* renamed from: a */
    public int m26277a() {
        return this.f16d;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        C0003a aVar = new C0003a(this.f13a, this.f14b);
        this.f15c.put(aVar, false);
        return aVar;
    }

    /* renamed from: b */
    public Iterator<Map.Entry<K, V>> m26273b() {
        C0004b bVar = new C0004b(this.f14b, this.f13a);
        this.f15c.put(bVar, false);
        return bVar;
    }

    /* renamed from: c */
    public SafeIterableMap<K, V>.C0006d m26270c() {
        SafeIterableMap<K, V>.C0006d dVar = new C0006d();
        this.f15c.put(dVar, false);
        return dVar;
    }

    /* renamed from: d */
    public Map.Entry<K, V> m26269d() {
        return this.f13a;
    }

    /* renamed from: e */
    public Map.Entry<K, V> m26268e() {
        return this.f14b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SafeIterableMap)) {
            return false;
        }
        SafeIterableMap bVar = (SafeIterableMap) obj;
        if (m26277a() != bVar.m26277a()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it2 = iterator();
        Iterator<Map.Entry<K, V>> it3 = bVar.iterator();
        while (it2.hasNext() && it3.hasNext()) {
            Map.Entry<K, V> next = it2.next();
            Map.Entry<K, V> next2 = it3.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return !it2.hasNext() && !it3.hasNext();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it2 = iterator();
        while (it2.hasNext()) {
            sb.append(it2.next().toString());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: android.arch.a.b.b$e */
    /* loaded from: classes.dex */
    private static abstract class AbstractC0007e<K, V> implements AbstractC0008f<K, V>, Iterator<Map.Entry<K, V>> {

        /* renamed from: a */
        C0005c<K, V> f24a;

        /* renamed from: b */
        C0005c<K, V> f25b;

        /* renamed from: a */
        abstract C0005c<K, V> mo26265a(C0005c<K, V> cVar);

        /* renamed from: b */
        abstract C0005c<K, V> mo26263b(C0005c<K, V> cVar);

        AbstractC0007e(C0005c<K, V> cVar, C0005c<K, V> cVar2) {
            this.f24a = cVar2;
            this.f25b = cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f25b != null;
        }

        @Override // android.arch.p005a.p007b.SafeIterableMap.AbstractC0008f
        /* renamed from: a_ */
        public void mo26262a_(C0005c<K, V> cVar) {
            if (this.f24a == cVar && cVar == this.f25b) {
                this.f25b = null;
                this.f24a = null;
            }
            C0005c<K, V> cVar2 = this.f24a;
            if (cVar2 == cVar) {
                this.f24a = mo26263b(cVar2);
            }
            if (this.f25b == cVar) {
                this.f25b = m26264b();
            }
        }

        /* renamed from: b */
        private C0005c<K, V> m26264b() {
            C0005c<K, V> cVar = this.f25b;
            C0005c<K, V> cVar2 = this.f24a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return mo26265a(cVar);
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            C0005c<K, V> cVar = this.f25b;
            this.f25b = m26264b();
            return cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: android.arch.a.b.b$a */
    /* loaded from: classes.dex */
    public static class C0003a<K, V> extends AbstractC0007e<K, V> {
        C0003a(C0005c<K, V> cVar, C0005c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // android.arch.p005a.p007b.SafeIterableMap.AbstractC0007e
        /* renamed from: a */
        C0005c<K, V> mo26265a(C0005c<K, V> cVar) {
            return cVar.f19c;
        }

        @Override // android.arch.p005a.p007b.SafeIterableMap.AbstractC0007e
        /* renamed from: b */
        C0005c<K, V> mo26263b(C0005c<K, V> cVar) {
            return cVar.f20d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: android.arch.a.b.b$b */
    /* loaded from: classes.dex */
    public static class C0004b<K, V> extends AbstractC0007e<K, V> {
        C0004b(C0005c<K, V> cVar, C0005c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // android.arch.p005a.p007b.SafeIterableMap.AbstractC0007e
        /* renamed from: a */
        C0005c<K, V> mo26265a(C0005c<K, V> cVar) {
            return cVar.f20d;
        }

        @Override // android.arch.p005a.p007b.SafeIterableMap.AbstractC0007e
        /* renamed from: b */
        C0005c<K, V> mo26263b(C0005c<K, V> cVar) {
            return cVar.f19c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: android.arch.a.b.b$d */
    /* loaded from: classes.dex */
    public class C0006d implements AbstractC0008f<K, V>, Iterator<Map.Entry<K, V>> {

        /* renamed from: b */
        private C0005c<K, V> f22b;

        /* renamed from: c */
        private boolean f23c;

        private C0006d() {
            this.f23c = true;
        }

        @Override // android.arch.p005a.p007b.SafeIterableMap.AbstractC0008f
        /* renamed from: a_ */
        public void mo26262a_(C0005c<K, V> cVar) {
            C0005c<K, V> cVar2 = this.f22b;
            if (cVar == cVar2) {
                this.f22b = cVar2.f20d;
                this.f23c = this.f22b == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f23c) {
                return SafeIterableMap.this.f13a != null;
            }
            C0005c<K, V> cVar = this.f22b;
            return (cVar == null || cVar.f19c == null) ? false : true;
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (this.f23c) {
                this.f23c = false;
                this.f22b = SafeIterableMap.this.f13a;
            } else {
                C0005c<K, V> cVar = this.f22b;
                this.f22b = cVar != null ? cVar.f19c : null;
            }
            return this.f22b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: android.arch.a.b.b$c */
    /* loaded from: classes.dex */
    public static class C0005c<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        final K f17a;

        /* renamed from: b */
        final V f18b;

        /* renamed from: c */
        C0005c<K, V> f19c;

        /* renamed from: d */
        C0005c<K, V> f20d;

        C0005c(K k, V v) {
            this.f17a = k;
            this.f18b = v;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f17a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f18b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f17a + ContainerUtils.KEY_VALUE_DELIMITER + this.f18b;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0005c)) {
                return false;
            }
            C0005c cVar = (C0005c) obj;
            return this.f17a.equals(cVar.f17a) && this.f18b.equals(cVar.f18b);
        }
    }
}
