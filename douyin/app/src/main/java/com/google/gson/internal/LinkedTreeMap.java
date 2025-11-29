package com.google.gson.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Comparator<Comparable> o0 = new a();
    static final /* synthetic */ boolean p0 = false;
    Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.b entrySet;
    final e<K, V> header;
    private LinkedTreeMap<K, V>.c keySet;
    int modCount;
    e<K, V> root;
    int size;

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
    class b extends AbstractSet<Map.Entry<K, V>> {

        /* loaded from: classes.dex */
        class a extends LinkedTreeMap<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.a((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> a2;
            if (!(obj instanceof Map.Entry) || (a2 = LinkedTreeMap.this.a((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.a((e) a2, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* loaded from: classes.dex */
    final class c extends AbstractSet<K> {

        /* loaded from: classes.dex */
        class a extends LinkedTreeMap<K, V>.d<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().t0;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class d<T> implements Iterator<T> {
        e<K, V> o0;
        e<K, V> p0 = null;
        int q0;

        d() {
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            this.o0 = linkedTreeMap.header.r0;
            this.q0 = linkedTreeMap.modCount;
        }

        final e<K, V> a() {
            e<K, V> eVar = this.o0;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (eVar == linkedTreeMap.header) {
                throw new NoSuchElementException();
            } else if (linkedTreeMap.modCount == this.q0) {
                this.o0 = eVar.r0;
                this.p0 = eVar;
                return eVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.o0 != LinkedTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.p0;
            if (eVar != null) {
                LinkedTreeMap.this.a((e) eVar, true);
                this.p0 = null;
                this.q0 = LinkedTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public LinkedTreeMap() {
        this(o0);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    e<K, V> a(K k, boolean z) {
        int i;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.comparator;
        e<K, V> eVar2 = this.root;
        if (eVar2 != null) {
            Comparable comparable = comparator == o0 ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i = comparable.compareTo(eVar2.t0);
                } else {
                    i = comparator.compare(k, (K) eVar2.t0);
                }
                if (i == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = i < 0 ? eVar2.p0 : eVar2.q0;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            i = 0;
        }
        if (!z) {
            return null;
        }
        e<K, V> eVar4 = this.header;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k, eVar4, eVar4.s0);
            if (i < 0) {
                eVar2.p0 = eVar;
            } else {
                eVar2.q0 = eVar;
            }
            b(eVar2, true);
        } else if (comparator != o0 || (k instanceof Comparable)) {
            eVar = new e<>(eVar2, k, eVar4, eVar4.s0);
            this.root = eVar;
        } else {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        }
        this.size++;
        this.modCount++;
        return eVar;
    }

    e<K, V> b(Object obj) {
        e<K, V> a2 = a(obj);
        if (a2 != null) {
            a((e) a2, true);
        }
        return a2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        e<K, V> eVar = this.header;
        eVar.s0 = eVar;
        eVar.r0 = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.b bVar = this.entrySet;
        if (bVar != null) {
            return bVar;
        }
        LinkedTreeMap<K, V>.b bVar2 = new b();
        this.entrySet = bVar2;
        return bVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> a2 = a(obj);
        if (a2 != null) {
            return a2.u0;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.c cVar = this.keySet;
        if (cVar != null) {
            return cVar;
        }
        LinkedTreeMap<K, V>.c cVar2 = new c();
        this.keySet = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            e<K, V> a2 = a((LinkedTreeMap<K, V>) k, true);
            V v2 = a2.u0;
            a2.u0 = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> b2 = b(obj);
        if (b2 != null) {
            return b2.u0;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.header = new e<>();
        this.comparator = comparator == null ? o0 : comparator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class e<K, V> implements Map.Entry<K, V> {
        e<K, V> o0;
        e<K, V> p0;
        e<K, V> q0;
        e<K, V> r0;
        e<K, V> s0;
        final K t0;
        V u0;
        int v0;

        e() {
            this.t0 = null;
            this.s0 = this;
            this.r0 = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.p0; eVar2 != null; eVar2 = eVar2.p0) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e<K, V> b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.q0; eVar2 != null; eVar2 = eVar2.q0) {
                eVar = eVar2;
            }
            return eVar;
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
            V v = this.u0;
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
            return this.u0;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.t0;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.u0;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.u0;
            this.u0 = v;
            return v2;
        }

        public String toString() {
            return this.t0 + "=" + this.u0;
        }

        e(e<K, V> eVar, K k, e<K, V> eVar2, e<K, V> eVar3) {
            this.o0 = eVar;
            this.t0 = k;
            this.v0 = 1;
            this.r0 = eVar2;
            this.s0 = eVar3;
            eVar3.r0 = this;
            eVar2.s0 = this;
        }
    }

    private void b(e<K, V> eVar, boolean z) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.p0;
            e<K, V> eVar3 = eVar.q0;
            int i = 0;
            int i2 = eVar2 != null ? eVar2.v0 : 0;
            int i3 = eVar3 != null ? eVar3.v0 : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                e<K, V> eVar4 = eVar3.p0;
                e<K, V> eVar5 = eVar3.q0;
                int i5 = eVar5 != null ? eVar5.v0 : 0;
                if (eVar4 != null) {
                    i = eVar4.v0;
                }
                int i6 = i - i5;
                if (i6 == -1 || (i6 == 0 && !z)) {
                    a((e) eVar);
                } else {
                    b((e) eVar3);
                    a((e) eVar);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                e<K, V> eVar6 = eVar2.p0;
                e<K, V> eVar7 = eVar2.q0;
                int i7 = eVar7 != null ? eVar7.v0 : 0;
                if (eVar6 != null) {
                    i = eVar6.v0;
                }
                int i8 = i - i7;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    b((e) eVar);
                } else {
                    a((e) eVar2);
                    b((e) eVar);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                eVar.v0 = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                eVar.v0 = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            eVar = eVar.o0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    e<K, V> a(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return a((LinkedTreeMap<K, V>) obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    e<K, V> a(Map.Entry<?, ?> entry) {
        e<K, V> a2 = a(entry.getKey());
        if (a2 != null && a(a2.u0, entry.getValue())) {
            return a2;
        }
        return null;
    }

    private boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    void a(e<K, V> eVar, boolean z) {
        int i;
        if (z) {
            e<K, V> eVar2 = eVar.s0;
            eVar2.r0 = eVar.r0;
            eVar.r0.s0 = eVar2;
        }
        e<K, V> eVar3 = eVar.p0;
        e<K, V> eVar4 = eVar.q0;
        e<K, V> eVar5 = eVar.o0;
        int i2 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                a((e) eVar, (e) eVar3);
                eVar.p0 = null;
            } else if (eVar4 != null) {
                a((e) eVar, (e) eVar4);
                eVar.q0 = null;
            } else {
                a((e) eVar, (e) null);
            }
            b(eVar5, false);
            this.size--;
            this.modCount++;
            return;
        }
        e<K, V> b2 = eVar3.v0 > eVar4.v0 ? eVar3.b() : eVar4.a();
        a((e) b2, false);
        e<K, V> eVar6 = eVar.p0;
        if (eVar6 != null) {
            i = eVar6.v0;
            b2.p0 = eVar6;
            eVar6.o0 = b2;
            eVar.p0 = null;
        } else {
            i = 0;
        }
        e<K, V> eVar7 = eVar.q0;
        if (eVar7 != null) {
            i2 = eVar7.v0;
            b2.q0 = eVar7;
            eVar7.o0 = b2;
            eVar.q0 = null;
        }
        b2.v0 = Math.max(i, i2) + 1;
        a((e) eVar, (e) b2);
    }

    private void b(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.p0;
        e<K, V> eVar3 = eVar.q0;
        e<K, V> eVar4 = eVar2.p0;
        e<K, V> eVar5 = eVar2.q0;
        eVar.p0 = eVar5;
        if (eVar5 != null) {
            eVar5.o0 = eVar;
        }
        a((e) eVar, (e) eVar2);
        eVar2.q0 = eVar;
        eVar.o0 = eVar2;
        int i = 0;
        eVar.v0 = Math.max(eVar3 != null ? eVar3.v0 : 0, eVar5 != null ? eVar5.v0 : 0) + 1;
        int i2 = eVar.v0;
        if (eVar4 != null) {
            i = eVar4.v0;
        }
        eVar2.v0 = Math.max(i2, i) + 1;
    }

    private void a(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.o0;
        eVar.o0 = null;
        if (eVar2 != null) {
            eVar2.o0 = eVar3;
        }
        if (eVar3 == null) {
            this.root = eVar2;
        } else if (eVar3.p0 == eVar) {
            eVar3.p0 = eVar2;
        } else {
            eVar3.q0 = eVar2;
        }
    }

    private void a(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.p0;
        e<K, V> eVar3 = eVar.q0;
        e<K, V> eVar4 = eVar3.p0;
        e<K, V> eVar5 = eVar3.q0;
        eVar.q0 = eVar4;
        if (eVar4 != null) {
            eVar4.o0 = eVar;
        }
        a((e) eVar, (e) eVar3);
        eVar3.p0 = eVar;
        eVar.o0 = eVar3;
        int i = 0;
        eVar.v0 = Math.max(eVar2 != null ? eVar2.v0 : 0, eVar4 != null ? eVar4.v0 : 0) + 1;
        int i2 = eVar.v0;
        if (eVar5 != null) {
            i = eVar5.v0;
        }
        eVar3.v0 = Math.max(i2, i) + 1;
    }
}
