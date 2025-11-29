package jp.wasabeef.glide.transformations.p492a;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImageSepiaFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.g */
/* loaded from: classes.dex */
public class C19100g extends C19096c {

    /* renamed from: a */
    private static final int f59680a = 1;

    /* renamed from: b */
    private static final String f59681b = "jp.wasabeef.glide.transformations.gpu.SepiaFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59682c = f59681b.getBytes(CHARSET);

    /* renamed from: d */
    private float f59683d;

    public C19100g() {
        this(1.0f);
    }

    public C19100g(float f) {
        super(new GPUImageSepiaFilter());
        this.f59683d = f;
        ((GPUImageSepiaFilter) m14597a()).setIntensity(this.f59683d);
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c
    public String toString() {
        return "SepiaFilterTransformation(intensity=" + this.f59683d + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19100g;
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59681b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59682c);
    }
}
