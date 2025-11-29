package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.d.i */
/* loaded from: classes.dex */
public class C3761i extends AbstractC3758f {

    /* renamed from: b */
    private static final byte[] f14560b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(AbstractC3519g.f14081a);

    @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3758f
    /* renamed from: b */
    protected Bitmap mo13370b(AbstractC3541e abstractC3541e, Bitmap bitmap, int i, int i2) {
        return C3740a0.m16645b(abstractC3541e, bitmap, i, i2);
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        return obj instanceof C3761i;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        return -599754482;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f14560b);
    }
}
