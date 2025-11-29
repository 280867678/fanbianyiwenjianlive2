package com.bumptech.glide.load;

import com.bumptech.glide.p295t.C3945b;
import java.security.MessageDigest;
import p006b.p020d.C0926a;

/* renamed from: com.bumptech.glide.load.j */
/* loaded from: classes.dex */
public final class C3542j implements AbstractC3537g {

    /* renamed from: b */
    private final C0926a<C3539i<?>, Object> f14094b = new C3945b();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private static <T> void m13923e(C3539i<T> c3539i, Object obj, MessageDigest messageDigest) {
        c3539i.m13927g(obj, messageDigest);
    }

    /* renamed from: b */
    public <T> T m13926b(C3539i<T> c3539i) {
        return this.f14094b.containsKey(c3539i) ? (T) this.f14094b.get(c3539i) : c3539i.m13931c();
    }

    /* renamed from: c */
    public void m13925c(C3542j c3542j) {
        this.f14094b.mo12989j(c3542j.f14094b);
    }

    /* renamed from: d */
    public <T> C3542j m13924d(C3539i<T> c3539i, T t) {
        this.f14094b.put(c3539i, t);
        return this;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C3542j) {
            return this.f14094b.equals(((C3542j) obj).f14094b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        return this.f14094b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f14094b + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (int i = 0; i < this.f14094b.size(); i++) {
            m13923e(this.f14094b.m22528i(i), this.f14094b.m22527m(i), messageDigest);
        }
    }
}
