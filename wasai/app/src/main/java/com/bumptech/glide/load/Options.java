package com.bumptech.glide.load;

import android.support.p025v4.p033f.ArrayMap;
import android.support.p025v4.p033f.SimpleArrayMap;
import com.bumptech.glide.p241g.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.j */
/* loaded from: classes.dex */
public final class Options implements Key {

    /* renamed from: b */
    private final ArrayMap<Option<?>, Object> f14348b = new CachedHashCodeArrayMap();

    /* renamed from: a */
    public void m10476a(Options jVar) {
        this.f14348b.mo11236a((SimpleArrayMap<? extends Option<?>, ? extends Object>) jVar.f14348b);
    }

    /* renamed from: a */
    public <T> Options m10478a(Option<T> iVar, T t) {
        this.f14348b.put(iVar, t);
        return this;
    }

    /* renamed from: a */
    public <T> T m10479a(Option<T> iVar) {
        return this.f14348b.containsKey(iVar) ? (T) this.f14348b.get(iVar) : iVar.m10487a();
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof Options) {
            return this.f14348b.equals(((Options) obj).f14348b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f14348b.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (int i = 0; i < this.f14348b.size(); i++) {
            m10477a(this.f14348b.m24257b(i), this.f14348b.m24255c(i), messageDigest);
        }
    }

    public String toString() {
        return "Options{values=" + this.f14348b + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static <T> void m10477a(Option<T> iVar, Object obj, MessageDigest messageDigest) {
        iVar.m10486a((Option<T>) obj, messageDigest);
    }
}
