package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.C2280k;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.e */
/* loaded from: classes.dex */
public final class Option<T> {

    /* renamed from: a */
    private static final AbstractC2121a<Object> f13403a = new AbstractC2121a<Object>() { // from class: com.bumptech.glide.load.e.1
        @Override // com.bumptech.glide.load.Option.AbstractC2121a
        /* renamed from: a */
        public void mo27832a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    };

    /* renamed from: b */
    private final T f13404b;

    /* renamed from: c */
    private final AbstractC2121a<T> f13405c;

    /* renamed from: d */
    private final String f13406d;

    /* renamed from: e */
    private volatile byte[] f13407e;

    /* compiled from: Option.java */
    /* renamed from: com.bumptech.glide.load.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2121a<T> {
        /* renamed from: a */
        void mo27832a(@NonNull byte[] bArr, @NonNull T t, @NonNull MessageDigest messageDigest);
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m28276a(@NonNull String str) {
        return new Option<>(str, null, m28271c());
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m28274a(@NonNull String str, @NonNull T t) {
        return new Option<>(str, t, m28271c());
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m28275a(@NonNull String str, @NonNull AbstractC2121a<T> aVar) {
        return new Option<>(str, null, aVar);
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m28273a(@NonNull String str, @Nullable T t, @NonNull AbstractC2121a<T> aVar) {
        return new Option<>(str, t, aVar);
    }

    private Option(@NonNull String str, @Nullable T t, @NonNull AbstractC2121a<T> aVar) {
        this.f13406d = C2280k.m27320a(str);
        this.f13404b = t;
        this.f13405c = (AbstractC2121a) C2280k.m27322a(aVar);
    }

    @Nullable
    /* renamed from: a */
    public T m28278a() {
        return this.f13404b;
    }

    /* renamed from: a */
    public void m28277a(@NonNull T t, @NonNull MessageDigest messageDigest) {
        this.f13405c.mo27832a(m28272b(), t, messageDigest);
    }

    @NonNull
    /* renamed from: b */
    private byte[] m28272b() {
        if (this.f13407e == null) {
            this.f13407e = this.f13406d.getBytes(AbstractC2119c.f13401b);
        }
        return this.f13407e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Option) {
            return this.f13406d.equals(((Option) obj).f13406d);
        }
        return false;
    }

    public int hashCode() {
        return this.f13406d.hashCode();
    }

    @NonNull
    /* renamed from: c */
    private static <T> AbstractC2121a<T> m28271c() {
        return (AbstractC2121a<T>) f13403a;
    }

    public String toString() {
        return "Option{key='" + this.f13406d + "'}";
    }
}
