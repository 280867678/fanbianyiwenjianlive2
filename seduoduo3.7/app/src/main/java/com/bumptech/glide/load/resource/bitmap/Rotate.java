package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class Rotate extends BitmapTransformation {

    /* renamed from: a */
    public static final byte[] f12023a = "com.bumptech.glide.load.resource.bitmap.Rotate".getBytes(Key.f11404a);

    /* renamed from: b */
    public final int f12024b;

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    /* renamed from: a */
    public Bitmap mo32496a(@NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m32487a(bitmap, this.f12024b);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof Rotate) && this.f12024b == ((Rotate) obj).f12024b;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.m32072a("com.bumptech.glide.load.resource.bitmap.Rotate".hashCode(), Util.m32060b(this.f12024b));
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f12023a);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f12024b).array());
    }
}
