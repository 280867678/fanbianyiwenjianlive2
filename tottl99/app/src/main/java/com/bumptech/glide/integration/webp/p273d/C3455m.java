package com.bumptech.glide.integration.webp.p273d;

import com.bumptech.glide.load.p275o.AbstractC3635r;
import com.bumptech.glide.load.p281q.p284f.AbstractC3802b;

/* renamed from: com.bumptech.glide.integration.webp.d.m */
/* loaded from: classes.dex */
public class C3455m extends AbstractC3802b<C3452k> implements AbstractC3635r {
    public C3455m(C3452k c3452k) {
        super(c3452k);
    }

    @Override // com.bumptech.glide.load.p281q.p284f.AbstractC3802b, com.bumptech.glide.load.p275o.AbstractC3635r
    /* renamed from: a */
    public void mo6935a() {
        ((C3452k) this.f14631a).mo12818e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: c */
    public Class<C3452k> mo6930c() {
        return C3452k.class;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public int getSize() {
        return ((C3452k) this.f14631a).mo12825i();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public void recycle() {
        ((C3452k) this.f14631a).stop();
        ((C3452k) this.f14631a).mo12828l();
    }
}
