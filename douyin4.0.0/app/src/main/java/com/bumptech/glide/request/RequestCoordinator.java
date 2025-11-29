package com.bumptech.glide.request;

/* loaded from: classes.dex */
public interface RequestCoordinator {
    /* renamed from: b */
    boolean mo27400b(Request dVar);

    /* renamed from: c */
    boolean mo27398c(Request dVar);

    /* renamed from: d */
    boolean mo27396d(Request dVar);

    /* renamed from: e */
    void mo27394e(Request dVar);

    /* renamed from: f */
    void mo27392f(Request dVar);

    /* renamed from: g */
    boolean mo27391g();

    /* renamed from: h */
    RequestCoordinator mo27390h();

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
        public boolean m27586a() {
            return this.isComplete;
        }
    }
}
