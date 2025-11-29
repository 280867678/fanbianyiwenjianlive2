package p013c.p017b.p018a.p019a.p054o.p055a;

import android.net.Uri;
import androidx.annotation.Nullable;

/* renamed from: c.b.a.a.o.a.d */
/* loaded from: classes.dex */
public final /* synthetic */ class ContentMetadata {
    /* renamed from: a */
    public static long m35932a(com.google.android.exoplayer2.upstream.cache.ContentMetadata contentMetadata) {
        return contentMetadata.mo25780a("exo_len", -1L);
    }

    @Nullable
    /* renamed from: b */
    public static Uri m35931b(com.google.android.exoplayer2.upstream.cache.ContentMetadata contentMetadata) {
        String a = contentMetadata.mo25779a("exo_redir", (String) null);
        if (a == null) {
            return null;
        }
        return Uri.parse(a);
    }
}
