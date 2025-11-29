package b.b.b.w;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public final class r<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator<Comparable> i = new a();

    /* renamed from: b  reason: collision with root package name */
    public Comparator<? super K> f2460b;

    /* renamed from: c  reason: collision with root package name */
    public e<K, V> f2461c;

    /* renamed from: d  reason: collision with root package name */
    public int f2462d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f2463e = 0;

    /* renamed from: f  reason: collision with root package name */
    public final e<K, V> f2464f = new e<>();

    /* renamed from: g  reason: collision with root package name */
    public r<K, V>.b f2465g;
    public r<K, V>.c h;

    /* loaded from: classes.dex */
    public static class a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* loaded from: classes.dex */
    public class b extends AbstractSet<Map.Entry<K, V>> {

        /* loaded from: classes.dex */
        public class a extends r<K, V>.d<Map.Entry<K, V>> {
            public a(b bVar) {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return a();
            }
        }

        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            r.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && r.this.b((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> b2;
            if (!(obj instanceof Map.Entry) || (b2 = r.this.b((Map.Entry) obj)) == null) {
                return false;
            }
            r.this.e(b2, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return r.this.f2462d;
        }
    }

    /* loaded from: classes.dex */
    public final class c extends AbstractSet<K> {

        /* loaded from: classes.dex */
        public class a extends r<K, V>.d<K> {
            public a(c cVar) {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f2477g;
            }
        }

        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            r.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return r.this.c(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            r rVar = r.this;
            e<K, V> c2 = rVar.c(obj);
            if (c2 != null) {
                rVar.e(c2, true);
            }
            return c2 != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return r.this.f2462d;
        }
    }

    /* loaded from: classes.dex */
    public abstract class d<T> implements Iterator<T> {

        /* renamed from: b  reason: collision with root package name */
        public e<K, V> f2468b;

        /* renamed from: c  reason: collision with root package name */
        public e<K, V> f2469c = null;

        /* renamed from: d  reason: collision with root package name */
        public int f2470d;

        public d() {
            this.f2468b = r.this.f2464f.f2475e;
            this.f2470d = r.this.f2463e;
        }

        public final e<K, V> a() {
            e<K, V> eVar = this.f2468b;
            r rVar = r.this;
            if (eVar == rVar.f2464f) {
                throw new NoSuchElementException();
            } else if (rVar.f2463e == this.f2470d) {
                this.f2468b = eVar.f2475e;
                this.f2469c = eVar;
                return eVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f2468b != r.this.f2464f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f2469c;
            if (eVar != null) {
                r.this.e(eVar, true);
                this.f2469c = null;
                this.f2470d = r.this.f2463e;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes.dex */
    public static final class e<K, V> implements Map.Entry<K, V> {

        /* renamed from: b  reason: collision with root package name */
        public e<K, V> f2472b;

        /* renamed from: c  reason: collision with root package name */
        public e<K, V> f2473c;

        /* renamed from: d  reason: collision with root package name */
        public e<K, V> f2474d;

        /* renamed from: e  reason: collision with root package name */
        public e<K, V> f2475e;

        /* renamed from: f  reason: collision with root package name */
        public e<K, V> f2476f;

        /* renamed from: g  reason: collision with root package name */
        public final K f2477g;
        public V h;
        public int i;

        public e() {
            this.f2477g = null;
            this.f2476f = this;
            this.f2475e = this;
        }

        public e(e<K, V> eVar, K k, e<K, V> eVar2, e<K, V> eVar3) {
            this.f2472b = eVar;
            this.f2477g = k;
            this.i = 1;
            this.f2475e = eVar2;
            this.f2476f = eVar3;
            eVar3.f2475e = this;
            eVar2.f2476f = this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.f2477g;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.h;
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

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f2477g;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f2477g;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.h;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.h;
            this.h = v;
            return v2;
        }

        public String toString() {
            return this.f2477g + "=" + this.h;
        }
    }

    public r() {
        Comparator<Comparable> comparator = i;
        this.f2460b = comparator;
    }

    public e<K, V> a(K k, boolean z) {
        int i2;
        e<K, V> eVar;
        Comparator<Comparable> comparator = i;
        Comparator<? super K> comparator2 = this.f2460b;
        e<K, V> eVar2 = this.f2461c;
        if (eVar2 != null) {
            Comparable comparable = comparator2 == comparator ? (Comparable) k : null;
            while (true) {
                Object obj = (K) eVar2.f2477g;
                i2 = comparable != null ? comparable.compareTo(obj) : comparator2.compare(k, obj);
                if (i2 == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = i2 < 0 ? eVar2.f2473c : eVar2.f2474d;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            i2 = 0;
        }
        if (!z) {
            return null;
        }
        e<K, V> eVar4 = this.f2464f;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k, eVar4, eVar4.f2476f);
            if (i2 < 0) {
                eVar2.f2473c = eVar;
            } else {
                eVar2.f2474d = eVar;
            }
            d(eVar2, true);
        } else if (comparator2 != comparator || (k instanceof Comparable)) {
            eVar = new e<>(eVar2, k, eVar4, eVar4.f2476f);
            this.f2461c = eVar;
        } else {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        }
        this.f2462d++;
        this.f2463e++;
        return eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
        if ((r3 == r5 || (r3 != null && r3.equals(r5))) != false) goto L_0x0024;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b.b.b.w.r.e<K, V> b(java.util.Map.Entry<?, ?> r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r5.getKey()
            b.b.b.w.r$e r0 = r4.c(r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0023
            V r3 = r0.h
            java.lang.Object r5 = r5.getValue()
            if (r3 == r5) goto L_0x001f
            if (r3 == 0) goto L_0x001d
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r5 = 0
            goto L_0x0020
        L_0x001f:
            r5 = 1
        L_0x0020:
            if (r5 == 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r1 = 0
        L_0x0024:
            if (r1 == 0) goto L_0x0027
            goto L_0x0028
        L_0x0027:
            r0 = 0
        L_0x0028:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.b.w.r.b(java.util.Map$Entry):b.b.b.w.r$e");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e<K, V> c(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return a(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f2461c = null;
        this.f2462d = 0;
        this.f2463e++;
        e<K, V> eVar = this.f2464f;
        eVar.f2476f = eVar;
        eVar.f2475e = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return c(obj) != null;
    }

    public final void d(e<K, V> eVar, boolean z) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f2473c;
            e<K, V> eVar3 = eVar.f2474d;
            int i2 = 0;
            int i3 = eVar2 != null ? eVar2.i : 0;
            int i4 = eVar3 != null ? eVar3.i : 0;
            int i5 = i3 - i4;
            if (i5 == -2) {
                e<K, V> eVar4 = eVar3.f2473c;
                e<K, V> eVar5 = eVar3.f2474d;
                int i6 = eVar5 != null ? eVar5.i : 0;
                if (eVar4 != null) {
                    i2 = eVar4.i;
                }
                int i7 = i2 - i6;
                if (i7 != -1 && (i7 != 0 || z)) {
                    h(eVar3);
                }
                g(eVar);
                if (z) {
                    return;
                }
            } else if (i5 == 2) {
                e<K, V> eVar6 = eVar2.f2473c;
                e<K, V> eVar7 = eVar2.f2474d;
                int i8 = eVar7 != null ? eVar7.i : 0;
                if (eVar6 != null) {
                    i2 = eVar6.i;
                }
                int i9 = i2 - i8;
                if (i9 != 1 && (i9 != 0 || z)) {
                    g(eVar2);
                }
                h(eVar);
                if (z) {
                    return;
                }
            } else if (i5 == 0) {
                eVar.i = i3 + 1;
                if (z) {
                    return;
                }
            } else {
                eVar.i = Math.max(i3, i4) + 1;
                if (!z) {
                    return;
                }
            }
            eVar = eVar.f2472b;
        }
    }

    public void e(e<K, V> eVar, boolean z) {
        e<K, V> eVar2;
        int i2;
        if (z) {
            e<K, V> eVar3 = eVar.f2476f;
            eVar3.f2475e = eVar.f2475e;
            eVar.f2475e.f2476f = eVar3;
        }
        e<K, V> eVar4 = eVar.f2473c;
        e<K, V> eVar5 = eVar.f2474d;
        e<K, V> eVar6 = eVar.f2472b;
        int i3 = 0;
        if (eVar4 == null || eVar5 == null) {
            if (eVar4 != null) {
                f(eVar, eVar4);
                eVar.f2473c = null;
            } else if (eVar5 != null) {
                f(eVar, eVar5);
                eVar.f2474d = null;
            } else {
                f(eVar, null);
            }
            d(eVar6, false);
            this.f2462d--;
            this.f2463e++;
            return;
        }
        if (eVar4.i > eVar5.i) {
            do {
                eVar2 = eVar4;
                eVar4 = eVar4.f2474d;
            } while (eVar4 != null);
        } else {
            do {
                eVar5 = eVar5.f2473c;
            } while (eVar5 != null);
            eVar2 = eVar5;
        }
        e(eVar2, false);
        e<K, V> eVar7 = eVar.f2473c;
        if (eVar7 != null) {
            i2 = eVar7.i;
            eVar2.f2473c = eVar7;
            eVar7.f2472b = eVar2;
            eVar.f2473c = null;
        } else {
            i2 = 0;
        }
        e<K, V> eVar8 = eVar.f2474d;
        if (eVar8 != null) {
            i3 = eVar8.i;
            eVar2.f2474d = eVar8;
            eVar8.f2472b = eVar2;
            eVar.f2474d = null;
        }
        eVar2.i = Math.max(i2, i3) + 1;
        f(eVar, eVar2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        r<K, V>.b bVar = this.f2465g;
        if (bVar != null) {
            return bVar;
        }
        r<K, V>.b bVar2 = new b();
        this.f2465g = bVar2;
        return bVar2;
    }

    public final void f(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f2472b;
        eVar.f2472b = null;
        if (eVar2 != null) {
            eVar2.f2472b = eVar3;
        }
        if (eVar3 == null) {
            this.f2461c = eVar2;
        } else if (eVar3.f2473c == eVar) {
            eVar3.f2473c = eVar2;
        } else {
            eVar3.f2474d = eVar2;
        }
    }

    public final void g(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f2473c;
        e<K, V> eVar3 = eVar.f2474d;
        e<K, V> eVar4 = eVar3.f2473c;
        e<K, V> eVar5 = eVar3.f2474d;
        eVar.f2474d = eVar4;
        if (eVar4 != null) {
            eVar4.f2472b = eVar;
        }
        f(eVar, eVar3);
        eVar3.f2473c = eVar;
        eVar.f2472b = eVar3;
        int i2 = 0;
        int max = Math.max(eVar2 != null ? eVar2.i : 0, eVar4 != null ? eVar4.i : 0) + 1;
        eVar.i = max;
        if (eVar5 != null) {
            i2 = eVar5.i;
        }
        eVar3.i = Math.max(max, i2) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> c2 = c(obj);
        if (c2 != null) {
            return c2.h;
        }
        return null;
    }

    public final void h(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f2473c;
        e<K, V> eVar3 = eVar.f2474d;
        e<K, V> eVar4 = eVar2.f2473c;
        e<K, V> eVar5 = eVar2.f2474d;
        eVar.f2473c = eVar5;
        if (eVar5 != null) {
            eVar5.f2472b = eVar;
        }
        f(eVar, eVar2);
        eVar2.f2474d = eVar;
        eVar.f2472b = eVar2;
        int i2 = 0;
        int max = Math.max(eVar3 != null ? eVar3.i : 0, eVar5 != null ? eVar5.i : 0) + 1;
        eVar.i = max;
        if (eVar4 != null) {
            i2 = eVar4.i;
        }
        eVar2.i = Math.max(max, i2) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        r<K, V>.c cVar = this.h;
        if (cVar != null) {
            return cVar;
        }
        r<K, V>.c cVar2 = new c();
        this.h = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            e<K, V> a2 = a(k, true);
            V v2 = a2.h;
            a2.h = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> c2 = c(obj);
        if (c2 != null) {
            e(c2, true);
        }
        if (c2 != null) {
            return c2.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f2462d;
    }
}
