package com.bumptech.glide.load;

import com.bumptech.glide.p295t.C3956j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.i */
/* loaded from: classes.dex */
public final class C3539i<T> {

    /* renamed from: a */
    private static final AbstractC3541b<Object> f14089a = new C3540a();

    /* renamed from: b */
    private final T f14090b;

    /* renamed from: c */
    private final AbstractC3541b<T> f14091c;

    /* renamed from: d */
    private final String f14092d;

    /* renamed from: e */
    private volatile byte[] f14093e;

    /* renamed from: com.bumptech.glide.load.i$a */
    /* loaded from: classes.dex */
    class C3540a implements AbstractC3541b<Object> {
        C3540a() {
        }

        @Override // com.bumptech.glide.load.C3539i.AbstractC3541b
        /* renamed from: a */
        public void mo13517a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    /* renamed from: com.bumptech.glide.load.i$b */
    /* loaded from: classes.dex */
    public interface AbstractC3541b<T> {
        /* renamed from: a */
        void mo13517a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    private C3539i(String str, T t, AbstractC3541b<T> abstractC3541b) {
        this.f14092d = C3956j.m12963b(str);
        this.f14090b = t;
        this.f14091c = (AbstractC3541b) C3956j.m12961d(abstractC3541b);
    }

    /* renamed from: a */
    public static <T> C3539i<T> m13933a(String str, T t, AbstractC3541b<T> abstractC3541b) {
        return new C3539i<>(str, t, abstractC3541b);
    }

    /* renamed from: b */
    private static <T> AbstractC3541b<T> m13932b() {
        return (AbstractC3541b<T>) f14089a;
    }

    /* renamed from: d */
    private byte[] m13930d() {
        if (this.f14093e == null) {
            this.f14093e = this.f14092d.getBytes(AbstractC3537g.f14087a);
        }
        return this.f14093e;
    }

    /* renamed from: e */
    public static <T> C3539i<T> m13929e(String str) {
        return new C3539i<>(str, null, m13932b());
    }

    /* renamed from: f */
    public static <T> C3539i<T> m13928f(String str, T t) {
        return new C3539i<>(str, t, m13932b());
    }

    /* renamed from: c */
    public T m13931c() {
        return this.f14090b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3539i) {
            return this.f14092d.equals(((C3539i) obj).f14092d);
        }
        return false;
    }

    /* renamed from: g */
    public void m13927g(T t, MessageDigest messageDigest) {
        this.f14091c.mo13517a(m13930d(), t, messageDigest);
    }

    public int hashCode() {
        return this.f14092d.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f14092d + "'}";
    }
}
