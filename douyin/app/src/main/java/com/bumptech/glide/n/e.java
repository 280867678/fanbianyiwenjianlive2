package com.bumptech.glide.n;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.util.k;
import java.security.MessageDigest;

/* compiled from: ObjectKey.java */
/* loaded from: classes.dex */
public final class e implements c {

    /* renamed from: c  reason: collision with root package name */
    private final Object f4178c;

    public e(@NonNull Object obj) {
        this.f4178c = k.a(obj);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f4178c.equals(((e) obj).f4178c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.f4178c.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f4178c + '}';
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f4178c.toString().getBytes(c.f3727b));
    }
}
