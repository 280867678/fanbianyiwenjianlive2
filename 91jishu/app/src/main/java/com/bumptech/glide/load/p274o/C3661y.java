package com.bumptech.glide.load.p274o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.bumptech.glide.load.o.y */
/* loaded from: classes.dex */
class C3661y {

    /* renamed from: a */
    private boolean f14405a;

    /* renamed from: b */
    private final Handler f14406b = new Handler(Looper.getMainLooper(), new C3662a());

    /* renamed from: com.bumptech.glide.load.o.y$a */
    /* loaded from: classes.dex */
    private static final class C3662a implements Handler.Callback {
        C3662a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((AbstractC3658v) message.obj).recycle();
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m13653a(AbstractC3658v<?> abstractC3658v, boolean z) {
        if (!this.f14405a && !z) {
            this.f14405a = true;
            abstractC3658v.recycle();
            this.f14405a = false;
        }
        this.f14406b.obtainMessage(1, abstractC3658v).sendToTarget();
    }
}
