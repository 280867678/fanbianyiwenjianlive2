package com.bumptech.glide.load.p279o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.bumptech.glide.load.o.y */
/* loaded from: classes.dex */
class C3734y {

    /* renamed from: a */
    private boolean f14578a;

    /* renamed from: b */
    private final Handler f14579b = new Handler(Looper.getMainLooper(), new C3735a());

    /* renamed from: com.bumptech.glide.load.o.y$a */
    /* loaded from: classes.dex */
    private static final class C3735a implements Handler.Callback {
        C3735a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((AbstractC3731v) message.obj).recycle();
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m14564a(AbstractC3731v<?> abstractC3731v, boolean z) {
        if (!this.f14578a && !z) {
            this.f14578a = true;
            abstractC3731v.recycle();
            this.f14578a = false;
        }
        this.f14579b.obtainMessage(1, abstractC3731v).sendToTarget();
    }
}
