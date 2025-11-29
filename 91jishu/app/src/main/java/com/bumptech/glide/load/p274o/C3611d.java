package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.AbstractC3537g;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.o.d */
/* loaded from: classes.dex */
final class C3611d implements AbstractC3537g {

    /* renamed from: b */
    private final AbstractC3537g f14215b;

    /* renamed from: c */
    private final AbstractC3537g f14216c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3611d(AbstractC3537g abstractC3537g, AbstractC3537g abstractC3537g2) {
        this.f14215b = abstractC3537g;
        this.f14216c = abstractC3537g2;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C3611d) {
            C3611d c3611d = (C3611d) obj;
            return this.f14215b.equals(c3611d.f14215b) && this.f14216c.equals(c3611d.f14216c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        return (this.f14215b.hashCode() * 31) + this.f14216c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f14215b + ", signature=" + this.f14216c + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14215b.updateDiskCacheKey(messageDigest);
        this.f14216c.updateDiskCacheKey(messageDigest);
    }
}
