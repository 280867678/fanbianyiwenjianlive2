package defpackage;

import android.support.annotation.NonNull;
import android.support.annotation.RestrictTo;
import cn.jiguang.net.HttpUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: SafeIterableMap.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: e  reason: default package */
/* loaded from: classes.dex */
public class e<K, V> implements Iterable<Map.Entry<K, V>> {
    private d<K, V> a;
    private d<K, V> b;
    private WeakHashMap<g<K, V>, Boolean> c = new WeakHashMap<>();
    private int d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: e$b */
    /* loaded from: classes.dex */
    public static class b<K, V> extends f<K, V> {
        b(d<K, V> dVar, d<K, V> dVar2) {
            super(dVar, dVar2);
        }

        @Override // defpackage.e.f
        d<K, V> b(d<K, V> dVar) {
            return dVar.d;
        }

        @Override // defpackage.e.f
        d<K, V> c(d<K, V> dVar) {
            return dVar.c;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: e$c */
    /* loaded from: classes.dex */
    private static class c<K, V> extends f<K, V> {
        c(d<K, V> dVar, d<K, V> dVar2) {
            super(dVar, dVar2);
        }

        @Override // defpackage.e.f
        d<K, V> b(d<K, V> dVar) {
            return dVar.c;
        }

        @Override // defpackage.e.f
        d<K, V> c(d<K, V> dVar) {
            return dVar.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: e$d */
    /* loaded from: classes.dex */
    public static class d<K, V> implements Map.Entry<K, V> {
        @NonNull
        final K a;
        @NonNull
        final V b;
        d<K, V> c;
        d<K, V> d;

        d(@NonNull K k, @NonNull V v) {
            this.a = k;
            this.b = v;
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
            return this.a.equals(dVar.a) && this.b.equals(dVar.b);
        }

        @Override // java.util.Map.Entry
        @NonNull
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.a + HttpUtils.EQUAL_SIGN + this.b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0163e implements Iterator<Map.Entry<K, V>>, g<K, V> {
        private d<K, V> a;
        private boolean b;

        private C0163e() {
            this.b = true;
        }

        @Override // defpackage.e.g
        public void a(@NonNull d<K, V> dVar) {
            d<K, V> dVar2 = this.a;
            if (dVar == dVar2) {
                this.a = dVar2.d;
                this.b = this.a == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b) {
                return e.this.a != null;
            }
            d<K, V> dVar = this.a;
            return (dVar == null || dVar.c == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (this.b) {
                this.b = false;
                this.a = e.this.a;
            } else {
                d<K, V> dVar = this.a;
                this.a = dVar != null ? dVar.c : null;
            }
            return this.a;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: e$f */
    /* loaded from: classes.dex */
    private static abstract class f<K, V> implements Iterator<Map.Entry<K, V>>, g<K, V> {
        d<K, V> a;
        d<K, V> b;

        f(d<K, V> dVar, d<K, V> dVar2) {
            this.a = dVar2;
            this.b = dVar;
        }

        @Override // defpackage.e.g
        public void a(@NonNull d<K, V> dVar) {
            if (this.a == dVar && dVar == this.b) {
                this.b = null;
                this.a = null;
            }
            d<K, V> dVar2 = this.a;
            if (dVar2 == dVar) {
                this.a = b(dVar2);
            }
            if (this.b == dVar) {
                this.b = a();
            }
        }

        abstract d<K, V> b(d<K, V> dVar);

        abstract d<K, V> c(d<K, V> dVar);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b != null;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            d<K, V> dVar = this.b;
            this.b = a();
            return dVar;
        }

        private d<K, V> a() {
            d<K, V> dVar = this.b;
            d<K, V> dVar2 = this.a;
            if (dVar == dVar2 || dVar2 == null) {
                return null;
            }
            return c(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SafeIterableMap.java */
    /* renamed from: e$g */
    /* loaded from: classes.dex */
    public interface g<K, V> {
        void a(@NonNull d<K, V> dVar);
    }

    public V b(@NonNull K k, @NonNull V v) {
        d<K, V> a2 = a((e<K, V>) k);
        if (a2 != null) {
            return a2.b;
        }
        a(k, v);
        return null;
    }

    public Map.Entry<K, V> c() {
        return this.b;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        c cVar = new c(this.b, this.a);
        this.c.put(cVar, false);
        return cVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (size() != eVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it2 = iterator();
        Iterator<Map.Entry<K, V>> it3 = eVar.iterator();
        while (it2.hasNext() && it3.hasNext()) {
            Map.Entry<K, V> next = it2.next();
            Map.Entry<K, V> next2 = it3.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return !it2.hasNext() && !it3.hasNext();
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<Map.Entry<K, V>> iterator() {
        b bVar = new b(this.a, this.b);
        this.c.put(bVar, false);
        return bVar;
    }

    public V remove(@NonNull K k) {
        d<K, V> a2 = a((e<K, V>) k);
        if (a2 == null) {
            return null;
        }
        this.d--;
        if (!this.c.isEmpty()) {
            for (g<K, V> gVar : this.c.keySet()) {
                gVar.a(a2);
            }
        }
        d<K, V> dVar = a2.d;
        if (dVar != null) {
            dVar.c = a2.c;
        } else {
            this.a = a2.c;
        }
        d<K, V> dVar2 = a2.c;
        if (dVar2 != null) {
            dVar2.d = a2.d;
        } else {
            this.b = a2.d;
        }
        a2.c = null;
        a2.d = null;
        return a2.b;
    }

    public int size() {
        return this.d;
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

    protected d<K, V> a(K k) {
        d<K, V> dVar = this.a;
        while (dVar != null && !dVar.a.equals(k)) {
            dVar = dVar.c;
        }
        return dVar;
    }

    public e<K, V>.C0163e b() {
        e<K, V>.C0163e eVar = new C0163e();
        this.c.put(eVar, false);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d<K, V> a(@NonNull K k, @NonNull V v) {
        d<K, V> dVar = new d<>(k, v);
        this.d++;
        d<K, V> dVar2 = this.b;
        if (dVar2 == null) {
            this.a = dVar;
            this.b = this.a;
            return dVar;
        }
        dVar2.c = dVar;
        dVar.d = dVar2;
        this.b = dVar;
        return dVar;
    }

    public Map.Entry<K, V> a() {
        return this.a;
    }
}
