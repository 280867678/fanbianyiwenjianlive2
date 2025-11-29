package jp.wasabeef.glide.transformations.p313a;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Arrays;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageVignetteFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.k */
/* loaded from: classes2.dex */
public class VignetteFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f31817c = 1;

    /* renamed from: d */
    private static final String f31818d = "jp.wasabeef.glide.transformations.gpu.VignetteFilterTransformation.1";

    /* renamed from: e */
    private PointF f31819e;

    /* renamed from: f */
    private float[] f31820f;

    /* renamed from: g */
    private float f31821g;

    /* renamed from: h */
    private float f31822h;

    public VignetteFilterTransformation() {
        this(new PointF(0.5f, 0.5f), new float[]{0.0f, 0.0f, 0.0f}, 0.0f, 0.75f);
    }

    public VignetteFilterTransformation(PointF pointF, float[] fArr, float f, float f2) {
        super(new GPUImageVignetteFilter());
        this.f31819e = pointF;
        this.f31820f = fArr;
        this.f31821g = f;
        this.f31822h = f2;
        GPUImageVignetteFilter gPUImageVignetteFilter = (GPUImageVignetteFilter) m3944a();
        gPUImageVignetteFilter.setVignetteCenter(this.f31819e);
        gPUImageVignetteFilter.setVignetteColor(this.f31820f);
        gPUImageVignetteFilter.setVignetteStart(this.f31821g);
        gPUImageVignetteFilter.setVignetteEnd(this.f31822h);
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation
    public String toString() {
        return "VignetteFilterTransformation(center=" + this.f31819e.toString() + ",color=" + Arrays.toString(this.f31820f) + ",start=" + this.f31821g + ",end=" + this.f31822h + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof VignetteFilterTransformation) {
            VignetteFilterTransformation kVar = (VignetteFilterTransformation) obj;
            if (kVar.f31819e.equals(this.f31819e.x, this.f31819e.y) && Arrays.equals(kVar.f31820f, this.f31820f) && kVar.f31821g == this.f31821g && kVar.f31822h == this.f31822h) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31818d.hashCode() + this.f31819e.hashCode() + Arrays.hashCode(this.f31820f) + ((int) (this.f31821g * 100.0f)) + ((int) (this.f31822h * 10.0f));
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31818d + this.f31819e + Arrays.hashCode(this.f31820f) + this.f31821g + this.f31822h).getBytes(f11657b));
    }
}
