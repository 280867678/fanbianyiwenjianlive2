package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import java.security.MessageDigest;

/* compiled from: DataCacheKey.java */
/* loaded from: classes.dex */
final class d implements c {

    /* renamed from: c  reason: collision with root package name */
    private final c f3804c;

    /* renamed from: d  reason: collision with root package name */
    private final c f3805d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar, c cVar2) {
        this.f3804c = cVar;
        this.f3805d = cVar2;
    }

    c a() {
        return this.f3804c;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f3804c.equals(dVar.f3804c) && this.f3805d.equals(dVar.f3805d);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return (this.f3804c.hashCode() * 31) + this.f3805d.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f3804c + ", signature=" + this.f3805d + '}';
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f3804c.updateDiskCacheKey(messageDigest);
        this.f3805d.updateDiskCacheKey(messageDigest);
    }
}
