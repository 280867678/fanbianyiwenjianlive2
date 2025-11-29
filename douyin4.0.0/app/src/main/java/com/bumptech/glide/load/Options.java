package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import androidx.p013b.SimpleArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.f */
/* loaded from: classes.dex */
public final class Options implements AbstractC2119c {

    /* renamed from: c */
    private final ArrayMap<Option<?>, Object> f13822c = new CachedHashCodeArrayMap();

    /* renamed from: a */
    public void m27921a(@NonNull Options fVar) {
        this.f13822c.mo27355a((SimpleArrayMap<? extends Option<?>, ? extends Object>) fVar.f13822c);
    }

    @NonNull
    /* renamed from: a */
    public <T> Options m27923a(@NonNull Option<T> eVar, @NonNull T t) {
        this.f13822c.put(eVar, t);
        return this;
    }

    @Nullable
    /* renamed from: a */
    public <T> T m27924a(@NonNull Option<T> eVar) {
        return this.f13822c.containsKey(eVar) ? (T) this.f13822c.get(eVar) : eVar.m28278a();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof Options) {
            return this.f13822c.equals(((Options) obj).f13822c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return this.f13822c.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        for (int i = 0; i < this.f13822c.size(); i++) {
            m27922a(this.f13822c.m42201b(i), this.f13822c.m42199c(i), messageDigest);
        }
    }

    public String toString() {
        return "Options{values=" + this.f13822c + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static <T> void m27922a(@NonNull Option<T> eVar, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        eVar.m28277a((Option<T>) obj, messageDigest);
    }
}
