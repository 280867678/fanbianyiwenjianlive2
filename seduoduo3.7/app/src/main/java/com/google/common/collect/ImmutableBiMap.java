package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements BiMap<K, V> {

    /* loaded from: classes2.dex */
    private static class SerializedForm extends ImmutableMap.SerializedForm {
    }

    /* renamed from: j */
    public static <K, V> ImmutableBiMap<K, V> m18430j() {
        return RegularImmutableBiMap.f25455e;
    }

    @Override // com.google.common.collect.BiMap
    /* renamed from: h */
    public abstract ImmutableBiMap<V, K> mo17668h();

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: e */
    public final ImmutableSet<V> mo17781e() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map, com.google.common.collect.BiMap
    public ImmutableSet<V> values() {
        return mo17668h().keySet();
    }

    /* loaded from: classes2.dex */
    public static final class Builder<K, V> extends ImmutableMap.Builder<K, V> {
        @Override // com.google.common.collect.ImmutableMap.Builder
        /* renamed from: a */
        public Builder<K, V> mo18335a(K k, V v) {
            super.mo18335a((Builder<K, V>) k, (K) v);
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
        public ImmutableBiMap<K, V> mo18338a() {
            if (this.f25019c == 0) {
                return ImmutableBiMap.m18430j();
            }
            m18394b();
            this.f25020d = true;
            return new RegularImmutableBiMap(this.f25018b, this.f25019c);
        }
    }
}
