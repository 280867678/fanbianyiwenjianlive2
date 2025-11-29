package com.google.android.exoplayer2.upstream.p323n0;

import android.net.Uri;

/* renamed from: com.google.android.exoplayer2.upstream.n0.o */
/* loaded from: classes.dex */
public final /* synthetic */ class C4568o {
    /* renamed from: a */
    public static long m11094a(AbstractC4569p abstractC4569p) {
        return abstractC4569p.mo11083b("exo_len", -1L);
    }

    /* renamed from: b */
    public static Uri m11093b(AbstractC4569p abstractC4569p) {
        String mo11084a = abstractC4569p.mo11084a("exo_redir", null);
        if (mo11084a == null) {
            return null;
        }
        return Uri.parse(mo11084a);
    }
}
