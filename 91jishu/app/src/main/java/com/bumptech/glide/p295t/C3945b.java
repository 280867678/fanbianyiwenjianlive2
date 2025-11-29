package com.bumptech.glide.p295t;

import p006b.p020d.C0926a;
import p006b.p020d.C0939g;

/* renamed from: com.bumptech.glide.t.b */
/* loaded from: classes.dex */
public final class C3945b<K, V> extends C0926a<K, V> {

    /* renamed from: i */
    private int f14956i;

    @Override // p006b.p020d.C0939g, java.util.Map
    public void clear() {
        this.f14956i = 0;
        super.clear();
    }

    @Override // p006b.p020d.C0939g, java.util.Map
    public int hashCode() {
        if (this.f14956i == 0) {
            this.f14956i = super.hashCode();
        }
        return this.f14956i;
    }

    @Override // p006b.p020d.C0939g
    /* renamed from: j */
    public void mo12989j(C0939g<? extends K, ? extends V> c0939g) {
        this.f14956i = 0;
        super.mo12989j(c0939g);
    }

    @Override // p006b.p020d.C0939g
    /* renamed from: k */
    public V mo12988k(int i) {
        this.f14956i = 0;
        return (V) super.mo12988k(i);
    }

    @Override // p006b.p020d.C0939g
    /* renamed from: l */
    public V mo12987l(int i, V v) {
        this.f14956i = 0;
        return (V) super.mo12987l(i, v);
    }

    @Override // p006b.p020d.C0939g, java.util.Map
    public V put(K k, V v) {
        this.f14956i = 0;
        return (V) super.put(k, v);
    }
}
