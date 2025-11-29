package com.bumptech.glide.signature;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class ObjectKey implements Key {

    /* renamed from: a */
    public final Object f12344a;

    public ObjectKey(@NonNull Object obj) {
        Preconditions.m32081a(obj);
        this.f12344a = obj;
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f12344a.toString().getBytes(Key.f11404a));
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof ObjectKey) {
            return this.f12344a.equals(((ObjectKey) obj).f12344a);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f12344a.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f12344a + '}';
    }
}
