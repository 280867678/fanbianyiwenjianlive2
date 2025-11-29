package com.bumptech.glide.load.data.p273o;

import android.net.Uri;

/* renamed from: com.bumptech.glide.load.data.o.b */
/* loaded from: classes.dex */
public final class C3522b {
    /* renamed from: a */
    public static boolean m13956a(Uri uri) {
        return m13955b(uri) && !m13952e(uri);
    }

    /* renamed from: b */
    public static boolean m13955b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: c */
    public static boolean m13954c(Uri uri) {
        return m13955b(uri) && m13952e(uri);
    }

    /* renamed from: d */
    public static boolean m13953d(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    /* renamed from: e */
    private static boolean m13952e(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
