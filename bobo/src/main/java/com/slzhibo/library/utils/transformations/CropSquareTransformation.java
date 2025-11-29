package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.security.MessageDigest;

public class CropSquareTransformation extends BitmapTransformation {
    private static final String ID = "com.slzhibo.library.utils.transformations.CropSquareTransformation.1";
    private static final int VERSION = 1;
    private int size;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.transformations.BitmapTransformation
    public Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        this.size = Math.max(i, i2);
        int i3 = this.size;
        return TransformationUtils.centerCrop(bitmapPool, bitmap, i3, i3);
    }

    public String toString() {
        return "CropSquareTransformation(size=" + this.size + ")";
    }

    @Override // com.bumptech.glide.load.Key, com.slzhibo.library.utils.transformations.BitmapTransformation
    public boolean equals(Object obj) {
        return (obj instanceof CropSquareTransformation) && ((CropSquareTransformation) obj).size == this.size;
    }

    @Override // com.bumptech.glide.load.Key, com.slzhibo.library.utils.transformations.BitmapTransformation
    public int hashCode() {
        return ID.hashCode() + (this.size * 10);
    }

    @Override // com.bumptech.glide.load.Key, com.slzhibo.library.utils.transformations.BitmapTransformation
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((ID + this.size).getBytes(CHARSET));
    }
}
