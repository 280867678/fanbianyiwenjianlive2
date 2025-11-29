package com.bumptech.glide.integration.webp.p272d;

import com.bumptech.glide.load.p274o.AbstractC3653r;
import com.bumptech.glide.load.p280q.p283f.AbstractC3820b;

/* renamed from: com.bumptech.glide.integration.webp.d.m */
/* loaded from: classes.dex */
public class C3473m extends AbstractC3820b<C3470k> implements AbstractC3653r {
    public C3473m(C3470k c3470k) {
        super(c3470k);
    }

    @Override // com.bumptech.glide.load.p280q.p283f.AbstractC3820b, com.bumptech.glide.load.p274o.AbstractC3653r
    /* renamed from: a */
    public void mo13370a() {
        ((C3470k) this.f14637a).m14085e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: c */
    public Class<C3470k> mo13369c() {
        return C3470k.class;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public int getSize() {
        return ((C3470k) this.f14637a).m14081i();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public void recycle() {
        ((C3470k) this.f14637a).stop();
        ((C3470k) this.f14637a).m14078l();
    }
}
