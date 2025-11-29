package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.s */
/* loaded from: classes.dex */
public class FitCenter extends BitmapTransformation {

    /* renamed from: c */
    private static final String f13965c = "com.bumptech.glide.load.resource.bitmap.FitCenter";

    /* renamed from: d */
    private static final byte[] f13966d = f13965c.getBytes(f13401b);

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    /* renamed from: a */
    protected Bitmap mo27766a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m27847b(eVar, bitmap, i, i2);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return obj instanceof FitCenter;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f13965c.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f13966d);
    }
}
