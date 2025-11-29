package com.google.android.exoplayer2.drm;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class MediaDrmCallbackException extends IOException {

    /* renamed from: a */
    public final DataSpec f14993a;

    /* renamed from: b */
    public final Uri f14994b;

    /* renamed from: c */
    public final Map<String, List<String>> f14995c;

    /* renamed from: d */
    public final long f14996d;

    public MediaDrmCallbackException(DataSpec dataSpec, Uri uri, Map<String, List<String>> map, long j, Throwable th) {
        super(th);
        this.f14993a = dataSpec;
        this.f14994b = uri;
        this.f14995c = map;
        this.f14996d = j;
    }
}
