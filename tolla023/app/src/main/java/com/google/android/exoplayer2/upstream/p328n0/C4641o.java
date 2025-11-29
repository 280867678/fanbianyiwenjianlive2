package com.google.android.exoplayer2.upstream.p328n0;

import android.net.Uri;

/* renamed from: com.google.android.exoplayer2.upstream.n0.o */
/* loaded from: classes.dex */
public final /* synthetic */ class C4641o {
    /* renamed from: a */
    public static long m12004a(AbstractC4642p abstractC4642p) {
        return abstractC4642p.mo11993b("exo_len", -1L);
    }

    /* renamed from: b */
    public static Uri m12003b(AbstractC4642p abstractC4642p) {
        String mo11994a = abstractC4642p.mo11994a("exo_redir", null);
        if (mo11994a == null) {
            return null;
        }
        return Uri.parse(mo11994a);
    }
}
