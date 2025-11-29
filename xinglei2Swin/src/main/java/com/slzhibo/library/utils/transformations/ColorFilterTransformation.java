package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

public class ColorFilterTransformation extends BitmapTransformation {
    private static final String ID = "com.slzhibo.library.utils.transformations.ColorFilterTransformation.1";
    private static final int VERSION = 1;
    private int color;

    public ColorFilterTransformation(int i) {
        this.color = i;
    }

    protected Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        context = bitmapPool.get(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig() != 0 ? bitmap.getConfig() : Config.ARGB_8888);
        bitmapPool = new Canvas(context);
        i = new Paint();
        i.setAntiAlias(1);
        i.setColorFilter(new PorterDuffColorFilter(this.color, Mode.SRC_ATOP));
        bitmapPool.drawBitmap(bitmap, 0.0f, 0.0f, i);
        return context;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ColorFilterTransformation(color=");
        stringBuilder.append(this.color);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        return ((obj instanceof ColorFilterTransformation) && ((ColorFilterTransformation) obj).color == this.color) ? true : null;
    }

    public int hashCode() {
        return ID.hashCode() + (this.color * 10);
    }

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ID);
        stringBuilder.append(this.color);
        messageDigest.update(stringBuilder.toString().getBytes(Key.CHARSET));
    }
}
