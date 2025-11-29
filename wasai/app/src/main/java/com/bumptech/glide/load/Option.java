package com.bumptech.glide.load;

import com.bumptech.glide.p241g.C2725j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.i */
/* loaded from: classes.dex */
public final class Option<T> {

    /* renamed from: a */
    private static final AbstractC2901a<Object> f14343a = new AbstractC2901a<Object>() { // from class: com.bumptech.glide.load.i.1
        @Override // com.bumptech.glide.load.Option.AbstractC2901a
        /* renamed from: a */
        public void mo10480a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    };

    /* renamed from: b */
    private final T f14344b;

    /* renamed from: c */
    private final AbstractC2901a<T> f14345c;

    /* renamed from: d */
    private final String f14346d;

    /* renamed from: e */
    private volatile byte[] f14347e;

    /* compiled from: Option.java */
    /* renamed from: com.bumptech.glide.load.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC2901a<T> {
        /* renamed from: a */
        void mo10480a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    /* renamed from: a */
    public static <T> Option<T> m10485a(String str) {
        return new Option<>(str, null, m10481c());
    }

    /* renamed from: a */
    public static <T> Option<T> m10484a(String str, T t) {
        return new Option<>(str, t, m10481c());
    }

    /* renamed from: a */
    public static <T> Option<T> m10483a(String str, T t, AbstractC2901a<T> aVar) {
        return new Option<>(str, t, aVar);
    }

    private Option(String str, T t, AbstractC2901a<T> aVar) {
        this.f14346d = C2725j.m11212a(str);
        this.f14344b = t;
        this.f14345c = (AbstractC2901a) C2725j.m11214a(aVar);
    }

    /* renamed from: a */
    public T m10487a() {
        return this.f14344b;
    }

    /* renamed from: a */
    public void m10486a(T t, MessageDigest messageDigest) {
        this.f14345c.mo10480a(m10482b(), t, messageDigest);
    }

    /* renamed from: b */
    private byte[] m10482b() {
        if (this.f14347e == null) {
            this.f14347e = this.f14346d.getBytes(Key.f14341a);
        }
        return this.f14347e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Option) {
            return this.f14346d.equals(((Option) obj).f14346d);
        }
        return false;
    }

    public int hashCode() {
        return this.f14346d.hashCode();
    }

    /* renamed from: c */
    private static <T> AbstractC2901a<T> m10481c() {
        return (AbstractC2901a<T>) f14343a;
    }

    public String toString() {
        return "Option{key='" + this.f14346d + "'}";
    }
}
