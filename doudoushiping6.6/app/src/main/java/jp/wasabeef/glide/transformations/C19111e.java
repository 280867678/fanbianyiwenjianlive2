package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.security.MessageDigest;

@Deprecated
/* renamed from: jp.wasabeef.glide.transformations.e */
/* loaded from: classes.dex */
public class C19111e extends AbstractC19093a {

    /* renamed from: a */
    private static final int f59722a = 1;

    /* renamed from: b */
    private static final String f59723b = "jp.wasabeef.glide.transformations.CropCircleTransformation.1";

    /* renamed from: c */
    private static final byte[] f59724c = f59723b.getBytes(CHARSET);

    public String toString() {
        return "CropCircleTransformation()";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a
    protected Bitmap transform(@AbstractC0208af Context context, @AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        return TransformationUtils.circleCrop(bitmapPool, bitmap, i, i2);
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19111e;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59723b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59724c);
    }
}
