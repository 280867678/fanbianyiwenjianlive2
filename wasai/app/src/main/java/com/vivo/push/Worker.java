package com.vivo.push;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.vivo.push.p424g.C4598s;

/* renamed from: com.vivo.push.o */
/* loaded from: classes2.dex */
public abstract class Worker {

    /* renamed from: a */
    protected Context f19308a;

    /* renamed from: b */
    protected Handler f19309b;

    /* renamed from: c */
    private final Object f19310c = new Object();

    /* renamed from: b */
    public abstract void mo5037b(Message message);

    public Worker() {
        HandlerThread handlerThread = new HandlerThread(getClass().getSimpleName(), 1);
        handlerThread.start();
        this.f19309b = new HandlerC4602a(handlerThread.getLooper());
    }

    /* renamed from: a */
    public final void m5059a(Context context) {
        this.f19308a = context;
    }

    /* renamed from: a */
    public final void m5058a(Message message) {
        synchronized (this.f19310c) {
            if (this.f19309b == null) {
                String simpleName = getClass().getSimpleName();
                C4598s.m5121e(simpleName, ("Dead worker dropping a message: " + message.what) + " (Thread " + Thread.currentThread().getId() + ")");
            } else {
                this.f19309b.sendMessage(message);
            }
        }
    }

    /* compiled from: Worker.java */
    /* renamed from: com.vivo.push.o$a */
    /* loaded from: classes2.dex */
    class HandlerC4602a extends Handler {
        public HandlerC4602a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Worker.this.mo5037b(message);
        }
    }
}
