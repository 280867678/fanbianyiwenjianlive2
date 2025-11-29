package com.vivo.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.vivo.push.p424g.C4598s;

/* compiled from: PushClientThread.java */
/* renamed from: com.vivo.push.l */
/* loaded from: classes2.dex */
final class HandlerC4601l extends Handler {
    /* JADX INFO: Access modifiers changed from: package-private */
    public HandlerC4601l(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj = message.obj;
        if (obj instanceof PushClientTask) {
            PushClientTask jVar = (PushClientTask) obj;
            C4598s.m5123c("PushClientThread", "PushClientThread-handleMessage, task = ".concat(String.valueOf(jVar)));
            jVar.run();
        }
    }
}
