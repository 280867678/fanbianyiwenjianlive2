package jp.wasabeef.glide.transformations.p340a;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Arrays;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageVignetteFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.k */
/* loaded from: classes2.dex */
public class VignetteFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f35329c = 1;

    /* renamed from: d */
    private static final String f35330d = "jp.wasabeef.glide.transformations.gpu.VignetteFilterTransformation.1";

    /* renamed from: e */
    private PointF f35331e;

    /* renamed from: f */
    private float[] f35332f;

    /* renamed from: g */
    private float f35333g;

    /* renamed from: h */
    private float f35334h;

    public VignetteFilterTransformation() {
        this(new PointF(0.5f, 0.5f), new float[]{0.0f, 0.0f, 0.0f}, 0.0f, 0.75f);
    }

    public VignetteFilterTransformation(PointF pointF, float[] fArr, float f, float f2) {
        super(new GPUImageVignetteFilter());
        this.f35331e = pointF;
        this.f35332f = fArr;
        this.f35333g = f;
        this.f35334h = f2;
        GPUImageVignetteFilter gPUImageVignetteFilter = (GPUImageVignetteFilter) m3948a();
        gPUImageVignetteFilter.setVignetteCenter(this.f35331e);
        gPUImageVignetteFilter.setVignetteColor(this.f35332f);
        gPUImageVignetteFilter.setVignetteStart(this.f35333g);
        gPUImageVignetteFilter.setVignetteEnd(this.f35334h);
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation
    public String toString() {
        return "VignetteFilterTransformation(center=" + this.f35331e.toString() + ",color=" + Arrays.toString(this.f35332f) + ",start=" + this.f35333g + ",end=" + this.f35334h + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof VignetteFilterTransformation) {
            VignetteFilterTransformation kVar = (VignetteFilterTransformation) obj;
            if (kVar.f35331e.equals(this.f35331e.x, this.f35331e.y) && Arrays.equals(kVar.f35332f, this.f35332f) && kVar.f35333g == this.f35333g && kVar.f35334h == this.f35334h) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35330d.hashCode() + this.f35331e.hashCode() + Arrays.hashCode(this.f35332f) + ((int) (this.f35333g * 100.0f)) + ((int) (this.f35334h * 10.0f));
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35330d + this.f35331e + Arrays.hashCode(this.f35332f) + this.f35333g + this.f35334h).getBytes(f13401b));
    }
}
