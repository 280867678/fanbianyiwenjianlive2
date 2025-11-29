package tencent.p056b5;

import android.os.Looper;
import tencent.p056b5.DrmSession;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p679v4.Format;

/* renamed from: tencent.b5.x */
/* loaded from: classes.dex */
public interface DrmSessionManager {

    /* renamed from: a */
    public static final DrmSessionManager f5855a = new C1032a();

    /* compiled from: DrmSessionManager.java */
    /* renamed from: tencent.b5.x$a */
    /* loaded from: classes.dex */
    public class C1032a implements DrmSessionManager {
        @Override // tencent.p056b5.DrmSessionManager
        /* renamed from: b */
        public DrmSession mo9749b(Looper looper, DrmSessionEventListener.C1030a aVar, Format y0Var) {
            if (y0Var.f22208o == null) {
                return null;
            }
            return new ErrorStateDrmSession(new DrmSession.C1029a(new UnsupportedDrmException(1)));
        }

        @Override // tencent.p056b5.DrmSessionManager
        /* renamed from: c */
        public Class<UnsupportedMediaCrypto> mo9748c(Format y0Var) {
            if (y0Var.f22208o != null) {
                return UnsupportedMediaCrypto.class;
            }
            return null;
        }
    }

    /* compiled from: DrmSessionManager.java */
    /* renamed from: tencent.b5.x$b */
    /* loaded from: classes.dex */
    public interface AbstractC1033b {

        /* renamed from: a */
        public static final /* synthetic */ int f5856a = 0;

        void release();
    }

    /* renamed from: a */
    default AbstractC1033b mo9751a(Looper looper, DrmSessionEventListener.C1030a aVar, Format y0Var) {
        int i = AbstractC1033b.f5856a;
        return C1008m.f5775b;
    }

    /* renamed from: b */
    DrmSession mo9749b(Looper looper, DrmSessionEventListener.C1030a aVar, Format y0Var);

    /* renamed from: c */
    Class<? extends ExoMediaCrypto> mo9748c(Format y0Var);

    /* renamed from: e */
    default void mo9750e() {
    }

    default void release() {
    }
}
