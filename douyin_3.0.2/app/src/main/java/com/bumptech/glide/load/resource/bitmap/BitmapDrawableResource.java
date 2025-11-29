package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.p144b.DrawableResource;
import com.bumptech.glide.util.C1996l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.c */
/* loaded from: classes.dex */
public class BitmapDrawableResource extends DrawableResource<BitmapDrawable> implements Initializable {

    /* renamed from: b */
    private final BitmapPool f12181b;

    public BitmapDrawableResource(BitmapDrawable bitmapDrawable, BitmapPool eVar) {
        super(bitmapDrawable);
        this.f12181b = eVar;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<BitmapDrawable> mo24568c() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo24567e() {
        return C1996l.m24166b(((BitmapDrawable) this.f12093a).getBitmap());
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo24566f() {
        this.f12181b.mo24640a(((BitmapDrawable) this.f12093a).getBitmap());
    }

    @Override // com.bumptech.glide.load.resource.p144b.DrawableResource, com.bumptech.glide.load.engine.Initializable
    /* renamed from: a */
    public void mo24569a() {
        ((BitmapDrawable) this.f12093a).getBitmap().prepareToDraw();
    }
}
