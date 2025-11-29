package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.support.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

public class GrayscaleTransformation extends BitmapTransformation {
    private static final String ID = "com.slzhibo.library.utils.transformations.GrayscaleTransformation.1";
    private static final int VERSION = 1;

    public String toString() {
        return "GrayscaleTransformation()";
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.transformations.BitmapTransformation
    public Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        Bitmap bitmap2 = bitmapPool.get(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap2);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmap2;
    }

    @Override // com.bumptech.glide.load.Key, com.slzhibo.library.utils.transformations.BitmapTransformation
    public boolean equals(Object obj) {
        return obj instanceof GrayscaleTransformation;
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
