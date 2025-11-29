package com.bumptech.glide.load;

import com.bumptech.glide.p296t.C3938j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.i */
/* loaded from: classes.dex */
public final class C3521i<T> {

    /* renamed from: a */
    private static final AbstractC3523b<Object> f14083a = new C3522a();

    /* renamed from: b */
    private final T f14084b;

    /* renamed from: c */
    private final AbstractC3523b<T> f14085c;

    /* renamed from: d */
    private final String f14086d;

    /* renamed from: e */
    private volatile byte[] f14087e;

    /* renamed from: com.bumptech.glide.load.i$a */
    /* loaded from: classes.dex */
    class C3522a implements AbstractC3523b<Object> {
        C3522a() {
        }

        @Override // com.bumptech.glide.load.C3521i.AbstractC3523b
        /* renamed from: a */
        public void mo13001a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    /* renamed from: com.bumptech.glide.load.i$b */
    /* loaded from: classes.dex */
    public interface AbstractC3523b<T> {
        /* renamed from: a */
        void mo13001a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    private C3521i(String str, T t, AbstractC3523b<T> abstractC3523b) {
        this.f14086d = C3938j.m17437b(str);
        this.f14084b = t;
        this.f14085c = (AbstractC3523b) C3938j.m17439d(abstractC3523b);
    }

    /* renamed from: a */
    public static <T> C3521i<T> m16022a(String str, T t, AbstractC3523b<T> abstractC3523b) {
        return new C3521i<>(str, t, abstractC3523b);
    }

    /* renamed from: b */
    private static <T> AbstractC3523b<T> m16023b() {
        return (AbstractC3523b<T>) f14083a;
    }

    /* renamed from: d */
    private byte[] m16024d() {
        if (this.f14087e == null) {
            this.f14087e = this.f14086d.getBytes(AbstractC3519g.f14081a);
        }
        return this.f14087e;
    }

    /* renamed from: e */
    public static <T> C3521i<T> m16025e(String str) {
        return new C3521i<>(str, null, m16023b());
    }

    /* renamed from: f */
    public static <T> C3521i<T> m16026f(String str, T t) {
        return new C3521i<>(str, t, m16023b());
    }

    /* renamed from: c */
    public T mo12996c() {
        return this.f14084b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3521i) {
            return this.f14086d.equals(((C3521i) obj).f14086d);
        }
        return false;
    }

    /* renamed from: g */
    public void mo12998g(T t, MessageDigest messageDigest) {
        this.f14085c.mo13001a(m16024d(), t, messageDigest);
    }

    public int hashCode() {
        return this.f14086d.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f14086d + "'}";
    }
}
