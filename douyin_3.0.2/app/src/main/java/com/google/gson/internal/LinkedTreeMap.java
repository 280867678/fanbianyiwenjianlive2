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

    /* renamed from: a */
    static final /* synthetic */ boolean f23338a = !LinkedTreeMap.class.desiredAssertionStatus();

    /* renamed from: b */
    private static final Comparator<Comparable> f23339b = new Comparator<Comparable>() { // from class: com.google.gson.internal.LinkedTreeMap.1
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.C4168a entrySet;
    final C4173d<K, V> header;
    private LinkedTreeMap<K, V>.C4170b keySet;
    int modCount;
    C4173d<K, V> root;
    int size;

    public LinkedTreeMap() {
        this(f23339b);
    }

    public LinkedTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.header = new C4173d<>();
        this.comparator = comparator == null ? f23339b : comparator;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C4173d<K, V> a = m13742a(obj);
        if (a != null) {
            return a.f23354g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m13742a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            C4173d<K, V> a = m13740a((LinkedTreeMap<K, V>) k, true);
            V v2 = a.f23354g;
            a.f23354g = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        C4173d<K, V> dVar = this.header;
        dVar.f23352e = dVar;
        dVar.f23351d = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C4173d<K, V> b = m13736b(obj);
        if (b != null) {
            return b.f23354g;
        }
        return null;
    }

    /* renamed from: a */
    C4173d<K, V> m13740a(K k, boolean z) {
        int i;
        C4173d<K, V> dVar;
        Comparator<? super K> comparator = this.comparator;
        C4173d<K, V> dVar2 = this.root;
        if (dVar2 != null) {
            Comparable comparable = comparator == f23339b ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i = comparable.compareTo(dVar2.f23353f);
                } else {
                    i = comparator.compare(k, (K) dVar2.f23353f);
                }
                if (i == 0) {
                    return dVar2;
                }
                C4173d<K, V> dVar3 = i < 0 ? dVar2.f23349b : dVar2.f23350c;
                if (dVar3 == null) {
                    break;
                }
                dVar2 = dVar3;
            }
        } else {
            i = 0;
        }
        if (!z) {
            return null;
        }
        C4173d<K, V> dVar4 = this.header;
        if (dVar2 != null) {
            dVar = new C4173d<>(dVar2, k, dVar4, dVar4.f23352e);
            if (i < 0) {
                dVar2.f23349b = dVar;
            } else {
                dVar2.f23350c = dVar;
            }
            m13737b(dVar2, true);
        } else if (comparator != f23339b || (k instanceof Comparable)) {
            dVar = new C4173d<>(dVar2, k, dVar4, dVar4.f23352e);
            this.root = dVar;
        } else {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        }
        this.size++;
        this.modCount++;
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    C4173d<K, V> m13742a(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return m13740a((LinkedTreeMap<K, V>) obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    /* renamed from: a */
    C4173d<K, V> m13739a(Map.Entry<?, ?> entry) {
        C4173d<K, V> a = m13742a(entry.getKey());
        if (a != null && m13741a(a.f23354g, entry.getValue())) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m13741a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    void m13743a(C4173d<K, V> dVar, boolean z) {
        int i;
        if (z) {
            dVar.f23352e.f23351d = dVar.f23351d;
            dVar.f23351d.f23352e = dVar.f23352e;
        }
        C4173d<K, V> dVar2 = dVar.f23349b;
        C4173d<K, V> dVar3 = dVar.f23350c;
        C4173d<K, V> dVar4 = dVar.f23348a;
        int i2 = 0;
        if (dVar2 == null || dVar3 == null) {
            if (dVar2 != null) {
                m13744a((C4173d) dVar, (C4173d) dVar2);
                dVar.f23349b = null;
            } else if (dVar3 != null) {
                m13744a((C4173d) dVar, (C4173d) dVar3);
                dVar.f23350c = null;
            } else {
                m13744a((C4173d) dVar, (C4173d) null);
            }
            m13737b(dVar4, false);
            this.size--;
            this.modCount++;
            return;
        }
        C4173d<K, V> b = dVar2.f23355h > dVar3.f23355h ? dVar2.m13731b() : dVar3.m13732a();
        m13743a((C4173d) b, false);
        C4173d<K, V> dVar5 = dVar.f23349b;
        if (dVar5 != null) {
            i = dVar5.f23355h;
            b.f23349b = dVar5;
            dVar5.f23348a = b;
            dVar.f23349b = null;
        } else {
            i = 0;
        }
        C4173d<K, V> dVar6 = dVar.f23350c;
        if (dVar6 != null) {
            i2 = dVar6.f23355h;
            b.f23350c = dVar6;
            dVar6.f23348a = b;
            dVar.f23350c = null;
        }
        b.f23355h = Math.max(i, i2) + 1;
        m13744a((C4173d) dVar, (C4173d) b);
    }

    /* renamed from: b */
    C4173d<K, V> m13736b(Object obj) {
        C4173d<K, V> a = m13742a(obj);
        if (a != null) {
            m13743a((C4173d) a, true);
        }
        return a;
    }

    /* renamed from: a */
    private void m13744a(C4173d<K, V> dVar, C4173d<K, V> dVar2) {
        C4173d<K, V> dVar3 = dVar.f23348a;
        dVar.f23348a = null;
        if (dVar2 != null) {
            dVar2.f23348a = dVar3;
        }
        if (dVar3 == null) {
            this.root = dVar2;
        } else if (dVar3.f23349b == dVar) {
            dVar3.f23349b = dVar2;
        } else if (f23338a || dVar3.f23350c == dVar) {
            dVar3.f23350c = dVar2;
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: b */
    private void m13737b(C4173d<K, V> dVar, boolean z) {
        while (dVar != null) {
            C4173d<K, V> dVar2 = dVar.f23349b;
            C4173d<K, V> dVar3 = dVar.f23350c;
            int i = 0;
            int i2 = dVar2 != null ? dVar2.f23355h : 0;
            int i3 = dVar3 != null ? dVar3.f23355h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                C4173d<K, V> dVar4 = dVar3.f23349b;
                C4173d<K, V> dVar5 = dVar3.f23350c;
                int i5 = dVar5 != null ? dVar5.f23355h : 0;
                if (dVar4 != null) {
                    i = dVar4.f23355h;
                }
                int i6 = i - i5;
                if (i6 == -1 || (i6 == 0 && !z)) {
                    m13745a((C4173d) dVar);
                } else if (f23338a || i6 == 1) {
                    m13738b((C4173d) dVar3);
                    m13745a((C4173d) dVar);
                } else {
                    throw new AssertionError();
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                C4173d<K, V> dVar6 = dVar2.f23349b;
                C4173d<K, V> dVar7 = dVar2.f23350c;
                int i7 = dVar7 != null ? dVar7.f23355h : 0;
                if (dVar6 != null) {
                    i = dVar6.f23355h;
                }
                int i8 = i - i7;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    m13738b((C4173d) dVar);
                } else if (f23338a || i8 == -1) {
                    m13745a((C4173d) dVar2);
                    m13738b((C4173d) dVar);
                } else {
                    throw new AssertionError();
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                dVar.f23355h = i2 + 1;
                if (z) {
                    return;
                }
            } else if (f23338a || i4 == -1 || i4 == 1) {
                dVar.f23355h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            } else {
                throw new AssertionError();
            }
            dVar = dVar.f23348a;
        }
    }

    /* renamed from: a */
    private void m13745a(C4173d<K, V> dVar) {
        C4173d<K, V> dVar2 = dVar.f23349b;
        C4173d<K, V> dVar3 = dVar.f23350c;
        C4173d<K, V> dVar4 = dVar3.f23349b;
        C4173d<K, V> dVar5 = dVar3.f23350c;
        dVar.f23350c = dVar4;
        if (dVar4 != null) {
            dVar4.f23348a = dVar;
        }
        m13744a((C4173d) dVar, (C4173d) dVar3);
        dVar3.f23349b = dVar;
        dVar.f23348a = dVar3;
        int i = 0;
        dVar.f23355h = Math.max(dVar2 != null ? dVar2.f23355h : 0, dVar4 != null ? dVar4.f23355h : 0) + 1;
        int i2 = dVar.f23355h;
        if (dVar5 != null) {
            i = dVar5.f23355h;
        }
        dVar3.f23355h = Math.max(i2, i) + 1;
    }

    /* renamed from: b */
    private void m13738b(C4173d<K, V> dVar) {
        C4173d<K, V> dVar2 = dVar.f23349b;
        C4173d<K, V> dVar3 = dVar.f23350c;
        C4173d<K, V> dVar4 = dVar2.f23349b;
        C4173d<K, V> dVar5 = dVar2.f23350c;
        dVar.f23349b = dVar5;
        if (dVar5 != null) {
            dVar5.f23348a = dVar;
        }
        m13744a((C4173d) dVar, (C4173d) dVar2);
        dVar2.f23350c = dVar;
        dVar.f23348a = dVar2;
        int i = 0;
        dVar.f23355h = Math.max(dVar3 != null ? dVar3.f23355h : 0, dVar5 != null ? dVar5.f23355h : 0) + 1;
        int i2 = dVar.f23355h;
        if (dVar4 != null) {
            i = dVar4.f23355h;
        }
        dVar2.f23355h = Math.max(i2, i) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.C4168a aVar = this.entrySet;
        if (aVar != null) {
            return aVar;
        }
        LinkedTreeMap<K, V>.C4168a aVar2 = new C4168a();
        this.entrySet = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.C4170b bVar = this.keySet;
        if (bVar != null) {
            return bVar;
        }
        LinkedTreeMap<K, V>.C4170b bVar2 = new C4170b();
        this.keySet = bVar2;
        return bVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.LinkedTreeMap$d */
    /* loaded from: classes.dex */
    public static final class C4173d<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        C4173d<K, V> f23348a;

        /* renamed from: b */
        C4173d<K, V> f23349b;

        /* renamed from: c */
        C4173d<K, V> f23350c;

        /* renamed from: d */
        C4173d<K, V> f23351d;

        /* renamed from: e */
        C4173d<K, V> f23352e;

        /* renamed from: f */
        final K f23353f;

        /* renamed from: g */
        V f23354g;

        /* renamed from: h */
        int f23355h;

        C4173d() {
            this.f23353f = null;
            this.f23352e = this;
            this.f23351d = this;
        }

        C4173d(C4173d<K, V> dVar, K k, C4173d<K, V> dVar2, C4173d<K, V> dVar3) {
            this.f23348a = dVar;
            this.f23353f = k;
            this.f23355h = 1;
            this.f23351d = dVar2;
            this.f23352e = dVar3;
            dVar3.f23351d = this;
            dVar2.f23352e = this;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f23353f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f23354g;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f23354g;
            this.f23354g = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.f23353f;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.f23354g;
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
        public int hashCode() {
            K k = this.f23353f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.f23354g;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        public String toString() {
            return this.f23353f + "=" + this.f23354g;
        }

        /* renamed from: a */
        public C4173d<K, V> m13732a() {
            C4173d<K, V> dVar = this;
            for (C4173d<K, V> dVar2 = this.f23349b; dVar2 != null; dVar2 = dVar2.f23349b) {
                dVar = dVar2;
            }
            return dVar;
        }

        /* renamed from: b */
        public C4173d<K, V> m13731b() {
            C4173d<K, V> dVar = this;
            for (C4173d<K, V> dVar2 = this.f23350c; dVar2 != null; dVar2 = dVar2.f23350c) {
                dVar = dVar2;
            }
            return dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.gson.internal.LinkedTreeMap$c */
    /* loaded from: classes.dex */
    public abstract class AbstractC4172c<T> implements Iterator<T> {

        /* renamed from: b */
        C4173d<K, V> f23344b;

        /* renamed from: c */
        C4173d<K, V> f23345c = null;

        /* renamed from: d */
        int f23346d;

        AbstractC4172c() {
            this.f23344b = LinkedTreeMap.this.header.f23351d;
            this.f23346d = LinkedTreeMap.this.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f23344b != LinkedTreeMap.this.header;
        }

        /* renamed from: b */
        final C4173d<K, V> m13733b() {
            C4173d<K, V> dVar = this.f23344b;
            if (dVar == LinkedTreeMap.this.header) {
                throw new NoSuchElementException();
            } else if (LinkedTreeMap.this.modCount == this.f23346d) {
                this.f23344b = dVar.f23351d;
                this.f23345c = dVar;
                return dVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            C4173d<K, V> dVar = this.f23345c;
            if (dVar != null) {
                LinkedTreeMap.this.m13743a((C4173d) dVar, true);
                this.f23345c = null;
                this.f23346d = LinkedTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$a */
    /* loaded from: classes.dex */
    class C4168a extends AbstractSet<Map.Entry<K, V>> {
        C4168a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedTreeMap<K, V>.AbstractC4172c<Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedTreeMap.a.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                /* renamed from: a */
                public Map.Entry<K, V> next() {
                    return m13733b();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.m13739a((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C4173d<K, V> a;
            if (!(obj instanceof Map.Entry) || (a = LinkedTreeMap.this.m13739a((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.m13743a((C4173d) a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$b */
    /* loaded from: classes.dex */
    final class C4170b extends AbstractSet<K> {
        C4170b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new LinkedTreeMap<K, V>.AbstractC4172c<K>() { // from class: com.google.gson.internal.LinkedTreeMap.b.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return m13733b().f23353f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.m13736b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }
}
