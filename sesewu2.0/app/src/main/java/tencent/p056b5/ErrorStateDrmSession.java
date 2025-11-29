package tencent.p056b5;

import java.util.UUID;
import tencent.p056b5.DrmSession;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p679v4.C;

/* renamed from: tencent.b5.a0 */
/* loaded from: classes.dex */
public final class ErrorStateDrmSession implements DrmSession {

    /* renamed from: a */
    public final DrmSession.C1029a f5738a;

    public ErrorStateDrmSession(DrmSession.C1029a aVar) {
        this.f5738a = aVar;
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: a */
    public boolean mo9764a() {
        return false;
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: b */
    public void mo9763b(DrmSessionEventListener.C1030a aVar) {
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: c */
    public void mo9762c(DrmSessionEventListener.C1030a aVar) {
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: d */
    public final UUID mo9761d() {
        return C.f21912a;
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: e */
    public ExoMediaCrypto mo9760e() {
        return null;
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: f */
    public DrmSession.C1029a mo9759f() {
        return this.f5738a;
    }

    @Override // tencent.p056b5.DrmSession
    public int getState() {
        return 1;
    }
}
