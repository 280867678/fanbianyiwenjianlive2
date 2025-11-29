package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.util.C2281l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.ab */
/* loaded from: classes.dex */
public class Rotate extends BitmapTransformation {

    /* renamed from: c */
    private static final String f13886c = "com.bumptech.glide.load.resource.bitmap.Rotate";

    /* renamed from: d */
    private static final byte[] f13887d = f13886c.getBytes(f13401b);

    /* renamed from: e */
    private final int f13888e;

    public Rotate(int i) {
        this.f13888e = i;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    /* renamed from: a */
    protected Bitmap mo27766a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return TransformationUtils.m27860a(bitmap, this.f13888e);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        return (obj instanceof Rotate) && this.f13888e == ((Rotate) obj).f13888e;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return C2281l.m27300b(f13886c.hashCode(), C2281l.m27301b(this.f13888e));
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f13887d);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f13888e).array());
    }
}
