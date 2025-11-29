package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.drm.e */
/* loaded from: classes.dex */
public final class ErrorStateDrmSession<T extends ExoMediaCrypto> implements DrmSession<T> {

    /* renamed from: a */
    private final DrmSession.DrmSessionException f13788a;

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: e */
    public int mo23312e() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: g */
    public T mo23310g() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: h */
    public Map<String, String> mo23309h() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: i */
    public byte[] mo23308i() {
        return null;
    }

    public ErrorStateDrmSession(DrmSession.DrmSessionException drmSessionException) {
        this.f13788a = (DrmSession.DrmSessionException) Assertions.m20406a(drmSessionException);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: f */
    public DrmSession.DrmSessionException mo23311f() {
        return this.f13788a;
    }
}
