package jp.wasabeef.glide.transformations.p340a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageColorInvertFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.d */
/* loaded from: classes2.dex */
public class InvertFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f35307c = 1;

    /* renamed from: d */
    private static final String f35308d = "jp.wasabeef.glide.transformations.gpu.InvertFilterTransformation.1";

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation
    public String toString() {
        return "InvertFilterTransformation()";
    }

    public InvertFilterTransformation() {
        super(new GPUImageColorInvertFilter());
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return obj instanceof InvertFilterTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35308d.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f35308d.getBytes(f13401b));
    }
}
