package jp.wasabeef.glide.transformations.p492a;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImage;
import jp.co.cyberagent.android.gpuimage.GPUImageFilter;
import jp.wasabeef.glide.transformations.AbstractC19093a;

/* renamed from: jp.wasabeef.glide.transformations.a.c */
/* loaded from: classes.dex */
public class C19096c extends AbstractC19093a {

    /* renamed from: a */
    private static final int f59665a = 1;

    /* renamed from: b */
    private static final String f59666b = "jp.wasabeef.glide.transformations.gpu.GPUFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59667c = f59666b.getBytes(CHARSET);

    /* renamed from: d */
    private GPUImageFilter f59668d;

    public C19096c(GPUImageFilter gPUImageFilter) {
        this.f59668d = gPUImageFilter;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a
    protected Bitmap transform(@AbstractC0208af Context context, @AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af Bitmap bitmap, int i, int i2) {
        GPUImage gPUImage = new GPUImage(context);
        gPUImage.setImage(bitmap);
        gPUImage.setFilter(this.f59668d);
        return gPUImage.getBitmapWithFilterApplied();
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: a */
    public <T> T m14597a() {
        return (T) this.f59668d;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19096c;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59666b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59667c);
    }
}
