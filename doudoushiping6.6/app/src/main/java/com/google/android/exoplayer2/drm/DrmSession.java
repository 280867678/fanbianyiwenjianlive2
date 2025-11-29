package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import com.google.android.exoplayer2.drm.AbstractC6067f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

@TargetApi(16)
/* loaded from: classes4.dex */
public interface DrmSession<T extends AbstractC6067f> {

    /* renamed from: d */
    public static final int f17888d = 0;

    /* renamed from: e */
    public static final int f17889e = 1;

    /* renamed from: f */
    public static final int f17890f = 2;

    /* renamed from: g */
    public static final int f17891g = 3;

    /* renamed from: h */
    public static final int f17892h = 4;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.drm.DrmSession$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6051a {
    }

    /* renamed from: e */
    int mo50675e();

    /* renamed from: f */
    DrmSessionException mo50674f();

    /* renamed from: g */
    T mo50673g();

    /* renamed from: h */
    Map<String, String> mo50672h();

    /* renamed from: i */
    byte[] mo50671i();

    /* loaded from: classes4.dex */
    public static class DrmSessionException extends Exception {
        public DrmSessionException(Throwable th) {
            super(th);
        }
    }
}
