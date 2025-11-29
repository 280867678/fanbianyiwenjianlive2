package com.bumptech.glide.p141d;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.AbstractC2119c;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.d.c */
/* loaded from: classes.dex */
public final class EmptySignature implements AbstractC2119c {

    /* renamed from: c */
    private static final EmptySignature f13038c = new EmptySignature();

    public String toString() {
        return "EmptySignature";
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
    }

    @NonNull
    /* renamed from: a */
    public static EmptySignature m28573a() {
        return f13038c;
    }

    private EmptySignature() {
    }
}
