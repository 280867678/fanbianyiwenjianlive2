package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class DataCacheKey implements Key {

    /* renamed from: a */
    public final Key f11478a;

    /* renamed from: b */
    public final Key f11479b;

    public DataCacheKey(Key key, Key key2) {
        this.f11478a = key;
        this.f11479b = key2;
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        this.f11478a.mo32114a(messageDigest);
        this.f11479b.mo32114a(messageDigest);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof DataCacheKey)) {
            return false;
        }
        DataCacheKey dataCacheKey = (DataCacheKey) obj;
        return this.f11478a.equals(dataCacheKey.f11478a) && this.f11479b.equals(dataCacheKey.f11479b);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return (this.f11478a.hashCode() * 31) + this.f11479b.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f11478a + ", signature=" + this.f11479b + '}';
    }
}
