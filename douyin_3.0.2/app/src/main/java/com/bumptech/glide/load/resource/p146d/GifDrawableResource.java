package com.bumptech.glide.load.resource.p146d;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.resource.p144b.DrawableResource;

/* renamed from: com.bumptech.glide.load.resource.d.e */
/* loaded from: classes.dex */
public class GifDrawableResource extends DrawableResource<GifDrawable> implements Initializable {
    public GifDrawableResource(GifDrawable cVar) {
        super(cVar);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<GifDrawable> mo24568c() {
        return GifDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo24567e() {
        return ((GifDrawable) this.f12093a).m24589b();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo24566f() {
        ((GifDrawable) this.f12093a).stop();
        ((GifDrawable) this.f12093a).m24581j();
    }

    @Override // com.bumptech.glide.load.resource.p144b.DrawableResource, com.bumptech.glide.load.engine.Initializable
    /* renamed from: a */
    public void mo24569a() {
        ((GifDrawable) this.f12093a).m24587c().prepareToDraw();
    }
}
