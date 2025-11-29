package com.bumptech.glide.p299s;

import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.p300t.C4029j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.s.d */
/* loaded from: classes.dex */
public final class C4014d implements AbstractC3610g {

    /* renamed from: b */
    private final Object f15122b;

    public C4014d(Object obj) {
        this.f15122b = C4029j.m13872d(obj);
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C4014d) {
            return this.f15122b.equals(((C4014d) obj).f15122b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        return this.f15122b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f15122b + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f15122b.toString().getBytes(AbstractC3610g.f14260a));
    }
}
