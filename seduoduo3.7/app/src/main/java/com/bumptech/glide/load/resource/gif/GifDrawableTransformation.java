package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class GifDrawableTransformation implements Transformation<GifDrawable> {

    /* renamed from: a */
    public final Transformation<Bitmap> f12078a;

    public GifDrawableTransformation(Transformation<Bitmap> transformation) {
        Preconditions.m32081a(transformation);
        this.f12078a = transformation;
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    /* renamed from: a */
    public Resource<GifDrawable> mo32401a(@NonNull Context context, @NonNull Resource<GifDrawable> resource, int i, int i2) {
        GifDrawable gifDrawable = resource.get();
        Resource<Bitmap> bitmapResource = new BitmapResource(gifDrawable.m32417e(), Glide.m33215a(context).m33204c());
        Resource<Bitmap> a = this.f12078a.mo32401a(context, bitmapResource, i, i2);
        if (!bitmapResource.equals(a)) {
            bitmapResource.mo32404a();
        }
        gifDrawable.m32421a(this.f12078a, a.get());
        return resource;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof GifDrawableTransformation) {
            return this.f12078a.equals(((GifDrawableTransformation) obj).f12078a);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f12078a.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        this.f12078a.mo32114a(messageDigest);
    }
}
