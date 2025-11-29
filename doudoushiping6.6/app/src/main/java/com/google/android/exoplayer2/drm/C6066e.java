package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.AbstractC6067f;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.util.C6808a;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.drm.e */
/* loaded from: classes4.dex */
public final class C6066e<T extends AbstractC6067f> implements DrmSession<T> {

    /* renamed from: a */
    private final DrmSession.DrmSessionException f17932a;

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: e */
    public int mo50675e() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: g */
    public T mo50673g() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: h */
    public Map<String, String> mo50672h() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: i */
    public byte[] mo50671i() {
        return null;
    }

    public C6066e(DrmSession.DrmSessionException drmSessionException) {
        this.f17932a = (DrmSession.DrmSessionException) C6808a.m47828a(drmSessionException);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: f */
    public DrmSession.DrmSessionException mo50674f() {
        return this.f17932a;
    }
}
