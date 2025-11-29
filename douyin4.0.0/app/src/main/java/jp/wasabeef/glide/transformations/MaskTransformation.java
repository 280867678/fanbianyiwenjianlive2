package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.p341b.C6992d;

/* renamed from: jp.wasabeef.glide.transformations.h */
/* loaded from: classes2.dex */
public class MaskTransformation extends AbstractC6991a {

    /* renamed from: c */
    private static final int f35357c = 1;

    /* renamed from: d */
    private static final String f35358d = "jp.wasabeef.glide.transformations.MaskTransformation.1";

    /* renamed from: e */
    private static Paint f35359e = new Paint();

    /* renamed from: f */
    private int f35360f;

    static {
        f35359e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public MaskTransformation(int i) {
        this.f35360f = i;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a
    /* renamed from: a */
    protected Bitmap mo3943a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap a = eVar.mo28204a(width, height, Bitmap.Config.ARGB_8888);
        a.setHasAlpha(true);
        Drawable a2 = C6992d.m3944a(context.getApplicationContext(), this.f35360f);
        Canvas canvas = new Canvas(a);
        a2.setBounds(0, 0, width, height);
        a2.draw(canvas);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, f35359e);
        return a;
    }

    public String toString() {
        return "MaskTransformation(maskId=" + this.f35360f + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return (obj instanceof MaskTransformation) && ((MaskTransformation) obj).f35360f == this.f35360f;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35358d.hashCode() + (this.f35360f * 10);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35358d + this.f35360f).getBytes(f13401b));
    }
}
