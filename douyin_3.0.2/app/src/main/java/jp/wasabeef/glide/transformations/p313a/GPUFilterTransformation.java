package jp.wasabeef.glide.transformations.p313a;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImage;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageFilter;
import jp.wasabeef.glide.transformations.AbstractC5926a;

/* renamed from: jp.wasabeef.glide.transformations.a.c */
/* loaded from: classes2.dex */
public class GPUFilterTransformation extends AbstractC5926a {

    /* renamed from: c */
    private static final int f31791c = 1;

    /* renamed from: d */
    private static final String f31792d = "jp.wasabeef.glide.transformations.gpu.GPUFilterTransformation.1";

    /* renamed from: e */
    private static final byte[] f31793e = f31792d.getBytes(f11657b);

    /* renamed from: f */
    private GPUImageFilter f31794f;

    public GPUFilterTransformation(GPUImageFilter gPUImageFilter) {
        this.f31794f = gPUImageFilter;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a
    /* renamed from: a */
    protected Bitmap mo3939a(@NonNull Context context, @NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        GPUImage gPUImage = new GPUImage(context);
        gPUImage.setImage(bitmap);
        gPUImage.setFilter(this.f31794f);
        return gPUImage.getBitmapWithFilterApplied();
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: a */
    public <T> T m3944a() {
        return (T) this.f31794f;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof GPUFilterTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31792d.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f31793e);
    }
}
