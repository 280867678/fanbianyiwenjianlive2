package jp.wasabeef.glide.transformations.p492a;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImageContrastFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.b */
/* loaded from: classes.dex */
public class C19095b extends C19096c {

    /* renamed from: a */
    private static final int f59661a = 1;

    /* renamed from: b */
    private static final String f59662b = "jp.wasabeef.glide.transformations.gpu.ContrastFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59663c = f59662b.getBytes(CHARSET);

    /* renamed from: d */
    private float f59664d;

    public C19095b() {
        this(1.0f);
    }

    public C19095b(float f) {
        super(new GPUImageContrastFilter());
        this.f59664d = f;
        ((GPUImageContrastFilter) m14597a()).setContrast(this.f59664d);
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c
    public String toString() {
        return "ContrastFilterTransformation(contrast=" + this.f59664d + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19095b;
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59662b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59663c);
    }
}
