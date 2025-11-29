package com.bumptech.glide.load.p245b;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.b.d */
/* loaded from: classes.dex */
final class DataCacheKey implements Key {

    /* renamed from: b */
    private final Key f13875b;

    /* renamed from: c */
    private final Key f13876c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheKey(Key gVar, Key gVar2) {
        this.f13875b = gVar;
        this.f13876c = gVar2;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof DataCacheKey)) {
            return false;
        }
        DataCacheKey dVar = (DataCacheKey) obj;
        return this.f13875b.equals(dVar.f13875b) && this.f13876c.equals(dVar.f13876c);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return (this.f13875b.hashCode() * 31) + this.f13876c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f13875b + ", signature=" + this.f13876c + '}';
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f13875b.updateDiskCacheKey(messageDigest);
        this.f13876c.updateDiskCacheKey(messageDigest);
    }
}
