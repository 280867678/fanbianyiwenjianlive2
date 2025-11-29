package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* compiled from: Key.java */
/* renamed from: com.bumptech.glide.load.c */
/* loaded from: classes.dex */
public interface AbstractC2119c {

    /* renamed from: a */
    public static final String f13400a = "UTF-8";

    /* renamed from: b */
    public static final Charset f13401b = Charset.forName("UTF-8");

    boolean equals(Object obj);

    int hashCode();

    void updateDiskCacheKey(@NonNull MessageDigest messageDigest);
}
