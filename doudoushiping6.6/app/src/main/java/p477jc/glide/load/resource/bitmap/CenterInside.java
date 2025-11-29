package p477jc.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import java.security.MessageDigest;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;

/* renamed from: jc.glide.load.resource.bitmap.CenterInside */
/* loaded from: classes.dex */
public class CenterInside extends BitmapTransformation {

    /* renamed from: ID */
    private static final String f59568ID = "CenterInside";
    private static final byte[] ID_BYTES = f59568ID.getBytes(CHARSET);

    @Override // p477jc.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap transform(@AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        return TransformationUtils.centerInside(bitmapPool, bitmap, i, i2);
    }

    @Override // p477jc.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof CenterInside;
    }

    @Override // p477jc.glide.load.Key
    public int hashCode() {
        return f59568ID.hashCode();
    }

    @Override // p477jc.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
        messageDigest.update(ID_BYTES);
    }
}
