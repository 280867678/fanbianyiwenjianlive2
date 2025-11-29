package com.bumptech.glide.p241g;

import android.support.p025v4.p033f.ArrayMap;
import android.support.p025v4.p033f.SimpleArrayMap;

/* renamed from: com.bumptech.glide.g.b */
/* loaded from: classes.dex */
public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {

    /* renamed from: i */
    private int f13643i;

    @Override // android.support.p025v4.p033f.SimpleArrayMap, java.util.Map
    public void clear() {
        this.f13643i = 0;
        super.clear();
    }

    @Override // android.support.p025v4.p033f.SimpleArrayMap
    /* renamed from: a */
    public V mo11237a(int i, V v) {
        this.f13643i = 0;
        return (V) super.mo11237a(i, (int) v);
    }

    @Override // android.support.p025v4.p033f.SimpleArrayMap, java.util.Map
    public V put(K k, V v) {
        this.f13643i = 0;
        return (V) super.put(k, v);
    }

    @Override // android.support.p025v4.p033f.SimpleArrayMap
    /* renamed from: a */
    public void mo11236a(SimpleArrayMap<? extends K, ? extends V> mVar) {
        this.f13643i = 0;
        super.mo11236a((SimpleArrayMap) mVar);
    }

    @Override // android.support.p025v4.p033f.SimpleArrayMap
    /* renamed from: d */
    public V mo11235d(int i) {
        this.f13643i = 0;
        return (V) super.mo11235d(i);
    }

    @Override // android.support.p025v4.p033f.SimpleArrayMap, java.util.Map
    public int hashCode() {
        if (this.f13643i == 0) {
            this.f13643i = super.hashCode();
        }
        return this.f13643i;
    }
}
