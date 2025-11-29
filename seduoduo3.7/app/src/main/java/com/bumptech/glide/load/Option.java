package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class Option<T> {

    /* renamed from: a */
    public static final CacheKeyUpdater<Object> f11406a = new CacheKeyUpdater<Object>() { // from class: com.bumptech.glide.load.Option.1
        @Override // com.bumptech.glide.load.Option.CacheKeyUpdater
        /* renamed from: a */
        public void mo32461a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    };

    /* renamed from: b */
    public final T f11407b;

    /* renamed from: c */
    public final CacheKeyUpdater<T> f11408c;

    /* renamed from: d */
    public final String f11409d;

    /* renamed from: e */
    public volatile byte[] f11410e;

    /* loaded from: classes.dex */
    public interface CacheKeyUpdater<T> {
        /* renamed from: a */
        void mo32461a(@NonNull byte[] bArr, @NonNull T t, @NonNull MessageDigest messageDigest);
    }

    public Option(@NonNull String str, @Nullable T t, @NonNull CacheKeyUpdater<T> cacheKeyUpdater) {
        Preconditions.m32079a(str);
        this.f11409d = str;
        this.f11407b = t;
        Preconditions.m32081a(cacheKeyUpdater);
        this.f11408c = cacheKeyUpdater;
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m33024a(@NonNull String str) {
        return new Option<>(str, null, m33026a());
    }

    @Nullable
    /* renamed from: b */
    public T m33021b() {
        return this.f11407b;
    }

    @NonNull
    /* renamed from: c */
    public final byte[] m33020c() {
        if (this.f11410e == null) {
            this.f11410e = this.f11409d.getBytes(Key.f11404a);
        }
        return this.f11410e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Option) {
            return this.f11409d.equals(((Option) obj).f11409d);
        }
        return false;
    }

    public int hashCode() {
        return this.f11409d.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f11409d + "'}";
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m33023a(@NonNull String str, @NonNull T t) {
        return new Option<>(str, t, m33026a());
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m33022a(@NonNull String str, @Nullable T t, @NonNull CacheKeyUpdater<T> cacheKeyUpdater) {
        return new Option<>(str, t, cacheKeyUpdater);
    }

    /* renamed from: a */
    public void m33025a(@NonNull T t, @NonNull MessageDigest messageDigest) {
        this.f11408c.mo32461a(m33020c(), t, messageDigest);
    }

    @NonNull
    /* renamed from: a */
    public static <T> CacheKeyUpdater<T> m33026a() {
        return (CacheKeyUpdater<T>) f11406a;
    }
}
