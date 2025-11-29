package jp.wasabeef.glide.transformations.p313a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageBrightnessFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.a */
/* loaded from: classes2.dex */
public class BrightnessFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f31785c = 1;

    /* renamed from: d */
    private static final String f31786d = "jp.wasabeef.glide.transformations.gpu.BrightnessFilterTransformation.1";

    /* renamed from: e */
    private float f31787e;

    public BrightnessFilterTransformation() {
        this(0.0f);
    }

    public BrightnessFilterTransformation(float f) {
        super(new GPUImageBrightnessFilter());
        this.f31787e = f;
        ((GPUImageBrightnessFilter) m3944a()).setBrightness(this.f31787e);
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation
    public String toString() {
        return "BrightnessFilterTransformation(brightness=" + this.f31787e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof BrightnessFilterTransformation) && ((BrightnessFilterTransformation) obj).f31787e == this.f31787e;
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31786d.hashCode() + ((int) ((this.f31787e + 1.0f) * 10.0f));
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31786d + this.f31787e).getBytes(f11657b));
    }
}
