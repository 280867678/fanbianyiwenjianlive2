package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.AbstractC3610g;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.o.d */
/* loaded from: classes.dex */
final class C3684d implements AbstractC3610g {

    /* renamed from: b */
    private final AbstractC3610g f14388b;

    /* renamed from: c */
    private final AbstractC3610g f14389c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3684d(AbstractC3610g abstractC3610g, AbstractC3610g abstractC3610g2) {
        this.f14388b = abstractC3610g;
        this.f14389c = abstractC3610g2;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C3684d) {
            C3684d c3684d = (C3684d) obj;
            return this.f14388b.equals(c3684d.f14388b) && this.f14389c.equals(c3684d.f14389c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        return (this.f14388b.hashCode() * 31) + this.f14389c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f14388b + ", signature=" + this.f14389c + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14388b.updateDiskCacheKey(messageDigest);
        this.f14389c.updateDiskCacheKey(messageDigest);
    }
}
