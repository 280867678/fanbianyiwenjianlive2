package com.google.gson.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Comparator<Comparable> o0 = new a();
    static final /* synthetic */ boolean p0 = false;
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.d entrySet;
    final g<K, V> header;
    private LinkedHashTreeMap<K, V>.e keySet;
    int modCount;
    int size;
    g<K, V>[] table;
    int threshold;

    /* loaded from: classes.dex */
    static class a implements Comparator<Comparable> {
        a() {
        }

        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* loaded from: classes.dex */
    final class d extends AbstractSet<Map.Entry<K, V>> {

        /* loaded from: classes.dex */
        class a extends LinkedHashTreeMap<K, V>.f<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.a((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            g<K, V> a2;
            if (!(obj instanceof Map.Entry) || (a2 = LinkedHashTreeMap.this.a((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.a((g) a2, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    /* loaded from: classes.dex */
    final class e extends AbstractSet<K> {

        /* loaded from: classes.dex */
        class a extends LinkedHashTreeMap<K, V>.f<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().t0;
            }
        }

        e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class f<T> implements Iterator<T> {
        g<K, V> o0;
        g<K, V> p0 = null;
        int q0;

        f() {
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            this.o0 = linkedHashTreeMap.header.r0;
            this.q0 = linkedHashTreeMap.modCount;
        }

        final g<K, V> a() {
            g<K, V> gVar = this.o0;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (gVar == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            } else if (linkedHashTreeMap.modCount == this.q0) {
                this.o0 = gVar.r0;
                this.p0 = gVar;
                return gVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.o0 != LinkedHashTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            g<K, V> gVar = this.p0;
            if (gVar != null) {
                LinkedHashTreeMap.this.a((g) gVar, true);
                this.p0 = null;
                this.q0 = LinkedHashTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public LinkedHashTreeMap() {
        this(o0);
    }

    private static int a(int i) {
        int i2 = i ^ ((i >>> 20) ^ (i >>> 12));
        return (i2 >>> 4) ^ ((i2 >>> 7) ^ i2);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    g<K, V> a(K k, boolean z) {
        int i;
        g<K, V> gVar;
        g<K, V> gVar2;
        int i2;
        Comparator<? super K> comparator = this.comparator;
        g<K, V>[] gVarArr = this.table;
        int a2 = a(k.hashCode());
        int length = (gVarArr.length - 1) & a2;
        g<K, V> gVar3 = gVarArr[length];
        if (gVar3 != null) {
            Comparable comparable = comparator == o0 ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i2 = comparable.compareTo(gVar3.t0);
                } else {
                    i2 = comparator.compare(k, (K) gVar3.t0);
                }
                if (i2 == 0) {
                    return gVar3;
                }
                g<K, V> gVar4 = i2 < 0 ? gVar3.p0 : gVar3.q0;
                if (gVar4 == null) {
                    gVar = gVar3;
                    i = i2;
                    break;
                }
                gVar3 = gVar4;
            }
        } else {
            gVar = gVar3;
            i = 0;
        }
        if (!z) {
            return null;
        }
        g<K, V> gVar5 = this.header;
        if (gVar != null) {
            gVar2 = new g<>(gVar, k, a2, gVar5, gVar5.s0);
            if (i < 0) {
                gVar.p0 = gVar2;
            } else {
                gVar.q0 = gVar2;
            }
            b(gVar, true);
        } else if (comparator != o0 || (k instanceof Comparable)) {
            gVar2 = new g<>(gVar, k, a2, gVar5, gVar5.s0);
            gVarArr[length] = gVar2;
        } else {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        }
        int i3 = this.size;
        this.size = i3 + 1;
        if (i3 > this.threshold) {
            a();
        }
        this.modCount++;
        return gVar2;
    }

    g<K, V> b(Object obj) {
        g<K, V> a2 = a(obj);
        if (a2 != null) {
            a((g) a2, true);
        }
        return a2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        g<K, V> gVar = this.header;
        g<K, V> gVar2 = gVar.r0;
        while (gVar2 != gVar) {
            g<K, V> gVar3 = gVar2.r0;
            gVar2.s0 = null;
            gVar2.r0 = null;
            gVar2 = gVar3;
        }
        gVar.s0 = gVar;
        gVar.r0 = gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.d dVar = this.entrySet;
        if (dVar != null) {
            return dVar;
        }
        LinkedHashTreeMap<K, V>.d dVar2 = new d();
        this.entrySet = dVar2;
        return dVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        g<K, V> a2 = a(obj);
        if (a2 != null) {
            return a2.v0;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.e eVar = this.keySet;
        if (eVar != null) {
            return eVar;
        }
        LinkedHashTreeMap<K, V>.e eVar2 = new e();
        this.keySet = eVar2;
        return eVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            g<K, V> a2 = a((LinkedHashTreeMap<K, V>) k, true);
            V v2 = a2.v0;
            a2.v0 = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g<K, V> b2 = b(obj);
        if (b2 != null) {
            return b2.v0;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? o0 : comparator;
        this.header = new g<>();
        this.table = new g[16];
        g<K, V>[] gVarArr = this.table;
        this.threshold = (gVarArr.length / 2) + (gVarArr.length / 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private g<K, V> f7199a;

        c() {
        }

        void a(g<K, V> gVar) {
            gVar = null;
            while (gVar != null) {
                gVar.o0 = gVar;
                gVar = gVar.p0;
            }
            this.f7199a = gVar;
        }

        public g<K, V> a() {
            g<K, V> gVar = this.f7199a;
            if (gVar == null) {
                return null;
            }
            g<K, V> gVar2 = gVar.o0;
            gVar.o0 = null;
            gVar2 = gVar.q0;
            while (gVar2 != null) {
                gVar2.o0 = gVar2;
                gVar2 = gVar2.p0;
            }
            this.f7199a = gVar2;
            return gVar;
        }
    }

    private void b(g<K, V> gVar, boolean z) {
        while (gVar != null) {
            g<K, V> gVar2 = gVar.p0;
            g<K, V> gVar3 = gVar.q0;
            int i = 0;
            int i2 = gVar2 != null ? gVar2.w0 : 0;
            int i3 = gVar3 != null ? gVar3.w0 : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                g<K, V> gVar4 = gVar3.p0;
                g<K, V> gVar5 = gVar3.q0;
                int i5 = gVar5 != null ? gVar5.w0 : 0;
                if (gVar4 != null) {
                    i = gVar4.w0;
                }
                int i6 = i - i5;
                if (i6 == -1 || (i6 == 0 && !z)) {
                    a((g) gVar);
                } else {
                    b((g) gVar3);
                    a((g) gVar);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                g<K, V> gVar6 = gVar2.p0;
                g<K, V> gVar7 = gVar2.q0;
                int i7 = gVar7 != null ? gVar7.w0 : 0;
                if (gVar6 != null) {
                    i = gVar6.w0;
                }
                int i8 = i - i7;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    b((g) gVar);
                } else {
                    a((g) gVar2);
                    b((g) gVar);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                gVar.w0 = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                gVar.w0 = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            gVar = gVar.o0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class g<K, V> implements Map.Entry<K, V> {
        g<K, V> o0;
        g<K, V> p0;
        g<K, V> q0;
        g<K, V> r0;
        g<K, V> s0;
        final K t0;
        final int u0;
        V v0;
        int w0;

        g() {
            this.t0 = null;
            this.u0 = -1;
            this.s0 = this;
            this.r0 = this;
        }

        public g<K, V> a() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.p0; gVar2 != null; gVar2 = gVar2.p0) {
                gVar = gVar2;
            }
            return gVar;
        }

        public g<K, V> b() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.q0; gVar2 != null; gVar2 = gVar2.q0) {
                gVar = gVar2;
            }
            return gVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.t0;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.v0;
            if (v == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.t0;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.v0;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.t0;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.v0;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.v0;
            this.v0 = v;
            return v2;
        }

        public String toString() {
            return this.t0 + "=" + this.v0;
        }

        g(g<K, V> gVar, K k, int i, g<K, V> gVar2, g<K, V> gVar3) {
            this.o0 = gVar;
            this.t0 = k;
            this.u0 = i;
            this.w0 = 1;
            this.r0 = gVar2;
            this.s0 = gVar3;
            gVar3.r0 = this;
            gVar2.s0 = this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private g<K, V> f7195a;

        /* renamed from: b  reason: collision with root package name */
        private int f7196b;

        /* renamed from: c  reason: collision with root package name */
        private int f7197c;

        /* renamed from: d  reason: collision with root package name */
        private int f7198d;

        b() {
        }

        void a(int i) {
            this.f7196b = ((Integer.highestOneBit(i) * 2) - 1) - i;
            this.f7198d = 0;
            this.f7197c = 0;
            this.f7195a = null;
        }

        void a(g<K, V> gVar) {
            gVar.q0 = null;
            gVar.o0 = null;
            gVar.p0 = null;
            gVar.w0 = 1;
            int i = this.f7196b;
            if (i > 0) {
                int i2 = this.f7198d;
                if ((i2 & 1) == 0) {
                    this.f7198d = i2 + 1;
                    this.f7196b = i - 1;
                    this.f7197c++;
                }
            }
            gVar.o0 = this.f7195a;
            this.f7195a = gVar;
            this.f7198d++;
            int i3 = this.f7196b;
            if (i3 > 0) {
                int i4 = this.f7198d;
                if ((i4 & 1) == 0) {
                    this.f7198d = i4 + 1;
                    this.f7196b = i3 - 1;
                    this.f7197c++;
                }
            }
            int i5 = 4;
            while (true) {
                int i6 = i5 - 1;
                if ((this.f7198d & i6) == i6) {
                    int i7 = this.f7197c;
                    if (i7 == 0) {
                        g<K, V> gVar2 = this.f7195a;
                        g<K, V> gVar3 = gVar2.o0;
                        g<K, V> gVar4 = gVar3.o0;
                        gVar3.o0 = gVar4.o0;
                        this.f7195a = gVar3;
                        gVar3.p0 = gVar4;
                        gVar3.q0 = gVar2;
                        gVar3.w0 = gVar2.w0 + 1;
                        gVar4.o0 = gVar3;
                        gVar2.o0 = gVar3;
                    } else if (i7 == 1) {
                        g<K, V> gVar5 = this.f7195a;
                        g<K, V> gVar6 = gVar5.o0;
                        this.f7195a = gVar6;
                        gVar6.q0 = gVar5;
                        gVar6.w0 = gVar5.w0 + 1;
                        gVar5.o0 = gVar6;
                        this.f7197c = 0;
                    } else if (i7 == 2) {
                        this.f7197c = 0;
                    }
                    i5 *= 2;
                } else {
                    return;
                }
            }
        }

        g<K, V> a() {
            g<K, V> gVar = this.f7195a;
            if (gVar.o0 == null) {
                return gVar;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    g<K, V> a(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return a((LinkedHashTreeMap<K, V>) obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    private void b(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.p0;
        g<K, V> gVar3 = gVar.q0;
        g<K, V> gVar4 = gVar2.p0;
        g<K, V> gVar5 = gVar2.q0;
        gVar.p0 = gVar5;
        if (gVar5 != null) {
            gVar5.o0 = gVar;
        }
        a((g) gVar, (g) gVar2);
        gVar2.q0 = gVar;
        gVar.o0 = gVar2;
        int i = 0;
        gVar.w0 = Math.max(gVar3 != null ? gVar3.w0 : 0, gVar5 != null ? gVar5.w0 : 0) + 1;
        int i2 = gVar.w0;
        if (gVar4 != null) {
            i = gVar4.w0;
        }
        gVar2.w0 = Math.max(i2, i) + 1;
    }

    g<K, V> a(Map.Entry<?, ?> entry) {
        g<K, V> a2 = a(entry.getKey());
        if (a2 != null && a(a2.v0, entry.getValue())) {
            return a2;
        }
        return null;
    }

    private boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    void a(g<K, V> gVar, boolean z) {
        int i;
        if (z) {
            g<K, V> gVar2 = gVar.s0;
            gVar2.r0 = gVar.r0;
            gVar.r0.s0 = gVar2;
            gVar.s0 = null;
            gVar.r0 = null;
        }
        g<K, V> gVar3 = gVar.p0;
        g<K, V> gVar4 = gVar.q0;
        g<K, V> gVar5 = gVar.o0;
        int i2 = 0;
        if (gVar3 == null || gVar4 == null) {
            if (gVar3 != null) {
                a((g) gVar, (g) gVar3);
                gVar.p0 = null;
            } else if (gVar4 != null) {
                a((g) gVar, (g) gVar4);
                gVar.q0 = null;
            } else {
                a((g) gVar, (g) null);
            }
            b(gVar5, false);
            this.size--;
            this.modCount++;
            return;
        }
        g<K, V> b2 = gVar3.w0 > gVar4.w0 ? gVar3.b() : gVar4.a();
        a((g) b2, false);
        g<K, V> gVar6 = gVar.p0;
        if (gVar6 != null) {
            i = gVar6.w0;
            b2.p0 = gVar6;
            gVar6.o0 = b2;
            gVar.p0 = null;
        } else {
            i = 0;
        }
        g<K, V> gVar7 = gVar.q0;
        if (gVar7 != null) {
            i2 = gVar7.w0;
            b2.q0 = gVar7;
            gVar7.o0 = b2;
            gVar.q0 = null;
        }
        b2.w0 = Math.max(i, i2) + 1;
        a((g) gVar, (g) b2);
    }

    private void a(g<K, V> gVar, g<K, V> gVar2) {
        g<K, V> gVar3 = gVar.o0;
        gVar.o0 = null;
        if (gVar2 != null) {
            gVar2.o0 = gVar3;
        }
        if (gVar3 == null) {
            int i = gVar.u0;
            g<K, V>[] gVarArr = this.table;
            gVarArr[i & (gVarArr.length - 1)] = gVar2;
        } else if (gVar3.p0 == gVar) {
            gVar3.p0 = gVar2;
        } else {
            gVar3.q0 = gVar2;
        }
    }

    private void a(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.p0;
        g<K, V> gVar3 = gVar.q0;
        g<K, V> gVar4 = gVar3.p0;
        g<K, V> gVar5 = gVar3.q0;
        gVar.q0 = gVar4;
        if (gVar4 != null) {
            gVar4.o0 = gVar;
        }
        a((g) gVar, (g) gVar3);
        gVar3.p0 = gVar;
        gVar.o0 = gVar3;
        int i = 0;
        gVar.w0 = Math.max(gVar2 != null ? gVar2.w0 : 0, gVar4 != null ? gVar4.w0 : 0) + 1;
        int i2 = gVar.w0;
        if (gVar5 != null) {
            i = gVar5.w0;
        }
        gVar3.w0 = Math.max(i2, i) + 1;
    }

    private void a() {
        this.table = a((g[]) this.table);
        g<K, V>[] gVarArr = this.table;
        this.threshold = (gVarArr.length / 2) + (gVarArr.length / 4);
    }

    static <K, V> g<K, V>[] a(g<K, V>[] gVarArr) {
        int length = gVarArr.length;
        g<K, V>[] gVarArr2 = new g[length * 2];
        c cVar = new c();
        b bVar = new b();
        b bVar2 = new b();
        for (int i = 0; i < length; i++) {
            g<K, V> gVar = gVarArr[i];
            if (gVar != null) {
                cVar.a(gVar);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    g<K, V> a2 = cVar.a();
                    if (a2 == null) {
                        break;
                    } else if ((a2.u0 & length) == 0) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                bVar.a(i2);
                bVar2.a(i3);
                cVar.a(gVar);
                while (true) {
                    g<K, V> a3 = cVar.a();
                    if (a3 == null) {
                        break;
                    } else if ((a3.u0 & length) == 0) {
                        bVar.a(a3);
                    } else {
                        bVar2.a(a3);
                    }
                }
                g<K, V> gVar2 = null;
                gVarArr2[i] = i2 > 0 ? bVar.a() : null;
                int i4 = i + length;
                if (i3 > 0) {
                    gVar2 = bVar2.a();
                }
                gVarArr2[i4] = gVar2;
            }
        }
        return gVarArr2;
    }
}
