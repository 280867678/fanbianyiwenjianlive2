package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.bumptech.glide.load.engine.x */
/* loaded from: classes.dex */
class ResourceRecycler {

    /* renamed from: a */
    private boolean f12065a;

    /* renamed from: b */
    private final Handler f12066b = new Handler(Looper.getMainLooper(), new C1914a());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m24805a(Resource<?> uVar, boolean z) {
        if (!this.f12065a && !z) {
            this.f12065a = true;
            uVar.mo24566f();
            this.f12065a = false;
        }
        this.f12066b.obtainMessage(1, uVar).sendToTarget();
    }

    /* compiled from: ResourceRecycler.java */
    /* renamed from: com.bumptech.glide.load.engine.x$a */
    /* loaded from: classes.dex */
    private static final class C1914a implements Handler.Callback {

        /* renamed from: a */
        static final int f12067a = 1;

        C1914a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((Resource) message.obj).mo24566f();
            return true;
        }
    }
}
