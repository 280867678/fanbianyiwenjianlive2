package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.security.MessageDigest;

/* renamed from: jp.wasabeef.glide.transformations.f */
/* loaded from: classes.dex */
public class C19112f extends AbstractC19093a {

    /* renamed from: a */
    private static final int f59725a = 1;

    /* renamed from: b */
    private static final String f59726b = "jp.wasabeef.glide.transformations.CropSquareTransformation.1";

    /* renamed from: c */
    private static final byte[] f59727c = f59726b.getBytes(CHARSET);

    /* renamed from: d */
    private int f59728d;

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a
    protected Bitmap transform(@AbstractC0208af Context context, @AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        this.f59728d = Math.max(i, i2);
        int i3 = this.f59728d;
        return TransformationUtils.centerCrop(bitmapPool, bitmap, i3, i3);
    }

    public String toString() {
        return "CropSquareTransformation(size=" + this.f59728d + ")";
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19112f;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59726b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59727c);
    }
}
