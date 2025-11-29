package com.vivo.push;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.vivo.push.p424g.C4598s;

/* renamed from: com.vivo.push.k */
/* loaded from: classes2.dex */
public final class PushClientThread {

    /* renamed from: a */
    private static final Handler f19299a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private static final HandlerThread f19300b;

    /* renamed from: c */
    private static final Handler f19301c;

    static {
        HandlerThread handlerThread = new HandlerThread("push_client_thread");
        f19300b = handlerThread;
        handlerThread.start();
        f19301c = new HandlerC4601l(f19300b.getLooper());
    }

    /* renamed from: a */
    public static void m5072a(PushClientTask jVar) {
        if (jVar == null) {
            C4598s.m5133a("PushClientThread", "client thread error, task is null!");
            return;
        }
        int a = jVar.m5074a();
        Message message = new Message();
        message.what = a;
        message.obj = jVar;
        f19301c.sendMessageDelayed(message, 0L);
    }

    /* renamed from: a */
    public static void m5071a(Runnable runnable) {
        f19299a.post(runnable);
    }

    /* renamed from: b */
    public static void m5070b(Runnable runnable) {
        Handler handler = f19301c;
        if (handler != null) {
            handler.post(runnable);
        }
    }
}
