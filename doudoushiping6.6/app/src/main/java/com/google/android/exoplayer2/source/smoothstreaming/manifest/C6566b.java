package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.b */
/* loaded from: classes4.dex */
public final class C6566b {
    /* renamed from: a */
    public static Uri m48878a(Uri uri) {
        return C6812ad.m47737d(uri.getLastPathSegment()).matches("manifest(\\(.+\\))?") ? uri : Uri.withAppendedPath(uri, "Manifest");
    }

    private C6566b() {
    }
}
