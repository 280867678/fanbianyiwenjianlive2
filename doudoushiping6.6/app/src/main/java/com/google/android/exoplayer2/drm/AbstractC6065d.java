package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.os.Looper;
import com.google.android.exoplayer2.drm.AbstractC6067f;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.drm.d */
/* loaded from: classes4.dex */
public interface AbstractC6065d<T extends AbstractC6067f> {
    /* renamed from: a */
    DrmSession<T> mo50678a(Looper looper, DrmInitData drmInitData);

    /* renamed from: a */
    void mo50676a(DrmSession<T> drmSession);

    /* renamed from: a */
    boolean mo50677a(DrmInitData drmInitData);
}
