package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.k;
import java.security.MessageDigest;

/* compiled from: Option.java */
/* loaded from: classes.dex */
public final class e<T> {
    private static final b<Object> e = new a();

    /* renamed from: a  reason: collision with root package name */
    private final T f3729a;

    /* renamed from: b  reason: collision with root package name */
    private final b<T> f3730b;

    /* renamed from: c  reason: collision with root package name */
    private final String f3731c;

    /* renamed from: d  reason: collision with root package name */
    private volatile byte[] f3732d;

    /* compiled from: Option.java */
    /* loaded from: classes.dex */
    class a implements b<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.e.b
        public void a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }

    /* compiled from: Option.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(@NonNull byte[] bArr, @NonNull T t, @NonNull MessageDigest messageDigest);
    }

    private e(@NonNull String str, @Nullable T t, @NonNull b<T> bVar) {
        this.f3731c = k.a(str);
        this.f3729a = t;
        this.f3730b = (b) k.a(bVar);
    }

    @NonNull
    public static <T> e<T> a(@NonNull String str) {
        return new e<>(str, null, b());
    }

    @NonNull
    private static <T> b<T> b() {
        return (b<T>) e;
    }

    @NonNull
    private byte[] c() {
        if (this.f3732d == null) {
            this.f3732d = this.f3731c.getBytes(c.f3727b);
        }
        return this.f3732d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f3731c.equals(((e) obj).f3731c);
        }
        return false;
    }

    public int hashCode() {
        return this.f3731c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f3731c + "'}";
    }

    @NonNull
    public static <T> e<T> a(@NonNull String str, @NonNull T t) {
        return new e<>(str, t, b());
    }

    @NonNull
    public static <T> e<T> a(@NonNull String str, @NonNull b<T> bVar) {
        return new e<>(str, null, bVar);
    }

    @NonNull
    public static <T> e<T> a(@NonNull String str, @Nullable T t, @NonNull b<T> bVar) {
        return new e<>(str, t, bVar);
    }

    @Nullable
    public T a() {
        return this.f3729a;
    }

    public void a(@NonNull T t, @NonNull MessageDigest messageDigest) {
        this.f3730b.a(c(), t, messageDigest);
    }
}
