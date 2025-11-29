package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import java.util.Map;
import p067e.p170j.p171a.p172a.p176k0.ExoMediaCrypto;

@TargetApi(16)
/* loaded from: classes.dex */
public interface DrmSession<T extends ExoMediaCrypto> {

    /* loaded from: classes.dex */
    public static class DrmSessionException extends Exception {
        public DrmSessionException(Throwable th) {
            super(th);
        }
    }

    /* renamed from: a */
    Map<String, String> mo8456a();

    /* renamed from: b */
    T mo8455b();

    /* renamed from: c */
    DrmSessionException mo8454c();

    int getState();
}
