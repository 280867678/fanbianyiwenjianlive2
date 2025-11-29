package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.security.MessageDigest;

public class CropSquareTransformation extends BitmapTransformation {
    private static final String ID = "com.slzhibo.library.utils.transformations.CropSquareTransformation.1";
    private static final int VERSION = 1;
    private int size;

    protected Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        this.size = Math.max(i, i2);
        context = this.size;
        return TransformationUtils.centerCrop(bitmapPool, bitmap, context, context);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CropSquareTransformation(size=");
        stringBuilder.append(this.size);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        return ((obj instanceof CropSquareTransformation) && ((CropSquareTransformation) obj).size == this.size) ? true : null;
    }

    public int hashCode() {
        return ID.hashCode() + (this.size * 10);
    }

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ID);
        stringBuilder.append(this.size);
        messageDigest.update(stringBuilder.toString().getBytes(Key.CHARSET));
    }
}
