package e.j.a.a.v0.b0;

import android.net.Uri;
import android.support.annotation.Nullable;

/* compiled from: ContentMetadataInternal.java */
/* loaded from: classes.dex */
public final class l {
    public static long a(k kVar) {
        return kVar.a("exo_len", -1L);
    }

    @Nullable
    public static Uri b(k kVar) {
        String a2 = kVar.a("exo_redir", (String) null);
        if (a2 == null) {
            return null;
        }
        return Uri.parse(a2);
    }

    public static void a(m mVar, long j) {
        mVar.a("exo_len", j);
    }

    public static void a(m mVar, Uri uri) {
        mVar.a("exo_redir", uri.toString());
    }

    public static void a(m mVar) {
        mVar.a("exo_redir");
    }
}
