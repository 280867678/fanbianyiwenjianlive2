package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;

/* renamed from: com.google.android.exoplayer2.util.gj */
/* loaded from: classes6.dex */
public final /* synthetic */ class DrmSession {
    public static boolean $default$playClearSamplesWithoutKeys(com.google.android.exoplayer2.drm.DrmSession drmSession) {
        return false;
    }

    public static <T extends ExoMediaCrypto> void OooO00o(@Nullable com.google.android.exoplayer2.drm.DrmSession<T> drmSession, @Nullable com.google.android.exoplayer2.drm.DrmSession<T> drmSession2) {
        if (drmSession != drmSession2) {
            if (drmSession2 != null) {
                drmSession2.acquire();
            }
            if (drmSession != null) {
                drmSession.release();
            }
        }
    }
}
