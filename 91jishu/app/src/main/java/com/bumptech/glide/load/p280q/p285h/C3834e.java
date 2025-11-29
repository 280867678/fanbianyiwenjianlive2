package com.bumptech.glide.load.p280q.p285h;

import com.bumptech.glide.load.p274o.AbstractC3653r;
import com.bumptech.glide.load.p280q.p283f.AbstractC3820b;

/* renamed from: com.bumptech.glide.load.q.h.e */
/* loaded from: classes.dex */
public class C3834e extends AbstractC3820b<C3831c> implements AbstractC3653r {
    public C3834e(C3831c c3831c) {
        super(c3831c);
    }

    @Override // com.bumptech.glide.load.p280q.p283f.AbstractC3820b, com.bumptech.glide.load.p274o.AbstractC3653r
    /* renamed from: a */
    public void mo13370a() {
        ((C3831c) this.f14637a).m13384e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: c */
    public Class<C3831c> mo13369c() {
        return C3831c.class;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public int getSize() {
        return ((C3831c) this.f14637a).m13380i();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public void recycle() {
        ((C3831c) this.f14637a).stop();
        ((C3831c) this.f14637a).m13378k();
    }
}
