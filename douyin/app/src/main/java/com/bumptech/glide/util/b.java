package com.bumptech.glide.util;

import b.b.a;
import b.b.i;

/* compiled from: CachedHashCodeArrayMap.java */
/* loaded from: classes.dex */
public final class b<K, V> extends a<K, V> {
    private int B0;

    @Override // b.b.i
    public V a(int i, V v) {
        this.B0 = 0;
        return (V) super.a(i, (int) v);
    }

    @Override // b.b.i
    public V c(int i) {
        this.B0 = 0;
        return (V) super.c(i);
    }

    @Override // b.b.i, java.util.Map
    public void clear() {
        this.B0 = 0;
        super.clear();
    }

    @Override // b.b.i, java.util.Map
    public int hashCode() {
        if (this.B0 == 0) {
            this.B0 = super.hashCode();
        }
        return this.B0;
    }

    @Override // b.b.i, java.util.Map
    public V put(K k, V v) {
        this.B0 = 0;
        return (V) super.put(k, v);
    }

    @Override // b.b.i
    public void a(i<? extends K, ? extends V> iVar) {
        this.B0 = 0;
        super.a((i) iVar);
    }
}
