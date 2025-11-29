package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.AbstractC2119c;
import java.security.MessageDigest;

/* compiled from: DataCacheKey.java */
/* renamed from: com.bumptech.glide.load.engine.d */
/* loaded from: classes.dex */
final class C2167d implements AbstractC2119c {

    /* renamed from: c */
    private final AbstractC2119c f13583c;

    /* renamed from: d */
    private final AbstractC2119c f13584d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2167d(AbstractC2119c cVar, AbstractC2119c cVar2) {
        this.f13583c = cVar;
        this.f13584d = cVar2;
    }

    /* renamed from: a */
    AbstractC2119c m28096a() {
        return this.f13583c;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (!(obj instanceof C2167d)) {
            return false;
        }
        C2167d dVar = (C2167d) obj;
        return this.f13583c.equals(dVar.f13583c) && this.f13584d.equals(dVar.f13584d);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return (this.f13583c.hashCode() * 31) + this.f13584d.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f13583c + ", signature=" + this.f13584d + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f13583c.updateDiskCacheKey(messageDigest);
        this.f13584d.updateDiskCacheKey(messageDigest);
    }
}
