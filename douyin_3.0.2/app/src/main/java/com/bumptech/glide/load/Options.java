package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import androidx.p013b.SimpleArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.f */
/* loaded from: classes.dex */
public final class Options implements Key {

    /* renamed from: c */
    private final ArrayMap<Option<?>, Object> f12078c = new CachedHashCodeArrayMap();

    /* renamed from: a */
    public void m24788a(@NonNull Options fVar) {
        this.f12078c.mo24222a((SimpleArrayMap<? extends Option<?>, ? extends Object>) fVar.f12078c);
    }

    @NonNull
    /* renamed from: a */
    public <T> Options m24790a(@NonNull Option<T> eVar, @NonNull T t) {
        this.f12078c.put(eVar, t);
        return this;
    }

    @Nullable
    /* renamed from: a */
    public <T> T m24791a(@NonNull Option<T> eVar) {
        return this.f12078c.containsKey(eVar) ? (T) this.f12078c.get(eVar) : eVar.m25145a();
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof Options) {
            return this.f12078c.equals(((Options) obj).f12078c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f12078c.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        for (int i = 0; i < this.f12078c.size(); i++) {
            m24789a(this.f12078c.m37279b(i), this.f12078c.m37277c(i), messageDigest);
        }
    }

    public String toString() {
        return "Options{values=" + this.f12078c + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static <T> void m24789a(@NonNull Option<T> eVar, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        eVar.m25144a((Option<T>) obj, messageDigest);
    }
}
