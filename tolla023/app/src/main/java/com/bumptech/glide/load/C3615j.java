package com.bumptech.glide.load;

import com.bumptech.glide.p300t.C4018b;
import java.security.MessageDigest;
import p006b.p020d.C0934a;

/* renamed from: com.bumptech.glide.load.j */
/* loaded from: classes.dex */
public final class C3615j implements AbstractC3610g {

    /* renamed from: b */
    private final C0934a<C3612i<?>, Object> f14267b = new C4018b();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private static <T> void m14834e(C3612i<T> c3612i, Object obj, MessageDigest messageDigest) {
        c3612i.m14838g(obj, messageDigest);
    }

    /* renamed from: b */
    public <T> T m14837b(C3612i<T> c3612i) {
        return this.f14267b.containsKey(c3612i) ? (T) this.f14267b.get(c3612i) : c3612i.m14842c();
    }

    /* renamed from: c */
    public void m14836c(C3615j c3615j) {
        this.f14267b.mo13900j(c3615j.f14267b);
    }

    /* renamed from: d */
    public <T> C3615j m14835d(C3612i<T> c3612i, T t) {
        this.f14267b.put(c3612i, t);
        return this;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C3615j) {
            return this.f14267b.equals(((C3615j) obj).f14267b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        return this.f14267b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f14267b + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (int i = 0; i < this.f14267b.size(); i++) {
            m14834e(this.f14267b.m23573i(i), this.f14267b.m23572m(i), messageDigest);
        }
    }
}
