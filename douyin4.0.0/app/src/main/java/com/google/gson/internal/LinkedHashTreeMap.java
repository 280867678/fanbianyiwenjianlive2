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

/* loaded from: classes2.dex */
public final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a */
    static final /* synthetic */ boolean f25340a = !LinkedHashTreeMap.class.desiredAssertionStatus();

    /* renamed from: b */
    private static final Comparator<Comparable> f25341b = new Comparator<Comparable>() { // from class: com.google.gson.internal.LinkedHashTreeMap.1
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.C4524c entrySet;
    final C4529f<K, V> header;
    private LinkedHashTreeMap<K, V>.C4526d keySet;
    int modCount;
    int size;
    C4529f<K, V>[] table;
    int threshold;

    /* renamed from: a */
    private static int m16352a(int i) {
        int i2 = i ^ ((i >>> 20) ^ (i >>> 12));
        return (i2 >>> 4) ^ ((i2 >>> 7) ^ i2);
    }

    public LinkedHashTreeMap() {
        this(f25341b);
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? f25341b : comparator;
        this.header = new C4529f<>();
        this.table = new C4529f[16];
        C4529f<K, V>[] fVarArr = this.table;
        this.threshold = (fVarArr.length / 2) + (fVarArr.length / 4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C4529f<K, V> a = m16348a(obj);
        if (a != null) {
            return a.f25362h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m16348a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            C4529f<K, V> a = m16346a((LinkedHashTreeMap<K, V>) k, true);
            V v2 = a.f25362h;
            a.f25362h = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        C4529f<K, V> fVar = this.header;
        C4529f<K, V> fVar2 = fVar.f25358d;
        while (fVar2 != fVar) {
            C4529f<K, V> fVar3 = fVar2.f25358d;
            fVar2.f25359e = null;
            fVar2.f25358d = null;
            fVar2 = fVar3;
        }
        fVar.f25359e = fVar;
        fVar.f25358d = fVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C4529f<K, V> b = m16341b(obj);
        if (b != null) {
            return b.f25362h;
        }
        return null;
    }

    /* renamed from: a */
    C4529f<K, V> m16346a(K k, boolean z) {
        int i;
        C4529f<K, V> fVar;
        C4529f<K, V> fVar2;
        int i2;
        Comparator<? super K> comparator = this.comparator;
        C4529f<K, V>[] fVarArr = this.table;
        int a = m16352a(k.hashCode());
        int length = (fVarArr.length - 1) & a;
        C4529f<K, V> fVar3 = fVarArr[length];
        if (fVar3 != null) {
            Comparable comparable = comparator == f25341b ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i2 = comparable.compareTo(fVar3.f25360f);
                } else {
                    i2 = comparator.compare(k, (K) fVar3.f25360f);
                }
                if (i2 == 0) {
                    return fVar3;
                }
                C4529f<K, V> fVar4 = i2 < 0 ? fVar3.f25356b : fVar3.f25357c;
                if (fVar4 == null) {
                    fVar = fVar3;
                    i = i2;
                    break;
                }
                fVar3 = fVar4;
            }
        } else {
            fVar = fVar3;
            i = 0;
        }
        if (!z) {
            return null;
        }
        C4529f<K, V> fVar5 = this.header;
        if (fVar != null) {
            fVar2 = new C4529f<>(fVar, k, a, fVar5, fVar5.f25359e);
            if (i < 0) {
                fVar.f25356b = fVar2;
            } else {
                fVar.f25357c = fVar2;
            }
            m16342b(fVar, true);
        } else if (comparator != f25341b || (k instanceof Comparable)) {
            fVar2 = new C4529f<>(fVar, k, a, fVar5, fVar5.f25359e);
            fVarArr[length] = fVar2;
        } else {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        }
        int i3 = this.size;
        this.size = i3 + 1;
        if (i3 > this.threshold) {
            m16353a();
        }
        this.modCount++;
        return fVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    C4529f<K, V> m16348a(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return m16346a((LinkedHashTreeMap<K, V>) obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    /* renamed from: a */
    C4529f<K, V> m16345a(Map.Entry<?, ?> entry) {
        C4529f<K, V> a = m16348a(entry.getKey());
        if (a != null && m16347a(a.f25362h, entry.getValue())) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m16347a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    void m16349a(C4529f<K, V> fVar, boolean z) {
        int i;
        if (z) {
            fVar.f25359e.f25358d = fVar.f25358d;
            fVar.f25358d.f25359e = fVar.f25359e;
            fVar.f25359e = null;
            fVar.f25358d = null;
        }
        C4529f<K, V> fVar2 = fVar.f25356b;
        C4529f<K, V> fVar3 = fVar.f25357c;
        C4529f<K, V> fVar4 = fVar.f25355a;
        int i2 = 0;
        if (fVar2 == null || fVar3 == null) {
            if (fVar2 != null) {
                m16350a((C4529f) fVar, (C4529f) fVar2);
                fVar.f25356b = null;
            } else if (fVar3 != null) {
                m16350a((C4529f) fVar, (C4529f) fVar3);
                fVar.f25357c = null;
            } else {
                m16350a((C4529f) fVar, (C4529f) null);
            }
            m16342b(fVar4, false);
            this.size--;
            this.modCount++;
            return;
        }
        C4529f<K, V> b = fVar2.f25363i > fVar3.f25363i ? fVar2.m16331b() : fVar3.m16332a();
        m16349a((C4529f) b, false);
        C4529f<K, V> fVar5 = fVar.f25356b;
        if (fVar5 != null) {
            i = fVar5.f25363i;
            b.f25356b = fVar5;
            fVar5.f25355a = b;
            fVar.f25356b = null;
        } else {
            i = 0;
        }
        C4529f<K, V> fVar6 = fVar.f25357c;
        if (fVar6 != null) {
            i2 = fVar6.f25363i;
            b.f25357c = fVar6;
            fVar6.f25355a = b;
            fVar.f25357c = null;
        }
        b.f25363i = Math.max(i, i2) + 1;
        m16350a((C4529f) fVar, (C4529f) b);
    }

    /* renamed from: b */
    C4529f<K, V> m16341b(Object obj) {
        C4529f<K, V> a = m16348a(obj);
        if (a != null) {
            m16349a((C4529f) a, true);
        }
        return a;
    }

    /* renamed from: a */
    private void m16350a(C4529f<K, V> fVar, C4529f<K, V> fVar2) {
        C4529f<K, V> fVar3 = fVar.f25355a;
        fVar.f25355a = null;
        if (fVar2 != null) {
            fVar2.f25355a = fVar3;
        }
        if (fVar3 == null) {
            int i = fVar.f25361g;
            C4529f<K, V>[] fVarArr = this.table;
            fVarArr[i & (fVarArr.length - 1)] = fVar2;
        } else if (fVar3.f25356b == fVar) {
            fVar3.f25356b = fVar2;
        } else if (f25340a || fVar3.f25357c == fVar) {
            fVar3.f25357c = fVar2;
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: b */
    private void m16342b(C4529f<K, V> fVar, boolean z) {
        while (fVar != null) {
            C4529f<K, V> fVar2 = fVar.f25356b;
            C4529f<K, V> fVar3 = fVar.f25357c;
            int i = 0;
            int i2 = fVar2 != null ? fVar2.f25363i : 0;
            int i3 = fVar3 != null ? fVar3.f25363i : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                C4529f<K, V> fVar4 = fVar3.f25356b;
                C4529f<K, V> fVar5 = fVar3.f25357c;
                int i5 = fVar5 != null ? fVar5.f25363i : 0;
                if (fVar4 != null) {
                    i = fVar4.f25363i;
                }
                int i6 = i - i5;
                if (i6 == -1 || (i6 == 0 && !z)) {
                    m16351a((C4529f) fVar);
                } else if (f25340a || i6 == 1) {
                    m16343b((C4529f) fVar3);
                    m16351a((C4529f) fVar);
                } else {
                    throw new AssertionError();
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                C4529f<K, V> fVar6 = fVar2.f25356b;
                C4529f<K, V> fVar7 = fVar2.f25357c;
                int i7 = fVar7 != null ? fVar7.f25363i : 0;
                if (fVar6 != null) {
                    i = fVar6.f25363i;
                }
                int i8 = i - i7;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    m16343b((C4529f) fVar);
                } else if (f25340a || i8 == -1) {
                    m16351a((C4529f) fVar2);
                    m16343b((C4529f) fVar);
                } else {
                    throw new AssertionError();
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                fVar.f25363i = i2 + 1;
                if (z) {
                    return;
                }
            } else if (f25340a || i4 == -1 || i4 == 1) {
                fVar.f25363i = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            } else {
                throw new AssertionError();
            }
            fVar = fVar.f25355a;
        }
    }

    /* renamed from: a */
    private void m16351a(C4529f<K, V> fVar) {
        C4529f<K, V> fVar2 = fVar.f25356b;
        C4529f<K, V> fVar3 = fVar.f25357c;
        C4529f<K, V> fVar4 = fVar3.f25356b;
        C4529f<K, V> fVar5 = fVar3.f25357c;
        fVar.f25357c = fVar4;
        if (fVar4 != null) {
            fVar4.f25355a = fVar;
        }
        m16350a((C4529f) fVar, (C4529f) fVar3);
        fVar3.f25356b = fVar;
        fVar.f25355a = fVar3;
        int i = 0;
        fVar.f25363i = Math.max(fVar2 != null ? fVar2.f25363i : 0, fVar4 != null ? fVar4.f25363i : 0) + 1;
        int i2 = fVar.f25363i;
        if (fVar5 != null) {
            i = fVar5.f25363i;
        }
        fVar3.f25363i = Math.max(i2, i) + 1;
    }

    /* renamed from: b */
    private void m16343b(C4529f<K, V> fVar) {
        C4529f<K, V> fVar2 = fVar.f25356b;
        C4529f<K, V> fVar3 = fVar.f25357c;
        C4529f<K, V> fVar4 = fVar2.f25356b;
        C4529f<K, V> fVar5 = fVar2.f25357c;
        fVar.f25356b = fVar5;
        if (fVar5 != null) {
            fVar5.f25355a = fVar;
        }
        m16350a((C4529f) fVar, (C4529f) fVar2);
        fVar2.f25357c = fVar;
        fVar.f25355a = fVar2;
        int i = 0;
        fVar.f25363i = Math.max(fVar3 != null ? fVar3.f25363i : 0, fVar5 != null ? fVar5.f25363i : 0) + 1;
        int i2 = fVar.f25363i;
        if (fVar4 != null) {
            i = fVar4.f25363i;
        }
        fVar2.f25363i = Math.max(i2, i) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.C4524c cVar = this.entrySet;
        if (cVar != null) {
            return cVar;
        }
        LinkedHashTreeMap<K, V>.C4524c cVar2 = new C4524c();
        this.entrySet = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.C4526d dVar = this.keySet;
        if (dVar != null) {
            return dVar;
        }
        LinkedHashTreeMap<K, V>.C4526d dVar2 = new C4526d();
        this.keySet = dVar2;
        return dVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$f */
    /* loaded from: classes2.dex */
    public static final class C4529f<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        C4529f<K, V> f25355a;

        /* renamed from: b */
        C4529f<K, V> f25356b;

        /* renamed from: c */
        C4529f<K, V> f25357c;

        /* renamed from: d */
        C4529f<K, V> f25358d;

        /* renamed from: e */
        C4529f<K, V> f25359e;

        /* renamed from: f */
        final K f25360f;

        /* renamed from: g */
        final int f25361g;

        /* renamed from: h */
        V f25362h;

        /* renamed from: i */
        int f25363i;

        C4529f() {
            this.f25360f = null;
            this.f25361g = -1;
            this.f25359e = this;
            this.f25358d = this;
        }

        C4529f(C4529f<K, V> fVar, K k, int i, C4529f<K, V> fVar2, C4529f<K, V> fVar3) {
            this.f25355a = fVar;
            this.f25360f = k;
            this.f25361g = i;
            this.f25363i = 1;
            this.f25358d = fVar2;
            this.f25359e = fVar3;
            fVar3.f25358d = this;
            fVar2.f25359e = this;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f25360f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f25362h;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f25362h;
            this.f25362h = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.f25360f;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.f25362h;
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
            K k = this.f25360f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.f25362h;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        public String toString() {
            return this.f25360f + "=" + this.f25362h;
        }

        /* renamed from: a */
        public C4529f<K, V> m16332a() {
            C4529f<K, V> fVar = this;
            for (C4529f<K, V> fVar2 = this.f25356b; fVar2 != null; fVar2 = fVar2.f25356b) {
                fVar = fVar2;
            }
            return fVar;
        }

        /* renamed from: b */
        public C4529f<K, V> m16331b() {
            C4529f<K, V> fVar = this;
            for (C4529f<K, V> fVar2 = this.f25357c; fVar2 != null; fVar2 = fVar2.f25357c) {
                fVar = fVar2;
            }
            return fVar;
        }
    }

    /* renamed from: a */
    private void m16353a() {
        this.table = m16344a((C4529f[]) this.table);
        C4529f<K, V>[] fVarArr = this.table;
        this.threshold = (fVarArr.length / 2) + (fVarArr.length / 4);
    }

    /* renamed from: a */
    static <K, V> C4529f<K, V>[] m16344a(C4529f<K, V>[] fVarArr) {
        int length = fVarArr.length;
        C4529f<K, V>[] fVarArr2 = new C4529f[length * 2];
        C4523b bVar = new C4523b();
        C4522a aVar = new C4522a();
        C4522a aVar2 = new C4522a();
        for (int i = 0; i < length; i++) {
            C4529f<K, V> fVar = fVarArr[i];
            if (fVar != null) {
                bVar.m16335a(fVar);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    C4529f<K, V> a = bVar.m16336a();
                    if (a == null) {
                        break;
                    } else if ((a.f25361g & length) == 0) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                aVar.m16338a(i2);
                aVar2.m16338a(i3);
                bVar.m16335a(fVar);
                while (true) {
                    C4529f<K, V> a2 = bVar.m16336a();
                    if (a2 == null) {
                        break;
                    } else if ((a2.f25361g & length) == 0) {
                        aVar.m16337a(a2);
                    } else {
                        aVar2.m16337a(a2);
                    }
                }
                C4529f<K, V> fVar2 = null;
                fVarArr2[i] = i2 > 0 ? aVar.m16339a() : null;
                int i4 = i + length;
                if (i3 > 0) {
                    fVar2 = aVar2.m16339a();
                }
                fVarArr2[i4] = fVar2;
            }
        }
        return fVarArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$b */
    /* loaded from: classes2.dex */
    public static class C4523b<K, V> {

        /* renamed from: a */
        private C4529f<K, V> f25346a;

        C4523b() {
        }

        /* renamed from: a */
        void m16335a(C4529f<K, V> fVar) {
            fVar = null;
            while (fVar != null) {
                fVar.f25355a = fVar;
                fVar = fVar.f25356b;
            }
            this.f25346a = fVar;
        }

        /* renamed from: a */
        public C4529f<K, V> m16336a() {
            C4529f<K, V> fVar = this.f25346a;
            if (fVar == null) {
                return null;
            }
            C4529f<K, V> fVar2 = fVar.f25355a;
            fVar.f25355a = null;
            fVar2 = fVar.f25357c;
            while (fVar2 != null) {
                fVar2.f25355a = fVar2;
                fVar2 = fVar2.f25356b;
            }
            this.f25346a = fVar2;
            return fVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$a */
    /* loaded from: classes2.dex */
    public static final class C4522a<K, V> {

        /* renamed from: a */
        private C4529f<K, V> f25342a;

        /* renamed from: b */
        private int f25343b;

        /* renamed from: c */
        private int f25344c;

        /* renamed from: d */
        private int f25345d;

        C4522a() {
        }

        /* renamed from: a */
        void m16338a(int i) {
            this.f25343b = ((Integer.highestOneBit(i) * 2) - 1) - i;
            this.f25345d = 0;
            this.f25344c = 0;
            this.f25342a = null;
        }

        /* renamed from: a */
        void m16337a(C4529f<K, V> fVar) {
            fVar.f25357c = null;
            fVar.f25355a = null;
            fVar.f25356b = null;
            fVar.f25363i = 1;
            int i = this.f25343b;
            if (i > 0) {
                int i2 = this.f25345d;
                if ((i2 & 1) == 0) {
                    this.f25345d = i2 + 1;
                    this.f25343b = i - 1;
                    this.f25344c++;
                }
            }
            fVar.f25355a = this.f25342a;
            this.f25342a = fVar;
            this.f25345d++;
            int i3 = this.f25343b;
            if (i3 > 0) {
                int i4 = this.f25345d;
                if ((i4 & 1) == 0) {
                    this.f25345d = i4 + 1;
                    this.f25343b = i3 - 1;
                    this.f25344c++;
                }
            }
            int i5 = 4;
            while (true) {
                int i6 = i5 - 1;
                if ((this.f25345d & i6) == i6) {
                    int i7 = this.f25344c;
                    if (i7 == 0) {
                        C4529f<K, V> fVar2 = this.f25342a;
                        C4529f<K, V> fVar3 = fVar2.f25355a;
                        C4529f<K, V> fVar4 = fVar3.f25355a;
                        fVar3.f25355a = fVar4.f25355a;
                        this.f25342a = fVar3;
                        fVar3.f25356b = fVar4;
                        fVar3.f25357c = fVar2;
                        fVar3.f25363i = fVar2.f25363i + 1;
                        fVar4.f25355a = fVar3;
                        fVar2.f25355a = fVar3;
                    } else if (i7 == 1) {
                        C4529f<K, V> fVar5 = this.f25342a;
                        C4529f<K, V> fVar6 = fVar5.f25355a;
                        this.f25342a = fVar6;
                        fVar6.f25357c = fVar5;
                        fVar6.f25363i = fVar5.f25363i + 1;
                        fVar5.f25355a = fVar6;
                        this.f25344c = 0;
                    } else if (i7 == 2) {
                        this.f25344c = 0;
                    }
                    i5 *= 2;
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        C4529f<K, V> m16339a() {
            C4529f<K, V> fVar = this.f25342a;
            if (fVar.f25355a == null) {
                return fVar;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$e */
    /* loaded from: classes2.dex */
    public abstract class AbstractC4528e<T> implements Iterator<T> {

        /* renamed from: b */
        C4529f<K, V> f25351b;

        /* renamed from: c */
        C4529f<K, V> f25352c = null;

        /* renamed from: d */
        int f25353d;

        AbstractC4528e() {
            this.f25351b = LinkedHashTreeMap.this.header.f25358d;
            this.f25353d = LinkedHashTreeMap.this.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f25351b != LinkedHashTreeMap.this.header;
        }

        /* renamed from: b */
        final C4529f<K, V> m16333b() {
            C4529f<K, V> fVar = this.f25351b;
            if (fVar == LinkedHashTreeMap.this.header) {
                throw new NoSuchElementException();
            } else if (LinkedHashTreeMap.this.modCount == this.f25353d) {
                this.f25351b = fVar.f25358d;
                this.f25352c = fVar;
                return fVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            C4529f<K, V> fVar = this.f25352c;
            if (fVar != null) {
                LinkedHashTreeMap.this.m16349a((C4529f) fVar, true);
                this.f25352c = null;
                this.f25353d = LinkedHashTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$c */
    /* loaded from: classes2.dex */
    final class C4524c extends AbstractSet<Map.Entry<K, V>> {
        C4524c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedHashTreeMap<K, V>.AbstractC4528e<Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedHashTreeMap.c.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                /* renamed from: a */
                public Map.Entry<K, V> next() {
                    return m16333b();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.m16345a((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C4529f<K, V> a;
            if (!(obj instanceof Map.Entry) || (a = LinkedHashTreeMap.this.m16345a((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.m16349a((C4529f) a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }
    }

    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$d */
    /* loaded from: classes2.dex */
    final class C4526d extends AbstractSet<K> {
        C4526d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new LinkedHashTreeMap<K, V>.AbstractC4528e<K>() { // from class: com.google.gson.internal.LinkedHashTreeMap.d.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return m16333b().f25360f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.m16341b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }
}
