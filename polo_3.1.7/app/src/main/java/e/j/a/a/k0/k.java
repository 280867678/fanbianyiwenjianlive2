package e.j.a.a.k0;

import com.google.android.exoplayer2.drm.DrmSession;
import e.j.a.a.k0.l;
import e.j.a.a.w0.e;
import java.util.Map;

/* compiled from: ErrorStateDrmSession.java */
/* loaded from: classes.dex */
public final class k<T extends l> implements DrmSession<T> {

    /* renamed from: a  reason: collision with root package name */
    public final DrmSession.DrmSessionException f9129a;

    public k(DrmSession.DrmSessionException drmSessionException) {
        e.a(drmSessionException);
        this.f9129a = drmSessionException;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public Map<String, String> a() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public T b() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public DrmSession.DrmSessionException c() {
        return this.f9129a;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public int getState() {
        return 1;
    }
}
