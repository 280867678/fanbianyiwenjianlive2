package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.b */
/* loaded from: classes.dex */
public final class SsUtil {
    /* renamed from: a */
    public static Uri m21453a(Uri uri) {
        return C2493ab.m20329d(uri.getLastPathSegment()).matches("manifest(\\(.+\\))?") ? uri : Uri.withAppendedPath(uri, "Manifest");
    }

    private SsUtil() {
    }
}
