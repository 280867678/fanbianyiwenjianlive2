package com.bumptech.glide.n;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: MediaStoreSignature.java */
/* loaded from: classes.dex */
public class d implements c {
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final String f4176c;

    /* renamed from: d  reason: collision with root package name */
    private final long f4177d;
    private final int e;

    public d(@Nullable String str, long j, int i) {
        this.f4176c = str == null ? "" : str;
        this.f4177d = j;
        this.e = i;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f4177d == dVar.f4177d && this.e == dVar.e && this.f4176c.equals(dVar.f4176c);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        long j = this.f4177d;
        return (((this.f4176c.hashCode() * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.e;
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.f4177d).putInt(this.e).array());
        messageDigest.update(this.f4176c.getBytes(c.f3727b));
    }
}
