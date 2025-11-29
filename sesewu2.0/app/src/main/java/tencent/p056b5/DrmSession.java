package tencent.p056b5;

import java.io.IOException;
import java.util.UUID;
import tencent.p056b5.DrmSessionEventListener;

/* renamed from: tencent.b5.v */
/* loaded from: classes.dex */
public interface DrmSession {

    /* compiled from: DrmSession.java */
    /* renamed from: tencent.b5.v$a */
    /* loaded from: classes.dex */
    public static class C1029a extends IOException {
        public C1029a(Throwable th) {
            super(th);
        }
    }

    /* renamed from: a */
    default boolean mo9764a() {
        return false;
    }

    /* renamed from: b */
    void mo9763b(DrmSessionEventListener.C1030a aVar);

    /* renamed from: c */
    void mo9762c(DrmSessionEventListener.C1030a aVar);

    /* renamed from: d */
    UUID mo9761d();

    /* renamed from: e */
    ExoMediaCrypto mo9760e();

    /* renamed from: f */
    C1029a mo9759f();

    int getState();
}
