package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.C2280k;
import java.security.MessageDigest;

@Deprecated
/* renamed from: com.bumptech.glide.load.resource.bitmap.d */
/* loaded from: classes.dex */
public class BitmapDrawableTransformation implements Transformation<BitmapDrawable> {

    /* renamed from: c */
    private final Transformation<Drawable> f13926c;

    /* renamed from: b */
    private static Resource<Drawable> m27824b(Resource<BitmapDrawable> uVar) {
        return uVar;
    }

    public BitmapDrawableTransformation(Transformation<Bitmap> iVar) {
        this.f13926c = (Transformation) C2280k.m27322a(new DrawableTransformation(iVar, false));
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public Resource<BitmapDrawable> transform(@NonNull Context context, @NonNull Resource<BitmapDrawable> uVar, int i, int i2) {
        return m27825a(this.f13926c.transform(context, m27824b(uVar), i, i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static Resource<BitmapDrawable> m27825a(Resource<Drawable> uVar) {
        if (uVar.mo27750d() instanceof BitmapDrawable) {
            return uVar;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + uVar.mo27750d());
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof BitmapDrawableTransformation) {
            return this.f13926c.equals(((BitmapDrawableTransformation) obj).f13926c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return this.f13926c.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f13926c.updateDiskCacheKey(messageDigest);
    }
}
