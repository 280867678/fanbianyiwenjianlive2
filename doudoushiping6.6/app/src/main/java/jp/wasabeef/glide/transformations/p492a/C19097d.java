package jp.wasabeef.glide.transformations.p492a;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImageColorInvertFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.d */
/* loaded from: classes.dex */
public class C19097d extends C19096c {

    /* renamed from: a */
    private static final int f59669a = 1;

    /* renamed from: b */
    private static final String f59670b = "jp.wasabeef.glide.transformations.gpu.InvertFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59671c = f59670b.getBytes(CHARSET);

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c
    public String toString() {
        return "InvertFilterTransformation()";
    }

    public C19097d() {
        super(new GPUImageColorInvertFilter());
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19097d;
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59670b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59671c);
    }
}
