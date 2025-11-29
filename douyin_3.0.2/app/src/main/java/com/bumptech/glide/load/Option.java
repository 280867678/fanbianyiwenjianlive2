package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.C1995k;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.e */
/* loaded from: classes.dex */
public final class Option<T> {

    /* renamed from: a */
    private static final AbstractC1836a<Object> f11659a = new AbstractC1836a<Object>() { // from class: com.bumptech.glide.load.e.1
        @Override // com.bumptech.glide.load.Option.AbstractC1836a
        /* renamed from: a */
        public void mo24699a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    };

    /* renamed from: b */
    private final T f11660b;

    /* renamed from: c */
    private final AbstractC1836a<T> f11661c;

    /* renamed from: d */
    private final String f11662d;

    /* renamed from: e */
    private volatile byte[] f11663e;

    /* compiled from: Option.java */
    /* renamed from: com.bumptech.glide.load.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC1836a<T> {
        /* renamed from: a */
        void mo24699a(@NonNull byte[] bArr, @NonNull T t, @NonNull MessageDigest messageDigest);
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m25143a(@NonNull String str) {
        return new Option<>(str, null, m25138c());
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m25141a(@NonNull String str, @NonNull T t) {
        return new Option<>(str, t, m25138c());
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m25142a(@NonNull String str, @NonNull AbstractC1836a<T> aVar) {
        return new Option<>(str, null, aVar);
    }

    @NonNull
    /* renamed from: a */
    public static <T> Option<T> m25140a(@NonNull String str, @Nullable T t, @NonNull AbstractC1836a<T> aVar) {
        return new Option<>(str, t, aVar);
    }

    private Option(@NonNull String str, @Nullable T t, @NonNull AbstractC1836a<T> aVar) {
        this.f11662d = C1995k.m24187a(str);
        this.f11660b = t;
        this.f11661c = (AbstractC1836a) C1995k.m24189a(aVar);
    }

    @Nullable
    /* renamed from: a */
    public T m25145a() {
        return this.f11660b;
    }

    /* renamed from: a */
    public void m25144a(@NonNull T t, @NonNull MessageDigest messageDigest) {
        this.f11661c.mo24699a(m25139b(), t, messageDigest);
    }

    @NonNull
    /* renamed from: b */
    private byte[] m25139b() {
        if (this.f11663e == null) {
            this.f11663e = this.f11662d.getBytes(Key.f11657b);
        }
        return this.f11663e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Option) {
            return this.f11662d.equals(((Option) obj).f11662d);
        }
        return false;
    }

    public int hashCode() {
        return this.f11662d.hashCode();
    }

    @NonNull
    /* renamed from: c */
    private static <T> AbstractC1836a<T> m25138c() {
        return (AbstractC1836a<T>) f11659a;
    }

    public String toString() {
        return "Option{key='" + this.f11662d + "'}";
    }
}
