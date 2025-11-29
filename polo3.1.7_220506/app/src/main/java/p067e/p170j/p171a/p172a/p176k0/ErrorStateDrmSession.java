package p067e.p170j.p171a.p172a.p176k0;

import com.google.android.exoplayer2.drm.DrmSession;
import java.util.Map;
import p067e.p170j.p171a.p172a.p176k0.ExoMediaCrypto;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.k0.k */
/* loaded from: classes.dex */
public final class ErrorStateDrmSession<T extends ExoMediaCrypto> implements DrmSession<T> {

    /* renamed from: a */
    public final DrmSession.DrmSessionException f13716a;

    public ErrorStateDrmSession(DrmSession.DrmSessionException drmSessionException) {
        Assertions.m6345a(drmSessionException);
        this.f13716a = drmSessionException;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: a */
    public Map<String, String> mo8456a() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: b */
    public T mo8455b() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: c */
    public DrmSession.DrmSessionException mo8454c() {
        return this.f13716a;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public int getState() {
        return 1;
    }
}
