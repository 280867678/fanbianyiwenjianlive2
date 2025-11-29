package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.util.l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: Rotate.java */
/* loaded from: classes.dex */
public class b0 extends h {

    /* renamed from: d  reason: collision with root package name */
    private static final String f4080d = "com.bumptech.glide.load.resource.bitmap.Rotate";
    private static final byte[] e = f4080d.getBytes(c.f3727b);

    /* renamed from: c  reason: collision with root package name */
    private final int f4081c;

    public b0(int i) {
        this.f4081c = i;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.h
    protected Bitmap a(@NonNull e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return e0.a(bitmap, this.f4081c);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        return (obj instanceof b0) && this.f4081c == ((b0) obj).f4081c;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return l.a(f4080d.hashCode(), l.b(this.f4081c));
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f4081c).array());
    }
}
