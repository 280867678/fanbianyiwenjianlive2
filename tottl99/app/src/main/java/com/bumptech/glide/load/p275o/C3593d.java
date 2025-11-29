package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.AbstractC3519g;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.o.d */
/* loaded from: classes.dex */
final class C3593d implements AbstractC3519g {

    /* renamed from: b */
    private final AbstractC3519g f14209b;

    /* renamed from: c */
    private final AbstractC3519g f14210c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3593d(AbstractC3519g abstractC3519g, AbstractC3519g abstractC3519g2) {
        this.f14209b = abstractC3519g;
        this.f14210c = abstractC3519g2;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C3593d) {
            C3593d c3593d = (C3593d) obj;
            return this.f14209b.equals(c3593d.f14209b) && this.f14210c.equals(c3593d.f14210c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        return (this.f14209b.hashCode() * 31) + this.f14210c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f14209b + ", signature=" + this.f14210c + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14209b.updateDiskCacheKey(messageDigest);
        this.f14210c.updateDiskCacheKey(messageDigest);
    }
}
