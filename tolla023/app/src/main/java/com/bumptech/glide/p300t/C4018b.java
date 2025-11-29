package com.bumptech.glide.p300t;

import p006b.p020d.C0934a;
import p006b.p020d.C0947g;

/* renamed from: com.bumptech.glide.t.b */
/* loaded from: classes.dex */
public final class C4018b<K, V> extends C0934a<K, V> {

    /* renamed from: i */
    private int f15129i;

    @Override // p006b.p020d.C0947g, java.util.Map
    public void clear() {
        this.f15129i = 0;
        super.clear();
    }

    @Override // p006b.p020d.C0947g, java.util.Map
    public int hashCode() {
        if (this.f15129i == 0) {
            this.f15129i = super.hashCode();
        }
        return this.f15129i;
    }

    @Override // p006b.p020d.C0947g
    /* renamed from: j */
    public void mo13900j(C0947g<? extends K, ? extends V> c0947g) {
        this.f15129i = 0;
        super.mo13900j(c0947g);
    }

    @Override // p006b.p020d.C0947g
    /* renamed from: k */
    public V mo13899k(int i) {
        this.f15129i = 0;
        return (V) super.mo13899k(i);
    }

    @Override // p006b.p020d.C0947g
    /* renamed from: l */
    public V mo13898l(int i, V v) {
        this.f15129i = 0;
        return (V) super.mo13898l(i, v);
    }

    @Override // p006b.p020d.C0947g, java.util.Map
    public V put(K k, V v) {
        this.f15129i = 0;
        return (V) super.put(k, v);
    }
}
