package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.upstream.cache.j */
/* loaded from: classes.dex */
final class ContentMetadataInternal {

    /* renamed from: a */
    private static final String f18167a = "exo_";

    /* renamed from: b */
    private static final String f18168b = "exo_redir";

    /* renamed from: c */
    private static final String f18169c = "exo_len";

    /* renamed from: a */
    public static long m20555a(ContentMetadata iVar) {
        return iVar.mo20537a(f18169c, -1L);
    }

    /* renamed from: a */
    public static void m20553a(ContentMetadataMutations kVar, long j) {
        kVar.m20547a(f18169c, j);
    }

    /* renamed from: a */
    public static void m20554a(ContentMetadataMutations kVar) {
        kVar.m20548a(f18169c);
    }

    @Nullable
    /* renamed from: b */
    public static Uri m20551b(ContentMetadata iVar) {
        String a = iVar.mo20536a(f18168b, (String) null);
        if (a == null) {
            return null;
        }
        return Uri.parse(a);
    }

    /* renamed from: a */
    public static void m20552a(ContentMetadataMutations kVar, Uri uri) {
        kVar.m20545a(f18168b, uri.toString());
    }

    /* renamed from: b */
    public static void m20550b(ContentMetadataMutations kVar) {
        kVar.m20548a(f18168b);
    }

    private ContentMetadataInternal() {
    }
}
