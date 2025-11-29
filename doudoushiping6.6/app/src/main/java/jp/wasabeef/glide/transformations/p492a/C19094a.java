package jp.wasabeef.glide.transformations.p492a;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImageBrightnessFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.a */
/* loaded from: classes.dex */
public class C19094a extends C19096c {

    /* renamed from: a */
    private static final int f59657a = 1;

    /* renamed from: b */
    private static final String f59658b = "jp.wasabeef.glide.transformations.gpu.BrightnessFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59659c = f59658b.getBytes(CHARSET);

    /* renamed from: d */
    private float f59660d;

    public C19094a() {
        this(0.0f);
    }

    public C19094a(float f) {
        super(new GPUImageBrightnessFilter());
        this.f59660d = f;
        ((GPUImageBrightnessFilter) m14597a()).setBrightness(this.f59660d);
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c
    public String toString() {
        return "BrightnessFilterTransformation(brightness=" + this.f59660d + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19094a;
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59658b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59659c);
    }
}
