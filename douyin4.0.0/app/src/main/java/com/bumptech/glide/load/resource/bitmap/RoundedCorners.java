package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.C2281l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.ac */
/* loaded from: classes.dex */
public final class RoundedCorners extends BitmapTransformation {

    /* renamed from: c */
    private static final String f13889c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners";

    /* renamed from: d */
    private static final byte[] f13890d = f13889c.getBytes(f13401b);

    /* renamed from: e */
    private final int f13891e;

    public RoundedCorners(int i) {
        C2280k.m27318a(i > 0, "roundingRadius must be greater than 0.");
        this.f13891e = i;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    /* renamed from: a */
    protected Bitmap mo27766a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m27848b(eVar, bitmap, this.f13891e);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return (obj instanceof RoundedCorners) && this.f13891e == ((RoundedCorners) obj).f13891e;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return C2281l.m27300b(f13889c.hashCode(), C2281l.m27301b(this.f13891e));
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f13890d);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f13891e).array());
    }
}
