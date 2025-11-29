package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.d.r */
/* loaded from: classes.dex */
public class C3876r extends AbstractC3849f {

    /* renamed from: b */
    private static final byte[] f14773b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(AbstractC3610g.f14260a);

    @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3849f
    /* renamed from: b */
    protected Bitmap mo14363b(AbstractC3632e abstractC3632e, Bitmap bitmap, int i, int i2) {
        return C3831a0.m14451f(abstractC3632e, bitmap, i, i2);
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        return obj instanceof C3876r;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        return 1572326941;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f14773b);
    }
}
