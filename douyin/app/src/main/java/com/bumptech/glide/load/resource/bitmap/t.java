package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.util.l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: GranularRoundedCorners.java */
/* loaded from: classes.dex */
public final class t extends h {
    private static final String g = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners";
    private static final byte[] h = g.getBytes(c.f3727b);

    /* renamed from: c  reason: collision with root package name */
    private final float f4128c;

    /* renamed from: d  reason: collision with root package name */
    private final float f4129d;
    private final float e;
    private final float f;

    public t(float f, float f2, float f3, float f4) {
        this.f4128c = f;
        this.f4129d = f2;
        this.e = f3;
        this.f = f4;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.h
    protected Bitmap a(@NonNull e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return e0.a(eVar, bitmap, this.f4128c, this.f4129d, this.e, this.f);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f4128c == tVar.f4128c && this.f4129d == tVar.f4129d && this.e == tVar.e && this.f == tVar.f;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return l.a(this.f, l.a(this.e, l.a(this.f4129d, l.a(g.hashCode(), l.a(this.f4128c)))));
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(h);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.f4128c).putFloat(this.f4129d).putFloat(this.e).putFloat(this.f).array());
    }
}
