package e.j.a.a.r0.l0.f;

import android.net.Uri;
import e.j.a.a.w0.i0;

/* compiled from: SsUtil.java */
/* loaded from: classes.dex */
public final class b {
    public static Uri a(Uri uri) {
        return i0.j(uri.getLastPathSegment()).matches("manifest(\\(.+\\))?") ? uri : Uri.withAppendedPath(uri, "Manifest");
    }
}
