package p477jc.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import java.security.MessageDigest;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;

/* renamed from: jc.glide.load.resource.bitmap.CircleCrop */
/* loaded from: classes.dex */
public class CircleCrop extends BitmapTransformation {

    /* renamed from: ID */
    private static final String f59569ID = "CircleCrop.1";
    private static final byte[] ID_BYTES = f59569ID.getBytes(CHARSET);
    private static final int VERSION = 1;

    @Override // p477jc.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap transform(@AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        return TransformationUtils.circleCrop(bitmapPool, bitmap, i, i2);
    }

    @Override // p477jc.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof CircleCrop;
    }

    @Override // p477jc.glide.load.Key
    public int hashCode() {
        return f59569ID.hashCode();
    }

    @Override // p477jc.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
        messageDigest.update(ID_BYTES);
    }
}
