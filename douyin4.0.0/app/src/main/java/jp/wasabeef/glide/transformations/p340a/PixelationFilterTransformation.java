package jp.wasabeef.glide.transformations.p340a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImagePixelationFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.f */
/* loaded from: classes2.dex */
public class PixelationFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f35312c = 1;

    /* renamed from: d */
    private static final String f35313d = "jp.wasabeef.glide.transformations.gpu.PixelationFilterTransformation.1";

    /* renamed from: e */
    private float f35314e;

    public PixelationFilterTransformation() {
        this(10.0f);
    }

    public PixelationFilterTransformation(float f) {
        super(new GPUImagePixelationFilter());
        this.f35314e = f;
        ((GPUImagePixelationFilter) m3948a()).setPixel(this.f35314e);
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation
    public String toString() {
        return "PixelationFilterTransformation(pixel=" + this.f35314e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return obj instanceof PixelationFilterTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35313d.hashCode() + ((int) (this.f35314e * 10.0f));
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35313d + this.f35314e).getBytes(f13401b));
    }
}
