package jp.wasabeef.glide.transformations.p313a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageSketchFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.h */
/* loaded from: classes2.dex */
public class SketchFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f31806c = 1;

    /* renamed from: d */
    private static final String f31807d = "jp.wasabeef.glide.transformations.gpu.SketchFilterTransformation.1";

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation
    public String toString() {
        return "SketchFilterTransformation()";
    }

    public SketchFilterTransformation() {
        super(new GPUImageSketchFilter());
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof SketchFilterTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31807d.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f31807d.getBytes(f11657b));
    }
}
