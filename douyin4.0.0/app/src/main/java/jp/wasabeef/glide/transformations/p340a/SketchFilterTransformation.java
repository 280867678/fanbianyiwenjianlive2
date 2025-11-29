package jp.wasabeef.glide.transformations.p340a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageSketchFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.h */
/* loaded from: classes2.dex */
public class SketchFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f35318c = 1;

    /* renamed from: d */
    private static final String f35319d = "jp.wasabeef.glide.transformations.gpu.SketchFilterTransformation.1";

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation
    public String toString() {
        return "SketchFilterTransformation()";
    }

    public SketchFilterTransformation() {
        super(new GPUImageSketchFilter());
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return obj instanceof SketchFilterTransformation;
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35319d.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f35319d.getBytes(f13401b));
    }
}
