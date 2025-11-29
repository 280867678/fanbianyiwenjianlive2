package com.bumptech.glide.util;

import androidx.p013b.ArrayMap;
import androidx.p013b.SimpleArrayMap;

/* renamed from: com.bumptech.glide.util.b */
/* loaded from: classes.dex */
public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {

    /* renamed from: i */
    private int f14342i;

    @Override // androidx.p013b.SimpleArrayMap, java.util.Map
    public void clear() {
        this.f14342i = 0;
        super.clear();
    }

    @Override // androidx.p013b.SimpleArrayMap
    /* renamed from: a */
    public V mo27356a(int i, V v) {
        this.f14342i = 0;
        return (V) super.mo27356a(i, (int) v);
    }

    @Override // androidx.p013b.SimpleArrayMap, java.util.Map
    public V put(K k, V v) {
        this.f14342i = 0;
        return (V) super.put(k, v);
    }

    @Override // androidx.p013b.SimpleArrayMap
    /* renamed from: a */
    public void mo27355a(SimpleArrayMap<? extends K, ? extends V> iVar) {
        this.f14342i = 0;
        super.mo27355a((SimpleArrayMap) iVar);
    }

    @Override // androidx.p013b.SimpleArrayMap
    /* renamed from: d */
    public V mo27354d(int i) {
        this.f14342i = 0;
        return (V) super.mo27354d(i);
    }

    @Override // androidx.p013b.SimpleArrayMap, java.util.Map
    public int hashCode() {
        if (this.f14342i == 0) {
            this.f14342i = super.hashCode();
        }
        return this.f14342i;
    }
}
