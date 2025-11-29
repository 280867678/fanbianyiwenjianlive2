package com.bumptech.glide.load.p252d.p253a;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.C2726k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.d.a.u */
/* loaded from: classes.dex */
public final class RoundedCorners extends AbstractC2866e {

    /* renamed from: b */
    private static final byte[] f14253b = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(f14341a);

    /* renamed from: c */
    private final int f14254c;

    public RoundedCorners(int i) {
        C2725j.m11210a(i > 0, "roundingRadius must be greater than 0.");
        this.f14254c = i;
    }

    @Override // com.bumptech.glide.load.p252d.p253a.AbstractC2866e
    /* renamed from: a */
    protected Bitmap mo4469a(BitmapPool eVar, Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m10607b(eVar, bitmap, this.f14254c);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof RoundedCorners) && this.f14254c == ((RoundedCorners) obj).f14254c;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return C2726k.m11193b("com.bumptech.glide.load.resource.bitmap.RoundedCorners".hashCode(), C2726k.m11194b(this.f14254c));
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f14253b);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f14254c).array());
    }
}
