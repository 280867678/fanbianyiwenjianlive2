package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.util.b0;

/* compiled from: SsUtil.java */
/* loaded from: classes.dex */
public final class b {
    private b() {
    }

    public static Uri a(Uri uri) {
        return b0.k(uri.getLastPathSegment()).matches("manifest(\\(.+\\))?") ? uri : Uri.withAppendedPath(uri, "Manifest");
    }
}
