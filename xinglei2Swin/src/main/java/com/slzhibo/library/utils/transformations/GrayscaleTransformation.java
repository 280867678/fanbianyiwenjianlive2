package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

public class GrayscaleTransformation extends BitmapTransformation {
    private static final String ID = "com.slzhibo.library.utils.transformations.GrayscaleTransformation.1";
    private static final int VERSION = 1;

    public String toString() {
        return "GrayscaleTransformation()";
    }

    protected Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        context = bitmapPool.get(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig() != 0 ? bitmap.getConfig() : Config.ARGB_8888);
        bitmapPool = new Canvas(context);
        i = new ColorMatrix();
        i.setSaturation(0.0f);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(i));
        bitmapPool.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return context;
    }

    public boolean equals(Object obj) {
        return obj instanceof GrayscaleTransformation;
    }

    public int hashCode() {
        return ID.hashCode();
    }

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ID.getBytes(Key.CHARSET));
    }
}
