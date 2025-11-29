package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.RegularImmutableMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {

    /* renamed from: e */
    public static final RegularImmutableBiMap<Object, Object> f25455e = new RegularImmutableBiMap<>();

    /* renamed from: f */
    public final transient int[] f25456f;
    @VisibleForTesting

    /* renamed from: g */
    public final transient Object[] f25457g;

    /* renamed from: h */
    public final transient int f25458h;

    /* renamed from: i */
    public final transient int f25459i;

    /* renamed from: j */
    public final transient RegularImmutableBiMap<V, K> f25460j;

    /* JADX WARN: Multi-variable type inference failed */
    public RegularImmutableBiMap() {
        this.f25456f = null;
        this.f25457g = new Object[0];
        this.f25458h = 0;
        this.f25459i = 0;
        this.f25460j = this;
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: c */
    public ImmutableSet<Map.Entry<K, V>> mo17783c() {
        return new RegularImmutableMap.EntrySet(this, this.f25457g, this.f25458h, this.f25459i);
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: d */
    public ImmutableSet<K> mo17782d() {
        return new RegularImmutableMap.KeySet(this, new RegularImmutableMap.KeysOrValuesAsList(this.f25457g, this.f25458h, this.f25459i));
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: g */
    public boolean mo17780g() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        return (V) RegularImmutableMap.m17785a(this.f25456f, this.f25457g, this.f25459i, this.f25458h, obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.f25459i;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.BiMap
    /* renamed from: h */
    public ImmutableBiMap<V, K> mo17668h() {
        return this.f25460j;
    }

    public RegularImmutableBiMap(Object[] objArr, int i) {
        this.f25457g = objArr;
        this.f25459i = i;
        this.f25458h = 0;
        int d = i >= 2 ? ImmutableSet.m18358d(i) : 0;
        this.f25456f = RegularImmutableMap.m17784a(objArr, i, d, 0);
        this.f25460j = new RegularImmutableBiMap<>(RegularImmutableMap.m17784a(objArr, i, d, 1), objArr, i, this);
    }

    public RegularImmutableBiMap(int[] iArr, Object[] objArr, int i, RegularImmutableBiMap<V, K> regularImmutableBiMap) {
        this.f25456f = iArr;
        this.f25457g = objArr;
        this.f25458h = 1;
        this.f25459i = i;
        this.f25460j = regularImmutableBiMap;
    }
}
