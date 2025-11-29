package p067e.p170j.p171a.p172a.p196r0.p203l0.p204f;

import android.net.Uri;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.l0.f.b */
/* loaded from: classes.dex */
public final class SsUtil {
    /* renamed from: a */
    public static Uri m7124a(Uri uri) {
        return C4643i0.m6219j(uri.getLastPathSegment()).matches("manifest(\\(.+\\))?") ? uri : Uri.withAppendedPath(uri, "Manifest");
    }
}
