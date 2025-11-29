package com.bumptech.glide.util;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;

/* loaded from: classes.dex */
public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {

    /* renamed from: i */
    public int f12351i;

    @Override // androidx.collection.SimpleArrayMap
    /* renamed from: a */
    public V mo32107a(int i, V v) {
        this.f12351i = 0;
        return (V) super.mo32107a(i, (int) v);
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public void clear() {
        this.f12351i = 0;
        super.clear();
    }

    @Override // androidx.collection.SimpleArrayMap
    /* renamed from: d */
    public V mo32105d(int i) {
        this.f12351i = 0;
        return (V) super.mo32105d(i);
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public int hashCode() {
        if (this.f12351i == 0) {
            this.f12351i = super.hashCode();
        }
        return this.f12351i;
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public V put(K k, V v) {
        this.f12351i = 0;
        return (V) super.put(k, v);
    }

    @Override // androidx.collection.SimpleArrayMap
    /* renamed from: a */
    public void mo32106a(SimpleArrayMap<? extends K, ? extends V> simpleArrayMap) {
        this.f12351i = 0;
        super.mo32106a((SimpleArrayMap) simpleArrayMap);
    }
}
