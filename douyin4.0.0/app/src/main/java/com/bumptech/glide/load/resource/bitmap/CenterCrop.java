package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.l */
/* loaded from: classes.dex */
public class CenterCrop extends BitmapTransformation {

    /* renamed from: c */
    private static final String f13937c = "com.bumptech.glide.load.resource.bitmap.CenterCrop";

    /* renamed from: d */
    private static final byte[] f13938d = f13937c.getBytes(f13401b);

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    /* renamed from: a */
    protected Bitmap mo27766a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m27853a(eVar, bitmap, i, i2);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return obj instanceof CenterCrop;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f13937c.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f13938d);
    }
}
