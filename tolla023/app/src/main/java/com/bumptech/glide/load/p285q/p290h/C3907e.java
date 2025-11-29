package com.bumptech.glide.load.p285q.p290h;

import com.bumptech.glide.load.p279o.AbstractC3726r;
import com.bumptech.glide.load.p285q.p288f.AbstractC3893b;

/* renamed from: com.bumptech.glide.load.q.h.e */
/* loaded from: classes.dex */
public class C3907e extends AbstractC3893b<C3904c> implements AbstractC3726r {
    public C3907e(C3904c c3904c) {
        super(c3904c);
    }

    @Override // com.bumptech.glide.load.p285q.p288f.AbstractC3893b, com.bumptech.glide.load.p279o.AbstractC3726r
    /* renamed from: a */
    public void mo14281a() {
        ((C3904c) this.f14810a).m14295e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: c */
    public Class<C3904c> mo14280c() {
        return C3904c.class;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public int getSize() {
        return ((C3904c) this.f14810a).m14291i();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public void recycle() {
        ((C3904c) this.f14810a).stop();
        ((C3904c) this.f14810a).m14289k();
    }
}
