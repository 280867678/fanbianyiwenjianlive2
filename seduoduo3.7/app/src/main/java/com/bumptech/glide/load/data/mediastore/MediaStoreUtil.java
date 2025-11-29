package com.bumptech.glide.load.data.mediastore;

import android.net.Uri;

/* loaded from: classes.dex */
public final class MediaStoreUtil {
    /* renamed from: a */
    public static boolean m32985a(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    /* renamed from: a */
    public static boolean m32984a(Uri uri) {
        return m32983b(uri) && !m32981d(uri);
    }

    /* renamed from: b */
    public static boolean m32983b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: c */
    public static boolean m32982c(Uri uri) {
        return m32983b(uri) && m32981d(uri);
    }

    /* renamed from: d */
    public static boolean m32981d(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
