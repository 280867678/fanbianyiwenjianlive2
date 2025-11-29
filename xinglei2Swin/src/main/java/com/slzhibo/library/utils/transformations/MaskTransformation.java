package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.slzhibo.library.utils.transformations.internal.Utils;
import java.security.MessageDigest;

public class MaskTransformation extends BitmapTransformation {
    private static final String ID = "com.slzhibo.library.utils.transformations.MaskTransformation.1";
    private static final int VERSION = 1;
    private static Paint paint = new Paint();
    private int maskId;

    static {
        paint.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
    }

    public MaskTransformation(int i) {
        this.maskId = i;
    }

    protected Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        i = bitmap.getWidth();
        i2 = bitmap.getHeight();
        bitmapPool = bitmapPool.get(i, i2, Config.ARGB_8888);
        bitmapPool.setHasAlpha(true);
        context = Utils.getMaskDrawable(context.getApplicationContext(), this.maskId);
        Canvas canvas = new Canvas(bitmapPool);
        context.setBounds(0, 0, i, i2);
        context.draw(canvas);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapPool;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaskTransformation(maskId=");
        stringBuilder.append(this.maskId);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        return ((obj instanceof MaskTransformation) && ((MaskTransformation) obj).maskId == this.maskId) ? true : null;
    }

    public int hashCode() {
        return ID.hashCode() + (this.maskId * 10);
    }

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ID);
        stringBuilder.append(this.maskId);
        messageDigest.update(stringBuilder.toString().getBytes(Key.CHARSET));
    }
}
