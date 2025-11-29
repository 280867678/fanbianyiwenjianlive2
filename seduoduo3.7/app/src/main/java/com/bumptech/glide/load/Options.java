package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class Options implements Key {

    /* renamed from: a */
    public final ArrayMap<Option<?>, Object> f11411a = new CachedHashCodeArrayMap();

    /* renamed from: a */
    public void m33016a(@NonNull Options options) {
        this.f11411a.mo32106a((SimpleArrayMap<? extends Option<?>, ? extends Object>) options.f11411a);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof Options) {
            return this.f11411a.equals(((Options) obj).f11411a);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f11411a.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f11411a + '}';
    }

    @NonNull
    /* renamed from: a */
    public <T> Options m33018a(@NonNull Option<T> option, @NonNull T t) {
        this.f11411a.put(option, t);
        return this;
    }

    @Nullable
    /* renamed from: a */
    public <T> T m33019a(@NonNull Option<T> option) {
        return this.f11411a.containsKey(option) ? (T) this.f11411a.get(option) : option.m33021b();
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        for (int i = 0; i < this.f11411a.size(); i++) {
            m33017a(this.f11411a.m41422c(i), this.f11411a.m41421e(i), messageDigest);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> void m33017a(@NonNull Option<T> option, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        option.m33025a((Option<T>) obj, messageDigest);
    }
}
