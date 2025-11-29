package com.bumptech.glide.load.resource.p146d;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.C1995k;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.d.f */
/* loaded from: classes.dex */
public class GifDrawableTransformation implements Transformation<GifDrawable> {

    /* renamed from: c */
    private final Transformation<Bitmap> f12285c;

    public GifDrawableTransformation(Transformation<Bitmap> iVar) {
        this.f12285c = (Transformation) C1995k.m24189a(iVar);
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public Resource<GifDrawable> transform(@NonNull Context context, @NonNull Resource<GifDrawable> uVar, int i, int i2) {
        GifDrawable d = uVar.mo24617d();
        Resource<Bitmap> gVar = new BitmapResource(d.m24587c(), Glide.m25507b(context).m25508b());
        Resource<Bitmap> transform = this.f12285c.transform(context, gVar, i, i2);
        if (!gVar.equals(transform)) {
            gVar.mo24566f();
        }
        d.m24591a(this.f12285c, transform.mo24617d());
        return uVar;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof GifDrawableTransformation) {
            return this.f12285c.equals(((GifDrawableTransformation) obj).f12285c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f12285c.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f12285c.updateDiskCacheKey(messageDigest);
    }
}
