package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;

/* compiled from: ContentMetadataInternal.java */
/* loaded from: classes.dex */
final class j {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5550a = "exo_";

    /* renamed from: b  reason: collision with root package name */
    private static final String f5551b = "exo_redir";

    /* renamed from: c  reason: collision with root package name */
    private static final String f5552c = "exo_len";

    private j() {
    }

    public static long a(i iVar) {
        return iVar.a(f5552c, -1L);
    }

    @Nullable
    public static Uri b(i iVar) {
        String a2 = iVar.a(f5551b, (String) null);
        if (a2 == null) {
            return null;
        }
        return Uri.parse(a2);
    }

    public static void a(k kVar, long j) {
        kVar.a(f5552c, j);
    }

    public static void a(k kVar) {
        kVar.a(f5552c);
    }

    public static void b(k kVar) {
        kVar.a(f5551b);
    }

    public static void a(k kVar, Uri uri) {
        kVar.a(f5551b, uri.toString());
    }
}
