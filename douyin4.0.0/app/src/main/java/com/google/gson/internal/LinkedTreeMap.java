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

/* loaded from: classes2.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a */
    static final /* synthetic */ boolean f25364a = !LinkedTreeMap.class.desiredAssertionStatus();

    /* renamed from: b */
    private static final Comparator<Comparable> f25365b = new Comparator<Comparable>() { // from class: com.google.gson.internal.LinkedTreeMap.1
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.C4531a entrySet;
    final C4536d<K, V> header;
    private LinkedTreeMap<K, V>.C4533b keySet;
    int modCount;
    C4536d<K, V> root;
    int size;

    public LinkedTreeMap() {
        this(f25365b);
    }

    public LinkedTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.header = new C4536d<>();
        this.comparator = comparator == null ? f25365b : comparator;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C4536d<K, V> a = m16327a(obj);
        if (a != null) {
            return a.f25380g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m16327a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            C4536d<K, V> a = m16325a((LinkedTreeMap<K, V>) k, true);
            V v2 = a.f25380g;
            a.f25380g = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        C4536d<K, V> dVar = this.header;
        dVar.f25378e = dVar;
        dVar.f25377d = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C4536d<K, V> b = m16321b(obj);
        if (b != null) {
            return b.f25380g;
        }
        return null;
    }

    /* renamed from: a */
    C4536d<K, V> m16325a(K k, boolean z) {
        int i;
        C4536d<K, V> dVar;
        Comparator<? super K> comparator = this.comparator;
        C4536d<K, V> dVar2 = this.root;
        if (dVar2 != null) {
            Comparable comparable = comparator == f25365b ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i = comparable.compareTo(dVar2.f25379f);
                } else {
                    i = comparator.compare(k, (K) dVar2.f25379f);
                }
                if (i == 0) {
                    return dVar2;
                }
                C4536d<K, V> dVar3 = i < 0 ? dVar2.f25375b : dVar2.f25376c;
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
        C4536d<K, V> dVar4 = this.header;
        if (dVar2 != null) {
            dVar = new C4536d<>(dVar2, k, dVar4, dVar4.f25378e);
            if (i < 0) {
                dVar2.f25375b = dVar;
            } else {
                dVar2.f25376c = dVar;
            }
            m16322b(dVar2, true);
        } else if (comparator != f25365b || (k instanceof Comparable)) {
            dVar = new C4536d<>(dVar2, k, dVar4, dVar4.f25378e);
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
    C4536d<K, V> m16327a(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return m16325a((LinkedTreeMap<K, V>) obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    /* renamed from: a */
    C4536d<K, V> m16324a(Map.Entry<?, ?> entry) {
        C4536d<K, V> a = m16327a(entry.getKey());
        if (a != null && m16326a(a.f25380g, entry.getValue())) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m16326a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    void m16328a(C4536d<K, V> dVar, boolean z) {
        int i;
        if (z) {
            dVar.f25378e.f25377d = dVar.f25377d;
            dVar.f25377d.f25378e = dVar.f25378e;
        }
        C4536d<K, V> dVar2 = dVar.f25375b;
        C4536d<K, V> dVar3 = dVar.f25376c;
        C4536d<K, V> dVar4 = dVar.f25374a;
        int i2 = 0;
        if (dVar2 == null || dVar3 == null) {
            if (dVar2 != null) {
                m16329a((C4536d) dVar, (C4536d) dVar2);
                dVar.f25375b = null;
            } else if (dVar3 != null) {
                m16329a((C4536d) dVar, (C4536d) dVar3);
                dVar.f25376c = null;
            } else {
                m16329a((C4536d) dVar, (C4536d) null);
            }
            m16322b(dVar4, false);
            this.size--;
            this.modCount++;
            return;
        }
        C4536d<K, V> b = dVar2.f25381h > dVar3.f25381h ? dVar2.m16316b() : dVar3.m16317a();
        m16328a((C4536d) b, false);
        C4536d<K, V> dVar5 = dVar.f25375b;
        if (dVar5 != null) {
            i = dVar5.f25381h;
            b.f25375b = dVar5;
            dVar5.f25374a = b;
            dVar.f25375b = null;
        } else {
            i = 0;
        }
        C4536d<K, V> dVar6 = dVar.f25376c;
        if (dVar6 != null) {
            i2 = dVar6.f25381h;
            b.f25376c = dVar6;
            dVar6.f25374a = b;
            dVar.f25376c = null;
        }
        b.f25381h = Math.max(i, i2) + 1;
        m16329a((C4536d) dVar, (C4536d) b);
    }

    /* renamed from: b */
    C4536d<K, V> m16321b(Object obj) {
        C4536d<K, V> a = m16327a(obj);
        if (a != null) {
            m16328a((C4536d) a, true);
        }
        return a;
    }

    /* renamed from: a */
    private void m16329a(C4536d<K, V> dVar, C4536d<K, V> dVar2) {
        C4536d<K, V> dVar3 = dVar.f25374a;
        dVar.f25374a = null;
        if (dVar2 != null) {
            dVar2.f25374a = dVar3;
        }
        if (dVar3 == null) {
            this.root = dVar2;
        } else if (dVar3.f25375b == dVar) {
            dVar3.f25375b = dVar2;
        } else if (f25364a || dVar3.f25376c == dVar) {
            dVar3.f25376c = dVar2;
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: b */
    private void m16322b(C4536d<K, V> dVar, boolean z) {
        while (dVar != null) {
            C4536d<K, V> dVar2 = dVar.f25375b;
            C4536d<K, V> dVar3 = dVar.f25376c;
            int i = 0;
            int i2 = dVar2 != null ? dVar2.f25381h : 0;
            int i3 = dVar3 != null ? dVar3.f25381h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                C4536d<K, V> dVar4 = dVar3.f25375b;
                C4536d<K, V> dVar5 = dVar3.f25376c;
                int i5 = dVar5 != null ? dVar5.f25381h : 0;
                if (dVar4 != null) {
                    i = dVar4.f25381h;
                }
                int i6 = i - i5;
                if (i6 == -1 || (i6 == 0 && !z)) {
                    m16330a((C4536d) dVar);
                } else if (f25364a || i6 == 1) {
                    m16323b((C4536d) dVar3);
                    m16330a((C4536d) dVar);
                } else {
                    throw new AssertionError();
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                C4536d<K, V> dVar6 = dVar2.f25375b;
                C4536d<K, V> dVar7 = dVar2.f25376c;
                int i7 = dVar7 != null ? dVar7.f25381h : 0;
                if (dVar6 != null) {
                    i = dVar6.f25381h;
                }
                int i8 = i - i7;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    m16323b((C4536d) dVar);
                } else if (f25364a || i8 == -1) {
                    m16330a((C4536d) dVar2);
                    m16323b((C4536d) dVar);
                } else {
                    throw new AssertionError();
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                dVar.f25381h = i2 + 1;
                if (z) {
                    return;
                }
            } else if (f25364a || i4 == -1 || i4 == 1) {
                dVar.f25381h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            } else {
                throw new AssertionError();
            }
            dVar = dVar.f25374a;
        }
    }

    /* renamed from: a */
    private void m16330a(C4536d<K, V> dVar) {
        C4536d<K, V> dVar2 = dVar.f25375b;
        C4536d<K, V> dVar3 = dVar.f25376c;
        C4536d<K, V> dVar4 = dVar3.f25375b;
        C4536d<K, V> dVar5 = dVar3.f25376c;
        dVar.f25376c = dVar4;
        if (dVar4 != null) {
            dVar4.f25374a = dVar;
        }
        m16329a((C4536d) dVar, (C4536d) dVar3);
        dVar3.f25375b = dVar;
        dVar.f25374a = dVar3;
        int i = 0;
        dVar.f25381h = Math.max(dVar2 != null ? dVar2.f25381h : 0, dVar4 != null ? dVar4.f25381h : 0) + 1;
        int i2 = dVar.f25381h;
        if (dVar5 != null) {
            i = dVar5.f25381h;
        }
        dVar3.f25381h = Math.max(i2, i) + 1;
    }

    /* renamed from: b */
    private void m16323b(C4536d<K, V> dVar) {
        C4536d<K, V> dVar2 = dVar.f25375b;
        C4536d<K, V> dVar3 = dVar.f25376c;
        C4536d<K, V> dVar4 = dVar2.f25375b;
        C4536d<K, V> dVar5 = dVar2.f25376c;
        dVar.f25375b = dVar5;
        if (dVar5 != null) {
            dVar5.f25374a = dVar;
        }
        m16329a((C4536d) dVar, (C4536d) dVar2);
        dVar2.f25376c = dVar;
        dVar.f25374a = dVar2;
        int i = 0;
        dVar.f25381h = Math.max(dVar3 != null ? dVar3.f25381h : 0, dVar5 != null ? dVar5.f25381h : 0) + 1;
        int i2 = dVar.f25381h;
        if (dVar4 != null) {
            i = dVar4.f25381h;
        }
        dVar2.f25381h = Math.max(i2, i) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.C4531a aVar = this.entrySet;
        if (aVar != null) {
            return aVar;
        }
        LinkedTreeMap<K, V>.C4531a aVar2 = new C4531a();
        this.entrySet = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.C4533b bVar = this.keySet;
        if (bVar != null) {
            return bVar;
        }
        LinkedTreeMap<K, V>.C4533b bVar2 = new C4533b();
        this.keySet = bVar2;
        return bVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.LinkedTreeMap$d */
    /* loaded from: classes2.dex */
    public static final class C4536d<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        C4536d<K, V> f25374a;

        /* renamed from: b */
        C4536d<K, V> f25375b;

        /* renamed from: c */
        C4536d<K, V> f25376c;

        /* renamed from: d */
        C4536d<K, V> f25377d;

        /* renamed from: e */
        C4536d<K, V> f25378e;

        /* renamed from: f */
        final K f25379f;

        /* renamed from: g */
        V f25380g;

        /* renamed from: h */
        int f25381h;

        C4536d() {
            this.f25379f = null;
            this.f25378e = this;
            this.f25377d = this;
        }

        C4536d(C4536d<K, V> dVar, K k, C4536d<K, V> dVar2, C4536d<K, V> dVar3) {
            this.f25374a = dVar;
            this.f25379f = k;
            this.f25381h = 1;
            this.f25377d = dVar2;
            this.f25378e = dVar3;
            dVar3.f25377d = this;
            dVar2.f25378e = this;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f25379f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f25380g;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f25380g;
            this.f25380g = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.f25379f;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.f25380g;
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
            K k = this.f25379f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.f25380g;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        public String toString() {
            return this.f25379f + "=" + this.f25380g;
        }

        /* renamed from: a */
        public C4536d<K, V> m16317a() {
            C4536d<K, V> dVar = this;
            for (C4536d<K, V> dVar2 = this.f25375b; dVar2 != null; dVar2 = dVar2.f25375b) {
                dVar = dVar2;
            }
            return dVar;
        }

        /* renamed from: b */
        public C4536d<K, V> m16316b() {
            C4536d<K, V> dVar = this;
            for (C4536d<K, V> dVar2 = this.f25376c; dVar2 != null; dVar2 = dVar2.f25376c) {
                dVar = dVar2;
            }
            return dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.gson.internal.LinkedTreeMap$c */
    /* loaded from: classes2.dex */
    public abstract class AbstractC4535c<T> implements Iterator<T> {

        /* renamed from: b */
        C4536d<K, V> f25370b;

        /* renamed from: c */
        C4536d<K, V> f25371c = null;

        /* renamed from: d */
        int f25372d;

        AbstractC4535c() {
            this.f25370b = LinkedTreeMap.this.header.f25377d;
            this.f25372d = LinkedTreeMap.this.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f25370b != LinkedTreeMap.this.header;
        }

        /* renamed from: b */
        final C4536d<K, V> m16318b() {
            C4536d<K, V> dVar = this.f25370b;
            if (dVar == LinkedTreeMap.this.header) {
                throw new NoSuchElementException();
            } else if (LinkedTreeMap.this.modCount == this.f25372d) {
                this.f25370b = dVar.f25377d;
                this.f25371c = dVar;
                return dVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            C4536d<K, V> dVar = this.f25371c;
            if (dVar != null) {
                LinkedTreeMap.this.m16328a((C4536d) dVar, true);
                this.f25371c = null;
                this.f25372d = LinkedTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$a */
    /* loaded from: classes2.dex */
    class C4531a extends AbstractSet<Map.Entry<K, V>> {
        C4531a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedTreeMap<K, V>.AbstractC4535c<Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedTreeMap.a.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                /* renamed from: a */
                public Map.Entry<K, V> next() {
                    return m16318b();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.m16324a((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C4536d<K, V> a;
            if (!(obj instanceof Map.Entry) || (a = LinkedTreeMap.this.m16324a((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.m16328a((C4536d) a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$b */
    /* loaded from: classes2.dex */
    final class C4533b extends AbstractSet<K> {
        C4533b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new LinkedTreeMap<K, V>.AbstractC4535c<K>() { // from class: com.google.gson.internal.LinkedTreeMap.b.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return m16318b().f25379f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.m16321b(obj) != null;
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
