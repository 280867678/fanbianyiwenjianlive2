package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* loaded from: classes2.dex */
public final class ImmutableSortedMap<K, V> extends ImmutableSortedMapFauxverideShim<K, V> implements NavigableMap<K, V> {

    /* renamed from: e */
    public static final Comparator<Comparable> f25081e = Ordering.m17845b();

    /* renamed from: f */
    public static final ImmutableSortedMap<Comparable, Object> f25082f = new ImmutableSortedMap<>(ImmutableSortedSet.m18325a(Ordering.m17845b()), ImmutableList.m18412o());

    /* renamed from: g */
    public final transient RegularImmutableSortedSet<K> f25083g;

    /* renamed from: h */
    public final transient ImmutableList<V> f25084h;

    /* renamed from: i */
    public transient ImmutableSortedMap<K, V> f25085i;

    /* loaded from: classes2.dex */
    private static class SerializedForm extends ImmutableMap.SerializedForm {
    }

    public ImmutableSortedMap(RegularImmutableSortedSet<K> regularImmutableSortedSet, ImmutableList<V> immutableList) {
        this(regularImmutableSortedSet, immutableList, null);
    }

    /* renamed from: j */
    public static <K, V> ImmutableSortedMap<K, V> m18341j() {
        return (ImmutableSortedMap<K, V>) f25082f;
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: c */
    public ImmutableSet<Map.Entry<K, V>> mo17783c() {
        return isEmpty() ? ImmutableSet.m18356q() : new ImmutableMapEntrySet<K, V>() { // from class: com.google.common.collect.ImmutableSortedMap.1EntrySet
            @Override // com.google.common.collect.ImmutableSet
            /* renamed from: o */
            public ImmutableList<Map.Entry<K, V>> mo17727o() {
                return new ImmutableList<Map.Entry<K, V>>() { // from class: com.google.common.collect.ImmutableSortedMap.1EntrySet.1
                    @Override // com.google.common.collect.ImmutableCollection
                    /* renamed from: m */
                    public boolean mo17728m() {
                        return true;
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                    public int size() {
                        return ImmutableSortedMap.this.size();
                    }

                    @Override // java.util.List
                    public Map.Entry<K, V> get(int i) {
                        return new AbstractMap.SimpleImmutableEntry(ImmutableSortedMap.this.f25083g.mo17766e().get(i), ImmutableSortedMap.this.f25084h.get(i));
                    }
                };
            }

            @Override // com.google.common.collect.ImmutableMapEntrySet
            /* renamed from: r */
            public ImmutableMap<K, V> mo18339r() {
                return ImmutableSortedMap.this;
            }

            @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
            public UnmodifiableIterator<Map.Entry<K, V>> iterator() {
                return mo17766e().iterator();
            }
        };
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> ceilingEntry(K k) {
        return tailMap((ImmutableSortedMap<K, V>) k, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K k) {
        return (K) Maps.m18038b(ceilingEntry(k));
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return keySet().comparator();
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: d */
    public ImmutableSet<K> mo17782d() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: e */
    public ImmutableCollection<V> mo17781e() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return entrySet().mo17766e().get(0);
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return keySet().first();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> floorEntry(K k) {
        return headMap((ImmutableSortedMap<K, V>) k, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public K floorKey(K k) {
        return (K) Maps.m18038b(floorEntry(k));
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: g */
    public boolean mo17780g() {
        return this.f25083g.mo17728m() || this.f25084h.mo17728m();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        int indexOf = this.f25083g.indexOf(obj);
        if (indexOf == -1) {
            return null;
        }
        return this.f25084h.get(indexOf);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> higherEntry(K k) {
        return tailMap((ImmutableSortedMap<K, V>) k, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public K higherKey(K k) {
        return (K) Maps.m18038b(higherEntry(k));
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return entrySet().mo17766e().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return keySet().last();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lowerEntry(K k) {
        return headMap((ImmutableSortedMap<K, V>) k, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K k) {
        return (K) Maps.m18038b(lowerEntry(k));
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry<K, V> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry<K, V> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public int size() {
        return this.f25084h.size();
    }

    public ImmutableSortedMap(RegularImmutableSortedSet<K> regularImmutableSortedSet, ImmutableList<V> immutableList, ImmutableSortedMap<K, V> immutableSortedMap) {
        this.f25083g = regularImmutableSortedSet;
        this.f25084h = immutableList;
        this.f25085i = immutableSortedMap;
    }

    /* renamed from: b */
    public static <K, V> ImmutableSortedMap<K, V> m18342b(Comparator<? super K> comparator, K k, V v) {
        ImmutableList b = ImmutableList.m18417b(k);
        Preconditions.m19035a(comparator);
        return new ImmutableSortedMap<>(new RegularImmutableSortedSet(b, comparator), ImmutableList.m18417b(v));
    }

    @Override // java.util.NavigableMap
    public ImmutableSortedSet<K> descendingKeySet() {
        return this.f25083g.descendingSet();
    }

    @Override // java.util.NavigableMap
    public ImmutableSortedMap<K, V> descendingMap() {
        ImmutableSortedMap<K, V> immutableSortedMap = this.f25085i;
        if (immutableSortedMap != null) {
            return immutableSortedMap;
        }
        if (isEmpty()) {
            return m18349a(Ordering.m17846a(comparator()).mo17753f());
        }
        return new ImmutableSortedMap<>((RegularImmutableSortedSet) this.f25083g.descendingSet(), this.f25084h.mo18408p(), this);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        return super.entrySet();
    }

    @Override // java.util.NavigableMap
    public ImmutableSortedSet<K> navigableKeySet() {
        return this.f25083g;
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map, com.google.common.collect.BiMap
    public ImmutableCollection<V> values() {
        return this.f25084h;
    }

    /* renamed from: a */
    public static <K, V> ImmutableSortedMap<K, V> m18349a(Comparator<? super K> comparator) {
        if (Ordering.m17845b().equals(comparator)) {
            return m18341j();
        }
        return new ImmutableSortedMap<>(ImmutableSortedSet.m18325a(comparator), ImmutableList.m18412o());
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public ImmutableSortedMap<K, V> headMap(K k) {
        return headMap((ImmutableSortedMap<K, V>) k, false);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableSortedSet<K> keySet() {
        return this.f25083g;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public ImmutableSortedMap<K, V> subMap(K k, K k2) {
        return subMap((boolean) k, true, (boolean) k2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public ImmutableSortedMap<K, V> tailMap(K k) {
        return tailMap((ImmutableSortedMap<K, V>) k, true);
    }

    @Override // java.util.NavigableMap
    public ImmutableSortedMap<K, V> headMap(K k, boolean z) {
        RegularImmutableSortedSet<K> regularImmutableSortedSet = this.f25083g;
        Preconditions.m19035a(k);
        return m18351a(0, regularImmutableSortedSet.m17768c((RegularImmutableSortedSet<K>) k, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    public ImmutableSortedMap<K, V> subMap(K k, boolean z, K k2, boolean z2) {
        Preconditions.m19035a(k);
        Preconditions.m19035a(k2);
        Preconditions.m19024a(comparator().compare(k, k2) <= 0, "expected fromKey <= toKey but %s > %s", k, k2);
        return headMap((ImmutableSortedMap<K, V>) k2, z2).tailMap((ImmutableSortedMap<K, V>) k, z);
    }

    @Override // java.util.NavigableMap
    public ImmutableSortedMap<K, V> tailMap(K k, boolean z) {
        RegularImmutableSortedSet<K> regularImmutableSortedSet = this.f25083g;
        Preconditions.m19035a(k);
        return m18351a(regularImmutableSortedSet.m17767d(k, z), size());
    }

    /* loaded from: classes2.dex */
    public static class Builder<K, V> extends ImmutableMap.Builder<K, V> {

        /* renamed from: e */
        public transient Object[] f25087e;

        /* renamed from: f */
        public transient Object[] f25088f;

        /* renamed from: g */
        public final Comparator<? super K> f25089g;

        /* renamed from: a */
        private void m18337a(int i) {
            Object[] objArr = this.f25087e;
            if (i > objArr.length) {
                int a = ImmutableCollection.Builder.m18428a(objArr.length, i);
                this.f25087e = Arrays.copyOf(this.f25087e, a);
                this.f25088f = Arrays.copyOf(this.f25088f, a);
            }
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* renamed from: a */
        public Builder<K, V> mo18335a(K k, V v) {
            m18337a(this.f25019c + 1);
            CollectPreconditions.m18682a(k, v);
            Object[] objArr = this.f25087e;
            int i = this.f25019c;
            objArr[i] = k;
            this.f25088f[i] = v;
            this.f25019c = i + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* renamed from: a */
        public Builder<K, V> mo18334a(Map.Entry<? extends K, ? extends V> entry) {
            super.mo18334a((Map.Entry) entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* renamed from: a */
        public Builder<K, V> mo18333a(Map<? extends K, ? extends V> map) {
            super.mo18333a((Map) map);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        @Beta
        /* renamed from: a */
        public Builder<K, V> mo18336a(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            super.mo18336a((Iterable) iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* renamed from: a */
        public ImmutableSortedMap<K, V> mo18338a() {
            int i;
            int i2 = this.f25019c;
            if (i2 == 0) {
                return ImmutableSortedMap.m18349a(this.f25089g);
            }
            if (i2 == 1) {
                return ImmutableSortedMap.m18342b(this.f25089g, this.f25087e[0], this.f25088f[0]);
            }
            Object[] copyOf = Arrays.copyOf(this.f25087e, i2);
            Arrays.sort(copyOf, this.f25089g);
            Object[] objArr = new Object[this.f25019c];
            for (int i3 = 0; i3 < this.f25019c; i3++) {
                if (i3 > 0) {
                    if (this.f25089g.compare(copyOf[i3 - 1], copyOf[i3]) == 0) {
                        throw new IllegalArgumentException("keys required to be distinct but compared as equal: " + copyOf[i] + " and " + copyOf[i3]);
                    }
                }
                objArr[Arrays.binarySearch(copyOf, this.f25087e[i3], this.f25089g)] = this.f25088f[i3];
            }
            return new ImmutableSortedMap<>(new RegularImmutableSortedSet(ImmutableList.m18418a(copyOf), this.f25089g), ImmutableList.m18418a(objArr));
        }
    }

    /* renamed from: a */
    public static <K, V> ImmutableSortedMap<K, V> m18345a(Map<? extends K, ? extends V> map) {
        return m18344a((Map) map, (Comparator) ((Ordering) f25081e));
    }

    /* renamed from: a */
    public static <K, V> ImmutableSortedMap<K, V> m18344a(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        boolean z = false;
        if (map instanceof SortedMap) {
            Comparator<? super K> comparator2 = ((SortedMap) map).comparator();
            if (comparator2 != null) {
                z = comparator.equals(comparator2);
            } else if (comparator == f25081e) {
                z = true;
            }
        }
        if (z && (map instanceof ImmutableSortedMap)) {
            ImmutableSortedMap<K, V> immutableSortedMap = (ImmutableSortedMap) map;
            if (!immutableSortedMap.mo17780g()) {
                return immutableSortedMap;
            }
        }
        return m18347a(comparator, z, map.entrySet());
    }

    /* renamed from: a */
    public static <K, V> ImmutableSortedMap<K, V> m18347a(Comparator<? super K> comparator, boolean z, Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        Map.Entry[] entryArr = (Map.Entry[]) Iterables.m18303a((Iterable) iterable, (Object[]) ImmutableMap.f25012a);
        return m18346a(comparator, z, entryArr, entryArr.length);
    }

    /* renamed from: a */
    public static <K, V> ImmutableSortedMap<K, V> m18346a(final Comparator<? super K> comparator, boolean z, Map.Entry<K, V>[] entryArr, int i) {
        if (i == 0) {
            return m18349a(comparator);
        }
        if (i == 1) {
            return m18342b(comparator, entryArr[0].getKey(), entryArr[0].getValue());
        }
        Object[] objArr = new Object[i];
        Object[] objArr2 = new Object[i];
        if (z) {
            for (int i2 = 0; i2 < i; i2++) {
                K key = entryArr[i2].getKey();
                V value = entryArr[i2].getValue();
                CollectPreconditions.m18682a(key, value);
                objArr[i2] = key;
                objArr2[i2] = value;
            }
        } else {
            Arrays.sort(entryArr, 0, i, new Comparator<Map.Entry<K, V>>() { // from class: com.google.common.collect.ImmutableSortedMap.1
                /* renamed from: a */
                public int compare(Map.Entry<K, V> entry, Map.Entry<K, V> entry2) {
                    return comparator.compare(entry.getKey(), entry2.getKey());
                }
            });
            K key2 = entryArr[0].getKey();
            objArr[0] = key2;
            objArr2[0] = entryArr[0].getValue();
            CollectPreconditions.m18682a(objArr[0], objArr2[0]);
            Object obj = key2;
            int i3 = 1;
            while (i3 < i) {
                Object key3 = entryArr[i3].getKey();
                V value2 = entryArr[i3].getValue();
                CollectPreconditions.m18682a(key3, value2);
                objArr[i3] = key3;
                objArr2[i3] = value2;
                ImmutableMap.m18399a(comparator.compare(obj, key3) != 0, "key", entryArr[i3 - 1], entryArr[i3]);
                i3++;
                obj = key3;
            }
        }
        return new ImmutableSortedMap<>(new RegularImmutableSortedSet(ImmutableList.m18418a(objArr), comparator), ImmutableList.m18418a(objArr2));
    }

    /* renamed from: a */
    public final ImmutableSortedMap<K, V> m18351a(int i, int i2) {
        if (i == 0 && i2 == size()) {
            return this;
        }
        if (i == i2) {
            return m18349a(comparator());
        }
        return new ImmutableSortedMap<>(this.f25083g.m17770c(i, i2), this.f25084h.subList(i, i2));
    }
}
