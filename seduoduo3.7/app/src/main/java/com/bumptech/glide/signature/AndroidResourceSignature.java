package com.bumptech.glide.signature;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class AndroidResourceSignature implements Key {

    /* renamed from: a */
    public final int f12337a;

    /* renamed from: b */
    public final Key f12338b;

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        this.f12338b.mo32114a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f12337a).array());
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof AndroidResourceSignature)) {
            return false;
        }
        AndroidResourceSignature androidResourceSignature = (AndroidResourceSignature) obj;
        return this.f12337a == androidResourceSignature.f12337a && this.f12338b.equals(androidResourceSignature.f12338b);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.m32068a(this.f12338b, this.f12337a);
    }
}
