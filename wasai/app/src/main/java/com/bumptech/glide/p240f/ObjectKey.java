package com.bumptech.glide.p240f;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.p241g.C2725j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.f.c */
/* loaded from: classes.dex */
public final class ObjectKey implements Key {

    /* renamed from: b */
    private final Object f13626b;

    public ObjectKey(Object obj) {
        this.f13626b = C2725j.m11214a(obj);
    }

    public String toString() {
        return "ObjectKey{object=" + this.f13626b + '}';
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof ObjectKey) {
            return this.f13626b.equals(((ObjectKey) obj).f13626b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f13626b.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f13626b.toString().getBytes(f14341a));
    }
}
