package com.bumptech.glide.p134d;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.d.c */
/* loaded from: classes.dex */
public final class EmptySignature implements Key {

    /* renamed from: c */
    private static final EmptySignature f11294c = new EmptySignature();

    public String toString() {
        return "EmptySignature";
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
    }

    @NonNull
    /* renamed from: a */
    public static EmptySignature m25440a() {
        return f11294c;
    }

    private EmptySignature() {
    }
}
