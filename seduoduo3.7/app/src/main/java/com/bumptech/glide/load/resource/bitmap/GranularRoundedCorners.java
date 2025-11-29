package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class GranularRoundedCorners extends BitmapTransformation {

    /* renamed from: a */
    public static final byte[] f11989a = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners".getBytes(Key.f11404a);

    /* renamed from: b */
    public final float f11990b;

    /* renamed from: c */
    public final float f11991c;

    /* renamed from: d */
    public final float f11992d;

    /* renamed from: e */
    public final float f11993e;

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    /* renamed from: a */
    public Bitmap mo32496a(@NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m32482a(bitmapPool, bitmap, this.f11990b, this.f11991c, this.f11992d, this.f11993e);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof GranularRoundedCorners)) {
            return false;
        }
        GranularRoundedCorners granularRoundedCorners = (GranularRoundedCorners) obj;
        return this.f11990b == granularRoundedCorners.f11990b && this.f11991c == granularRoundedCorners.f11991c && this.f11992d == granularRoundedCorners.f11992d && this.f11993e == granularRoundedCorners.f11993e;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.m32074a(this.f11993e, Util.m32074a(this.f11992d, Util.m32074a(this.f11991c, Util.m32072a("com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners".hashCode(), Util.m32075a(this.f11990b)))));
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f11989a);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.f11990b).putFloat(this.f11991c).putFloat(this.f11992d).putFloat(this.f11993e).array());
    }
}
