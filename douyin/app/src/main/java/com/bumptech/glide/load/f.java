package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.b.a;
import b.b.i;
import com.bumptech.glide.util.b;
import java.security.MessageDigest;

/* compiled from: Options.java */
/* loaded from: classes.dex */
public final class f implements c {

    /* renamed from: c  reason: collision with root package name */
    private final a<e<?>, Object> f3906c = new b();

    public void a(@NonNull f fVar) {
        this.f3906c.a((i<? extends e<?>, ? extends Object>) fVar.f3906c);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f3906c.equals(((f) obj).f3906c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.f3906c.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f3906c + '}';
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        for (int i = 0; i < this.f3906c.size(); i++) {
            a(this.f3906c.b(i), this.f3906c.d(i), messageDigest);
        }
    }

    @NonNull
    public <T> f a(@NonNull e<T> eVar, @NonNull T t) {
        this.f3906c.put(eVar, t);
        return this;
    }

    @Nullable
    public <T> T a(@NonNull e<T> eVar) {
        return this.f3906c.containsKey(eVar) ? (T) this.f3906c.get(eVar) : eVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void a(@NonNull e<T> eVar, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        eVar.a((e<T>) obj, messageDigest);
    }
}
