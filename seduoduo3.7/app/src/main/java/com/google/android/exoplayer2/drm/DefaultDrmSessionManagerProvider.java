package com.google.android.exoplayer2.drm;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import java.util.Map;

/* loaded from: classes.dex */
public final class DefaultDrmSessionManagerProvider implements DrmSessionManagerProvider {

    /* renamed from: a */
    public final Object f14951a = new Object();

    /* renamed from: b */
    public MediaItem.DrmConfiguration f14952b;

    /* renamed from: c */
    public DrmSessionManager f14953c;
    @Nullable

    /* renamed from: d */
    public HttpDataSource.Factory f14954d;
    @Nullable

    /* renamed from: e */
    public String f14955e;

    @Override // com.google.android.exoplayer2.drm.DrmSessionManagerProvider
    /* renamed from: a */
    public DrmSessionManager mo29465a(MediaItem mediaItem) {
        DrmSessionManager drmSessionManager;
        Assertions.m25717a(mediaItem.f13987c);
        MediaItem.DrmConfiguration drmConfiguration = mediaItem.f13987c.f14044c;
        if (drmConfiguration == null || Util.f19577a < 18) {
            return DrmSessionManager.f14970a;
        }
        synchronized (this.f14951a) {
            if (!Util.m25334a(drmConfiguration, this.f14952b)) {
                this.f14952b = drmConfiguration;
                this.f14953c = m29494a(drmConfiguration);
            }
            DrmSessionManager drmSessionManager2 = this.f14953c;
            Assertions.m25717a(drmSessionManager2);
            drmSessionManager = drmSessionManager2;
        }
        return drmSessionManager;
    }

    /* renamed from: a */
    public final DrmSessionManager m29494a(MediaItem.DrmConfiguration drmConfiguration) {
        HttpDataSource.Factory factory = this.f14954d;
        if (factory == null) {
            factory = new DefaultHttpDataSource.Factory().m25955a(this.f14955e);
        }
        Uri uri = drmConfiguration.f14028b;
        HttpMediaDrmCallback httpMediaDrmCallback = new HttpMediaDrmCallback(uri == null ? null : uri.toString(), drmConfiguration.f14032f, factory);
        for (Map.Entry<String, String> entry : drmConfiguration.f14029c.entrySet()) {
            httpMediaDrmCallback.m29425a(entry.getKey(), entry.getValue());
        }
        DefaultDrmSessionManager a = new DefaultDrmSessionManager.Builder().m29508a(drmConfiguration.f14027a, FrameworkMediaDrm.f14984a).m29507a(drmConfiguration.f14030d).m29505b(drmConfiguration.f14031e).m29506a(Ints.m17128a(drmConfiguration.f14033g)).m29509a(httpMediaDrmCallback);
        a.m29534a(0, drmConfiguration.m30436a());
        return a;
    }
}
