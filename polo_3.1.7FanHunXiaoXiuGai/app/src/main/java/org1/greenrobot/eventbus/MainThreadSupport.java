package org1.greenrobot.eventbus;

import android.os.Looper;

/* renamed from: h.a.a.g */
/* loaded from: classes2.dex */
public interface MainThreadSupport {

    /* compiled from: MainThreadSupport.java */
    /* renamed from: h.a.a.g$a */
    /* loaded from: classes2.dex */
    public static class C6265a implements MainThreadSupport {

        /* renamed from: a */
        public final Looper f20970a;

        public C6265a(Looper looper) {
            this.f20970a = looper;
        }

        @Override // p522h.p523a.p524a.MainThreadSupport
        /* renamed from: a */
        public boolean mo302a() {
            return this.f20970a == Looper.myLooper();
        }

        @Override // p522h.p523a.p524a.MainThreadSupport
        /* renamed from: a */
        public Poster mo301a(EventBus cVar) {
            return new HandlerPoster(cVar, this.f20970a, 10);
        }
    }

    /* renamed from: a */
    Poster mo301a(EventBus cVar);

    /* renamed from: a */
    boolean mo302a();
}
