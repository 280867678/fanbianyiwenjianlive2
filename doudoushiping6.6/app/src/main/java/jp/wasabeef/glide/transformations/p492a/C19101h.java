package jp.wasabeef.glide.transformations.p492a;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImageSketchFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.h */
/* loaded from: classes.dex */
public class C19101h extends C19096c {

    /* renamed from: a */
    private static final int f59684a = 1;

    /* renamed from: b */
    private static final String f59685b = "jp.wasabeef.glide.transformations.gpu.SketchFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59686c = f59685b.getBytes(CHARSET);

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c
    public String toString() {
        return "SketchFilterTransformation()";
    }

    public C19101h() {
        super(new GPUImageSketchFilter());
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19101h;
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59685b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59686c);
    }
}
