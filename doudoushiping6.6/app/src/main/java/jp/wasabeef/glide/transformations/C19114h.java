package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.p493b.C19108c;

/* renamed from: jp.wasabeef.glide.transformations.h */
/* loaded from: classes.dex */
public class C19114h extends AbstractC19093a {

    /* renamed from: a */
    private static final int f59732a = 1;

    /* renamed from: b */
    private static final String f59733b = "jp.wasabeef.glide.transformations.MaskTransformation.1";

    /* renamed from: c */
    private static final byte[] f59734c = f59733b.getBytes(CHARSET);

    /* renamed from: d */
    private static Paint f59735d = new Paint();

    /* renamed from: e */
    private int f59736e;

    static {
        f59735d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public C19114h(int i) {
        this.f59736e = i;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a
    protected Bitmap transform(@AbstractC0208af Context context, @AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmap2 = bitmapPool.get(width, height, Bitmap.Config.ARGB_8888);
        bitmap2.setHasAlpha(true);
        Drawable a = C19108c.m14594a(context.getApplicationContext(), this.f59736e);
        Canvas canvas = new Canvas(bitmap2);
        a.setBounds(0, 0, width, height);
        a.draw(canvas);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, f59735d);
        return bitmap2;
    }

    public String toString() {
        return "MaskTransformation(maskId=" + this.f59736e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19114h;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59733b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59734c);
    }
}
