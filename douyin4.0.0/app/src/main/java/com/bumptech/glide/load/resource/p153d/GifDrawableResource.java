package com.bumptech.glide.load.resource.p153d;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.resource.p151b.DrawableResource;

/* renamed from: com.bumptech.glide.load.resource.d.e */
/* loaded from: classes.dex */
public class GifDrawableResource extends DrawableResource<GifDrawable> implements Initializable {
    public GifDrawableResource(GifDrawable cVar) {
        super(cVar);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<GifDrawable> mo27701c() {
        return GifDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo27700e() {
        return ((GifDrawable) this.f13837a).m27722b();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo27699f() {
        ((GifDrawable) this.f13837a).stop();
        ((GifDrawable) this.f13837a).m27714j();
    }

    @Override // com.bumptech.glide.load.resource.p151b.DrawableResource, com.bumptech.glide.load.engine.Initializable
    /* renamed from: a */
    public void mo27702a() {
        ((GifDrawable) this.f13837a).m27720c().prepareToDraw();
    }
}
