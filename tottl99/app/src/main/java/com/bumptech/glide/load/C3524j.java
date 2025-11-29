package com.bumptech.glide.load;

import com.bumptech.glide.p296t.C3927b;
import java.security.MessageDigest;
import p006b.p020d.C0908a;

/* renamed from: com.bumptech.glide.load.j */
/* loaded from: classes.dex */
public final class C3524j implements AbstractC3519g {

    /* renamed from: b */
    private final C0908a<C3521i<?>, Object> f14088b = new C3927b();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private static <T> void m16031e(C3521i<T> c3521i, Object obj, MessageDigest messageDigest) {
        c3521i.mo12998g(obj, messageDigest);
    }

    /* renamed from: b */
    public <T> T mo13002b(C3521i<T> c3521i) {
        return this.f14088b.containsKey(c3521i) ? (T) this.f14088b.get(c3521i) : c3521i.mo12996c();
    }

    /* renamed from: c */
    public void mo13003c(C3524j c3524j) {
        this.f14088b.mo5386j(c3524j.f14088b);
    }

    /* renamed from: d */
    public <T> C3524j mo13004d(C3521i<T> c3521i, T t) {
        this.f14088b.put(c3521i, t);
        return this;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C3524j) {
            return this.f14088b.equals(((C3524j) obj).f14088b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        return this.f14088b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f14088b + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (int i = 0; i < this.f14088b.size(); i++) {
            m16031e(this.f14088b.mo5384i(i), this.f14088b.mo5389m(i), messageDigest);
        }
    }
}
