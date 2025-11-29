package com.bumptech.glide.load.p275o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.bumptech.glide.load.o.y */
/* loaded from: classes.dex */
class C3643y {

    /* renamed from: a */
    private boolean f14399a;

    /* renamed from: b */
    private final Handler f14400b = new Handler(Looper.getMainLooper(), new C3644a());

    /* renamed from: com.bumptech.glide.load.o.y$a */
    /* loaded from: classes.dex */
    private static final class C3644a implements Handler.Callback {
        C3644a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((AbstractC3640v) message.obj).recycle();
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void mo13250a(AbstractC3640v<?> abstractC3640v, boolean z) {
        if (!this.f14399a && !z) {
            this.f14399a = true;
            abstractC3640v.recycle();
            this.f14399a = false;
        }
        this.f14400b.obtainMessage(1, abstractC3640v).sendToTarget();
    }
}
