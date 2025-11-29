package jp.wasabeef.glide.transformations.p313a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageToonFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.j */
/* loaded from: classes2.dex */
public class ToonFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f31813c = 1;

    /* renamed from: d */
    private static final String f31814d = "jp.wasabeef.glide.transformations.gpu.ToonFilterTransformation.1";

    /* renamed from: e */
    private float f31815e;

    /* renamed from: f */
    private float f31816f;

    public ToonFilterTransformation() {
        this(0.2f, 10.0f);
    }

    public ToonFilterTransformation(float f, float f2) {
        super(new GPUImageToonFilter());
        this.f31815e = f;
        this.f31816f = f2;
        GPUImageToonFilter gPUImageToonFilter = (GPUImageToonFilter) m3944a();
        gPUImageToonFilter.setThreshold(this.f31815e);
        gPUImageToonFilter.setQuantizationLevels(this.f31816f);
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation
    public String toString() {
        return "ToonFilterTransformation(threshold=" + this.f31815e + ",quantizationLevels=" + this.f31816f + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof ToonFilterTransformation) {
            ToonFilterTransformation jVar = (ToonFilterTransformation) obj;
            if (jVar.f31815e == this.f31815e && jVar.f31816f == this.f31816f) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31814d.hashCode() + ((int) (this.f31815e * 1000.0f)) + ((int) (this.f31816f * 10.0f));
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31814d + this.f31815e + this.f31816f).getBytes(f11657b));
    }
}
