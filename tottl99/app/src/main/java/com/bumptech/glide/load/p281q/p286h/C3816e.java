package com.bumptech.glide.load.p281q.p286h;

import com.bumptech.glide.load.p275o.AbstractC3635r;
import com.bumptech.glide.load.p281q.p284f.AbstractC3802b;

/* renamed from: com.bumptech.glide.load.q.h.e */
/* loaded from: classes.dex */
public class C3816e extends AbstractC3802b<C3813c> implements AbstractC3635r {
    public C3816e(C3813c c3813c) {
        super(c3813c);
    }

    @Override // com.bumptech.glide.load.p281q.p284f.AbstractC3802b, com.bumptech.glide.load.p275o.AbstractC3635r
    /* renamed from: a */
    public void mo6935a() {
        ((C3813c) this.f14631a).mo13444e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: c */
    public Class<C3813c> mo6930c() {
        return C3813c.class;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public int getSize() {
        return ((C3813c) this.f14631a).mo13451i();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public void recycle() {
        ((C3813c) this.f14631a).stop();
        ((C3813c) this.f14631a).mo13453k();
    }
}
