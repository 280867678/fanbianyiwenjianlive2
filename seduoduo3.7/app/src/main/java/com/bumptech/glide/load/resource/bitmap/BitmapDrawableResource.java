package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.drawable.DrawableResource;
import com.bumptech.glide.util.Util;

/* loaded from: classes.dex */
public class BitmapDrawableResource extends DrawableResource<BitmapDrawable> implements Initializable {

    /* renamed from: b */
    public final BitmapPool f11941b;

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: a */
    public void mo32404a() {
        this.f11941b.mo32526a(((BitmapDrawable) this.f12054a).getBitmap());
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: b */
    public Class<BitmapDrawable> mo32403b() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.resource.drawable.DrawableResource, com.bumptech.glide.load.engine.Initializable
    /* renamed from: c */
    public void mo32402c() {
        ((BitmapDrawable) this.f12054a).getBitmap().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return Util.m32069a(((BitmapDrawable) this.f12054a).getBitmap());
    }
}
