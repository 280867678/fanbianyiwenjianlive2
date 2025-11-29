package jp.wasabeef.glide.transformations.p313a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageContrastFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.b */
/* loaded from: classes2.dex */
public class ContrastFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f31788c = 1;

    /* renamed from: d */
    private static final String f31789d = "jp.wasabeef.glide.transformations.gpu.ContrastFilterTransformation.1";

    /* renamed from: e */
    private float f31790e;

    public ContrastFilterTransformation() {
        this(1.0f);
    }

    public ContrastFilterTransformation(float f) {
        super(new GPUImageContrastFilter());
        this.f31790e = f;
        ((GPUImageContrastFilter) m3944a()).setContrast(this.f31790e);
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation
    public String toString() {
        return "ContrastFilterTransformation(contrast=" + this.f31790e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof ContrastFilterTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31789d.hashCode() + ((int) (this.f31790e * 10.0f));
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31789d + this.f31790e).getBytes(f11657b));
    }
}
