package jp.wasabeef.glide.transformations.p340a;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImage;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageFilter;
import jp.wasabeef.glide.transformations.AbstractC6991a;

/* renamed from: jp.wasabeef.glide.transformations.a.c */
/* loaded from: classes2.dex */
public class GPUFilterTransformation extends AbstractC6991a {

    /* renamed from: c */
    private static final int f35303c = 1;

    /* renamed from: d */
    private static final String f35304d = "jp.wasabeef.glide.transformations.gpu.GPUFilterTransformation.1";

    /* renamed from: e */
    private static final byte[] f35305e = f35304d.getBytes(f13401b);

    /* renamed from: f */
    private GPUImageFilter f35306f;

    public GPUFilterTransformation(GPUImageFilter gPUImageFilter) {
        this.f35306f = gPUImageFilter;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a
    /* renamed from: a */
    protected Bitmap mo3943a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        GPUImage gPUImage = new GPUImage(context);
        gPUImage.setImage(bitmap);
        gPUImage.setFilter(this.f35306f);
        return gPUImage.getBitmapWithFilterApplied();
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: a */
    public <T> T m3948a() {
        return (T) this.f35306f;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return obj instanceof GPUFilterTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35304d.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f35305e);
    }
}
