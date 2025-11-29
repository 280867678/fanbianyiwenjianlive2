package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: jp.wasabeef.glide.transformations.d */
/* loaded from: classes2.dex */
public class ColorFilterTransformation extends AbstractC6991a {

    /* renamed from: c */
    private static final int f35347c = 1;

    /* renamed from: d */
    private static final String f35348d = "jp.wasabeef.glide.transformations.ColorFilterTransformation.1";

    /* renamed from: e */
    private int f35349e;

    public ColorFilterTransformation(int i) {
        this.f35349e = i;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a
    /* renamed from: a */
    protected Bitmap mo3943a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        Bitmap a = eVar.mo28204a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColorFilter(new PorterDuffColorFilter(this.f35349e, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return a;
    }

    public String toString() {
        return "ColorFilterTransformation(color=" + this.f35349e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return (obj instanceof ColorFilterTransformation) && ((ColorFilterTransformation) obj).f35349e == this.f35349e;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35348d.hashCode() + (this.f35349e * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35348d + this.f35349e).getBytes(f13401b));
    }
}
