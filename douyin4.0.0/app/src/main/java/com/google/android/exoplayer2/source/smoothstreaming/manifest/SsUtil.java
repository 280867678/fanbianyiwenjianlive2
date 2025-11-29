package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.b */
/* loaded from: classes.dex */
public final class SsUtil {
    /* renamed from: a */
    public static Uri m24038a(Uri uri) {
        return C2855ab.m22914d(uri.getLastPathSegment()).matches("manifest(\\(.+\\))?") ? uri : Uri.withAppendedPath(uri, "Manifest");
    }

    private SsUtil() {
    }
}
