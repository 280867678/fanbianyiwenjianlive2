package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* loaded from: classes.dex */
public final class LazyBitmapDrawableResource implements Resource<BitmapDrawable>, Initializable {

    /* renamed from: a */
    public final Resources f12012a;

    /* renamed from: b */
    public final Resource<Bitmap> f12013b;

    public LazyBitmapDrawableResource(@NonNull Resources resources, @NonNull Resource<Bitmap> resource) {
        Preconditions.m32081a(resources);
        this.f12012a = resources;
        Preconditions.m32081a(resource);
        this.f12013b = resource;
    }

    @Nullable
    /* renamed from: a */
    public static Resource<BitmapDrawable> m32505a(@NonNull Resources resources, @Nullable Resource<Bitmap> resource) {
        if (resource == null) {
            return null;
        }
        return new LazyBitmapDrawableResource(resources, resource);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: b */
    public Class<BitmapDrawable> mo32403b() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    /* renamed from: c */
    public void mo32402c() {
        Resource<Bitmap> resource = this.f12013b;
        if (resource instanceof Initializable) {
            ((Initializable) resource).mo32402c();
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return this.f12013b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: a */
    public void mo32404a() {
        this.f12013b.mo32404a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f12012a, this.f12013b.get());
    }
}
