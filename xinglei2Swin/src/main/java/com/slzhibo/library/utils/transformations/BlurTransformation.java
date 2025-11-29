package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.slzhibo.library.utils.transformations.internal.FastBlur;
import java.security.MessageDigest;

public class BlurTransformation extends BitmapTransformation {
    private static int DEFAULT_DOWN_SAMPLING = 1;
    private static final String ID = "com.slzhibo.library.utils.transformations.BlurTransformation.1";
    private static int MAX_RADIUS = 25;
    private static final int VERSION = 1;
    private int radius;
    private int sampling;

    public BlurTransformation() {
        this(MAX_RADIUS, DEFAULT_DOWN_SAMPLING);
    }

    public BlurTransformation(int i) {
        this(i, DEFAULT_DOWN_SAMPLING);
    }

    public BlurTransformation(int i, int i2) {
        this.radius = i;
        this.sampling = i2;
    }

    protected Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        context = bitmap.getWidth();
        i = bitmap.getHeight();
        i2 = this.sampling;
        context = bitmapPool.get(context / i2, i / i2, Config.ARGB_8888);
        bitmapPool = new Canvas(context);
        i = this.sampling;
        bitmapPool.scale(1065353216 / ((float) i), 1.0f / ((float) i));
        i = new Paint();
        i.setFlags(2);
        bitmapPool.drawBitmap(bitmap, 0.0f, 0.0f, i);
        return FastBlur.blur(context, this.radius, true);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BlurTransformation(radius=");
        stringBuilder.append(this.radius);
        stringBuilder.append(", sampling=");
        stringBuilder.append(this.sampling);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof BlurTransformation) {
            BlurTransformation blurTransformation = (BlurTransformation) obj;
            if (blurTransformation.radius == this.radius && blurTransformation.sampling == this.sampling) {
                return true;
            }
        }
        return null;
    }

    public int hashCode() {
        return (ID.hashCode() + (this.radius * 1000)) + (this.sampling * 10);
    }

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ID);
        stringBuilder.append(this.radius);
        stringBuilder.append(this.sampling);
        messageDigest.update(stringBuilder.toString().getBytes(Key.CHARSET));
    }
}
