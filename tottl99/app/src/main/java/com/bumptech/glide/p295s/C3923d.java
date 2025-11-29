package com.bumptech.glide.p295s;

import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.p296t.C3938j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.s.d */
/* loaded from: classes.dex */
public final class C3923d implements AbstractC3519g {

    /* renamed from: b */
    private final Object f14943b;

    public C3923d(Object obj) {
        this.f14943b = C3938j.m17439d(obj);
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C3923d) {
            return this.f14943b.equals(((C3923d) obj).f14943b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        return this.f14943b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f14943b + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f14943b.toString().getBytes(AbstractC3519g.f14081a));
    }
}
