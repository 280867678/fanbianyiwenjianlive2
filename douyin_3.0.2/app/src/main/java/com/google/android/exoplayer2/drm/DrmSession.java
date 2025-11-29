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
    public static final int f13744d = 0;

    /* renamed from: e */
    public static final int f13745e = 1;

    /* renamed from: f */
    public static final int f13746f = 2;

    /* renamed from: g */
    public static final int f13747g = 3;

    /* renamed from: h */
    public static final int f13748h = 4;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    /* renamed from: e */
    int mo23312e();

    /* renamed from: f */
    DrmSessionException mo23311f();

    /* renamed from: g */
    T mo23310g();

    /* renamed from: h */
    Map<String, String> mo23309h();

    /* renamed from: i */
    byte[] mo23308i();

    /* loaded from: classes.dex */
    public static class DrmSessionException extends Exception {
        public DrmSessionException(Throwable th) {
            super(th);
        }
    }
}
