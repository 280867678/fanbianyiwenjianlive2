package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.util.k;
import com.bumptech.glide.util.l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: RoundedCorners.java */
/* loaded from: classes.dex */
public final class c0 extends h {

    /* renamed from: d  reason: collision with root package name */
    private static final String f4082d = "com.bumptech.glide.load.resource.bitmap.RoundedCorners";
    private static final byte[] e = f4082d.getBytes(c.f3727b);

    /* renamed from: c  reason: collision with root package name */
    private final int f4083c;

    public c0(int i) {
        k.a(i > 0, "roundingRadius must be greater than 0.");
        this.f4083c = i;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.h
    protected Bitmap a(@NonNull e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return e0.b(eVar, bitmap, this.f4083c);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        return (obj instanceof c0) && this.f4083c == ((c0) obj).f4083c;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return l.a(f4082d.hashCode(), l.b(this.f4083c));
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f4083c).array());
    }
}
