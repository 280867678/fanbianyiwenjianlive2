package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.p314b.FastBlur;

/* renamed from: jp.wasabeef.glide.transformations.b */
/* loaded from: classes2.dex */
public class BlurTransformation extends AbstractC5926a {

    /* renamed from: c */
    private static final int f31823c = 1;

    /* renamed from: d */
    private static final String f31824d = "jp.wasabeef.glide.transformations.BlurTransformation.1";

    /* renamed from: e */
    private static int f31825e = 25;

    /* renamed from: f */
    private static int f31826f = 1;

    /* renamed from: g */
    private int f31827g;

    /* renamed from: h */
    private int f31828h;

    public BlurTransformation() {
        this(f31825e, f31826f);
    }

    public BlurTransformation(int i) {
        this(i, f31826f);
    }

    public BlurTransformation(int i, int i2) {
        this.f31827g = i;
        this.f31828h = i2;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a
    /* renamed from: a */
    protected Bitmap mo3939a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f31828h;
        Bitmap a = eVar.mo25071a(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a);
        int i4 = this.f31828h;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return FastBlur.m3943a(a, this.f31827g, true);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f31827g + ", sampling=" + this.f31828h + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof BlurTransformation) {
            BlurTransformation bVar = (BlurTransformation) obj;
            if (bVar.f31827g == this.f31827g && bVar.f31828h == this.f31828h) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31824d.hashCode() + (this.f31827g * 1000) + (this.f31828h * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31824d + this.f31827g + this.f31828h).getBytes(f11657b));
    }
}
