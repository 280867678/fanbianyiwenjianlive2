package android.arch.p001a.p003b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.arch.a.b.b */
/* loaded from: classes3.dex */
public class C0008b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a */
    private C0012c<K, V> f28a;

    /* renamed from: b */
    private C0012c<K, V> f29b;

    /* renamed from: c */
    private WeakHashMap<AbstractC0015f<K, V>, Boolean> f30c = new WeakHashMap<>();

    /* renamed from: d */
    private int f31d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.arch.a.b.b$f */
    /* loaded from: classes3.dex */
    public interface AbstractC0015f<K, V> {
        /* renamed from: a_ */
        void mo72568a_(@AbstractC0208af C0012c<K, V> cVar);
    }

    /* renamed from: a */
    protected C0012c<K, V> mo72581a(K k) {
        C0012c<K, V> cVar = this.f28a;
        while (cVar != null && !cVar.f32a.equals(k)) {
            cVar = cVar.f34c;
        }
        return cVar;
    }

    /* renamed from: a */
    public V mo72580a(@AbstractC0208af K k, @AbstractC0208af V v) {
        C0012c<K, V> a = mo72581a((C0008b<K, V>) k);
        if (a != null) {
            return a.f33b;
        }
        m72577b(k, v);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C0012c<K, V> m72577b(@AbstractC0208af K k, @AbstractC0208af V v) {
        C0012c<K, V> cVar = new C0012c<>(k, v);
        this.f31d++;
        C0012c<K, V> cVar2 = this.f29b;
        if (cVar2 == null) {
            this.f28a = cVar;
            this.f29b = this.f28a;
            return cVar;
        }
        cVar2.f34c = cVar;
        cVar.f35d = cVar2;
        this.f29b = cVar;
        return cVar;
    }

    /* renamed from: b */
    public V mo72578b(@AbstractC0208af K k) {
        C0012c<K, V> a = mo72581a((C0008b<K, V>) k);
        if (a == null) {
            return null;
        }
        this.f31d--;
        if (!this.f30c.isEmpty()) {
            for (AbstractC0015f<K, V> fVar : this.f30c.keySet()) {
                fVar.mo72568a_(a);
            }
        }
        if (a.f35d != null) {
            a.f35d.f34c = a.f34c;
        } else {
            this.f28a = a.f34c;
        }
        if (a.f34c != null) {
            a.f34c.f35d = a.f35d;
        } else {
            this.f29b = a.f35d;
        }
        a.f34c = null;
        a.f35d = null;
        return a.f33b;
    }

    /* renamed from: a */
    public int m72583a() {
        return this.f31d;
    }

    @Override // java.lang.Iterable
    @AbstractC0208af
    public Iterator<Map.Entry<K, V>> iterator() {
        C0010a aVar = new C0010a(this.f28a, this.f29b);
        this.f30c.put(aVar, false);
        return aVar;
    }

    /* renamed from: b */
    public Iterator<Map.Entry<K, V>> m72579b() {
        C0011b bVar = new C0011b(this.f29b, this.f28a);
        this.f30c.put(bVar, false);
        return bVar;
    }

    /* renamed from: c */
    public C0008b<K, V>.C0013d m72576c() {
        C0008b<K, V>.C0013d dVar = new C0013d();
        this.f30c.put(dVar, false);
        return dVar;
    }

    /* renamed from: d */
    public Map.Entry<K, V> m72575d() {
        return this.f28a;
    }

    /* renamed from: e */
    public Map.Entry<K, V> m72574e() {
        return this.f29b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0008b)) {
            return false;
        }
        C0008b bVar = (C0008b) obj;
        if (m72583a() != bVar.m72583a()) {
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

    /* renamed from: android.arch.a.b.b$e */
    /* loaded from: classes3.dex */
    private static abstract class AbstractC0014e<K, V> implements AbstractC0015f<K, V>, Iterator<Map.Entry<K, V>> {

        /* renamed from: a */
        C0012c<K, V> f39a;

        /* renamed from: b */
        C0012c<K, V> f40b;

        /* renamed from: a */
        abstract C0012c<K, V> mo72571a(C0012c<K, V> cVar);

        /* renamed from: b */
        abstract C0012c<K, V> mo72569b(C0012c<K, V> cVar);

        AbstractC0014e(C0012c<K, V> cVar, C0012c<K, V> cVar2) {
            this.f39a = cVar2;
            this.f40b = cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f40b != null;
        }

        @Override // android.arch.p001a.p003b.C0008b.AbstractC0015f
        /* renamed from: a_ */
        public void mo72568a_(@AbstractC0208af C0012c<K, V> cVar) {
            if (this.f39a == cVar && cVar == this.f40b) {
                this.f40b = null;
                this.f39a = null;
            }
            C0012c<K, V> cVar2 = this.f39a;
            if (cVar2 == cVar) {
                this.f39a = mo72569b(cVar2);
            }
            if (this.f40b == cVar) {
                this.f40b = m72570b();
            }
        }

        /* renamed from: b */
        private C0012c<K, V> m72570b() {
            C0012c<K, V> cVar = this.f40b;
            C0012c<K, V> cVar2 = this.f39a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return mo72571a(cVar);
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            C0012c<K, V> cVar = this.f40b;
            this.f40b = m72570b();
            return cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.arch.a.b.b$a */
    /* loaded from: classes3.dex */
    public static class C0010a<K, V> extends AbstractC0014e<K, V> {
        C0010a(C0012c<K, V> cVar, C0012c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // android.arch.p001a.p003b.C0008b.AbstractC0014e
        /* renamed from: a */
        C0012c<K, V> mo72571a(C0012c<K, V> cVar) {
            return cVar.f34c;
        }

        @Override // android.arch.p001a.p003b.C0008b.AbstractC0014e
        /* renamed from: b */
        C0012c<K, V> mo72569b(C0012c<K, V> cVar) {
            return cVar.f35d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.arch.a.b.b$b */
    /* loaded from: classes3.dex */
    public static class C0011b<K, V> extends AbstractC0014e<K, V> {
        C0011b(C0012c<K, V> cVar, C0012c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // android.arch.p001a.p003b.C0008b.AbstractC0014e
        /* renamed from: a */
        C0012c<K, V> mo72571a(C0012c<K, V> cVar) {
            return cVar.f35d;
        }

        @Override // android.arch.p001a.p003b.C0008b.AbstractC0014e
        /* renamed from: b */
        C0012c<K, V> mo72569b(C0012c<K, V> cVar) {
            return cVar.f34c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.arch.a.b.b$d */
    /* loaded from: classes3.dex */
    public class C0013d implements AbstractC0015f<K, V>, Iterator<Map.Entry<K, V>> {

        /* renamed from: b */
        private C0012c<K, V> f37b;

        /* renamed from: c */
        private boolean f38c;

        private C0013d() {
            this.f38c = true;
        }

        @Override // android.arch.p001a.p003b.C0008b.AbstractC0015f
        /* renamed from: a_ */
        public void mo72568a_(@AbstractC0208af C0012c<K, V> cVar) {
            C0012c<K, V> cVar2 = this.f37b;
            if (cVar == cVar2) {
                this.f37b = cVar2.f35d;
                this.f38c = this.f37b == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f38c) {
                return C0008b.this.f28a != null;
            }
            C0012c<K, V> cVar = this.f37b;
            return (cVar == null || cVar.f34c == null) ? false : true;
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (this.f38c) {
                this.f38c = false;
                this.f37b = C0008b.this.f28a;
            } else {
                C0012c<K, V> cVar = this.f37b;
                this.f37b = cVar != null ? cVar.f34c : null;
            }
            return this.f37b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.arch.a.b.b$c */
    /* loaded from: classes3.dex */
    public static class C0012c<K, V> implements Map.Entry<K, V> {
        @AbstractC0208af

        /* renamed from: a */
        final K f32a;
        @AbstractC0208af

        /* renamed from: b */
        final V f33b;

        /* renamed from: c */
        C0012c<K, V> f34c;

        /* renamed from: d */
        C0012c<K, V> f35d;

        C0012c(@AbstractC0208af K k, @AbstractC0208af V v) {
            this.f32a = k;
            this.f33b = v;
        }

        @Override // java.util.Map.Entry
        @AbstractC0208af
        public K getKey() {
            return this.f32a;
        }

        @Override // java.util.Map.Entry
        @AbstractC0208af
        public V getValue() {
            return this.f33b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f32a + "=" + this.f33b;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0012c)) {
                return false;
            }
            C0012c cVar = (C0012c) obj;
            return this.f32a.equals(cVar.f32a) && this.f33b.equals(cVar.f33b);
        }
    }
}
