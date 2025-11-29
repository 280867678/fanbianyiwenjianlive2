package com.bumptech.glide.p134d;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.d.d */
/* loaded from: classes.dex */
public class MediaStoreSignature implements Key {
    @NonNull

    /* renamed from: c */
    private final String f11295c;

    /* renamed from: d */
    private final long f11296d;

    /* renamed from: e */
    private final int f11297e;

    public MediaStoreSignature(@Nullable String str, long j, int i) {
        this.f11295c = str == null ? "" : str;
        this.f11296d = j;
        this.f11297e = i;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MediaStoreSignature dVar = (MediaStoreSignature) obj;
        return this.f11296d == dVar.f11296d && this.f11297e == dVar.f11297e && this.f11295c.equals(dVar.f11295c);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        long j = this.f11296d;
        return (((this.f11295c.hashCode() * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.f11297e;
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.f11296d).putInt(this.f11297e).array());
        messageDigest.update(this.f11295c.getBytes(f11657b));
    }
}
