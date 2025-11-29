package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements BiMap<K, V>, Serializable {

    /* renamed from: a */
    public transient K[] f24966a;

    /* renamed from: b */
    public transient V[] f24967b;

    /* renamed from: c */
    public transient int f24968c;

    /* renamed from: d */
    public transient int f24969d;

    /* renamed from: e */
    public transient int[] f24970e;

    /* renamed from: f */
    public transient int[] f24971f;

    /* renamed from: g */
    public transient int[] f24972g;

    /* renamed from: h */
    public transient int[] f24973h;

    /* renamed from: i */
    public transient int f24974i;

    /* renamed from: j */
    public transient int f24975j;

    /* renamed from: k */
    public transient int[] f24976k;

    /* renamed from: l */
    public transient int[] f24977l;

    /* renamed from: m */
    public transient Set<K> f24978m;

    /* renamed from: n */
    public transient Set<V> f24979n;

    /* renamed from: o */
    public transient Set<Map.Entry<K, V>> f24980o;

    /* renamed from: p */
    public transient BiMap<V, K> f24981p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class EntryForKey extends AbstractMapEntry<K, V> {

        /* renamed from: a */
        public final K f24982a;

        /* renamed from: b */
        public int f24983b;

        public EntryForKey(int i) {
            this.f24982a = HashBiMap.this.f24966a[i];
            this.f24983b = i;
        }

        /* renamed from: b */
        public void m18440b() {
            int i = this.f24983b;
            if (i != -1) {
                HashBiMap hashBiMap = HashBiMap.this;
                if (i <= hashBiMap.f24968c && Objects.m19052a(hashBiMap.f24966a[i], this.f24982a)) {
                    return;
                }
            }
            this.f24983b = HashBiMap.this.m18463a(this.f24982a);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public K getKey() {
            return this.f24982a;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V getValue() {
            m18440b();
            int i = this.f24983b;
            if (i == -1) {
                return null;
            }
            return HashBiMap.this.f24967b[i];
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V setValue(V v) {
            m18440b();
            int i = this.f24983b;
            if (i == -1) {
                return (V) HashBiMap.this.put(this.f24982a, v);
            }
            V v2 = HashBiMap.this.f24967b[i];
            if (Objects.m19052a(v2, v)) {
                return v;
            }
            HashBiMap.this.m18456b(this.f24983b, (int) v, false);
            return v2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class EntryForValue<K, V> extends AbstractMapEntry<V, K> {

        /* renamed from: a */
        public final HashBiMap<K, V> f24984a;

        /* renamed from: b */
        public final V f24985b;

        /* renamed from: c */
        public int f24986c;

        public EntryForValue(HashBiMap<K, V> hashBiMap, int i) {
            this.f24984a = hashBiMap;
            this.f24985b = hashBiMap.f24967b[i];
            this.f24986c = i;
        }

        /* renamed from: b */
        public final void m18439b() {
            int i = this.f24986c;
            if (i != -1) {
                HashBiMap<K, V> hashBiMap = this.f24984a;
                if (i <= hashBiMap.f24968c && Objects.m19052a(this.f24985b, hashBiMap.f24967b[i])) {
                    return;
                }
            }
            this.f24986c = this.f24984a.m18453b(this.f24985b);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V getKey() {
            return this.f24985b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public K getValue() {
            m18439b();
            int i = this.f24986c;
            if (i == -1) {
                return null;
            }
            return this.f24984a.f24966a[i];
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public K setValue(K k) {
            m18439b();
            int i = this.f24986c;
            if (i == -1) {
                return this.f24984a.m18451b((HashBiMap<K, V>) this.f24985b, (V) k, false);
            }
            K k2 = this.f24984a.f24966a[i];
            if (Objects.m19052a(k2, k)) {
                return k;
            }
            this.f24984a.m18466a(this.f24986c, (int) k, false);
            return k2;
        }
    }

    /* loaded from: classes2.dex */
    final class EntrySet extends View<K, V, Map.Entry<K, V>> {
        public EntrySet() {
            super(HashBiMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int a = HashBiMap.this.m18463a(key);
            return a != -1 && Objects.m19052a(value, HashBiMap.this.f24967b[a]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int a = Hashing.m18431a(key);
            int a2 = HashBiMap.this.m18462a(key, a);
            if (a2 == -1 || !Objects.m19052a(value, HashBiMap.this.f24967b[a2])) {
                return false;
            }
            HashBiMap.this.m18443f(a2, a);
            return true;
        }

        @Override // com.google.common.collect.HashBiMap.View
        /* renamed from: d */
        public Map.Entry<K, V> mo18438d(int i) {
            return new EntryForKey(i);
        }
    }

    /* loaded from: classes2.dex */
    static class Inverse<K, V> extends AbstractMap<V, K> implements BiMap<V, K>, Serializable {

        /* renamed from: a */
        public final HashBiMap<K, V> f24987a;

        /* renamed from: b */
        public transient Set<Map.Entry<V, K>> f24988b;

        public Inverse(HashBiMap<K, V> hashBiMap) {
            this.f24987a = hashBiMap;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f24987a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f24987a.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object obj) {
            return this.f24987a.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> set = this.f24988b;
            if (set != null) {
                return set;
            }
            InverseEntrySet inverseEntrySet = new InverseEntrySet(this.f24987a);
            this.f24988b = inverseEntrySet;
            return inverseEntrySet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K get(Object obj) {
            return this.f24987a.m18448c(obj);
        }

        @Override // com.google.common.collect.BiMap
        /* renamed from: h */
        public BiMap<K, V> mo17668h() {
            return this.f24987a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.f24987a.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K put(V v, K k) {
            return this.f24987a.m18451b((HashBiMap<K, V>) v, (V) k, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K remove(Object obj) {
            return this.f24987a.m18445d(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f24987a.f24968c;
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
        public Set<K> values() {
            return this.f24987a.keySet();
        }
    }

    /* loaded from: classes2.dex */
    static class InverseEntrySet<K, V> extends View<K, V, Map.Entry<V, K>> {
        public InverseEntrySet(HashBiMap<K, V> hashBiMap) {
            super(hashBiMap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int b = this.f24989a.m18453b(key);
            return b != -1 && Objects.m19052a(this.f24989a.f24966a[b], value);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int a = Hashing.m18431a(key);
            int b = this.f24989a.m18452b(key, a);
            if (b == -1 || !Objects.m19052a(this.f24989a.f24966a[b], value)) {
                return false;
            }
            this.f24989a.m18442g(b, a);
            return true;
        }

        @Override // com.google.common.collect.HashBiMap.View
        /* renamed from: d */
        public Map.Entry<V, K> mo18438d(int i) {
            return new EntryForValue(this.f24989a, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class KeySet extends View<K, V, K> {
        public KeySet() {
            super(HashBiMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsKey(obj);
        }

        @Override // com.google.common.collect.HashBiMap.View
        /* renamed from: d */
        public K mo18438d(int i) {
            return HashBiMap.this.f24966a[i];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int a = Hashing.m18431a(obj);
            int a2 = HashBiMap.this.m18462a(obj, a);
            if (a2 == -1) {
                return false;
            }
            HashBiMap.this.m18443f(a2, a);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class ValueSet extends View<K, V, V> {
        public ValueSet() {
            super(HashBiMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsValue(obj);
        }

        @Override // com.google.common.collect.HashBiMap.View
        /* renamed from: d */
        public V mo18438d(int i) {
            return HashBiMap.this.f24967b[i];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int a = Hashing.m18431a(obj);
            int b = HashBiMap.this.m18452b(obj, a);
            if (b == -1) {
                return false;
            }
            HashBiMap.this.m18442g(b, a);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class View<K, V, T> extends AbstractSet<T> {

        /* renamed from: a */
        public final HashBiMap<K, V> f24989a;

        public View(HashBiMap<K, V> hashBiMap) {
            this.f24989a = hashBiMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f24989a.clear();
        }

        /* renamed from: d */
        public abstract T mo18438d(int i);

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<T> iterator() {
            return new Iterator<T>() { // from class: com.google.common.collect.HashBiMap.View.1

                /* renamed from: a */
                public int f24990a;

                /* renamed from: b */
                public int f24991b = -1;

                /* renamed from: c */
                public int f24992c;

                /* renamed from: d */
                public int f24993d;

                {
                    this.f24990a = View.this.f24989a.f24974i;
                    HashBiMap<K, V> hashBiMap = View.this.f24989a;
                    this.f24992c = hashBiMap.f24969d;
                    this.f24993d = hashBiMap.f24968c;
                }

                /* renamed from: a */
                public final void m18437a() {
                    if (View.this.f24989a.f24969d != this.f24992c) {
                        throw new ConcurrentModificationException();
                    }
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    m18437a();
                    return this.f24990a != -2 && this.f24993d > 0;
                }

                @Override // java.util.Iterator
                public T next() {
                    if (hasNext()) {
                        T t = (T) View.this.mo18438d(this.f24990a);
                        this.f24991b = this.f24990a;
                        this.f24990a = View.this.f24989a.f24977l[this.f24990a];
                        this.f24993d--;
                        return t;
                    }
                    throw new NoSuchElementException();
                }

                @Override // java.util.Iterator
                public void remove() {
                    m18437a();
                    CollectPreconditions.m18681a(this.f24991b != -1);
                    View.this.f24989a.m18447d(this.f24991b);
                    if (this.f24990a == View.this.f24989a.f24968c) {
                        this.f24990a = this.f24991b;
                    }
                    this.f24991b = -1;
                    this.f24992c = View.this.f24989a.f24969d;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f24989a.f24968c;
        }
    }

    /* renamed from: c */
    public final void m18450c(int i) {
        int[] iArr = this.f24972g;
        if (iArr.length < i) {
            int a = ImmutableCollection.Builder.m18428a(iArr.length, i);
            this.f24966a = (K[]) Arrays.copyOf(this.f24966a, a);
            this.f24967b = (V[]) Arrays.copyOf(this.f24967b, a);
            this.f24972g = m18459a(this.f24972g, a);
            this.f24973h = m18459a(this.f24973h, a);
            this.f24976k = m18459a(this.f24976k, a);
            this.f24977l = m18459a(this.f24977l, a);
        }
        if (this.f24970e.length < i) {
            int a2 = Hashing.m18433a(i, 1.0d);
            this.f24970e = m18458b(a2);
            this.f24971f = m18458b(a2);
            for (int i2 = 0; i2 < this.f24968c; i2++) {
                int a3 = m18469a(Hashing.m18431a(this.f24966a[i2]));
                int[] iArr2 = this.f24972g;
                int[] iArr3 = this.f24970e;
                iArr2[i2] = iArr3[a3];
                iArr3[a3] = i2;
                int a4 = m18469a(Hashing.m18431a(this.f24967b[i2]));
                int[] iArr4 = this.f24973h;
                int[] iArr5 = this.f24971f;
                iArr4[i2] = iArr5[a4];
                iArr5[a4] = i2;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f24966a, 0, this.f24968c, (Object) null);
        Arrays.fill(this.f24967b, 0, this.f24968c, (Object) null);
        Arrays.fill(this.f24970e, -1);
        Arrays.fill(this.f24971f, -1);
        Arrays.fill(this.f24972g, 0, this.f24968c, -1);
        Arrays.fill(this.f24973h, 0, this.f24968c, -1);
        Arrays.fill(this.f24976k, 0, this.f24968c, -1);
        Arrays.fill(this.f24977l, 0, this.f24968c, -1);
        this.f24968c = 0;
        this.f24974i = -2;
        this.f24975j = -2;
        this.f24969d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m18463a(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        return m18453b(obj) != -1;
    }

    /* renamed from: d */
    public final void m18446d(int i, int i2) {
        Preconditions.m19032a(i != -1);
        int a = m18469a(i2);
        int[] iArr = this.f24973h;
        int[] iArr2 = this.f24971f;
        iArr[i] = iArr2[a];
        iArr2[a] = i;
    }

    /* renamed from: e */
    public final void m18444e(int i, int i2) {
        int i3;
        int i4;
        if (i != i2) {
            int i5 = this.f24976k[i];
            int i6 = this.f24977l[i];
            m18441h(i5, i2);
            m18441h(i2, i6);
            K[] kArr = this.f24966a;
            K k = kArr[i];
            V[] vArr = this.f24967b;
            V v = vArr[i];
            kArr[i2] = k;
            vArr[i2] = v;
            int a = m18469a(Hashing.m18431a(k));
            int[] iArr = this.f24970e;
            if (iArr[a] == i) {
                iArr[a] = i2;
            } else {
                int i7 = iArr[a];
                int i8 = this.f24972g[i7];
                while (true) {
                    i7 = i8;
                    i4 = i7;
                    if (i7 == i) {
                        break;
                    }
                    i8 = this.f24972g[i7];
                }
                this.f24972g[i4] = i2;
            }
            int[] iArr2 = this.f24972g;
            iArr2[i2] = iArr2[i];
            iArr2[i] = -1;
            int a2 = m18469a(Hashing.m18431a(v));
            int[] iArr3 = this.f24971f;
            if (iArr3[a2] == i) {
                iArr3[a2] = i2;
            } else {
                int i9 = iArr3[a2];
                int i10 = this.f24973h[i9];
                while (true) {
                    i9 = i10;
                    i3 = i9;
                    if (i9 == i) {
                        break;
                    }
                    i10 = this.f24973h[i9];
                }
                this.f24973h[i3] = i2;
            }
            int[] iArr4 = this.f24973h;
            iArr4[i2] = iArr4[i];
            iArr4[i] = -1;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f24980o;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.f24980o = entrySet;
        return entrySet;
    }

    /* renamed from: f */
    public void m18443f(int i, int i2) {
        m18467a(i, i2, Hashing.m18431a(this.f24967b[i]));
    }

    /* renamed from: g */
    public void m18442g(int i, int i2) {
        m18467a(i, Hashing.m18431a(this.f24966a[i]), i2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int a = m18463a(obj);
        if (a == -1) {
            return null;
        }
        return this.f24967b[a];
    }

    /* renamed from: h */
    public final void m18441h(int i, int i2) {
        if (i == -2) {
            this.f24974i = i2;
        } else {
            this.f24977l[i] = i2;
        }
        if (i2 == -2) {
            this.f24975j = i;
        } else {
            this.f24976k[i2] = i;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f24978m;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.f24978m = keySet;
        return keySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        return m18460a((HashBiMap<K, V>) k, (K) v, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        int a = Hashing.m18431a(obj);
        int a2 = m18462a(obj, a);
        if (a2 == -1) {
            return null;
        }
        V v = this.f24967b[a2];
        m18443f(a2, a);
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f24968c;
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
    public Set<V> values() {
        Set<V> set = this.f24979n;
        if (set != null) {
            return set;
        }
        ValueSet valueSet = new ValueSet();
        this.f24979n = valueSet;
        return valueSet;
    }

    /* renamed from: a */
    public static int[] m18459a(int[] iArr, int i) {
        int length = iArr.length;
        int[] copyOf = Arrays.copyOf(iArr, i);
        Arrays.fill(copyOf, length, i, -1);
        return copyOf;
    }

    /* renamed from: b */
    public static int[] m18458b(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* renamed from: b */
    public int m18453b(Object obj) {
        return m18452b(obj, Hashing.m18431a(obj));
    }

    /* renamed from: d */
    public K m18445d(Object obj) {
        int a = Hashing.m18431a(obj);
        int b = m18452b(obj, a);
        if (b == -1) {
            return null;
        }
        K k = this.f24966a[b];
        m18442g(b, a);
        return k;
    }

    @Override // com.google.common.collect.BiMap
    /* renamed from: h */
    public BiMap<V, K> mo17668h() {
        BiMap<V, K> biMap = this.f24981p;
        if (biMap != null) {
            return biMap;
        }
        Inverse inverse = new Inverse(this);
        this.f24981p = inverse;
        return inverse;
    }

    /* renamed from: a */
    public final int m18469a(int i) {
        return i & (this.f24970e.length - 1);
    }

    /* renamed from: b */
    public int m18452b(Object obj, int i) {
        return m18461a(obj, i, this.f24971f, this.f24973h, this.f24967b);
    }

    /* renamed from: a */
    public int m18463a(Object obj) {
        return m18462a(obj, Hashing.m18431a(obj));
    }

    /* renamed from: b */
    public K m18451b(V v, K k, boolean z) {
        int a = Hashing.m18431a(v);
        int b = m18452b(v, a);
        if (b != -1) {
            K k2 = this.f24966a[b];
            if (Objects.m19052a(k2, k)) {
                return k;
            }
            m18466a(b, (int) k, z);
            return k2;
        }
        int i = this.f24975j;
        int a2 = Hashing.m18431a(k);
        int a3 = m18462a(k, a2);
        if (!z) {
            Preconditions.m19026a(a3 == -1, "Key already present: %s", k);
        } else if (a3 != -1) {
            i = this.f24976k[a3];
            m18443f(a3, a2);
        }
        m18450c(this.f24968c + 1);
        K[] kArr = this.f24966a;
        int i2 = this.f24968c;
        kArr[i2] = k;
        this.f24967b[i2] = v;
        m18449c(i2, a2);
        m18446d(this.f24968c, a);
        int i3 = i == -2 ? this.f24974i : this.f24977l[i];
        m18441h(i, this.f24968c);
        m18441h(this.f24968c, i3);
        this.f24968c++;
        this.f24969d++;
        return null;
    }

    /* renamed from: a */
    public int m18462a(Object obj, int i) {
        return m18461a(obj, i, this.f24970e, this.f24972g, this.f24966a);
    }

    /* renamed from: a */
    public int m18461a(Object obj, int i, int[] iArr, int[] iArr2, Object[] objArr) {
        int i2 = iArr[m18469a(i)];
        while (i2 != -1) {
            if (Objects.m19052a(objArr[i2], obj)) {
                return i2;
            }
            i2 = iArr2[i2];
        }
        return -1;
    }

    /* renamed from: d */
    public void m18447d(int i) {
        m18443f(i, Hashing.m18431a(this.f24966a[i]));
    }

    /* renamed from: a */
    public V m18460a(K k, V v, boolean z) {
        int a = Hashing.m18431a(k);
        int a2 = m18462a(k, a);
        if (a2 != -1) {
            V v2 = this.f24967b[a2];
            if (Objects.m19052a(v2, v)) {
                return v;
            }
            m18456b(a2, (int) v, z);
            return v2;
        }
        int a3 = Hashing.m18431a(v);
        int b = m18452b(v, a3);
        if (!z) {
            Preconditions.m19026a(b == -1, "Value already present: %s", v);
        } else if (b != -1) {
            m18442g(b, a3);
        }
        m18450c(this.f24968c + 1);
        K[] kArr = this.f24966a;
        int i = this.f24968c;
        kArr[i] = k;
        this.f24967b[i] = v;
        m18449c(i, a);
        m18446d(this.f24968c, a3);
        m18441h(this.f24975j, this.f24968c);
        m18441h(this.f24968c, -2);
        this.f24968c++;
        this.f24969d++;
        return null;
    }

    /* renamed from: c */
    public K m18448c(Object obj) {
        int b = m18453b(obj);
        if (b == -1) {
            return null;
        }
        return this.f24966a[b];
    }

    /* renamed from: c */
    public final void m18449c(int i, int i2) {
        Preconditions.m19032a(i != -1);
        int a = m18469a(i2);
        int[] iArr = this.f24972g;
        int[] iArr2 = this.f24970e;
        iArr[i] = iArr2[a];
        iArr2[a] = i;
    }

    /* renamed from: b */
    public final void m18457b(int i, int i2) {
        Preconditions.m19032a(i != -1);
        int a = m18469a(i2);
        int[] iArr = this.f24971f;
        if (iArr[a] == i) {
            int[] iArr2 = this.f24973h;
            iArr[a] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i3 = iArr[a];
        int i4 = this.f24973h[i3];
        while (true) {
            i3 = i4;
            int i5 = i3;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.f24967b[i]);
            } else if (i3 == i) {
                int[] iArr3 = this.f24973h;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            } else {
                i4 = this.f24973h[i3];
            }
        }
    }

    /* renamed from: a */
    public final void m18468a(int i, int i2) {
        Preconditions.m19032a(i != -1);
        int a = m18469a(i2);
        int[] iArr = this.f24970e;
        if (iArr[a] == i) {
            int[] iArr2 = this.f24972g;
            iArr[a] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i3 = iArr[a];
        int i4 = this.f24972g[i3];
        while (true) {
            i3 = i4;
            int i5 = i3;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.f24966a[i]);
            } else if (i3 == i) {
                int[] iArr3 = this.f24972g;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            } else {
                i4 = this.f24972g[i3];
            }
        }
    }

    /* renamed from: b */
    public final void m18456b(int i, V v, boolean z) {
        Preconditions.m19032a(i != -1);
        int a = Hashing.m18431a(v);
        int b = m18452b(v, a);
        if (b != -1) {
            if (z) {
                m18442g(b, a);
                if (i == this.f24968c) {
                    i = b;
                }
            } else {
                throw new IllegalArgumentException("Value already present in map: " + v);
            }
        }
        m18457b(i, Hashing.m18431a(this.f24967b[i]));
        this.f24967b[i] = v;
        m18446d(i, a);
    }

    /* renamed from: a */
    public final void m18466a(int i, K k, boolean z) {
        int i2;
        int i3;
        Preconditions.m19032a(i != -1);
        int a = Hashing.m18431a(k);
        int a2 = m18462a(k, a);
        int i4 = this.f24975j;
        if (a2 == -1) {
            i2 = i4;
            i3 = -2;
        } else if (z) {
            i2 = this.f24976k[a2];
            i3 = this.f24977l[a2];
            m18443f(a2, a);
            if (i == this.f24968c) {
                i = a2;
            }
        } else {
            throw new IllegalArgumentException("Key already present in map: " + k);
        }
        if (i2 == i) {
            i2 = this.f24976k[i];
        } else if (i2 == this.f24968c) {
            i2 = a2;
        }
        if (i3 == i) {
            a2 = this.f24977l[i];
        } else if (i3 != this.f24968c) {
            a2 = i3;
        }
        m18441h(this.f24976k[i], this.f24977l[i]);
        m18468a(i, Hashing.m18431a(this.f24966a[i]));
        this.f24966a[i] = k;
        m18449c(i, Hashing.m18431a(k));
        m18441h(i2, i);
        m18441h(i, a2);
    }

    /* renamed from: a */
    public final void m18467a(int i, int i2, int i3) {
        Preconditions.m19032a(i != -1);
        m18468a(i, i2);
        m18457b(i, i3);
        m18441h(this.f24976k[i], this.f24977l[i]);
        m18444e(this.f24968c - 1, i);
        K[] kArr = this.f24966a;
        int i4 = this.f24968c;
        kArr[i4 - 1] = null;
        this.f24967b[i4 - 1] = null;
        this.f24968c = i4 - 1;
        this.f24969d++;
    }
}
