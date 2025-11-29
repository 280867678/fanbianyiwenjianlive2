package jp.wasabeef.glide.transformations.p313a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageColorInvertFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.d */
/* loaded from: classes2.dex */
public class InvertFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f31795c = 1;

    /* renamed from: d */
    private static final String f31796d = "jp.wasabeef.glide.transformations.gpu.InvertFilterTransformation.1";

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation
    public String toString() {
        return "InvertFilterTransformation()";
    }

    public InvertFilterTransformation() {
        super(new GPUImageColorInvertFilter());
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof InvertFilterTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31796d.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f31796d.getBytes(f11657b));
    }
}
