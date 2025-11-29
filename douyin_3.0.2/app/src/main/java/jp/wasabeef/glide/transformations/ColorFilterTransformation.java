package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: jp.wasabeef.glide.transformations.d */
/* loaded from: classes2.dex */
public class ColorFilterTransformation extends AbstractC5926a {

    /* renamed from: c */
    private static final int f31835c = 1;

    /* renamed from: d */
    private static final String f31836d = "jp.wasabeef.glide.transformations.ColorFilterTransformation.1";

    /* renamed from: e */
    private int f31837e;

    public ColorFilterTransformation(int i) {
        this.f31837e = i;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a
    /* renamed from: a */
    protected Bitmap mo3939a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        Bitmap a = eVar.mo25071a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColorFilter(new PorterDuffColorFilter(this.f31837e, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return a;
    }

    public String toString() {
        return "ColorFilterTransformation(color=" + this.f31837e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof ColorFilterTransformation) && ((ColorFilterTransformation) obj).f31837e == this.f31837e;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31836d.hashCode() + (this.f31837e * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31836d + this.f31837e).getBytes(f11657b));
    }
}
