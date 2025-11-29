package com.bumptech.glide.p141d;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.AbstractC2119c;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.d.d */
/* loaded from: classes.dex */
public class MediaStoreSignature implements AbstractC2119c {
    @NonNull

    /* renamed from: c */
    private final String f13039c;

    /* renamed from: d */
    private final long f13040d;

    /* renamed from: e */
    private final int f13041e;

    public MediaStoreSignature(@Nullable String str, long j, int i) {
        this.f13039c = str == null ? "" : str;
        this.f13040d = j;
        this.f13041e = i;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MediaStoreSignature dVar = (MediaStoreSignature) obj;
        return this.f13040d == dVar.f13040d && this.f13041e == dVar.f13041e && this.f13039c.equals(dVar.f13039c);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        long j = this.f13040d;
        return (((this.f13039c.hashCode() * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.f13041e;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.f13040d).putInt(this.f13041e).array());
        messageDigest.update(this.f13039c.getBytes(f13401b));
    }
}
