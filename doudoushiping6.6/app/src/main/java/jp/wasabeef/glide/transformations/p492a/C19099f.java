package jp.wasabeef.glide.transformations.p492a;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImagePixelationFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.f */
/* loaded from: classes.dex */
public class C19099f extends C19096c {

    /* renamed from: a */
    private static final int f59676a = 1;

    /* renamed from: b */
    private static final String f59677b = "jp.wasabeef.glide.transformations.gpu.PixelationFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59678c = f59677b.getBytes(CHARSET);

    /* renamed from: d */
    private float f59679d;

    public C19099f() {
        this(10.0f);
    }

    public C19099f(float f) {
        super(new GPUImagePixelationFilter());
        this.f59679d = f;
        ((GPUImagePixelationFilter) m14597a()).setPixel(this.f59679d);
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c
    public String toString() {
        return "PixelationFilterTransformation(pixel=" + this.f59679d + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19099f;
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59677b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59678c);
    }
}
