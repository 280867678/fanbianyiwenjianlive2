package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

@GwtIncompatible
/* loaded from: classes2.dex */
public class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a */
    public transient int[] f24851a;
    @VisibleForTesting

    /* renamed from: b */
    public transient long[] f24852b;
    @VisibleForTesting

    /* renamed from: c */
    public transient Object[] f24853c;
    @VisibleForTesting

    /* renamed from: d */
    public transient Object[] f24854d;

    /* renamed from: e */
    public transient float f24855e;

    /* renamed from: f */
    public transient int f24856f;

    /* renamed from: g */
    public transient int f24857g;

    /* renamed from: h */
    public transient int f24858h;

    /* renamed from: i */
    public transient Set<K> f24859i;

    /* renamed from: j */
    public transient Set<Map.Entry<K, V>> f24860j;

    /* renamed from: k */
    public transient Collection<V> f24861k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class EntrySetView extends AbstractSet<Map.Entry<K, V>> {
        public EntrySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int a = CompactHashMap.this.m18657a(entry.getKey());
            return a != -1 && Objects.m19052a(CompactHashMap.this.f24854d[a], entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return CompactHashMap.this.m18648f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int a = CompactHashMap.this.m18657a(entry.getKey());
            if (a == -1 || !Objects.m19052a(CompactHashMap.this.f24854d[a], entry.getValue())) {
                return false;
            }
            CompactHashMap.this.m18646g(a);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.f24858h;
        }
    }

    /* loaded from: classes2.dex */
    private abstract class Itr<T> implements Iterator<T> {

        /* renamed from: a */
        public int f24862a;

        /* renamed from: b */
        public int f24863b;

        /* renamed from: c */
        public int f24864c;

        public Itr() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            this.f24862a = compactHashMap.f24856f;
            this.f24863b = compactHashMap.mo18612g();
            this.f24864c = -1;
        }

        /* renamed from: a */
        public abstract T mo18639a(int i);

        /* renamed from: a */
        public final void m18640a() {
            if (CompactHashMap.this.f24856f != this.f24862a) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f24863b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            m18640a();
            if (hasNext()) {
                int i = this.f24863b;
                this.f24864c = i;
                T a = mo18639a(i);
                this.f24863b = CompactHashMap.this.mo18616c(this.f24863b);
                return a;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            m18640a();
            CollectPreconditions.m18681a(this.f24864c >= 0);
            this.f24862a++;
            CompactHashMap.this.m18646g(this.f24864c);
            this.f24863b = CompactHashMap.this.mo18620a(this.f24863b, this.f24864c);
            this.f24864c = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class KeySetView extends AbstractSet<K> {
        public KeySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return CompactHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return CompactHashMap.this.m18643j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int a = CompactHashMap.this.m18657a(obj);
            if (a == -1) {
                return false;
            }
            CompactHashMap.this.m18646g(a);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.f24858h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class MapEntry extends AbstractMapEntry<K, V> {

        /* renamed from: a */
        public final K f24865a;

        /* renamed from: b */
        public int f24866b;

        public MapEntry(int i) {
            this.f24865a = (K) CompactHashMap.this.f24853c[i];
            this.f24866b = i;
        }

        /* renamed from: b */
        public final void m18638b() {
            int i = this.f24866b;
            if (i == -1 || i >= CompactHashMap.this.size() || !Objects.m19052a(this.f24865a, CompactHashMap.this.f24853c[this.f24866b])) {
                this.f24866b = CompactHashMap.this.m18657a(this.f24865a);
            }
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public K getKey() {
            return this.f24865a;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V getValue() {
            m18638b();
            int i = this.f24866b;
            if (i == -1) {
                return null;
            }
            return (V) CompactHashMap.this.f24854d[i];
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V setValue(V v) {
            m18638b();
            int i = this.f24866b;
            if (i == -1) {
                CompactHashMap.this.put(this.f24865a, v);
                return null;
            }
            Object[] objArr = CompactHashMap.this.f24854d;
            V v2 = (V) objArr[i];
            objArr[i] = v;
            return v2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class ValuesView extends AbstractCollection<V> {
        public ValuesView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return CompactHashMap.this.m18641l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return CompactHashMap.this.f24858h;
        }
    }

    public CompactHashMap() {
        mo18621a(3, 1.0f);
    }

    /* renamed from: a */
    public static int m18662a(long j) {
        return (int) (j >>> 32);
    }

    /* renamed from: a */
    public static long m18661a(long j, int i) {
        return (j & (-4294967296L)) | (i & 4294967295L);
    }

    /* renamed from: b */
    public static int m18653b(long j) {
        return (int) j;
    }

    /* renamed from: b */
    public static <K, V> CompactHashMap<K, V> m18655b() {
        return new CompactHashMap<>();
    }

    /* renamed from: e */
    public static long[] m18649e(int i) {
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* renamed from: f */
    public static int[] m18647f(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* renamed from: a */
    public int mo18620a(int i, int i2) {
        return i - 1;
    }

    /* renamed from: a */
    public void mo18622a(int i) {
    }

    /* renamed from: c */
    public int mo18616c(int i) {
        int i2 = i + 1;
        if (i2 < this.f24858h) {
            return i2;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f24856f++;
        Arrays.fill(this.f24853c, 0, this.f24858h, (Object) null);
        Arrays.fill(this.f24854d, 0, this.f24858h, (Object) null);
        Arrays.fill(this.f24851a, -1);
        Arrays.fill(this.f24852b, -1L);
        this.f24858h = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m18657a(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        for (int i = 0; i < this.f24858h; i++) {
            if (Objects.m19052a(obj, this.f24854d[i])) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public void mo18614d(int i) {
        int size = size() - 1;
        if (i < size) {
            Object[] objArr = this.f24853c;
            objArr[i] = objArr[size];
            Object[] objArr2 = this.f24854d;
            objArr2[i] = objArr2[size];
            objArr[size] = null;
            objArr2[size] = null;
            long[] jArr = this.f24852b;
            long j = jArr[size];
            jArr[i] = j;
            jArr[size] = -1;
            int a = m18662a(j) & m18645i();
            int[] iArr = this.f24851a;
            int i2 = iArr[a];
            if (i2 == size) {
                iArr[a] = i;
                return;
            }
            while (true) {
                long j2 = this.f24852b[i2];
                int b = m18653b(j2);
                if (b == size) {
                    this.f24852b[i2] = m18661a(j2, i);
                    return;
                }
                i2 = b;
            }
        } else {
            this.f24853c[i] = null;
            this.f24854d[i] = null;
            this.f24852b[i] = -1;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f24860j;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> c = m18652c();
        this.f24860j = c;
        return c;
    }

    /* renamed from: g */
    public final V m18646g(int i) {
        return m18656a(this.f24853c[i], m18662a(this.f24852b[i]));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int a = m18657a(obj);
        mo18622a(a);
        if (a == -1) {
            return null;
        }
        return (V) this.f24854d[a];
    }

    /* renamed from: h */
    public void mo18611h(int i) {
        this.f24853c = Arrays.copyOf(this.f24853c, i);
        this.f24854d = Arrays.copyOf(this.f24854d, i);
        long[] jArr = this.f24852b;
        int length = jArr.length;
        long[] copyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(copyOf, length, i, -1L);
        }
        this.f24852b = copyOf;
    }

    /* renamed from: i */
    public final int m18645i() {
        return this.f24851a.length - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.f24858h == 0;
    }

    /* renamed from: j */
    public final void m18642j(int i) {
        if (this.f24851a.length >= 1073741824) {
            this.f24857g = Integer.MAX_VALUE;
            return;
        }
        int i2 = ((int) (i * this.f24855e)) + 1;
        int[] f = m18647f(i);
        long[] jArr = this.f24852b;
        int length = f.length - 1;
        for (int i3 = 0; i3 < this.f24858h; i3++) {
            int a = m18662a(jArr[i3]);
            int i4 = a & length;
            int i5 = f[i4];
            f[i4] = i3;
            jArr[i3] = (a << 32) | (i5 & 4294967295L);
        }
        this.f24857g = i2;
        this.f24851a = f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f24859i;
        if (set != null) {
            return set;
        }
        Set<K> d = m18651d();
        this.f24859i = d;
        return d;
    }

    /* renamed from: l */
    public Iterator<V> m18641l() {
        return new CompactHashMap<K, V>.Itr<V>() { // from class: com.google.common.collect.CompactHashMap.3
            @Override // com.google.common.collect.CompactHashMap.Itr
            /* renamed from: a */
            public V mo18639a(int i) {
                return (V) CompactHashMap.this.f24854d[i];
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        long[] jArr = this.f24852b;
        Object[] objArr = this.f24853c;
        Object[] objArr2 = this.f24854d;
        int a = Hashing.m18431a(k);
        int i = m18645i() & a;
        int i2 = this.f24858h;
        int[] iArr = this.f24851a;
        int i3 = iArr[i];
        if (i3 == -1) {
            iArr[i] = i2;
        } else {
            while (true) {
                long j = jArr[i3];
                if (m18662a(j) != a || !Objects.m19052a(k, objArr[i3])) {
                    int b = m18653b(j);
                    if (b == -1) {
                        jArr[i3] = m18661a(j, i2);
                        break;
                    }
                    i3 = b;
                } else {
                    V v2 = (V) objArr2[i3];
                    objArr2[i3] = v;
                    mo18622a(i3);
                    return v2;
                }
            }
        }
        if (i2 != Integer.MAX_VALUE) {
            int i4 = i2 + 1;
            m18644i(i4);
            mo18619a(i2, k, v, a);
            this.f24858h = i4;
            if (i2 >= this.f24857g) {
                m18642j(this.f24851a.length * 2);
            }
            this.f24856f++;
            return null;
        }
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        return m18656a(obj, Hashing.m18431a(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f24858h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f24861k;
        if (collection != null) {
            return collection;
        }
        Collection<V> e = m18650e();
        this.f24861k = e;
        return e;
    }

    /* renamed from: b */
    public static <K, V> CompactHashMap<K, V> m18654b(int i) {
        return new CompactHashMap<>(i);
    }

    /* renamed from: c */
    public Set<Map.Entry<K, V>> m18652c() {
        return new EntrySetView();
    }

    /* renamed from: g */
    public int mo18612g() {
        return isEmpty() ? -1 : 0;
    }

    /* renamed from: i */
    public final void m18644i(int i) {
        int length = this.f24852b.length;
        if (i > length) {
            int max = Math.max(1, length >>> 1) + length;
            if (max < 0) {
                max = Integer.MAX_VALUE;
            }
            if (max != length) {
                mo18611h(max);
            }
        }
    }

    public CompactHashMap(int i) {
        this(i, 1.0f);
    }

    /* renamed from: e */
    public Collection<V> m18650e() {
        return new ValuesView();
    }

    /* renamed from: f */
    public Iterator<Map.Entry<K, V>> m18648f() {
        return new CompactHashMap<K, V>.Itr<Map.Entry<K, V>>() { // from class: com.google.common.collect.CompactHashMap.2
            @Override // com.google.common.collect.CompactHashMap.Itr
            /* renamed from: a */
            public Map.Entry<K, V> mo18639a(int i) {
                return new MapEntry(i);
            }
        };
    }

    public CompactHashMap(int i, float f) {
        mo18621a(i, f);
    }

    /* renamed from: a */
    public void mo18621a(int i, float f) {
        boolean z = false;
        Preconditions.m19031a(i >= 0, "Initial capacity must be non-negative");
        if (f > 0.0f) {
            z = true;
        }
        Preconditions.m19031a(z, "Illegal load factor");
        int a = Hashing.m18433a(i, f);
        this.f24851a = m18647f(a);
        this.f24855e = f;
        this.f24853c = new Object[i];
        this.f24854d = new Object[i];
        this.f24852b = m18649e(i);
        this.f24857g = Math.max(1, (int) (a * f));
    }

    /* renamed from: a */
    public void mo18619a(int i, K k, V v, int i2) {
        this.f24852b[i] = (i2 << 32) | 4294967295L;
        this.f24853c[i] = k;
        this.f24854d[i] = v;
    }

    /* renamed from: a */
    public final int m18657a(Object obj) {
        int a = Hashing.m18431a(obj);
        int i = this.f24851a[m18645i() & a];
        while (i != -1) {
            long j = this.f24852b[i];
            if (m18662a(j) == a && Objects.m19052a(obj, this.f24853c[i])) {
                return i;
            }
            i = m18653b(j);
        }
        return -1;
    }

    /* renamed from: j */
    public Iterator<K> m18643j() {
        return new CompactHashMap<K, V>.Itr<K>() { // from class: com.google.common.collect.CompactHashMap.1
            @Override // com.google.common.collect.CompactHashMap.Itr
            /* renamed from: a */
            public K mo18639a(int i) {
                return (K) CompactHashMap.this.f24853c[i];
            }
        };
    }

    /* renamed from: d */
    public Set<K> m18651d() {
        return new KeySetView();
    }

    /* renamed from: a */
    public final V m18656a(Object obj, int i) {
        int i2 = m18645i() & i;
        int i3 = this.f24851a[i2];
        if (i3 == -1) {
            return null;
        }
        int i4 = -1;
        while (true) {
            if (m18662a(this.f24852b[i3]) != i || !Objects.m19052a(obj, this.f24853c[i3])) {
                int b = m18653b(this.f24852b[i3]);
                if (b == -1) {
                    return null;
                }
                i4 = i3;
                i3 = b;
            } else {
                V v = (V) this.f24854d[i3];
                if (i4 == -1) {
                    this.f24851a[i2] = m18653b(this.f24852b[i3]);
                } else {
                    long[] jArr = this.f24852b;
                    jArr[i4] = m18661a(jArr[i4], m18653b(jArr[i3]));
                }
                mo18614d(i3);
                this.f24858h--;
                this.f24856f++;
                return v;
            }
        }
    }
}
