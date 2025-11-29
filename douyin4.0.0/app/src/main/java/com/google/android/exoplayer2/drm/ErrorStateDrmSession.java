package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.drm.e */
/* loaded from: classes.dex */
public final class ErrorStateDrmSession<T extends ExoMediaCrypto> implements DrmSession<T> {

    /* renamed from: a */
    private final DrmSession.DrmSessionException f15814a;

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: e */
    public int mo25897e() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: g */
    public T mo25895g() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: h */
    public Map<String, String> mo25894h() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: i */
    public byte[] mo25893i() {
        return null;
    }

    public ErrorStateDrmSession(DrmSession.DrmSessionException drmSessionException) {
        this.f15814a = (DrmSession.DrmSessionException) Assertions.m22991a(drmSessionException);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: f */
    public DrmSession.DrmSessionException mo25896f() {
        return this.f15814a;
    }
}
