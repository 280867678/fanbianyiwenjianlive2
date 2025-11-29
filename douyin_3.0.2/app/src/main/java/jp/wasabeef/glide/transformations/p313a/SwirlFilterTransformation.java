package jp.wasabeef.glide.transformations.p313a;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageSwirlFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.i */
/* loaded from: classes2.dex */
public class SwirlFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f31808c = 1;

    /* renamed from: d */
    private static final String f31809d = "jp.wasabeef.glide.transformations.gpu.SwirlFilterTransformation.1";

    /* renamed from: e */
    private float f31810e;

    /* renamed from: f */
    private float f31811f;

    /* renamed from: g */
    private PointF f31812g;

    public SwirlFilterTransformation() {
        this(0.5f, 1.0f, new PointF(0.5f, 0.5f));
    }

    public SwirlFilterTransformation(float f, float f2, PointF pointF) {
        super(new GPUImageSwirlFilter());
        this.f31810e = f;
        this.f31811f = f2;
        this.f31812g = pointF;
        GPUImageSwirlFilter gPUImageSwirlFilter = (GPUImageSwirlFilter) m3944a();
        gPUImageSwirlFilter.setRadius(this.f31810e);
        gPUImageSwirlFilter.setAngle(this.f31811f);
        gPUImageSwirlFilter.setCenter(this.f31812g);
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation
    public String toString() {
        return "SwirlFilterTransformation(radius=" + this.f31810e + ",angle=" + this.f31811f + ",center=" + this.f31812g.toString() + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof SwirlFilterTransformation) {
            SwirlFilterTransformation iVar = (SwirlFilterTransformation) obj;
            float f = iVar.f31810e;
            float f2 = this.f31810e;
            if (f == f2 && iVar.f31811f == f2 && iVar.f31812g.equals(this.f31812g.x, this.f31812g.y)) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f31809d.hashCode() + ((int) (this.f31810e * 1000.0f)) + ((int) (this.f31811f * 10.0f)) + this.f31812g.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p313a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC5926a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f31809d + this.f31810e + this.f31811f + this.f31812g.hashCode()).getBytes(f11657b));
    }
}
