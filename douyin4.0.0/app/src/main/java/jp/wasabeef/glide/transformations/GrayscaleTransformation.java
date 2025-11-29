package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: jp.wasabeef.glide.transformations.g */
/* loaded from: classes2.dex */
public class GrayscaleTransformation extends AbstractC6991a {

    /* renamed from: c */
    private static final int f35355c = 1;

    /* renamed from: d */
    private static final String f35356d = "jp.wasabeef.glide.transformations.GrayscaleTransformation.1";

    public String toString() {
        return "GrayscaleTransformation()";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a
    /* renamed from: a */
    protected Bitmap mo3943a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        Bitmap a = eVar.mo28204a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return a;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return obj instanceof GrayscaleTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35356d.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f35356d.getBytes(f13401b));
    }
}
