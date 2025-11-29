package jp.wasabeef.glide.transformations.p492a;

import android.graphics.PointF;
import java.security.MessageDigest;
import java.util.Arrays;
import jp.co.cyberagent.android.gpuimage.GPUImageVignetteFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.k */
/* loaded from: classes.dex */
public class C19104k extends C19096c {

    /* renamed from: a */
    private static final int f59698a = 1;

    /* renamed from: b */
    private static final String f59699b = "jp.wasabeef.glide.transformations.gpu.VignetteFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59700c = f59699b.getBytes(CHARSET);

    /* renamed from: d */
    private PointF f59701d;

    /* renamed from: e */
    private float[] f59702e;

    /* renamed from: f */
    private float f59703f;

    /* renamed from: g */
    private float f59704g;

    public C19104k() {
        this(new PointF(0.5f, 0.5f), new float[]{0.0f, 0.0f, 0.0f}, 0.0f, 0.75f);
    }

    public C19104k(PointF pointF, float[] fArr, float f, float f2) {
        super(new GPUImageVignetteFilter());
        this.f59701d = pointF;
        this.f59702e = fArr;
        this.f59703f = f;
        this.f59704g = f2;
        GPUImageVignetteFilter gPUImageVignetteFilter = (GPUImageVignetteFilter) m14597a();
        gPUImageVignetteFilter.setVignetteCenter(this.f59701d);
        gPUImageVignetteFilter.setVignetteColor(this.f59702e);
        gPUImageVignetteFilter.setVignetteStart(this.f59703f);
        gPUImageVignetteFilter.setVignetteEnd(this.f59704g);
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c
    public String toString() {
        return "VignetteFilterTransformation(center=" + this.f59701d.toString() + ",color=" + Arrays.toString(this.f59702e) + ",start=" + this.f59703f + ",end=" + this.f59704g + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19104k;
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59699b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59700c);
    }
}
