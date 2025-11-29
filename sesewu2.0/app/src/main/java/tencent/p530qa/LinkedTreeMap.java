package tencent.p530qa;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* renamed from: tencent.qa.s */
/* loaded from: classes.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a */
    public static final Comparator<Comparable> f18083a = new C4580a();
    public Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.C4581b entrySet;
    private LinkedTreeMap<K, V>.C4583c keySet;
    public C4586e<K, V> root;
    public int size = 0;
    public int modCount = 0;
    public final C4586e<K, V> header = new C4586e<>();

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: tencent.qa.s$a */
    /* loaded from: classes.dex */
    public class C4580a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: tencent.qa.s$b */
    /* loaded from: classes.dex */
    public class C4581b extends AbstractSet<Map.Entry<K, V>> {

        /* compiled from: LinkedTreeMap.java */
        /* renamed from: tencent.qa.s$b$a */
        /* loaded from: classes.dex */
        public class C4582a extends LinkedTreeMap<K, V>.AbstractC4585d<Map.Entry<K, V>> {
            public C4582a(C4581b bVar) {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return m4552a();
            }
        }

        public C4581b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.m4559b((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C4582a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C4586e<K, V> b;
            if (!(obj instanceof Map.Entry) || (b = LinkedTreeMap.this.m4559b((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.m4556e(b, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: tencent.qa.s$c */
    /* loaded from: classes.dex */
    public final class C4583c extends AbstractSet<K> {

        /* compiled from: LinkedTreeMap.java */
        /* renamed from: tencent.qa.s$c$a */
        /* loaded from: classes.dex */
        public class C4584a extends LinkedTreeMap<K, V>.AbstractC4585d<K> {
            public C4584a(C4583c cVar) {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return m4552a().f18092f;
            }
        }

        public C4583c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.m4558c(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new C4584a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            LinkedTreeMap sVar = LinkedTreeMap.this;
            C4586e<K, V> c = sVar.m4558c(obj);
            if (c != null) {
                sVar.m4556e(c, true);
            }
            return c != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: tencent.qa.s$d */
    /* loaded from: classes.dex */
    public abstract class AbstractC4585d<T> implements Iterator<T> {

        /* renamed from: a */
        public C4586e<K, V> f18084a;

        /* renamed from: b */
        public C4586e<K, V> f18085b = null;

        /* renamed from: c */
        public int f18086c;

        public AbstractC4585d() {
            this.f18084a = LinkedTreeMap.this.header.f18090d;
            this.f18086c = LinkedTreeMap.this.modCount;
        }

        /* renamed from: a */
        public final C4586e<K, V> m4552a() {
            C4586e<K, V> eVar = this.f18084a;
            LinkedTreeMap sVar = LinkedTreeMap.this;
            if (eVar == sVar.header) {
                throw new NoSuchElementException();
            } else if (sVar.modCount == this.f18086c) {
                this.f18084a = eVar.f18090d;
                this.f18085b = eVar;
                return eVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f18084a != LinkedTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C4586e<K, V> eVar = this.f18085b;
            if (eVar != null) {
                LinkedTreeMap.this.m4556e(eVar, true);
                this.f18085b = null;
                this.f18086c = LinkedTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public LinkedTreeMap() {
        Comparator<Comparable> comparator = f18083a;
        this.comparator = comparator;
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    /* renamed from: a */
    public C4586e<K, V> m4560a(K k, boolean z) {
        int i;
        C4586e<K, V> eVar;
        Comparator<? super K> comparator = this.comparator;
        C4586e<K, V> eVar2 = this.root;
        if (eVar2 != null) {
            Comparable comparable = comparator == f18083a ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i = comparable.compareTo(eVar2.f18092f);
                } else {
                    i = comparator.compare(k, (K) eVar2.f18092f);
                }
                if (i == 0) {
                    return eVar2;
                }
                C4586e<K, V> eVar3 = i < 0 ? eVar2.f18088b : eVar2.f18089c;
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
        C4586e<K, V> eVar4 = this.header;
        if (eVar2 != null) {
            eVar = new C4586e<>(eVar2, k, eVar4, eVar4.f18091e);
            if (i < 0) {
                eVar2.f18088b = eVar;
            } else {
                eVar2.f18089c = eVar;
            }
            m4557d(eVar2, true);
        } else if (comparator != f18083a || (k instanceof Comparable)) {
            eVar = new C4586e<>(eVar2, k, eVar4, eVar4.f18091e);
            this.root = eVar;
        } else {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        }
        this.size++;
        this.modCount++;
        return eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
        if ((r3 == r5 || (r3 != null && r3.equals(r5))) != false) goto L13;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p530qa.LinkedTreeMap.C4586e<K, V> m4559b(java.util.Map.Entry<?, ?> r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r5.getKey()
            tencent.qa.s$e r0 = r4.m4558c(r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L23
            V r3 = r0.f18093g
            java.lang.Object r5 = r5.getValue()
            if (r3 == r5) goto L1f
            if (r3 == 0) goto L1d
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L1d
            goto L1f
        L1d:
            r5 = r2
            goto L20
        L1f:
            r5 = r1
        L20:
            if (r5 == 0) goto L23
            goto L24
        L23:
            r1 = r2
        L24:
            if (r1 == 0) goto L27
            goto L28
        L27:
            r0 = 0
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p530qa.LinkedTreeMap.m4559b(java.util.Map$Entry):tencent.qa.s$e");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public C4586e<K, V> m4558c(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return m4560a(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        C4586e<K, V> eVar = this.header;
        eVar.f18091e = eVar;
        eVar.f18090d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m4558c(obj) != null;
    }

    /* renamed from: d */
    public final void m4557d(C4586e<K, V> eVar, boolean z) {
        while (eVar != null) {
            C4586e<K, V> eVar2 = eVar.f18088b;
            C4586e<K, V> eVar3 = eVar.f18089c;
            int i = 0;
            int i2 = eVar2 != null ? eVar2.f18094h : 0;
            int i3 = eVar3 != null ? eVar3.f18094h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                C4586e<K, V> eVar4 = eVar3.f18088b;
                C4586e<K, V> eVar5 = eVar3.f18089c;
                int i5 = eVar5 != null ? eVar5.f18094h : 0;
                if (eVar4 != null) {
                    i = eVar4.f18094h;
                }
                int i6 = i - i5;
                if (i6 == -1 || (i6 == 0 && !z)) {
                    m4554g(eVar);
                } else {
                    m4553h(eVar3);
                    m4554g(eVar);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                C4586e<K, V> eVar6 = eVar2.f18088b;
                C4586e<K, V> eVar7 = eVar2.f18089c;
                int i7 = eVar7 != null ? eVar7.f18094h : 0;
                if (eVar6 != null) {
                    i = eVar6.f18094h;
                }
                int i8 = i - i7;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    m4553h(eVar);
                } else {
                    m4554g(eVar2);
                    m4553h(eVar);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                eVar.f18094h = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                eVar.f18094h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            eVar = eVar.f18087a;
        }
    }

    /* renamed from: e */
    public void m4556e(C4586e<K, V> eVar, boolean z) {
        C4586e<K, V> eVar2;
        int i;
        if (z) {
            C4586e<K, V> eVar3 = eVar.f18091e;
            eVar3.f18090d = eVar.f18090d;
            eVar.f18090d.f18091e = eVar3;
        }
        C4586e<K, V> eVar4 = eVar.f18088b;
        C4586e<K, V> eVar5 = eVar.f18089c;
        C4586e<K, V> eVar6 = eVar.f18087a;
        int i2 = 0;
        if (eVar4 == null || eVar5 == null) {
            if (eVar4 != null) {
                m4555f(eVar, eVar4);
                eVar.f18088b = null;
            } else if (eVar5 != null) {
                m4555f(eVar, eVar5);
                eVar.f18089c = null;
            } else {
                m4555f(eVar, null);
            }
            m4557d(eVar6, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (eVar4.f18094h <= eVar5.f18094h) {
            C4586e<K, V> eVar7 = eVar5.f18088b;
            while (true) {
                eVar2 = eVar5;
                eVar5 = eVar7;
                if (eVar5 == null) {
                    break;
                }
                eVar7 = eVar5.f18088b;
            }
        } else {
            C4586e<K, V> eVar8 = eVar4.f18089c;
            while (true) {
                eVar4 = eVar8;
                eVar2 = eVar4;
                if (eVar4 == null) {
                    break;
                }
                eVar8 = eVar4.f18089c;
            }
        }
        m4556e(eVar2, false);
        C4586e<K, V> eVar9 = eVar.f18088b;
        if (eVar9 != null) {
            i = eVar9.f18094h;
            eVar2.f18088b = eVar9;
            eVar9.f18087a = eVar2;
            eVar.f18088b = null;
        } else {
            i = 0;
        }
        C4586e<K, V> eVar10 = eVar.f18089c;
        if (eVar10 != null) {
            i2 = eVar10.f18094h;
            eVar2.f18089c = eVar10;
            eVar10.f18087a = eVar2;
            eVar.f18089c = null;
        }
        eVar2.f18094h = Math.max(i, i2) + 1;
        m4555f(eVar, eVar2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.C4581b bVar = this.entrySet;
        if (bVar != null) {
            return bVar;
        }
        LinkedTreeMap<K, V>.C4581b bVar2 = new C4581b();
        this.entrySet = bVar2;
        return bVar2;
    }

    /* renamed from: f */
    public final void m4555f(C4586e<K, V> eVar, C4586e<K, V> eVar2) {
        C4586e<K, V> eVar3 = eVar.f18087a;
        eVar.f18087a = null;
        if (eVar2 != null) {
            eVar2.f18087a = eVar3;
        }
        if (eVar3 == null) {
            this.root = eVar2;
        } else if (eVar3.f18088b == eVar) {
            eVar3.f18088b = eVar2;
        } else {
            eVar3.f18089c = eVar2;
        }
    }

    /* renamed from: g */
    public final void m4554g(C4586e<K, V> eVar) {
        C4586e<K, V> eVar2 = eVar.f18088b;
        C4586e<K, V> eVar3 = eVar.f18089c;
        C4586e<K, V> eVar4 = eVar3.f18088b;
        C4586e<K, V> eVar5 = eVar3.f18089c;
        eVar.f18089c = eVar4;
        if (eVar4 != null) {
            eVar4.f18087a = eVar;
        }
        m4555f(eVar, eVar3);
        eVar3.f18088b = eVar;
        eVar.f18087a = eVar3;
        int i = 0;
        int max = Math.max(eVar2 != null ? eVar2.f18094h : 0, eVar4 != null ? eVar4.f18094h : 0) + 1;
        eVar.f18094h = max;
        if (eVar5 != null) {
            i = eVar5.f18094h;
        }
        eVar3.f18094h = Math.max(max, i) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C4586e<K, V> c = m4558c(obj);
        if (c != null) {
            return c.f18093g;
        }
        return null;
    }

    /* renamed from: h */
    public final void m4553h(C4586e<K, V> eVar) {
        C4586e<K, V> eVar2 = eVar.f18088b;
        C4586e<K, V> eVar3 = eVar.f18089c;
        C4586e<K, V> eVar4 = eVar2.f18088b;
        C4586e<K, V> eVar5 = eVar2.f18089c;
        eVar.f18088b = eVar5;
        if (eVar5 != null) {
            eVar5.f18087a = eVar;
        }
        m4555f(eVar, eVar2);
        eVar2.f18089c = eVar;
        eVar.f18087a = eVar2;
        int i = 0;
        int max = Math.max(eVar3 != null ? eVar3.f18094h : 0, eVar5 != null ? eVar5.f18094h : 0) + 1;
        eVar.f18094h = max;
        if (eVar4 != null) {
            i = eVar4.f18094h;
        }
        eVar2.f18094h = Math.max(max, i) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.C4583c cVar = this.keySet;
        if (cVar != null) {
            return cVar;
        }
        LinkedTreeMap<K, V>.C4583c cVar2 = new C4583c();
        this.keySet = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        Objects.requireNonNull(k, "key == null");
        C4586e<K, V> a = m4560a(k, true);
        V v2 = a.f18093g;
        a.f18093g = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C4586e<K, V> c = m4558c(obj);
        if (c != null) {
            m4556e(c, true);
        }
        if (c != null) {
            return c.f18093g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: tencent.qa.s$e */
    /* loaded from: classes.dex */
    public static final class C4586e<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        public C4586e<K, V> f18087a;

        /* renamed from: b */
        public C4586e<K, V> f18088b;

        /* renamed from: c */
        public C4586e<K, V> f18089c;

        /* renamed from: d */
        public C4586e<K, V> f18090d;

        /* renamed from: e */
        public C4586e<K, V> f18091e;

        /* renamed from: f */
        public final K f18092f;

        /* renamed from: g */
        public V f18093g;

        /* renamed from: h */
        public int f18094h;

        public C4586e() {
            this.f18092f = null;
            this.f18091e = this;
            this.f18090d = this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.f18092f;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.f18093g;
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
            return this.f18092f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f18093g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f18092f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.f18093g;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f18093g;
            this.f18093g = v;
            return v2;
        }

        public String toString() {
            return this.f18092f + "=" + this.f18093g;
        }

        public C4586e(C4586e<K, V> eVar, K k, C4586e<K, V> eVar2, C4586e<K, V> eVar3) {
            this.f18087a = eVar;
            this.f18092f = k;
            this.f18094h = 1;
            this.f18090d = eVar2;
            this.f18091e = eVar3;
            eVar3.f18090d = this;
            eVar2.f18091e = this;
        }
    }
}
