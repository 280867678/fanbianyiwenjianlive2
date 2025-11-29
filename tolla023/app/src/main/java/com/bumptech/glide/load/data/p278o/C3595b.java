package com.bumptech.glide.load.data.p278o;

import android.net.Uri;

/* renamed from: com.bumptech.glide.load.data.o.b */
/* loaded from: classes.dex */
public final class C3595b {
    /* renamed from: a */
    public static boolean m14867a(Uri uri) {
        return m14866b(uri) && !m14863e(uri);
    }

    /* renamed from: b */
    public static boolean m14866b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: c */
    public static boolean m14865c(Uri uri) {
        return m14866b(uri) && m14863e(uri);
    }

    /* renamed from: d */
    public static boolean m14864d(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    /* renamed from: e */
    private static boolean m14863e(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
