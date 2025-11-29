package com.bumptech.glide.load.data.p274o;

import android.net.Uri;

/* renamed from: com.bumptech.glide.load.data.o.b */
/* loaded from: classes.dex */
public final class C3504b {
    /* renamed from: a */
    public static boolean m15988a(Uri uri) {
        return m15989b(uri) && !m15992e(uri);
    }

    /* renamed from: b */
    public static boolean m15989b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: c */
    public static boolean m15990c(Uri uri) {
        return m15989b(uri) && m15992e(uri);
    }

    /* renamed from: d */
    public static boolean m15991d(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    /* renamed from: e */
    private static boolean m15992e(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
