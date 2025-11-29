package com.bumptech.glide.p141d;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.util.C2280k;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.d.e */
/* loaded from: classes.dex */
public final class ObjectKey implements AbstractC2119c {

    /* renamed from: c */
    private final Object f13042c;

    public ObjectKey(@NonNull Object obj) {
        this.f13042c = C2280k.m27322a(obj);
    }

    public String toString() {
        return "ObjectKey{object=" + this.f13042c + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof ObjectKey) {
            return this.f13042c.equals(((ObjectKey) obj).f13042c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return this.f13042c.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f13042c.toString().getBytes(f13401b));
    }
}
