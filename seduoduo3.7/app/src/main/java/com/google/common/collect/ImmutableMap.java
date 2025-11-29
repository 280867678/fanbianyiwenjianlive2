package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.collect.ImmutableCollection;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* loaded from: classes2.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {

    /* renamed from: a */
    public static final Map.Entry<?, ?>[] f25012a = new Map.Entry[0];

    /* renamed from: b */
    public transient ImmutableSet<Map.Entry<K, V>> f25013b;

    /* renamed from: c */
    public transient ImmutableSet<K> f25014c;

    /* renamed from: d */
    public transient ImmutableCollection<V> f25015d;

    /* loaded from: classes2.dex */
    public static class Builder<K, V> {

        /* renamed from: a */
        public Comparator<? super V> f25017a;

        /* renamed from: b */
        public Object[] f25018b;

        /* renamed from: c */
        public int f25019c;

        /* renamed from: d */
        public boolean f25020d;

        public Builder() {
            this(4);
        }

        /* renamed from: a */
        public final void m18395a(int i) {
            int i2 = i * 2;
            Object[] objArr = this.f25018b;
            if (i2 > objArr.length) {
                this.f25018b = Arrays.copyOf(objArr, ImmutableCollection.Builder.m18428a(objArr.length, i2));
                this.f25020d = false;
            }
        }

        /* renamed from: b */
        public void m18394b() {
            int i;
            if (this.f25017a != null) {
                if (this.f25020d) {
                    this.f25018b = Arrays.copyOf(this.f25018b, this.f25019c * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.f25019c];
                int i2 = 0;
                while (true) {
                    i = this.f25019c;
                    if (i2 >= i) {
                        break;
                    }
                    Object[] objArr = this.f25018b;
                    int i3 = i2 * 2;
                    entryArr[i2] = new AbstractMap.SimpleImmutableEntry(objArr[i3], objArr[i3 + 1]);
                    i2++;
                }
                Arrays.sort(entryArr, 0, i, Ordering.m17846a(this.f25017a).m17848a(Maps.m18021g()));
                for (int i4 = 0; i4 < this.f25019c; i4++) {
                    int i5 = i4 * 2;
                    this.f25018b[i5] = entryArr[i4].getKey();
                    this.f25018b[i5 + 1] = entryArr[i4].getValue();
                }
            }
        }

        public Builder(int i) {
            this.f25018b = new Object[i * 2];
            this.f25019c = 0;
            this.f25020d = false;
        }

        /* renamed from: a */
        public Builder<K, V> mo18335a(K k, V v) {
            m18395a(this.f25019c + 1);
            CollectPreconditions.m18682a(k, v);
            Object[] objArr = this.f25018b;
            int i = this.f25019c;
            objArr[i * 2] = k;
            objArr[(i * 2) + 1] = v;
            this.f25019c = i + 1;
            return this;
        }

        /* renamed from: a */
        public Builder<K, V> mo18334a(Map.Entry<? extends K, ? extends V> entry) {
            return mo18335a(entry.getKey(), entry.getValue());
        }

        /* renamed from: a */
        public Builder<K, V> mo18333a(Map<? extends K, ? extends V> map) {
            return mo18336a(map.entrySet());
        }

        @Beta
        /* renamed from: a */
        public Builder<K, V> mo18336a(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                m18395a(this.f25019c + ((Collection) iterable).size());
            }
            for (Map.Entry<? extends K, ? extends V> entry : iterable) {
                mo18334a(entry);
            }
            return this;
        }

        /* renamed from: a */
        public ImmutableMap<K, V> mo18338a() {
            m18394b();
            this.f25020d = true;
            return RegularImmutableMap.m17786a(this.f25019c, this.f25018b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
        @Override // com.google.common.collect.ImmutableMap
        /* renamed from: c */
        public ImmutableSet<Map.Entry<K, V>> mo17783c() {
            return new ImmutableMapEntrySet<K, V>() { // from class: com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap.1EntrySetImpl
                @Override // com.google.common.collect.ImmutableMapEntrySet
                /* renamed from: r */
                public ImmutableMap<K, V> mo18339r() {
                    return IteratorBasedImmutableMap.this;
                }

                @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
                public UnmodifiableIterator<Map.Entry<K, V>> iterator() {
                    return IteratorBasedImmutableMap.this.mo18392l();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableMap
        /* renamed from: d */
        public ImmutableSet<K> mo17782d() {
            return new ImmutableMapKeySet(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        /* renamed from: e */
        public ImmutableCollection<V> mo17781e() {
            return new ImmutableMapValues(this);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return ImmutableMap.super.entrySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return ImmutableMap.super.keySet();
        }

        /* renamed from: l */
        public abstract UnmodifiableIterator<Map.Entry<K, V>> mo18392l();

        @Override // com.google.common.collect.ImmutableMap, java.util.Map, com.google.common.collect.BiMap
        public /* bridge */ /* synthetic */ Collection values() {
            return ImmutableMap.super.values();
        }
    }

    /* loaded from: classes2.dex */
    private final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap<K, ImmutableSet<V>> {
        public final /* synthetic */ ImmutableMap this$0;

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.this$0.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        /* renamed from: d */
        public ImmutableSet<K> mo17782d() {
            return this.this$0.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap
        /* renamed from: f */
        public boolean mo18393f() {
            return this.this$0.mo18393f();
        }

        @Override // com.google.common.collect.ImmutableMap
        /* renamed from: g */
        public boolean mo17780g() {
            return this.this$0.mo17780g();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public int hashCode() {
            return this.this$0.hashCode();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        /* renamed from: l */
        public UnmodifiableIterator<Map.Entry<K, ImmutableSet<V>>> mo18392l() {
            final UnmodifiableIterator<Map.Entry<K, V>> it = this.this$0.entrySet().iterator();
            return new UnmodifiableIterator<Map.Entry<K, ImmutableSet<V>>>() { // from class: com.google.common.collect.ImmutableMap.MapViewOfValuesAsSingletonSets.1
                @Override // java.util.Iterator
                public boolean hasNext() {
                    return it.hasNext();
                }

                @Override // java.util.Iterator
                public Map.Entry<K, ImmutableSet<V>> next() {
                    final Map.Entry entry = (Map.Entry) it.next();
                    return new AbstractMapEntry<K, ImmutableSet<V>>() { // from class: com.google.common.collect.ImmutableMap.MapViewOfValuesAsSingletonSets.1.1
                        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                        public K getKey() {
                            return (K) entry.getKey();
                        }

                        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                        public ImmutableSet<V> getValue() {
                            return ImmutableSet.m18359b(entry.getValue());
                        }
                    };
                }
            };
        }

        @Override // java.util.Map
        public int size() {
            return this.this$0.size();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public ImmutableSet<V> get(Object obj) {
            Object obj2 = this.this$0.get(obj);
            if (obj2 == null) {
                return null;
            }
            return ImmutableSet.m18359b(obj2);
        }
    }

    /* loaded from: classes2.dex */
    static class SerializedForm implements Serializable {
    }

    /* renamed from: a */
    public static <K, V> ImmutableMap<K, V> m18402a(K k, V v) {
        CollectPreconditions.m18682a(k, v);
        return RegularImmutableMap.m17786a(1, new Object[]{k, v});
    }

    /* renamed from: b */
    public static <K, V> Builder<K, V> m18398b() {
        return new Builder<>();
    }

    /* renamed from: j */
    public static <K, V> ImmutableMap<K, V> m18396j() {
        return (ImmutableMap<K, V>) RegularImmutableMap.f25464e;
    }

    /* renamed from: c */
    public abstract ImmutableSet<Map.Entry<K, V>> mo17783c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    /* renamed from: d */
    public abstract ImmutableSet<K> mo17782d();

    /* renamed from: e */
    public abstract ImmutableCollection<V> mo17781e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return Maps.m18056a((Map<?, ?>) this, obj);
    }

    /* renamed from: f */
    public boolean mo18393f() {
        return false;
    }

    /* renamed from: g */
    public abstract boolean mo17780g();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    public int hashCode() {
        return Sets.m17746a((Set<?>) entrySet());
    }

    /* renamed from: i */
    public UnmodifiableIterator<K> mo18397i() {
        final UnmodifiableIterator<Map.Entry<K, V>> it = entrySet().iterator();
        return new UnmodifiableIterator<K>() { // from class: com.google.common.collect.ImmutableMap.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                return (K) ((Map.Entry) it.next()).getKey();
            }
        };
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return Maps.m18060a(this);
    }

    @Override // java.util.Map
    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.f25013b;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<Map.Entry<K, V>> c = mo17783c();
        this.f25013b = c;
        return c;
    }

    @Override // java.util.Map
    public ImmutableSet<K> keySet() {
        ImmutableSet<K> immutableSet = this.f25014c;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<K> d = mo17782d();
        this.f25014c = d;
        return d;
    }

    @Override // java.util.Map, com.google.common.collect.BiMap
    public ImmutableCollection<V> values() {
        ImmutableCollection<V> immutableCollection = this.f25015d;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection<V> e = mo17781e();
        this.f25015d = e;
        return e;
    }

    /* renamed from: a */
    public static void m18399a(boolean z, String str, Map.Entry<?, ?> entry, Map.Entry<?, ?> entry2) {
        if (!z) {
            throw m18401a(str, entry, entry2);
        }
    }

    /* renamed from: a */
    public static IllegalArgumentException m18401a(String str, Object obj, Object obj2) {
        return new IllegalArgumentException("Multiple entries with same " + str + ": " + obj + " and " + obj2);
    }

    /* renamed from: a */
    public static <K, V> ImmutableMap<K, V> m18400a(Map<? extends K, ? extends V> map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            ImmutableMap<K, V> immutableMap = (ImmutableMap) map;
            if (!immutableMap.mo17780g()) {
                return immutableMap;
            }
        }
        return m18403a(map.entrySet());
    }

    @Beta
    /* renamed from: a */
    public static <K, V> ImmutableMap<K, V> m18403a(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        Builder builder = new Builder(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        builder.mo18336a(iterable);
        return builder.mo18338a();
    }
}
