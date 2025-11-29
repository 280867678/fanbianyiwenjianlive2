package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;

/* loaded from: classes2.dex */
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements ListMultimap<K, V> {

    /* loaded from: classes2.dex */
    public static final class Builder<K, V> extends ImmutableMultimap.Builder<K, V> {
        @Override // com.google.common.collect.ImmutableMultimap.Builder
        /* renamed from: a */
        public Builder<K, V> mo18388a(K k, V v) {
            super.mo18388a((Builder<K, V>) k, (K) v);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        /* renamed from: a */
        public Builder<K, V> mo18353a(K k, Iterable<? extends V> iterable) {
            super.mo18353a((Builder<K, V>) k, (Iterable) iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        /* renamed from: a */
        public Builder<K, V> mo18387a(K k, V... vArr) {
            super.mo18387a((Builder<K, V>) k, (Object[]) vArr);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        /* renamed from: a */
        public ImmutableListMultimap<K, V> mo18389a() {
            return (ImmutableListMultimap) super.mo18389a();
        }
    }

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i) {
        super(immutableMap, i);
    }

    /* renamed from: a */
    public static <K, V> ImmutableListMultimap<K, V> m18407a(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        ImmutableList immutableList;
        if (collection.isEmpty()) {
            return m18404n();
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder(collection.size());
        int i = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            if (comparator == null) {
                immutableList = ImmutableList.m18421a((Collection) value);
            } else {
                immutableList = ImmutableList.m18420a((Comparator) comparator, (Iterable) value);
            }
            if (!immutableList.isEmpty()) {
                builder.mo18335a(key, immutableList);
                i += immutableList.size();
            }
        }
        return new ImmutableListMultimap<>(builder.mo18338a(), i);
    }

    /* renamed from: l */
    public static <K, V> Builder<K, V> m18405l() {
        return new Builder<>();
    }

    /* renamed from: n */
    public static <K, V> ImmutableListMultimap<K, V> m18404n() {
        return EmptyImmutableListMultimap.f24929g;
    }

    /* renamed from: b */
    public static <K, V> ImmutableListMultimap<K, V> m18406b(K k, V v) {
        Builder l = m18405l();
        l.mo18388a((Builder) k, (K) v);
        return l.mo18389a();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public ImmutableList<V> get(K k) {
        ImmutableList<V> immutableList = (ImmutableList) this.f25029e.get(k);
        return immutableList == null ? ImmutableList.m18412o() : immutableList;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @Deprecated
    /* renamed from: b */
    public ImmutableList<V> mo17666b(Object obj) {
        throw new UnsupportedOperationException();
    }
}
