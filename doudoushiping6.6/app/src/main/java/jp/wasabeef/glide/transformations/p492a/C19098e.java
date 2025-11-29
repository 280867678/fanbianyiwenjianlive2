package jp.wasabeef.glide.transformations.p492a;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImageKuwaharaFilter;

/* renamed from: jp.wasabeef.glide.transformations.a.e */
/* loaded from: classes.dex */
public class C19098e extends C19096c {

    /* renamed from: a */
    private static final int f59672a = 1;

    /* renamed from: b */
    private static final String f59673b = "jp.wasabeef.glide.transformations.gpu.KuwaharaFilterTransformation.1";

    /* renamed from: c */
    private static final byte[] f59674c = f59673b.getBytes(CHARSET);

    /* renamed from: d */
    private int f59675d;

    public C19098e() {
        this(25);
    }

    public C19098e(int i) {
        super(new GPUImageKuwaharaFilter());
        this.f59675d = i;
        ((GPUImageKuwaharaFilter) m14597a()).setRadius(this.f59675d);
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c
    public String toString() {
        return "KuwaharaFilterTransformation(radius=" + this.f59675d + ")";
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof C19098e;
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public int hashCode() {
        return f59673b.hashCode();
    }

    @Override // jp.wasabeef.glide.transformations.p492a.C19096c, jp.wasabeef.glide.transformations.AbstractC19093a, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f59674c);
    }
}
