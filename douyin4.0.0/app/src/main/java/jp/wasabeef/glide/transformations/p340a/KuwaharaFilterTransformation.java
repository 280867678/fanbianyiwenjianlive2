package jp.wasabeef.glide.transformations.p340a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageKuwaharaFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.e */
/* loaded from: classes2.dex */
public class KuwaharaFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f35309c = 1;

    /* renamed from: d */
    private static final String f35310d = "jp.wasabeef.glide.transformations.gpu.KuwaharaFilterTransformation.1";

    /* renamed from: e */
    private int f35311e;

    public KuwaharaFilterTransformation() {
        this(25);
    }

    public KuwaharaFilterTransformation(int i) {
        super(new GPUImageKuwaharaFilter());
        this.f35311e = i;
        ((GPUImageKuwaharaFilter) m3948a()).setRadius(this.f35311e);
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation
    public String toString() {
        return "KuwaharaFilterTransformation(radius=" + this.f35311e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return obj instanceof KuwaharaFilterTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35310d.hashCode() + (this.f35311e * 10);
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35310d + this.f35311e).getBytes(f13401b));
    }
}
