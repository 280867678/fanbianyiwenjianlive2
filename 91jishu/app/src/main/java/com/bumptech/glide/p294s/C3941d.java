package com.bumptech.glide.p294s;

import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.p295t.C3956j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.s.d */
/* loaded from: classes.dex */
public final class C3941d implements AbstractC3537g {

    /* renamed from: b */
    private final Object f14949b;

    public C3941d(Object obj) {
        this.f14949b = C3956j.m12961d(obj);
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C3941d) {
            return this.f14949b.equals(((C3941d) obj).f14949b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        return this.f14949b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f14949b + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f14949b.toString().getBytes(AbstractC3537g.f14087a));
    }
}
