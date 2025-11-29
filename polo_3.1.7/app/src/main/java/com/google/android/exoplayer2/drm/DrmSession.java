package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import e.j.a.a.k0.l;
import java.util.Map;

@TargetApi(16)
/* loaded from: classes.dex */
public interface DrmSession<T extends l> {

    /* loaded from: classes.dex */
    public static class DrmSessionException extends Exception {
        public DrmSessionException(Throwable th) {
            super(th);
        }
    }

    Map<String, String> a();

    T b();

    DrmSessionException c();

    int getState();
}
