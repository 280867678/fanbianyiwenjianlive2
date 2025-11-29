package com.bumptech.glide.load.p252d.p257e;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p252d.p253a.BitmapResource;
import com.bumptech.glide.p241g.C2725j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.d.e.f */
/* loaded from: classes.dex */
public class GifDrawableTransformation implements Transformation<GifDrawable> {

    /* renamed from: b */
    private final Transformation<Bitmap> f14301b;

    public GifDrawableTransformation(Transformation<Bitmap> mVar) {
        this.f14301b = (Transformation) C2725j.m11214a(mVar);
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<GifDrawable> transform(Context context, Resource<GifDrawable> vVar, int i, int i2) {
        GifDrawable d = vVar.mo10575d();
        Resource<Bitmap> dVar = new BitmapResource(d.m10544b(), Glide.m11479a(context).m11482a());
        Resource<Bitmap> transform = this.f14301b.transform(context, dVar, i, i2);
        if (!dVar.equals(transform)) {
            dVar.mo10527f();
        }
        d.m10545a(this.f14301b, transform.mo10575d());
        return vVar;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof GifDrawableTransformation) {
            return this.f14301b.equals(((GifDrawableTransformation) obj).f14301b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f14301b.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14301b.updateDiskCacheKey(messageDigest);
    }
}
