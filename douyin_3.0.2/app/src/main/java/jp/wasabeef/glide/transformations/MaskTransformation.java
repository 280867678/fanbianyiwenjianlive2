package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.p314b.C5927d;

/* renamed from: jp.wasabeef.glide.transformations.h */
/* loaded from: classes2.dex */
public class MaskTransformation extends AbstractC5926a {

    /* renamed from: c */
    private static final int f31845c = 1;

    /* renamed from: d */
    private static final String f31846d = "jp.wasabeef.glide.transformations.MaskTransformation.1";

    /* renamed from: e */
    private static Paint f31847e = new Paint();

    /* renamed from: f */
    private int f31848f;

    static {
        f31847e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public MaskTransformation(int i) {
        this.f31848f = i;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a
    /* renamed from: a */
    protected Bitmap mo3939a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap a = eVar.mo25071a(width, height, Bitmap.Config.ARGB_8888);
        a.setHasAlpha(true);
        Drawable a2 = C5927d.m3940a(context.getApplicationContext(), this.f31848f);
        Canvas canvas = new Canvas(a);
        a2.setBounds(0, 0, width, height);
        a2.draw(canvas);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, f31847e);
        return a;
    }

    public String toString() {
        return "MaskTransformation(maskId=" + this.f31848f + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof MaskTransformation) && ((MaskTransformation) obj).f31848f == this.f31848f;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31846d.hashCode() + (this.f31848f * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31846d + this.f31848f).getBytes(f11657b));
    }
}
