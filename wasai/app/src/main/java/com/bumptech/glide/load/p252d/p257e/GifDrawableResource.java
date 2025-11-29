package com.bumptech.glide.load.p252d.p257e;

import com.bumptech.glide.load.p245b.Initializable;
import com.bumptech.glide.load.p252d.p255c.DrawableResource;

/* renamed from: com.bumptech.glide.load.d.e.e */
/* loaded from: classes.dex */
public class GifDrawableResource extends DrawableResource<GifDrawable> implements Initializable {
    public GifDrawableResource(GifDrawable cVar) {
        super(cVar);
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: c */
    public Class<GifDrawable> mo10529c() {
        return GifDrawable.class;
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: e */
    public int mo10528e() {
        return ((GifDrawable) this.f14277a).m10546a();
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: f */
    public void mo10527f() {
        ((GifDrawable) this.f14277a).stop();
        ((GifDrawable) this.f14277a).m10540g();
    }

    @Override // com.bumptech.glide.load.p252d.p255c.DrawableResource, com.bumptech.glide.load.p245b.Initializable
    /* renamed from: a */
    public void mo10530a() {
        ((GifDrawable) this.f14277a).m10544b().prepareToDraw();
    }
}
