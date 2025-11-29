package com.bumptech.glide.p296t;

import p006b.p020d.C0908a;
import p006b.p020d.C0921g;

/* renamed from: com.bumptech.glide.t.b */
/* loaded from: classes.dex */
public final class C3927b<K, V> extends C0908a<K, V> {

    /* renamed from: i */
    private int f14950i;

    @Override // p006b.p020d.C0921g, java.util.Map
    public void clear() {
        this.f14950i = 0;
        super.clear();
    }

    @Override // p006b.p020d.C0921g, java.util.Map
    public int hashCode() {
        if (this.f14950i == 0) {
            this.f14950i = super.hashCode();
        }
        return this.f14950i;
    }

    @Override // p006b.p020d.C0921g
    /* renamed from: j */
    public void mo5386j(C0921g<? extends K, ? extends V> c0921g) {
        this.f14950i = 0;
        super.mo5386j(c0921g);
    }

    @Override // p006b.p020d.C0921g
    /* renamed from: k */
    public V mo5387k(int i) {
        this.f14950i = 0;
        return (V) super.mo5387k(i);
    }

    @Override // p006b.p020d.C0921g
    /* renamed from: l */
    public V mo5388l(int i, V v) {
        this.f14950i = 0;
        return (V) super.mo5388l(i, v);
    }

    @Override // p006b.p020d.C0921g, java.util.Map
    public V put(K k, V v) {
        this.f14950i = 0;
        return (V) super.put(k, v);
    }
}
