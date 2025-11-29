package com.bumptech.glide.load.p245b;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.y */
/* loaded from: classes.dex */
public class ResourceRecycler {

    /* renamed from: a */
    private boolean f14076a;

    /* renamed from: b */
    private final Handler f14077b = new Handler(Looper.getMainLooper(), new C2809a());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m10802a(Resource<?> vVar) {
        if (this.f14076a) {
            this.f14077b.obtainMessage(1, vVar).sendToTarget();
        } else {
            this.f14076a = true;
            vVar.mo10527f();
            this.f14076a = false;
        }
    }

    /* compiled from: ResourceRecycler.java */
    /* renamed from: com.bumptech.glide.load.b.y$a */
    /* loaded from: classes.dex */
    private static final class C2809a implements Handler.Callback {
        C2809a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((Resource) message.obj).mo10527f();
            return true;
        }
    }
}
