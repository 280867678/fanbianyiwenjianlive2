package com.bumptech.glide.signature;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class MediaStoreSignature implements Key {
    @NonNull

    /* renamed from: a */
    public final String f12341a;

    /* renamed from: b */
    public final long f12342b;

    /* renamed from: c */
    public final int f12343c;

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.f12342b).putInt(this.f12343c).array());
        messageDigest.update(this.f12341a.getBytes(Key.f11404a));
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaStoreSignature.class != obj.getClass()) {
            return false;
        }
        MediaStoreSignature mediaStoreSignature = (MediaStoreSignature) obj;
        return this.f12342b == mediaStoreSignature.f12342b && this.f12343c == mediaStoreSignature.f12343c && this.f12341a.equals(mediaStoreSignature.f12341a);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        long j = this.f12342b;
        return (((this.f12341a.hashCode() * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.f12343c;
    }
}
