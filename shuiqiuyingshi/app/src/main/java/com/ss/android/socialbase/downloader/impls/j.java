package com.ss.android.socialbase.downloader.impls;

import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.ss.android.socialbase.downloader.downloader.s;

/* compiled from: DefaultRetryDelayTimeCalculator.java */
/* loaded from: classes6.dex */
public class j implements s {
    @Override // com.ss.android.socialbase.downloader.downloader.s
    public long a(int i, int i2) {
        if (i == 1) {
            return 3000L;
        }
        if (i == 2) {
            return 15000L;
        }
        if (i == 3) {
            return 30000L;
        }
        if (i <= 3) {
            return 0L;
        }
        return DefaultDrmSessionManager.DEFAULT_SESSION_KEEPALIVE_MS;
    }
}
