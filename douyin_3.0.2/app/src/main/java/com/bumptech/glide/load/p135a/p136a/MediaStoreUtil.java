package com.bumptech.glide.load.p135a.p136a;

import android.net.Uri;
import com.google.firebase.analytics.FirebaseAnalytics;

/* renamed from: com.bumptech.glide.load.a.a.b */
/* loaded from: classes.dex */
public final class MediaStoreUtil {

    /* renamed from: a */
    private static final int f11452a = 512;

    /* renamed from: b */
    private static final int f11453b = 384;

    /* renamed from: a */
    public static boolean m25319a(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= f11453b;
    }

    private MediaStoreUtil() {
    }

    /* renamed from: a */
    public static boolean m25318a(Uri uri) {
        return uri != null && FirebaseAnalytics.C4012b.f22900N.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: d */
    private static boolean m25315d(Uri uri) {
        return uri.getPathSegments().contains("video");
    }

    /* renamed from: b */
    public static boolean m25317b(Uri uri) {
        return m25318a(uri) && m25315d(uri);
    }

    /* renamed from: c */
    public static boolean m25316c(Uri uri) {
        return m25318a(uri) && !m25315d(uri);
    }
}
