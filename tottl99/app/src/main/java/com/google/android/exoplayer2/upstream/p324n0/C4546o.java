package com.google.android.exoplayer2.upstream.p324n0;

import android.net.Uri;

/* renamed from: com.google.android.exoplayer2.upstream.n0.o */
/* loaded from: classes.dex */
public final /* synthetic */ class C4546o {
    /* renamed from: a */
    public static long m19669a(AbstractC4547p abstractC4547p) {
        return abstractC4547p.mo15842b("exo_len", -1L);
    }

    /* renamed from: b */
    public static Uri m19670b(AbstractC4547p abstractC4547p) {
        String mo15841a = abstractC4547p.mo15841a("exo_redir", null);
        if (mo15841a == null) {
            return null;
        }
        return Uri.parse(mo15841a);
    }
}
