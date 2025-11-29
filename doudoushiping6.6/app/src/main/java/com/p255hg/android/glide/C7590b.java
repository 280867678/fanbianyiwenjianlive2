package com.p255hg.android.glide;

import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* renamed from: com.hg.android.glide.b */
/* loaded from: classes4.dex */
final class C7590b implements Key {

    /* renamed from: a */
    private final Key f25345a;

    /* renamed from: b */
    private final Key f25346b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7590b(Key key, Key key2) {
        this.f25345a = key;
        this.f25346b = key2;
    }

    /* renamed from: a */
    Key m44531a() {
        return this.f25345a;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof C7590b)) {
            return false;
        }
        C7590b bVar = (C7590b) obj;
        return this.f25345a.equals(bVar.f25345a) && this.f25346b.equals(bVar.f25346b);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return (this.f25345a.hashCode() * 31) + this.f25346b.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f25345a + ", signature=" + this.f25346b + '}';
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
        this.f25345a.updateDiskCacheKey(messageDigest);
        this.f25346b.updateDiskCacheKey(messageDigest);
    }
}
