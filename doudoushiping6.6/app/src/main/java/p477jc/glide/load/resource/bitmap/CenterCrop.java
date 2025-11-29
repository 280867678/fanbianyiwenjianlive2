package p477jc.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import java.security.MessageDigest;
import p477jc.glide.load.Key;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;

/* renamed from: jc.glide.load.resource.bitmap.CenterCrop */
/* loaded from: classes.dex */
public class CenterCrop extends BitmapTransformation {

    /* renamed from: ID */
    private static final String f59567ID = "CenterCrop";
    private static final byte[] ID_BYTES = f59567ID.getBytes(Key.CHARSET);

    @Override // p477jc.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap transform(@AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        return TransformationUtils.centerCrop(bitmapPool, bitmap, i, i2);
    }

    @Override // p477jc.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof CenterCrop;
    }

    @Override // p477jc.glide.load.Key
    public int hashCode() {
        return f59567ID.hashCode();
    }

    @Override // p477jc.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
        messageDigest.update(ID_BYTES);
    }
}
