package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.bumptech.glide.load.engine.x */
/* loaded from: classes.dex */
class ResourceRecycler {

    /* renamed from: a */
    private boolean f13809a;

    /* renamed from: b */
    private final Handler f13810b = new Handler(Looper.getMainLooper(), new C2199a());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m27938a(Resource<?> uVar, boolean z) {
        if (!this.f13809a && !z) {
            this.f13809a = true;
            uVar.mo27699f();
            this.f13809a = false;
        }
        this.f13810b.obtainMessage(1, uVar).sendToTarget();
    }

    /* compiled from: ResourceRecycler.java */
    /* renamed from: com.bumptech.glide.load.engine.x$a */
    /* loaded from: classes.dex */
    private static final class C2199a implements Handler.Callback {

        /* renamed from: a */
        static final int f13811a = 1;

        C2199a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((Resource) message.obj).mo27699f();
            return true;
        }
    }
}
