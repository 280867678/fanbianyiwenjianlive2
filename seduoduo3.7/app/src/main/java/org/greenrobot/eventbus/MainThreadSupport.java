package org.greenrobot.eventbus;

import android.os.Looper;

/* loaded from: classes3.dex */
public interface MainThreadSupport {

    /* loaded from: classes3.dex */
    public static class AndroidHandlerMainThreadSupport implements MainThreadSupport {

        /* renamed from: a */
        public final Looper f44279a;

        public AndroidHandlerMainThreadSupport(Looper looper) {
            this.f44279a = looper;
        }

        @Override // org.greenrobot.eventbus.MainThreadSupport
        /* renamed from: a */
        public boolean mo395a() {
            return this.f44279a == Looper.myLooper();
        }

        @Override // org.greenrobot.eventbus.MainThreadSupport
        /* renamed from: a */
        public Poster mo394a(EventBus eventBus) {
            return new HandlerPoster(eventBus, this.f44279a, 10);
        }
    }

    /* renamed from: a */
    Poster mo394a(EventBus eventBus);

    /* renamed from: a */
    boolean mo395a();
}
