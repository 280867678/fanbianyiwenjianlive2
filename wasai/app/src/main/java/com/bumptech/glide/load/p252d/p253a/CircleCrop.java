package com.bumptech.glide.load.p252d.p253a;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.d.a.i */
/* loaded from: classes.dex */
public class CircleCrop extends AbstractC2866e {

    /* renamed from: b */
    private static final byte[] f14205b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(f14341a);

    @Override // com.bumptech.glide.load.p252d.p253a.AbstractC2866e
    /* renamed from: a */
    protected Bitmap mo4469a(BitmapPool eVar, Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m10604d(eVar, bitmap, i, i2);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof CircleCrop;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f14205b);
    }
}
