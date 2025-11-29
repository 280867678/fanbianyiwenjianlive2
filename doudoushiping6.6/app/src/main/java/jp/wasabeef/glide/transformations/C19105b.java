package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.p493b.C19106a;

/* renamed from: jp.wasabeef.glide.transformations.b */
/* loaded from: classes.dex */
public class C19105b extends AbstractC19093a {

    /* renamed from: a */
    private static final int f59705a = 1;

    /* renamed from: b */
    private static final String f59706b = "jp.wasabeef.glide.transformations.BlurTransformation.1";

    /* renamed from: c */
    private static final byte[] f59707c = f59706b.getBytes(CHARSET);

    /* renamed from: d */
    private static int f59708d = 25;

    /* renamed from: e */
    private static int f59709e = 1;

    /* renamed from: f */
    private int f59710f;

    /* renamed from: g */
    private int f59711g;

    public C19105b() {
        this(f59708d, f59709e);
    }

    public C19105b(int i) {
        this(i, f59709e);
    }

    public C19105b(int i, int i2) {
        this.f59710f = i;
        this.f59711g = i2;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a
    protected Bitmap transform(@AbstractC0208af Context context, @AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f59711g;
        Bitmap bitmap2 = bitmapPool.get(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap2);
        int i4 = this.f59711g;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return C19106a.m14596a(bitmap2, this.f59710f, true);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f59710f + ", sampling=" + this.f59711g + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19105b;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59706b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59707c);
    }
}
