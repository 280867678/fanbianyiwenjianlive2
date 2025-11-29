package com.seven.movie.commonsdk.imgaEngine.config;

import android.graphics.Bitmap;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.jess.arms.utils.FastBlur;
import java.security.MessageDigest;

public class BlurTransformation extends BitmapTransformation {
    public static final int DEFAULT_RADIUS = 15;
    private static final String ID = "com.seven.movie.commonsdk.imgaEngine.config.BlurTransformation";
    private static final byte[] ID_BYTES = ID.getBytes(Key.CHARSET);
    private int mRadius = 15;

    public BlurTransformation(@IntRange(from = 0) int i) {
        this.mRadius = i;
    }

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ID_BYTES);
    }

    protected Bitmap transform(@NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        return FastBlur.doBlur(bitmap, this.mRadius, 1);
    }

    public boolean equals(Object obj) {
        return obj instanceof BlurTransformation;
    }

    public int hashCode() {
        return ID.hashCode();
    }
}
