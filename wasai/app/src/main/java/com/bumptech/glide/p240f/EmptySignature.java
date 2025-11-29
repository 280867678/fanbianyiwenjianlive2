package com.bumptech.glide.p240f;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.f.b */
/* loaded from: classes.dex */
public final class EmptySignature implements Key {

    /* renamed from: b */
    private static final EmptySignature f13625b = new EmptySignature();

    public String toString() {
        return "EmptySignature";
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }

    /* renamed from: a */
    public static EmptySignature m11261a() {
        return f13625b;
    }

    private EmptySignature() {
    }
}
