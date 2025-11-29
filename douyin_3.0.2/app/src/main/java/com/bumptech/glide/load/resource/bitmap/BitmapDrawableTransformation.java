package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.C1995k;
import java.security.MessageDigest;

@Deprecated
/* renamed from: com.bumptech.glide.load.resource.bitmap.d */
/* loaded from: classes.dex */
public class BitmapDrawableTransformation implements Transformation<BitmapDrawable> {

    /* renamed from: c */
    private final Transformation<Drawable> f12182c;

    /* renamed from: b */
    private static Resource<Drawable> m24691b(Resource<BitmapDrawable> uVar) {
        return uVar;
    }

    public BitmapDrawableTransformation(Transformation<Bitmap> iVar) {
        this.f12182c = (Transformation) C1995k.m24189a(new DrawableTransformation(iVar, false));
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public Resource<BitmapDrawable> transform(@NonNull Context context, @NonNull Resource<BitmapDrawable> uVar, int i, int i2) {
        return m24692a(this.f12182c.transform(context, m24691b(uVar), i, i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static Resource<BitmapDrawable> m24692a(Resource<Drawable> uVar) {
        if (uVar.mo24617d() instanceof BitmapDrawable) {
            return uVar;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + uVar.mo24617d());
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof BitmapDrawableTransformation) {
            return this.f12182c.equals(((BitmapDrawableTransformation) obj).f12182c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f12182c.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f12182c.updateDiskCacheKey(messageDigest);
    }
}
