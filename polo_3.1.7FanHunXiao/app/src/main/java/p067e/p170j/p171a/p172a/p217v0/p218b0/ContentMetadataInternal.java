package p067e.p170j.p171a.p172a.p217v0.p218b0;

import android.net.Uri;
import android.support.annotation.Nullable;

/* renamed from: e.j.a.a.v0.b0.l */
/* loaded from: classes.dex */
public final class ContentMetadataInternal {
    /* renamed from: a */
    public static long m6533a(ContentMetadata kVar) {
        return kVar.mo6518a("exo_len", -1L);
    }

    @Nullable
    /* renamed from: b */
    public static Uri m6529b(ContentMetadata kVar) {
        String a = kVar.mo6517a("exo_redir", (String) null);
        if (a == null) {
            return null;
        }
        return Uri.parse(a);
    }

    /* renamed from: a */
    public static void m6531a(ContentMetadataMutations mVar, long j) {
        mVar.m6526a("exo_len", j);
    }

    /* renamed from: a */
    public static void m6530a(ContentMetadataMutations mVar, Uri uri) {
        mVar.m6524a("exo_redir", uri.toString());
    }

    /* renamed from: a */
    public static void m6532a(ContentMetadataMutations mVar) {
        mVar.m6527a("exo_redir");
    }
}
