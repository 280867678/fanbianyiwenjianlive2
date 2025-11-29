package jp.wasabeef.glide.transformations.p492a;

import android.graphics.PointF;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImageSwirlFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.i */
/* loaded from: classes.dex */
public class C19102i extends C19096c {

    /* renamed from: a */
    private static final int f59687a = 1;

    /* renamed from: b */
    private static final String f59688b = "jp.wasabeef.glide.transformations.gpu.SwirlFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59689c = f59688b.getBytes(CHARSET);

    /* renamed from: d */
    private float f59690d;

    /* renamed from: e */
    private float f59691e;

    /* renamed from: f */
    private PointF f59692f;

    public C19102i() {
        this(0.5f, 1.0f, new PointF(0.5f, 0.5f));
    }

    public C19102i(float f, float f2, PointF pointF) {
        super(new GPUImageSwirlFilter());
        this.f59690d = f;
        this.f59691e = f2;
        this.f59692f = pointF;
        GPUImageSwirlFilter gPUImageSwirlFilter = (GPUImageSwirlFilter) m14597a();
        gPUImageSwirlFilter.setRadius(this.f59690d);
        gPUImageSwirlFilter.setAngle(this.f59691e);
        gPUImageSwirlFilter.setCenter(this.f59692f);
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c
    public String toString() {
        return "SwirlFilterTransformation(radius=" + this.f59690d + ",angle=" + this.f59691e + ",center=" + this.f59692f.toString() + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19102i;
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59688b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59689c);
    }
}
