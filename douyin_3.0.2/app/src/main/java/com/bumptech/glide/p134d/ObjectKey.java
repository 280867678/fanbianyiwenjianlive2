package com.bumptech.glide.p134d;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.C1995k;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.d.e */
/* loaded from: classes.dex */
public final class ObjectKey implements Key {

    /* renamed from: c */
    private final Object f11298c;

    public ObjectKey(@NonNull Object obj) {
        this.f11298c = C1995k.m24189a(obj);
    }

    public String toString() {
        return "ObjectKey{object=" + this.f11298c + '}';
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof ObjectKey) {
            return this.f11298c.equals(((ObjectKey) obj).f11298c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f11298c.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f11298c.toString().getBytes(f11657b));
    }
}
