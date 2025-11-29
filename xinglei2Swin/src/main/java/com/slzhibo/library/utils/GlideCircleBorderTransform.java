package com.slzhibo.library.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Shader.TileMode;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.slzhibo.library.utils.transformations.BitmapTransformation;
import java.security.MessageDigest;

public class GlideCircleBorderTransform extends BitmapTransformation {
    private final String ID = GlideCircleBorderTransform.class.getName();
    private float borderWidth;
    private Paint mBorderPaint;

    public GlideCircleBorderTransform(float f, int i) {
        this.borderWidth = f;
        this.mBorderPaint = new Paint();
        this.mBorderPaint.setColor(i);
        this.mBorderPaint.setStyle(Style.STROKE);
        this.mBorderPaint.setAntiAlias(true);
        this.mBorderPaint.setStrokeWidth(f);
        this.mBorderPaint.setDither(true);
    }

    protected Bitmap transform(Context context, BitmapPool bitmapPool, Bitmap bitmap, int i, int i2) {
        return circleCrop(bitmapPool, bitmap);
    }

    private Bitmap circleCrop(BitmapPool bitmapPool, Bitmap bitmap) {
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        bitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - min) / 2, (bitmap.getHeight() - min) / 2, min, min);
        bitmapPool = bitmapPool.get(min, min, Config.ARGB_8888);
        if (bitmapPool == null) {
            bitmapPool = Bitmap.createBitmap(min, min, Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmapPool);
        Paint paint = new Paint();
        TileMode tileMode = TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        bitmap = ((float) min) / 1073741824;
        canvas.drawCircle(bitmap, bitmap, bitmap, paint);
        canvas.drawCircle(bitmap, bitmap, bitmap - (this.borderWidth / 2.0f), this.mBorderPaint);
        return bitmapPool;
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.ID.getBytes(Key.CHARSET));
    }

    public boolean equals(Object obj) {
        return obj instanceof GlideCircleBorderTransform;
    }

    public int hashCode() {
        return this.ID.hashCode();
    }
}
