package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.upstream.cache.j */
/* loaded from: classes.dex */
final class ContentMetadataInternal {

    /* renamed from: a */
    private static final String f20193a = "exo_";

    /* renamed from: b */
    private static final String f20194b = "exo_redir";

    /* renamed from: c */
    private static final String f20195c = "exo_len";

    /* renamed from: a */
    public static long m23140a(ContentMetadata iVar) {
        return iVar.mo23122a(f20195c, -1L);
    }

    /* renamed from: a */
    public static void m23138a(ContentMetadataMutations kVar, long j) {
        kVar.m23132a(f20195c, j);
    }

    /* renamed from: a */
    public static void m23139a(ContentMetadataMutations kVar) {
        kVar.m23133a(f20195c);
    }

    @Nullable
    /* renamed from: b */
    public static Uri m23136b(ContentMetadata iVar) {
        String a = iVar.mo23121a(f20194b, (String) null);
        if (a == null) {
            return null;
        }
        return Uri.parse(a);
    }

    /* renamed from: a */
    public static void m23137a(ContentMetadataMutations kVar, Uri uri) {
        kVar.m23130a(f20194b, uri.toString());
    }

    /* renamed from: b */
    public static void m23135b(ContentMetadataMutations kVar) {
        kVar.m23133a(f20194b);
    }

    private ContentMetadataInternal() {
    }
}
