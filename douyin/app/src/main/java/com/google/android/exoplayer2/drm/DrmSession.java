package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import com.google.android.exoplayer2.drm.f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

@TargetApi(16)
/* loaded from: classes.dex */
public interface DrmSession<T extends f> {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4575a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f4576b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f4577c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f4578d = 3;
    public static final int e = 4;

    /* loaded from: classes.dex */
    public static class DrmSessionException extends Exception {
        public DrmSessionException(Throwable th) {
            super(th);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    Map<String, String> a();

    T b();

    byte[] c();

    DrmSessionException d();

    int getState();
}
