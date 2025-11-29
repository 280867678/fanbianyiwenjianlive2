package com.bumptech.glide.request;

/* loaded from: classes.dex */
public interface RequestCoordinator {

    /* loaded from: classes.dex */
    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);
        

        /* renamed from: g */
        public final boolean f12209g;

        RequestState(boolean z) {
            this.f12209g = z;
        }

        /* renamed from: c */
        public boolean m32231c() {
            return this.f12209g;
        }
    }

    /* renamed from: b */
    boolean mo32197b(Request request);

    /* renamed from: c */
    boolean mo32196c();

    /* renamed from: c */
    boolean mo32195c(Request request);

    /* renamed from: d */
    void mo32193d(Request request);

    /* renamed from: e */
    void mo32191e(Request request);

    /* renamed from: f */
    boolean mo32189f(Request request);

    RequestCoordinator getRoot();
}
