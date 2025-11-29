package com.google.android.exoplayer2.util;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;

/* renamed from: com.google.android.exoplayer2.util.hj */
/* loaded from: classes6.dex */
public final /* synthetic */ class DrmSessionManager {
    @Nullable
    public static DrmSession $default$acquirePlaceholderSession(com.google.android.exoplayer2.drm.DrmSessionManager drmSessionManager, Looper looper, int i) {
        return null;
    }

    public static void $default$prepare(com.google.android.exoplayer2.drm.DrmSessionManager drmSessionManager) {
    }

    public static void $default$release(com.google.android.exoplayer2.drm.DrmSessionManager drmSessionManager) {
    }

    public static <T extends ExoMediaCrypto> com.google.android.exoplayer2.drm.DrmSessionManager<T> OooO00o() {
        return (com.google.android.exoplayer2.drm.DrmSessionManager<T>) com.google.android.exoplayer2.drm.DrmSessionManager.DUMMY;
    }
}
