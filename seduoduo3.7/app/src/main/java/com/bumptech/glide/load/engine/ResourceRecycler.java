package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public class ResourceRecycler {

    /* renamed from: a */
    public boolean f11673a;

    /* renamed from: b */
    public final Handler f11674b = new Handler(Looper.getMainLooper(), new ResourceRecyclerCallback());

    /* loaded from: classes.dex */
    private static final class ResourceRecyclerCallback implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((Resource) message.obj).mo32404a();
            return true;
        }
    }

    /* renamed from: a */
    public synchronized void m32828a(Resource<?> resource, boolean z) {
        if (!this.f11673a && !z) {
            this.f11673a = true;
            resource.mo32404a();
            this.f11673a = false;
        }
        this.f11674b.obtainMessage(1, resource).sendToTarget();
    }
}
