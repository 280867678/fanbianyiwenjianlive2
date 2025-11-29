package com.bumptech.glide.util;

import androidx.p013b.ArrayMap;
import androidx.p013b.SimpleArrayMap;

/* renamed from: com.bumptech.glide.util.b */
/* loaded from: classes.dex */
public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {

    /* renamed from: i */
    private int f12598i;

    @Override // androidx.p013b.SimpleArrayMap, java.util.Map
    public void clear() {
        this.f12598i = 0;
        super.clear();
    }

    @Override // androidx.p013b.SimpleArrayMap
    /* renamed from: a */
    public V mo24223a(int i, V v) {
        this.f12598i = 0;
        return (V) super.mo24223a(i, (int) v);
    }

    @Override // androidx.p013b.SimpleArrayMap, java.util.Map
    public V put(K k, V v) {
        this.f12598i = 0;
        return (V) super.put(k, v);
    }

    @Override // androidx.p013b.SimpleArrayMap
    /* renamed from: a */
    public void mo24222a(SimpleArrayMap<? extends K, ? extends V> iVar) {
        this.f12598i = 0;
        super.mo24222a((SimpleArrayMap) iVar);
    }

    @Override // androidx.p013b.SimpleArrayMap
    /* renamed from: d */
    public V mo24221d(int i) {
        this.f12598i = 0;
        return (V) super.mo24221d(i);
    }

    @Override // androidx.p013b.SimpleArrayMap, java.util.Map
    public int hashCode() {
        if (this.f12598i == 0) {
            this.f12598i = super.hashCode();
        }
        return this.f12598i;
    }
}
