package jp.wasabeef.glide.transformations.p340a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageContrastFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.b */
/* loaded from: classes2.dex */
public class ContrastFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f35300c = 1;

    /* renamed from: d */
    private static final String f35301d = "jp.wasabeef.glide.transformations.gpu.ContrastFilterTransformation.1";

    /* renamed from: e */
    private float f35302e;

    public ContrastFilterTransformation() {
        this(1.0f);
    }

    public ContrastFilterTransformation(float f) {
        super(new GPUImageContrastFilter());
        this.f35302e = f;
        ((GPUImageContrastFilter) m3948a()).setContrast(this.f35302e);
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation
    public String toString() {
        return "ContrastFilterTransformation(contrast=" + this.f35302e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return obj instanceof ContrastFilterTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35301d.hashCode() + ((int) (this.f35302e * 10.0f));
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35301d + this.f35302e).getBytes(f13401b));
    }
}
