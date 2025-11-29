package com.google.android.exoplayer2.drm;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public interface DrmSession {

    /* loaded from: classes.dex */
    public static class DrmSessionException extends IOException {
        public DrmSessionException(Throwable th) {
            super(th);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    /* renamed from: a */
    UUID mo29464a();

    /* renamed from: a */
    void mo29463a(@Nullable DrmSessionEventListener.EventDispatcher eventDispatcher);

    /* renamed from: b */
    void mo29461b(@Nullable DrmSessionEventListener.EventDispatcher eventDispatcher);

    /* renamed from: b */
    boolean mo29462b();

    @Nullable
    /* renamed from: c */
    ExoMediaCrypto mo29460c();

    @Nullable
    /* renamed from: d */
    DrmSessionException mo29459d();

    @Nullable
    /* renamed from: e */
    Map<String, String> mo29458e();

    int getState();
}
