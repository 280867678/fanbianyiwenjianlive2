package jp.wasabeef.glide.transformations.p340a;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageSwirlFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.i */
/* loaded from: classes2.dex */
public class SwirlFilterTransformation extends GPUFilterTransformation {

    /* renamed from: c */
    private static final int f35320c = 1;

    /* renamed from: d */
    private static final String f35321d = "jp.wasabeef.glide.transformations.gpu.SwirlFilterTransformation.1";

    /* renamed from: e */
    private float f35322e;

    /* renamed from: f */
    private float f35323f;

    /* renamed from: g */
    private PointF f35324g;

    public SwirlFilterTransformation() {
        this(0.5f, 1.0f, new PointF(0.5f, 0.5f));
    }

    public SwirlFilterTransformation(float f, float f2, PointF pointF) {
        super(new GPUImageSwirlFilter());
        this.f35322e = f;
        this.f35323f = f2;
        this.f35324g = pointF;
        GPUImageSwirlFilter gPUImageSwirlFilter = (GPUImageSwirlFilter) m3948a();
        gPUImageSwirlFilter.setRadius(this.f35322e);
        gPUImageSwirlFilter.setAngle(this.f35323f);
        gPUImageSwirlFilter.setCenter(this.f35324g);
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation
    public String toString() {
        return "SwirlFilterTransformation(radius=" + this.f35322e + ",angle=" + this.f35323f + ",center=" + this.f35324g.toString() + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof SwirlFilterTransformation) {
            SwirlFilterTransformation iVar = (SwirlFilterTransformation) obj;
            float f = iVar.f35322e;
            float f2 = this.f35322e;
            if (f == f2 && iVar.f35323f == f2 && iVar.f35324g.equals(this.f35324g.x, this.f35324g.y)) {
                return true;
            }
        }
        return false;
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return f35321d.hashCode() + ((int) (this.f35322e * 1000.0f)) + ((int) (this.f35323f * 10.0f)) + this.f35324g.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p340a.GPUFilterTransformation, jp.wasabeef.glide.transformations.AbstractC6991a, com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((f35321d + this.f35322e + this.f35323f + this.f35324g.hashCode()).getBytes(f13401b));
    }
}
