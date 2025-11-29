package com.bumptech.glide.load.p252d.p253a;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.d.a.p */
/* loaded from: classes.dex */
public class FitCenter extends AbstractC2866e {

    /* renamed from: b */
    private static final byte[] f14238b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(f14341a);

    @Override // com.bumptech.glide.load.p252d.p253a.AbstractC2866e
    /* renamed from: a */
    protected Bitmap mo4469a(BitmapPool eVar, Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m10606b(eVar, bitmap, i, i2);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof FitCenter;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return "com.bumptech.glide.load.resource.bitmap.FitCenter".hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f14238b);
    }
}
