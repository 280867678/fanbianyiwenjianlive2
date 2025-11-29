package b.a.a.c;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: SafeIterableMap.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {
    c<K, V> o0;
    private c<K, V> p0;
    private WeakHashMap<f<K, V>, Boolean> q0 = new WeakHashMap<>();
    private int r0 = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // b.a.a.c.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.r0;
        }

        @Override // b.a.a.c.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.q0;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: b.a.a.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0077b<K, V> extends e<K, V> {
        C0077b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // b.a.a.c.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.q0;
        }

        @Override // b.a.a.c.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.r0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static class c<K, V> implements Map.Entry<K, V> {
        @NonNull
        final K o0;
        @NonNull
        final V p0;
        c<K, V> q0;
        c<K, V> r0;

        c(@NonNull K k, @NonNull V v) {
            this.o0 = k;
            this.p0 = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.o0.equals(cVar.o0) && this.p0.equals(cVar.p0);
        }

        @Override // java.util.Map.Entry
        @NonNull
        public K getKey() {
            return this.o0;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public V getValue() {
            return this.p0;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.o0.hashCode() ^ this.p0.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.o0 + "=" + this.p0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {
        private c<K, V> o0;
        private boolean p0 = true;

        d() {
        }

        @Override // b.a.a.c.b.f
        public void a(@NonNull c<K, V> cVar) {
            c<K, V> cVar2 = this.o0;
            if (cVar == cVar2) {
                this.o0 = cVar2.r0;
                this.p0 = this.o0 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.p0) {
                return b.this.o0 != null;
            }
            c<K, V> cVar = this.o0;
            return (cVar == null || cVar.q0 == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (this.p0) {
                this.p0 = false;
                this.o0 = b.this.o0;
            } else {
                c<K, V> cVar = this.o0;
                this.o0 = cVar != null ? cVar.q0 : null;
            }
            return this.o0;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    private static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {
        c<K, V> o0;
        c<K, V> p0;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.o0 = cVar2;
            this.p0 = cVar;
        }

        @Override // b.a.a.c.b.f
        public void a(@NonNull c<K, V> cVar) {
            if (this.o0 == cVar && cVar == this.p0) {
                this.p0 = null;
                this.o0 = null;
            }
            c<K, V> cVar2 = this.o0;
            if (cVar2 == cVar) {
                this.o0 = b(cVar2);
            }
            if (this.p0 == cVar) {
                this.p0 = a();
            }
        }

        abstract c<K, V> b(c<K, V> cVar);

        abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.p0 != null;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.p0;
            this.p0 = a();
            return cVar;
        }

        private c<K, V> a() {
            c<K, V> cVar = this.p0;
            c<K, V> cVar2 = this.o0;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public interface f<K, V> {
        void a(@NonNull c<K, V> cVar);
    }

    protected c<K, V> a(K k) {
        c<K, V> cVar = this.o0;
        while (cVar != null && !cVar.o0.equals(k)) {
            cVar = cVar.q0;
        }
        return cVar;
    }

    public V b(@NonNull K k, @NonNull V v) {
        c<K, V> a2 = a(k);
        if (a2 != null) {
            return a2.p0;
        }
        a(k, v);
        return null;
    }

    public b<K, V>.d c() {
        b<K, V>.d dVar = new d();
        this.q0.put(dVar, false);
        return dVar;
    }

    public Map.Entry<K, V> d() {
        return this.p0;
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

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().hashCode();
        }
        return i;
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.o0, this.p0);
        this.q0.put(aVar, false);
        return aVar;
    }

    public V remove(@NonNull K k) {
        c<K, V> a2 = a(k);
        if (a2 == null) {
            return null;
        }
        this.r0--;
        if (!this.q0.isEmpty()) {
            for (f<K, V> fVar : this.q0.keySet()) {
                fVar.a(a2);
            }
        }
        c<K, V> cVar = a2.r0;
        if (cVar != null) {
            cVar.q0 = a2.q0;
        } else {
            this.o0 = a2.q0;
        }
        c<K, V> cVar2 = a2.q0;
        if (cVar2 != null) {
            cVar2.r0 = a2.r0;
        } else {
            this.p0 = a2.r0;
        }
        a2.q0 = null;
        a2.r0 = null;
        return a2.p0;
    }

    public int size() {
        return this.r0;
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

    /* JADX INFO: Access modifiers changed from: protected */
    public c<K, V> a(@NonNull K k, @NonNull V v) {
        c<K, V> cVar = new c<>(k, v);
        this.r0++;
        c<K, V> cVar2 = this.p0;
        if (cVar2 == null) {
            this.o0 = cVar;
            this.p0 = this.o0;
            return cVar;
        }
        cVar2.q0 = cVar;
        cVar.r0 = cVar2;
        this.p0 = cVar;
        return cVar;
    }

    public Map.Entry<K, V> b() {
        return this.o0;
    }

    public Iterator<Map.Entry<K, V>> a() {
        C0077b bVar = new C0077b(this.p0, this.o0);
        this.q0.put(bVar, false);
        return bVar;
    }
}
