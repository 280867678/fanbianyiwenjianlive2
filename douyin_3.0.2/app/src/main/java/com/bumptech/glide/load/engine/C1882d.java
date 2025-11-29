package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* compiled from: DataCacheKey.java */
/* renamed from: com.bumptech.glide.load.engine.d */
/* loaded from: classes.dex */
final class C1882d implements Key {

    /* renamed from: c */
    private final Key f11839c;

    /* renamed from: d */
    private final Key f11840d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1882d(Key cVar, Key cVar2) {
        this.f11839c = cVar;
        this.f11840d = cVar2;
    }

    /* renamed from: a */
    Key m24963a() {
        return this.f11839c;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof C1882d)) {
            return false;
        }
        C1882d dVar = (C1882d) obj;
        return this.f11839c.equals(dVar.f11839c) && this.f11840d.equals(dVar.f11840d);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return (this.f11839c.hashCode() * 31) + this.f11840d.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f11839c + ", signature=" + this.f11840d + '}';
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f11839c.updateDiskCacheKey(messageDigest);
        this.f11840d.updateDiskCacheKey(messageDigest);
    }
}
