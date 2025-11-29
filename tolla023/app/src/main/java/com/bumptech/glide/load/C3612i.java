package com.bumptech.glide.load;

import com.bumptech.glide.p300t.C4029j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.i */
/* loaded from: classes.dex */
public final class C3612i<T> {

    /* renamed from: a */
    private static final AbstractC3614b<Object> f14262a = new C3613a();

    /* renamed from: b */
    private final T f14263b;

    /* renamed from: c */
    private final AbstractC3614b<T> f14264c;

    /* renamed from: d */
    private final String f14265d;

    /* renamed from: e */
    private volatile byte[] f14266e;

    /* renamed from: com.bumptech.glide.load.i$a */
    /* loaded from: classes.dex */
    class C3613a implements AbstractC3614b<Object> {
        C3613a() {
        }

        @Override // com.bumptech.glide.load.C3612i.AbstractC3614b
        /* renamed from: a */
        public void mo14428a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    /* renamed from: com.bumptech.glide.load.i$b */
    /* loaded from: classes.dex */
    public interface AbstractC3614b<T> {
        /* renamed from: a */
        void mo14428a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    private C3612i(String str, T t, AbstractC3614b<T> abstractC3614b) {
        this.f14265d = C4029j.m13874b(str);
        this.f14263b = t;
        this.f14264c = (AbstractC3614b) C4029j.m13872d(abstractC3614b);
    }

    /* renamed from: a */
    public static <T> C3612i<T> m14844a(String str, T t, AbstractC3614b<T> abstractC3614b) {
        return new C3612i<>(str, t, abstractC3614b);
    }

    /* renamed from: b */
    private static <T> AbstractC3614b<T> m14843b() {
        return (AbstractC3614b<T>) f14262a;
    }

    /* renamed from: d */
    private byte[] m14841d() {
        if (this.f14266e == null) {
            this.f14266e = this.f14265d.getBytes(AbstractC3610g.f14260a);
        }
        return this.f14266e;
    }

    /* renamed from: e */
    public static <T> C3612i<T> m14840e(String str) {
        return new C3612i<>(str, null, m14843b());
    }

    /* renamed from: f */
    public static <T> C3612i<T> m14839f(String str, T t) {
        return new C3612i<>(str, t, m14843b());
    }

    /* renamed from: c */
    public T m14842c() {
        return this.f14263b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3612i) {
            return this.f14265d.equals(((C3612i) obj).f14265d);
        }
        return false;
    }

    /* renamed from: g */
    public void m14838g(T t, MessageDigest messageDigest) {
        this.f14264c.mo14428a(m14841d(), t, messageDigest);
    }

    public int hashCode() {
        return this.f14265d.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f14265d + "'}";
    }
}
