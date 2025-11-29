package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.util.C1996l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.ab */
/* loaded from: classes.dex */
public class Rotate extends BitmapTransformation {

    /* renamed from: c */
    private static final String f12142c = "com.bumptech.glide.load.resource.bitmap.Rotate";

    /* renamed from: d */
    private static final byte[] f12143d = f12142c.getBytes(f11657b);

    /* renamed from: e */
    private final int f12144e;

    public Rotate(int i) {
        this.f12144e = i;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    /* renamed from: a */
    protected Bitmap mo24633a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m24727a(bitmap, this.f12144e);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof Rotate) && this.f12144e == ((Rotate) obj).f12144e;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return C1996l.m24167b(f12142c.hashCode(), C1996l.m24168b(this.f12144e));
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f12143d);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f12144e).array());
    }
}
