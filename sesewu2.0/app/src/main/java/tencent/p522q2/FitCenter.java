package tencent.p522q2;

import android.graphics.Bitmap;
import java.security.MessageDigest;
import tencent.p212g2.Key;
import tencent.p336k2.BitmapPool;

/* renamed from: tencent.q2.r */
/* loaded from: classes.dex */
public class FitCenter extends BitmapTransformation {

    /* renamed from: b */
    public static final byte[] f17619b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(Key.f9601a);

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        messageDigest.update(f17619b);
    }

    @Override // tencent.p522q2.BitmapTransformation
    /* renamed from: c */
    public Bitmap mo4736c(BitmapPool dVar, Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m4782b(dVar, bitmap, i, i2);
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        return obj instanceof FitCenter;
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        return 1572326941;
    }
}
