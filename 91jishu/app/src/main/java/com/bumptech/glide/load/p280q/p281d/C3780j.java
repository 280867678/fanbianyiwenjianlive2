package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.d.j */
/* loaded from: classes.dex */
public class C3780j extends AbstractC3776f {

    /* renamed from: b */
    private static final byte[] f14567b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(AbstractC3537g.f14087a);

    @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3776f
    /* renamed from: b */
    protected Bitmap mo13452b(AbstractC3559e abstractC3559e, Bitmap bitmap, int i, int i2) {
        return C3758a0.m13543c(abstractC3559e, bitmap, i, i2);
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        return obj instanceof C3780j;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        return -670243078;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f14567b);
    }
}
