package tencent.p801z2;

/* renamed from: tencent.z2.d */
/* loaded from: classes.dex */
public interface RequestCoordinator {

    /* compiled from: RequestCoordinator.java */
    /* renamed from: tencent.z2.d$a */
    /* loaded from: classes.dex */
    public enum EnumC7121a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);
        
        private final boolean isComplete;

        EnumC7121a(boolean z) {
            this.isComplete = z;
        }

        /* renamed from: a */
        public boolean m409a() {
            return this.isComplete;
        }
    }

    /* renamed from: a */
    boolean mo394a();

    /* renamed from: b */
    void mo393b(AbstractC7120c cVar);

    /* renamed from: e */
    boolean mo390e(AbstractC7120c cVar);

    /* renamed from: f */
    boolean mo389f(AbstractC7120c cVar);

    /* renamed from: g */
    RequestCoordinator mo388g();

    /* renamed from: i */
    void mo386i(AbstractC7120c cVar);

    /* renamed from: k */
    boolean mo384k(AbstractC7120c cVar);
}
