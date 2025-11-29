package jp.wasabeef.glide.transformations.p340a;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageToonFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.j */
/* loaded from: classes2.dex */
public class ToonFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f35325c = 1;

    /* renamed from: d */
    private static final String f35326d = "jp.wasabeef.glide.transformations.gpu.ToonFilterTransformation.1";

    /* renamed from: e */
    private float f35327e;

    /* renamed from: f */
    private float f35328f;

    public ToonFilterTransformation() {
        this(0.2f, 10.0f);
    }

    public ToonFilterTransformation(float f, float f2) {
        super(new GPUImageToonFilter());
        this.f35327e = f;
        this.f35328f = f2;
        GPUImageToonFilter gPUImageToonFilter = (GPUImageToonFilter) m3948a();
        gPUImageToonFilter.setThreshold(this.f35327e);
        gPUImageToonFilter.setQuantizationLevels(this.f35328f);
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation
    public String toString() {
        return "ToonFilterTransformation(threshold=" + this.f35327e + ",quantizationLevels=" + this.f35328f + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof ToonFilterTransformation) {
            ToonFilterTransformation jVar = (ToonFilterTransformation) obj;
            if (jVar.f35327e == this.f35327e && jVar.f35328f == this.f35328f) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35326d.hashCode() + ((int) (this.f35327e * 1000.0f)) + ((int) (this.f35328f * 10.0f));
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35326d + this.f35327e + this.f35328f).getBytes(f13401b));
    }
}
