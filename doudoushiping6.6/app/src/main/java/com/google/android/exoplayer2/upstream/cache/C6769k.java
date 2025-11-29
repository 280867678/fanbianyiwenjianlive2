package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;

/* renamed from: com.google.android.exoplayer2.upstream.cache.k */
/* loaded from: classes4.dex */
final class C6769k {

    /* renamed from: a */
    private static final String f22307a = "exo_";

    /* renamed from: b */
    private static final String f22308b = "exo_redir";

    /* renamed from: c */
    private static final String f22309c = "exo_len";

    /* renamed from: a */
    public static long m47986a(AbstractC6768j jVar) {
        return jVar.mo47968a(f22309c, -1L);
    }

    /* renamed from: a */
    public static void m47984a(C6770l lVar, long j) {
        lVar.m47978a(f22309c, j);
    }

    /* renamed from: a */
    public static void m47985a(C6770l lVar) {
        lVar.m47979a(f22309c);
    }

    @AbstractC0209ag
    /* renamed from: b */
    public static Uri m47982b(AbstractC6768j jVar) {
        String a = jVar.mo47967a(f22308b, (String) null);
        if (a == null) {
            return null;
        }
        return Uri.parse(a);
    }

    /* renamed from: a */
    public static void m47983a(C6770l lVar, Uri uri) {
        lVar.m47976a(f22308b, uri.toString());
    }

    /* renamed from: b */
    public static void m47981b(C6770l lVar) {
        lVar.m47979a(f22308b);
    }

    private C6769k() {
    }
}
