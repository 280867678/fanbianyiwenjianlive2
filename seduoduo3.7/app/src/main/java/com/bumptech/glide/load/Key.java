package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public interface Key {

    /* renamed from: a */
    public static final Charset f11404a = Charset.forName("UTF-8");

    /* renamed from: a */
    void mo32114a(@NonNull MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
