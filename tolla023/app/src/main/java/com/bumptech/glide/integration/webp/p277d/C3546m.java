package com.bumptech.glide.integration.webp.p277d;

import com.bumptech.glide.load.p279o.AbstractC3726r;
import com.bumptech.glide.load.p285q.p288f.AbstractC3893b;

/* renamed from: com.bumptech.glide.integration.webp.d.m */
/* loaded from: classes.dex */
public class C3546m extends AbstractC3893b<C3543k> implements AbstractC3726r {
    public C3546m(C3543k c3543k) {
        super(c3543k);
    }

    @Override // com.bumptech.glide.load.p285q.p288f.AbstractC3893b, com.bumptech.glide.load.p279o.AbstractC3726r
    /* renamed from: a */
    public void mo14281a() {
        ((C3543k) this.f14810a).m14996e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: c */
    public Class<C3543k> mo14280c() {
        return C3543k.class;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public int getSize() {
        return ((C3543k) this.f14810a).m14992i();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public void recycle() {
        ((C3543k) this.f14810a).stop();
        ((C3543k) this.f14810a).m14989l();
    }
}
