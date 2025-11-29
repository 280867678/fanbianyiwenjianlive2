package jp.wasabeef.glide.transformations.p492a;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImageToonFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.j */
/* loaded from: classes.dex */
public class C19103j extends C19096c {

    /* renamed from: a */
    private static final int f59693a = 1;

    /* renamed from: b */
    private static final String f59694b = "jp.wasabeef.glide.transformations.gpu.ToonFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59695c = f59694b.getBytes(CHARSET);

    /* renamed from: d */
    private float f59696d;

    /* renamed from: e */
    private float f59697e;

    public C19103j() {
        this(0.2f, 10.0f);
    }

    public C19103j(float f, float f2) {
        super(new GPUImageToonFilter());
        this.f59696d = f;
        this.f59697e = f2;
        GPUImageToonFilter gPUImageToonFilter = (GPUImageToonFilter) m14597a();
        gPUImageToonFilter.setThreshold(this.f59696d);
        gPUImageToonFilter.setQuantizationLevels(this.f59697e);
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c
    public String toString() {
        return "ToonFilterTransformation(threshold=" + this.f59696d + ",quantizationLevels=" + this.f59697e + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19103j;
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59694b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59695c);
    }
}
