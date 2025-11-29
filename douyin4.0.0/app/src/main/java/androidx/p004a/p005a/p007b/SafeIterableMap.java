package androidx.p004a.p005a.p007b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.a.a.b.b */
/* loaded from: classes.dex */
public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a */
    C0046c<K, V> f21a;

    /* renamed from: b */
    private C0046c<K, V> f22b;

    /* renamed from: c */
    private WeakHashMap<AbstractC0049f<K, V>, Boolean> f23c = new WeakHashMap<>();

    /* renamed from: d */
    private int f24d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: androidx.a.a.b.b$f */
    /* loaded from: classes.dex */
    public interface AbstractC0049f<K, V> {
        /* renamed from: a_ */
        void mo43852a_(@NonNull C0046c<K, V> cVar);
    }

    /* renamed from: a */
    protected C0046c<K, V> mo43865a(K k) {
        C0046c<K, V> cVar = this.f21a;
        while (cVar != null && !cVar.f25a.equals(k)) {
            cVar = cVar.f27c;
        }
        return cVar;
    }

    /* renamed from: a */
    public V mo43864a(@NonNull K k, @NonNull V v) {
        C0046c<K, V> a = mo43865a(k);
        if (a != null) {
            return a.f26b;
        }
        m43861b(k, v);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C0046c<K, V> m43861b(@NonNull K k, @NonNull V v) {
        C0046c<K, V> cVar = new C0046c<>(k, v);
        this.f24d++;
        C0046c<K, V> cVar2 = this.f22b;
        if (cVar2 == null) {
            this.f21a = cVar;
            this.f22b = this.f21a;
            return cVar;
        }
        cVar2.f27c = cVar;
        cVar.f28d = cVar2;
        this.f22b = cVar;
        return cVar;
    }

    /* renamed from: b */
    public V mo43862b(@NonNull K k) {
        C0046c<K, V> a = mo43865a(k);
        if (a == null) {
            return null;
        }
        this.f24d--;
        if (!this.f23c.isEmpty()) {
            for (AbstractC0049f<K, V> fVar : this.f23c.keySet()) {
                fVar.mo43852a_(a);
            }
        }
        if (a.f28d != null) {
            a.f28d.f27c = a.f27c;
        } else {
            this.f21a = a.f27c;
        }
        if (a.f27c != null) {
            a.f27c.f28d = a.f28d;
        } else {
            this.f22b = a.f28d;
        }
        a.f27c = null;
        a.f28d = null;
        return a.f26b;
    }

    /* renamed from: a */
    public int m43866a() {
        return this.f24d;
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<Map.Entry<K, V>> iterator() {
        C0044a aVar = new C0044a(this.f21a, this.f22b);
        this.f23c.put(aVar, false);
        return aVar;
    }

    /* renamed from: b */
    public Iterator<Map.Entry<K, V>> m43863b() {
        C0045b bVar = new C0045b(this.f22b, this.f21a);
        this.f23c.put(bVar, false);
        return bVar;
    }

    /* renamed from: c */
    public SafeIterableMap<K, V>.C0047d m43860c() {
        SafeIterableMap<K, V>.C0047d dVar = new C0047d();
        this.f23c.put(dVar, false);
        return dVar;
    }

    /* renamed from: d */
    public Map.Entry<K, V> m43859d() {
        return this.f21a;
    }

    /* renamed from: e */
    public Map.Entry<K, V> m43858e() {
        return this.f22b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SafeIterableMap)) {
            return false;
        }
        SafeIterableMap bVar = (SafeIterableMap) obj;
        if (m43866a() != bVar.m43866a()) {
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

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().hashCode();
        }
        return i;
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

    /* compiled from: SafeIterableMap.java */
    /* renamed from: androidx.a.a.b.b$e */
    /* loaded from: classes.dex */
    private static abstract class AbstractC0048e<K, V> implements AbstractC0049f<K, V>, Iterator<Map.Entry<K, V>> {

        /* renamed from: a */
        C0046c<K, V> f32a;

        /* renamed from: b */
        C0046c<K, V> f33b;

        /* renamed from: a */
        abstract C0046c<K, V> mo43855a(C0046c<K, V> cVar);

        /* renamed from: b */
        abstract C0046c<K, V> mo43853b(C0046c<K, V> cVar);

        AbstractC0048e(C0046c<K, V> cVar, C0046c<K, V> cVar2) {
            this.f32a = cVar2;
            this.f33b = cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f33b != null;
        }

        @Override // androidx.p004a.p005a.p007b.SafeIterableMap.AbstractC0049f
        /* renamed from: a_ */
        public void mo43852a_(@NonNull C0046c<K, V> cVar) {
            if (this.f32a == cVar && cVar == this.f33b) {
                this.f33b = null;
                this.f32a = null;
            }
            C0046c<K, V> cVar2 = this.f32a;
            if (cVar2 == cVar) {
                this.f32a = mo43853b(cVar2);
            }
            if (this.f33b == cVar) {
                this.f33b = m43854b();
            }
        }

        /* renamed from: b */
        private C0046c<K, V> m43854b() {
            C0046c<K, V> cVar = this.f33b;
            C0046c<K, V> cVar2 = this.f32a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return mo43855a(cVar);
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            C0046c<K, V> cVar = this.f33b;
            this.f33b = m43854b();
            return cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: androidx.a.a.b.b$a */
    /* loaded from: classes.dex */
    public static class C0044a<K, V> extends AbstractC0048e<K, V> {
        C0044a(C0046c<K, V> cVar, C0046c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // androidx.p004a.p005a.p007b.SafeIterableMap.AbstractC0048e
        /* renamed from: a */
        C0046c<K, V> mo43855a(C0046c<K, V> cVar) {
            return cVar.f27c;
        }

        @Override // androidx.p004a.p005a.p007b.SafeIterableMap.AbstractC0048e
        /* renamed from: b */
        C0046c<K, V> mo43853b(C0046c<K, V> cVar) {
            return cVar.f28d;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: androidx.a.a.b.b$b */
    /* loaded from: classes.dex */
    private static class C0045b<K, V> extends AbstractC0048e<K, V> {
        C0045b(C0046c<K, V> cVar, C0046c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // androidx.p004a.p005a.p007b.SafeIterableMap.AbstractC0048e
        /* renamed from: a */
        C0046c<K, V> mo43855a(C0046c<K, V> cVar) {
            return cVar.f28d;
        }

        @Override // androidx.p004a.p005a.p007b.SafeIterableMap.AbstractC0048e
        /* renamed from: b */
        C0046c<K, V> mo43853b(C0046c<K, V> cVar) {
            return cVar.f27c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: androidx.a.a.b.b$d */
    /* loaded from: classes.dex */
    public class C0047d implements AbstractC0049f<K, V>, Iterator<Map.Entry<K, V>> {

        /* renamed from: b */
        private C0046c<K, V> f30b;

        /* renamed from: c */
        private boolean f31c = true;

        C0047d() {
        }

        @Override // androidx.p004a.p005a.p007b.SafeIterableMap.AbstractC0049f
        /* renamed from: a_ */
        public void mo43852a_(@NonNull C0046c<K, V> cVar) {
            C0046c<K, V> cVar2 = this.f30b;
            if (cVar == cVar2) {
                this.f30b = cVar2.f28d;
                this.f31c = this.f30b == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f31c) {
                return SafeIterableMap.this.f21a != null;
            }
            C0046c<K, V> cVar = this.f30b;
            return (cVar == null || cVar.f27c == null) ? false : true;
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (this.f31c) {
                this.f31c = false;
                this.f30b = SafeIterableMap.this.f21a;
            } else {
                C0046c<K, V> cVar = this.f30b;
                this.f30b = cVar != null ? cVar.f27c : null;
            }
            return this.f30b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: androidx.a.a.b.b$c */
    /* loaded from: classes.dex */
    public static class C0046c<K, V> implements Map.Entry<K, V> {
        @NonNull

        /* renamed from: a */
        final K f25a;
        @NonNull

        /* renamed from: b */
        final V f26b;

        /* renamed from: c */
        C0046c<K, V> f27c;

        /* renamed from: d */
        C0046c<K, V> f28d;

        C0046c(@NonNull K k, @NonNull V v) {
            this.f25a = k;
            this.f26b = v;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public K getKey() {
            return this.f25a;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public V getValue() {
            return this.f26b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f25a + "=" + this.f26b;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0046c)) {
                return false;
            }
            C0046c cVar = (C0046c) obj;
            return this.f25a.equals(cVar.f25a) && this.f26b.equals(cVar.f26b);
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f25a.hashCode() ^ this.f26b.hashCode();
        }
    }
}
