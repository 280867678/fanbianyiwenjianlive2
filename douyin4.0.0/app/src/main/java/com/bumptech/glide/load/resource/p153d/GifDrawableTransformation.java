package com.bumptech.glide.load.resource.p153d;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.C2280k;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.d.f */
/* loaded from: classes.dex */
public class GifDrawableTransformation implements Transformation<GifDrawable> {

    /* renamed from: c */
    private final Transformation<Bitmap> f14029c;

    public GifDrawableTransformation(Transformation<Bitmap> iVar) {
        this.f14029c = (Transformation) C2280k.m27322a(iVar);
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public Resource<GifDrawable> transform(@NonNull Context context, @NonNull Resource<GifDrawable> uVar, int i, int i2) {
        GifDrawable d = uVar.mo27750d();
        Resource<Bitmap> gVar = new BitmapResource(d.m27720c(), Glide.m28640b(context).m28641b());
        Resource<Bitmap> transform = this.f14029c.transform(context, gVar, i, i2);
        if (!gVar.equals(transform)) {
            gVar.mo27699f();
        }
        d.m27724a(this.f14029c, transform.mo27750d());
        return uVar;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof GifDrawableTransformation) {
            return this.f14029c.equals(((GifDrawableTransformation) obj).f14029c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return this.f14029c.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f14029c.updateDiskCacheKey(messageDigest);
    }
}
