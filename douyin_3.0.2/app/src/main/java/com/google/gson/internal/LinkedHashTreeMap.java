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

    /* renamed from: a */
    static final /* synthetic */ boolean f23314a = !LinkedHashTreeMap.class.desiredAssertionStatus();

    /* renamed from: b */
    private static final Comparator<Comparable> f23315b = new Comparator<Comparable>() { // from class: com.google.gson.internal.LinkedHashTreeMap.1
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.C4161c entrySet;
    final C4166f<K, V> header;
    private LinkedHashTreeMap<K, V>.C4163d keySet;
    int modCount;
    int size;
    C4166f<K, V>[] table;
    int threshold;

    /* renamed from: a */
    private static int m13767a(int i) {
        int i2 = i ^ ((i >>> 20) ^ (i >>> 12));
        return (i2 >>> 4) ^ ((i2 >>> 7) ^ i2);
    }

    public LinkedHashTreeMap() {
        this(f23315b);
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? f23315b : comparator;
        this.header = new C4166f<>();
        this.table = new C4166f[16];
        C4166f<K, V>[] fVarArr = this.table;
        this.threshold = (fVarArr.length / 2) + (fVarArr.length / 4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C4166f<K, V> a = m13763a(obj);
        if (a != null) {
            return a.f23336h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m13763a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            C4166f<K, V> a = m13761a((LinkedHashTreeMap<K, V>) k, true);
            V v2 = a.f23336h;
            a.f23336h = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        C4166f<K, V> fVar = this.header;
        C4166f<K, V> fVar2 = fVar.f23332d;
        while (fVar2 != fVar) {
            C4166f<K, V> fVar3 = fVar2.f23332d;
            fVar2.f23333e = null;
            fVar2.f23332d = null;
            fVar2 = fVar3;
        }
        fVar.f23333e = fVar;
        fVar.f23332d = fVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C4166f<K, V> b = m13756b(obj);
        if (b != null) {
            return b.f23336h;
        }
        return null;
    }

    /* renamed from: a */
    C4166f<K, V> m13761a(K k, boolean z) {
        int i;
        C4166f<K, V> fVar;
        C4166f<K, V> fVar2;
        int i2;
        Comparator<? super K> comparator = this.comparator;
        C4166f<K, V>[] fVarArr = this.table;
        int a = m13767a(k.hashCode());
        int length = (fVarArr.length - 1) & a;
        C4166f<K, V> fVar3 = fVarArr[length];
        if (fVar3 != null) {
            Comparable comparable = comparator == f23315b ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i2 = comparable.compareTo(fVar3.f23334f);
                } else {
                    i2 = comparator.compare(k, (K) fVar3.f23334f);
                }
                if (i2 == 0) {
                    return fVar3;
                }
                C4166f<K, V> fVar4 = i2 < 0 ? fVar3.f23330b : fVar3.f23331c;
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
        C4166f<K, V> fVar5 = this.header;
        if (fVar != null) {
            fVar2 = new C4166f<>(fVar, k, a, fVar5, fVar5.f23333e);
            if (i < 0) {
                fVar.f23330b = fVar2;
            } else {
                fVar.f23331c = fVar2;
            }
            m13757b(fVar, true);
        } else if (comparator != f23315b || (k instanceof Comparable)) {
            fVar2 = new C4166f<>(fVar, k, a, fVar5, fVar5.f23333e);
            fVarArr[length] = fVar2;
        } else {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        }
        int i3 = this.size;
        this.size = i3 + 1;
        if (i3 > this.threshold) {
            m13768a();
        }
        this.modCount++;
        return fVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    C4166f<K, V> m13763a(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return m13761a((LinkedHashTreeMap<K, V>) obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    /* renamed from: a */
    C4166f<K, V> m13760a(Map.Entry<?, ?> entry) {
        C4166f<K, V> a = m13763a(entry.getKey());
        if (a != null && m13762a(a.f23336h, entry.getValue())) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m13762a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    void m13764a(C4166f<K, V> fVar, boolean z) {
        int i;
        if (z) {
            fVar.f23333e.f23332d = fVar.f23332d;
            fVar.f23332d.f23333e = fVar.f23333e;
            fVar.f23333e = null;
            fVar.f23332d = null;
        }
        C4166f<K, V> fVar2 = fVar.f23330b;
        C4166f<K, V> fVar3 = fVar.f23331c;
        C4166f<K, V> fVar4 = fVar.f23329a;
        int i2 = 0;
        if (fVar2 == null || fVar3 == null) {
            if (fVar2 != null) {
                m13765a((C4166f) fVar, (C4166f) fVar2);
                fVar.f23330b = null;
            } else if (fVar3 != null) {
                m13765a((C4166f) fVar, (C4166f) fVar3);
                fVar.f23331c = null;
            } else {
                m13765a((C4166f) fVar, (C4166f) null);
            }
            m13757b(fVar4, false);
            this.size--;
            this.modCount++;
            return;
        }
        C4166f<K, V> b = fVar2.f23337i > fVar3.f23337i ? fVar2.m13746b() : fVar3.m13747a();
        m13764a((C4166f) b, false);
        C4166f<K, V> fVar5 = fVar.f23330b;
        if (fVar5 != null) {
            i = fVar5.f23337i;
            b.f23330b = fVar5;
            fVar5.f23329a = b;
            fVar.f23330b = null;
        } else {
            i = 0;
        }
        C4166f<K, V> fVar6 = fVar.f23331c;
        if (fVar6 != null) {
            i2 = fVar6.f23337i;
            b.f23331c = fVar6;
            fVar6.f23329a = b;
            fVar.f23331c = null;
        }
        b.f23337i = Math.max(i, i2) + 1;
        m13765a((C4166f) fVar, (C4166f) b);
    }

    /* renamed from: b */
    C4166f<K, V> m13756b(Object obj) {
        C4166f<K, V> a = m13763a(obj);
        if (a != null) {
            m13764a((C4166f) a, true);
        }
        return a;
    }

    /* renamed from: a */
    private void m13765a(C4166f<K, V> fVar, C4166f<K, V> fVar2) {
        C4166f<K, V> fVar3 = fVar.f23329a;
        fVar.f23329a = null;
        if (fVar2 != null) {
            fVar2.f23329a = fVar3;
        }
        if (fVar3 == null) {
            int i = fVar.f23335g;
            C4166f<K, V>[] fVarArr = this.table;
            fVarArr[i & (fVarArr.length - 1)] = fVar2;
        } else if (fVar3.f23330b == fVar) {
            fVar3.f23330b = fVar2;
        } else if (f23314a || fVar3.f23331c == fVar) {
            fVar3.f23331c = fVar2;
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: b */
    private void m13757b(C4166f<K, V> fVar, boolean z) {
        while (fVar != null) {
            C4166f<K, V> fVar2 = fVar.f23330b;
            C4166f<K, V> fVar3 = fVar.f23331c;
            int i = 0;
            int i2 = fVar2 != null ? fVar2.f23337i : 0;
            int i3 = fVar3 != null ? fVar3.f23337i : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                C4166f<K, V> fVar4 = fVar3.f23330b;
                C4166f<K, V> fVar5 = fVar3.f23331c;
                int i5 = fVar5 != null ? fVar5.f23337i : 0;
                if (fVar4 != null) {
                    i = fVar4.f23337i;
                }
                int i6 = i - i5;
                if (i6 == -1 || (i6 == 0 && !z)) {
                    m13766a((C4166f) fVar);
                } else if (f23314a || i6 == 1) {
                    m13758b((C4166f) fVar3);
                    m13766a((C4166f) fVar);
                } else {
                    throw new AssertionError();
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                C4166f<K, V> fVar6 = fVar2.f23330b;
                C4166f<K, V> fVar7 = fVar2.f23331c;
                int i7 = fVar7 != null ? fVar7.f23337i : 0;
                if (fVar6 != null) {
                    i = fVar6.f23337i;
                }
                int i8 = i - i7;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    m13758b((C4166f) fVar);
                } else if (f23314a || i8 == -1) {
                    m13766a((C4166f) fVar2);
                    m13758b((C4166f) fVar);
                } else {
                    throw new AssertionError();
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                fVar.f23337i = i2 + 1;
                if (z) {
                    return;
                }
            } else if (f23314a || i4 == -1 || i4 == 1) {
                fVar.f23337i = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            } else {
                throw new AssertionError();
            }
            fVar = fVar.f23329a;
        }
    }

    /* renamed from: a */
    private void m13766a(C4166f<K, V> fVar) {
        C4166f<K, V> fVar2 = fVar.f23330b;
        C4166f<K, V> fVar3 = fVar.f23331c;
        C4166f<K, V> fVar4 = fVar3.f23330b;
        C4166f<K, V> fVar5 = fVar3.f23331c;
        fVar.f23331c = fVar4;
        if (fVar4 != null) {
            fVar4.f23329a = fVar;
        }
        m13765a((C4166f) fVar, (C4166f) fVar3);
        fVar3.f23330b = fVar;
        fVar.f23329a = fVar3;
        int i = 0;
        fVar.f23337i = Math.max(fVar2 != null ? fVar2.f23337i : 0, fVar4 != null ? fVar4.f23337i : 0) + 1;
        int i2 = fVar.f23337i;
        if (fVar5 != null) {
            i = fVar5.f23337i;
        }
        fVar3.f23337i = Math.max(i2, i) + 1;
    }

    /* renamed from: b */
    private void m13758b(C4166f<K, V> fVar) {
        C4166f<K, V> fVar2 = fVar.f23330b;
        C4166f<K, V> fVar3 = fVar.f23331c;
        C4166f<K, V> fVar4 = fVar2.f23330b;
        C4166f<K, V> fVar5 = fVar2.f23331c;
        fVar.f23330b = fVar5;
        if (fVar5 != null) {
            fVar5.f23329a = fVar;
        }
        m13765a((C4166f) fVar, (C4166f) fVar2);
        fVar2.f23331c = fVar;
        fVar.f23329a = fVar2;
        int i = 0;
        fVar.f23337i = Math.max(fVar3 != null ? fVar3.f23337i : 0, fVar5 != null ? fVar5.f23337i : 0) + 1;
        int i2 = fVar.f23337i;
        if (fVar4 != null) {
            i = fVar4.f23337i;
        }
        fVar2.f23337i = Math.max(i2, i) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.C4161c cVar = this.entrySet;
        if (cVar != null) {
            return cVar;
        }
        LinkedHashTreeMap<K, V>.C4161c cVar2 = new C4161c();
        this.entrySet = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.C4163d dVar = this.keySet;
        if (dVar != null) {
            return dVar;
        }
        LinkedHashTreeMap<K, V>.C4163d dVar2 = new C4163d();
        this.keySet = dVar2;
        return dVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$f */
    /* loaded from: classes.dex */
    public static final class C4166f<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        C4166f<K, V> f23329a;

        /* renamed from: b */
        C4166f<K, V> f23330b;

        /* renamed from: c */
        C4166f<K, V> f23331c;

        /* renamed from: d */
        C4166f<K, V> f23332d;

        /* renamed from: e */
        C4166f<K, V> f23333e;

        /* renamed from: f */
        final K f23334f;

        /* renamed from: g */
        final int f23335g;

        /* renamed from: h */
        V f23336h;

        /* renamed from: i */
        int f23337i;

        C4166f() {
            this.f23334f = null;
            this.f23335g = -1;
            this.f23333e = this;
            this.f23332d = this;
        }

        C4166f(C4166f<K, V> fVar, K k, int i, C4166f<K, V> fVar2, C4166f<K, V> fVar3) {
            this.f23329a = fVar;
            this.f23334f = k;
            this.f23335g = i;
            this.f23337i = 1;
            this.f23332d = fVar2;
            this.f23333e = fVar3;
            fVar3.f23332d = this;
            fVar2.f23333e = this;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f23334f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f23336h;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f23336h;
            this.f23336h = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.f23334f;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.f23336h;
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
            K k = this.f23334f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.f23336h;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        public String toString() {
            return this.f23334f + "=" + this.f23336h;
        }

        /* renamed from: a */
        public C4166f<K, V> m13747a() {
            C4166f<K, V> fVar = this;
            for (C4166f<K, V> fVar2 = this.f23330b; fVar2 != null; fVar2 = fVar2.f23330b) {
                fVar = fVar2;
            }
            return fVar;
        }

        /* renamed from: b */
        public C4166f<K, V> m13746b() {
            C4166f<K, V> fVar = this;
            for (C4166f<K, V> fVar2 = this.f23331c; fVar2 != null; fVar2 = fVar2.f23331c) {
                fVar = fVar2;
            }
            return fVar;
        }
    }

    /* renamed from: a */
    private void m13768a() {
        this.table = m13759a((C4166f[]) this.table);
        C4166f<K, V>[] fVarArr = this.table;
        this.threshold = (fVarArr.length / 2) + (fVarArr.length / 4);
    }

    /* renamed from: a */
    static <K, V> C4166f<K, V>[] m13759a(C4166f<K, V>[] fVarArr) {
        int length = fVarArr.length;
        C4166f<K, V>[] fVarArr2 = new C4166f[length * 2];
        C4160b bVar = new C4160b();
        C4159a aVar = new C4159a();
        C4159a aVar2 = new C4159a();
        for (int i = 0; i < length; i++) {
            C4166f<K, V> fVar = fVarArr[i];
            if (fVar != null) {
                bVar.m13750a(fVar);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    C4166f<K, V> a = bVar.m13751a();
                    if (a == null) {
                        break;
                    } else if ((a.f23335g & length) == 0) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                aVar.m13753a(i2);
                aVar2.m13753a(i3);
                bVar.m13750a(fVar);
                while (true) {
                    C4166f<K, V> a2 = bVar.m13751a();
                    if (a2 == null) {
                        break;
                    } else if ((a2.f23335g & length) == 0) {
                        aVar.m13752a(a2);
                    } else {
                        aVar2.m13752a(a2);
                    }
                }
                C4166f<K, V> fVar2 = null;
                fVarArr2[i] = i2 > 0 ? aVar.m13754a() : null;
                int i4 = i + length;
                if (i3 > 0) {
                    fVar2 = aVar2.m13754a();
                }
                fVarArr2[i4] = fVar2;
            }
        }
        return fVarArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$b */
    /* loaded from: classes.dex */
    public static class C4160b<K, V> {

        /* renamed from: a */
        private C4166f<K, V> f23320a;

        C4160b() {
        }

        /* renamed from: a */
        void m13750a(C4166f<K, V> fVar) {
            fVar = null;
            while (fVar != null) {
                fVar.f23329a = fVar;
                fVar = fVar.f23330b;
            }
            this.f23320a = fVar;
        }

        /* renamed from: a */
        public C4166f<K, V> m13751a() {
            C4166f<K, V> fVar = this.f23320a;
            if (fVar == null) {
                return null;
            }
            C4166f<K, V> fVar2 = fVar.f23329a;
            fVar.f23329a = null;
            fVar2 = fVar.f23331c;
            while (fVar2 != null) {
                fVar2.f23329a = fVar2;
                fVar2 = fVar2.f23330b;
            }
            this.f23320a = fVar2;
            return fVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$a */
    /* loaded from: classes.dex */
    public static final class C4159a<K, V> {

        /* renamed from: a */
        private C4166f<K, V> f23316a;

        /* renamed from: b */
        private int f23317b;

        /* renamed from: c */
        private int f23318c;

        /* renamed from: d */
        private int f23319d;

        C4159a() {
        }

        /* renamed from: a */
        void m13753a(int i) {
            this.f23317b = ((Integer.highestOneBit(i) * 2) - 1) - i;
            this.f23319d = 0;
            this.f23318c = 0;
            this.f23316a = null;
        }

        /* renamed from: a */
        void m13752a(C4166f<K, V> fVar) {
            fVar.f23331c = null;
            fVar.f23329a = null;
            fVar.f23330b = null;
            fVar.f23337i = 1;
            int i = this.f23317b;
            if (i > 0) {
                int i2 = this.f23319d;
                if ((i2 & 1) == 0) {
                    this.f23319d = i2 + 1;
                    this.f23317b = i - 1;
                    this.f23318c++;
                }
            }
            fVar.f23329a = this.f23316a;
            this.f23316a = fVar;
            this.f23319d++;
            int i3 = this.f23317b;
            if (i3 > 0) {
                int i4 = this.f23319d;
                if ((i4 & 1) == 0) {
                    this.f23319d = i4 + 1;
                    this.f23317b = i3 - 1;
                    this.f23318c++;
                }
            }
            int i5 = 4;
            while (true) {
                int i6 = i5 - 1;
                if ((this.f23319d & i6) == i6) {
                    int i7 = this.f23318c;
                    if (i7 == 0) {
                        C4166f<K, V> fVar2 = this.f23316a;
                        C4166f<K, V> fVar3 = fVar2.f23329a;
                        C4166f<K, V> fVar4 = fVar3.f23329a;
                        fVar3.f23329a = fVar4.f23329a;
                        this.f23316a = fVar3;
                        fVar3.f23330b = fVar4;
                        fVar3.f23331c = fVar2;
                        fVar3.f23337i = fVar2.f23337i + 1;
                        fVar4.f23329a = fVar3;
                        fVar2.f23329a = fVar3;
                    } else if (i7 == 1) {
                        C4166f<K, V> fVar5 = this.f23316a;
                        C4166f<K, V> fVar6 = fVar5.f23329a;
                        this.f23316a = fVar6;
                        fVar6.f23331c = fVar5;
                        fVar6.f23337i = fVar5.f23337i + 1;
                        fVar5.f23329a = fVar6;
                        this.f23318c = 0;
                    } else if (i7 == 2) {
                        this.f23318c = 0;
                    }
                    i5 *= 2;
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        C4166f<K, V> m13754a() {
            C4166f<K, V> fVar = this.f23316a;
            if (fVar.f23329a == null) {
                return fVar;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$e */
    /* loaded from: classes.dex */
    public abstract class AbstractC4165e<T> implements Iterator<T> {

        /* renamed from: b */
        C4166f<K, V> f23325b;

        /* renamed from: c */
        C4166f<K, V> f23326c = null;

        /* renamed from: d */
        int f23327d;

        AbstractC4165e() {
            this.f23325b = LinkedHashTreeMap.this.header.f23332d;
            this.f23327d = LinkedHashTreeMap.this.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f23325b != LinkedHashTreeMap.this.header;
        }

        /* renamed from: b */
        final C4166f<K, V> m13748b() {
            C4166f<K, V> fVar = this.f23325b;
            if (fVar == LinkedHashTreeMap.this.header) {
                throw new NoSuchElementException();
            } else if (LinkedHashTreeMap.this.modCount == this.f23327d) {
                this.f23325b = fVar.f23332d;
                this.f23326c = fVar;
                return fVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            C4166f<K, V> fVar = this.f23326c;
            if (fVar != null) {
                LinkedHashTreeMap.this.m13764a((C4166f) fVar, true);
                this.f23326c = null;
                this.f23327d = LinkedHashTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$c */
    /* loaded from: classes.dex */
    final class C4161c extends AbstractSet<Map.Entry<K, V>> {
        C4161c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedHashTreeMap<K, V>.AbstractC4165e<Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedHashTreeMap.c.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                /* renamed from: a */
                public Map.Entry<K, V> next() {
                    return m13748b();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.m13760a((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C4166f<K, V> a;
            if (!(obj instanceof Map.Entry) || (a = LinkedHashTreeMap.this.m13760a((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.m13764a((C4166f) a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }
    }

    /* renamed from: com.google.gson.internal.LinkedHashTreeMap$d */
    /* loaded from: classes.dex */
    final class C4163d extends AbstractSet<K> {
        C4163d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new LinkedHashTreeMap<K, V>.AbstractC4165e<K>() { // from class: com.google.gson.internal.LinkedHashTreeMap.d.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return m13748b().f23334f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.m13756b(obj) != null;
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
