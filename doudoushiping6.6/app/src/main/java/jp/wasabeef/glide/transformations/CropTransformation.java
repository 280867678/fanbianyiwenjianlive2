package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class CropTransformation extends AbstractC19093a {

    /* renamed from: a */
    private static final int f59640a = 1;

    /* renamed from: b */
    private static final String f59641b = "jp.wasabeef.glide.transformations.CropTransformation.1";

    /* renamed from: c */
    private static final byte[] f59642c = f59641b.getBytes(CHARSET);

    /* renamed from: d */
    private int f59643d;

    /* renamed from: e */
    private int f59644e;

    /* renamed from: f */
    private CropType f59645f;

    /* loaded from: classes.dex */
    public enum CropType {
        TOP,
        CENTER,
        BOTTOM
    }

    public CropTransformation(int i, int i2) {
        this(i, i2, CropType.CENTER);
    }

    public CropTransformation(int i, int i2, CropType cropType) {
        this.f59645f = CropType.CENTER;
        this.f59643d = i;
        this.f59644e = i2;
        this.f59645f = cropType;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a
    protected Bitmap transform(@AbstractC0208af Context context, @AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        int i3 = this.f59643d;
        if (i3 == 0) {
            i3 = bitmap.getWidth();
        }
        this.f59643d = i3;
        int i4 = this.f59644e;
        if (i4 == 0) {
            i4 = bitmap.getHeight();
        }
        this.f59644e = i4;
        Bitmap bitmap2 = bitmapPool.get(this.f59643d, this.f59644e, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmap2.setHasAlpha(true);
        float max = Math.max(this.f59643d / bitmap.getWidth(), this.f59644e / bitmap.getHeight());
        float width = bitmap.getWidth() * max;
        float height = max * bitmap.getHeight();
        float f = (this.f59643d - width) / 2.0f;
        float a = m14613a(height);
        new Canvas(bitmap2).drawBitmap(bitmap, (Rect) null, new RectF(f, a, width + f, height + a), (Paint) null);
        return bitmap2;
    }

    public String toString() {
        return "CropTransformation(width=" + this.f59643d + ", height=" + this.f59644e + ", cropType=" + this.f59645f + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof CropTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59641b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59642c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: jp.wasabeef.glide.transformations.CropTransformation$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C190871 {

        /* renamed from: a */
        static final /* synthetic */ int[] f59646a = new int[CropType.values().length];

        static {
            try {
                f59646a[CropType.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59646a[CropType.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59646a[CropType.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private float m14613a(float f) {
        int i = C190871.f59646a[this.f59645f.ordinal()];
        if (i == 1) {
            return 0.0f;
        }
        if (i == 2) {
            return (this.f59644e - f) / 2.0f;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.f59644e - f;
    }
}
