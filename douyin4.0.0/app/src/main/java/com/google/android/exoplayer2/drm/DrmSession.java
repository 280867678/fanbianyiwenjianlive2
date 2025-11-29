package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

@TargetApi(16)
/* loaded from: classes.dex */
public interface DrmSession<T extends ExoMediaCrypto> {

    /* renamed from: d */
    public static final int f15770d = 0;

    /* renamed from: e */
    public static final int f15771e = 1;

    /* renamed from: f */
    public static final int f15772f = 2;

    /* renamed from: g */
    public static final int f15773g = 3;

    /* renamed from: h */
    public static final int f15774h = 4;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    /* renamed from: e */
    int mo25897e();

    /* renamed from: f */
    DrmSessionException mo25896f();

    /* renamed from: g */
    T mo25895g();

    /* renamed from: h */
    Map<String, String> mo25894h();

    /* renamed from: i */
    byte[] mo25893i();

    /* loaded from: classes.dex */
    public static class DrmSessionException extends Exception {
        public DrmSessionException(Throwable th) {
            super(th);
        }
    }
}
