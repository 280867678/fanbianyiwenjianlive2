package com.bumptech.glide.load.p142a.p143a;

import android.net.Uri;
import com.google.firebase.analytics.FirebaseAnalytics;

/* renamed from: com.bumptech.glide.load.a.a.b */
/* loaded from: classes.dex */
public final class MediaStoreUtil {

    /* renamed from: a */
    private static final int f13196a = 512;

    /* renamed from: b */
    private static final int f13197b = 384;

    /* renamed from: a */
    public static boolean m28452a(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= f13197b;
    }

    private MediaStoreUtil() {
    }

    /* renamed from: a */
    public static boolean m28451a(Uri uri) {
        return uri != null && FirebaseAnalytics.C4375b.f24926N.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: d */
    private static boolean m28448d(Uri uri) {
        return uri.getPathSegments().contains("video");
    }

    /* renamed from: b */
    public static boolean m28450b(Uri uri) {
        return m28451a(uri) && m28448d(uri);
    }

    /* renamed from: c */
    public static boolean m28449c(Uri uri) {
        return m28451a(uri) && !m28448d(uri);
    }
}
