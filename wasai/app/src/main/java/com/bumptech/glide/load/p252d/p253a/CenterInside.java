package com.bumptech.glide.load.p252d.p253a;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.d.a.h */
/* loaded from: classes.dex */
public class CenterInside extends AbstractC2866e {

    /* renamed from: b */
    private static final byte[] f14204b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(f14341a);

    @Override // com.bumptech.glide.load.p252d.p253a.AbstractC2866e
    /* renamed from: a */
    protected Bitmap mo4469a(BitmapPool eVar, Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m10605c(eVar, bitmap, i, i2);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof CenterInside;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return "com.bumptech.glide.load.resource.bitmap.CenterInside".hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f14204b);
    }
}
