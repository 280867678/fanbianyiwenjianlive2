package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.p151b.DrawableResource;
import com.bumptech.glide.util.C2281l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.c */
/* loaded from: classes.dex */
public class BitmapDrawableResource extends DrawableResource<BitmapDrawable> implements Initializable {

    /* renamed from: b */
    private final BitmapPool f13925b;

    public BitmapDrawableResource(BitmapDrawable bitmapDrawable, BitmapPool eVar) {
        super(bitmapDrawable);
        this.f13925b = eVar;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<BitmapDrawable> mo27701c() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo27700e() {
        return C2281l.m27299b(((BitmapDrawable) this.f13837a).getBitmap());
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo27699f() {
        this.f13925b.mo27773a(((BitmapDrawable) this.f13837a).getBitmap());
    }

    @Override // com.bumptech.glide.load.resource.p151b.DrawableResource, com.bumptech.glide.load.engine.Initializable
    /* renamed from: a */
    public void mo27702a() {
        ((BitmapDrawable) this.f13837a).getBitmap().prepareToDraw();
    }
}
