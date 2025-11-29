package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.security.MessageDigest;

@Deprecated
public class CropCircleTransformation extends BitmapTransformation {
    private static final String ID = "com.slzhibo.library.utils.transformations.CropCircleTransformation.1";
    private static final int VERSION = 1;

    public String toString() {
        return "CropCircleTransformation()";
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.transformations.BitmapTransformation
    public Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.circleCrop(bitmapPool, bitmap, i, i2);
    }

    @Override // com.bumptech.glide.load.Key, com.slzhibo.library.utils.transformations.BitmapTransformation
    public boolean equals(Object obj) {
        return obj instanceof CropCircleTransformation;
    }

    @Override // com.bumptech.glide.load.Key, com.slzhibo.library.utils.transformations.BitmapTransformation
    public int hashCode() {
        return ID.hashCode();
    }

    @Override // com.bumptech.glide.load.Key, com.slzhibo.library.utils.transformations.BitmapTransformation
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ID.getBytes(CHARSET));
    }
}
