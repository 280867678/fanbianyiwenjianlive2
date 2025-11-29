package com.bumptech.glide.request;

/* loaded from: classes.dex */
public interface RequestCoordinator {
    /* renamed from: b */
    boolean mo24267b(Request dVar);

    /* renamed from: c */
    boolean mo24265c(Request dVar);

    /* renamed from: d */
    boolean mo24263d(Request dVar);

    /* renamed from: e */
    void mo24261e(Request dVar);

    /* renamed from: f */
    void mo24259f(Request dVar);

    /* renamed from: g */
    boolean mo24258g();

    /* renamed from: h */
    RequestCoordinator mo24257h();

    /* loaded from: classes.dex */
    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);
        
        private final boolean isComplete;

        RequestState(boolean z) {
            this.isComplete = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m24453a() {
            return this.isComplete;
        }
    }
}
