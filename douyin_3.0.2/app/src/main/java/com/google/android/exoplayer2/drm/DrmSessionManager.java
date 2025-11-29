package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.os.Looper;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.drm.d */
/* loaded from: classes.dex */
public interface DrmSessionManager<T extends ExoMediaCrypto> {
    /* renamed from: a */
    DrmSession<T> mo23315a(Looper looper, DrmInitData drmInitData);

    /* renamed from: a */
    void mo23313a(DrmSession<T> drmSession);

    /* renamed from: a */
    boolean mo23314a(DrmInitData drmInitData);
}
