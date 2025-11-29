package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.os.Looper;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.drm.d */
/* loaded from: classes.dex */
public interface DrmSessionManager<T extends ExoMediaCrypto> {
    /* renamed from: a */
    DrmSession<T> mo25900a(Looper looper, DrmInitData drmInitData);

    /* renamed from: a */
    void mo25898a(DrmSession<T> drmSession);

    /* renamed from: a */
    boolean mo25899a(DrmInitData drmInitData);
}
