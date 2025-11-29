package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.xiaomi.push.C6307al;

/* renamed from: com.xiaomi.push.am */
/* loaded from: classes2.dex */
class HandlerC6310am extends Handler {

    /* renamed from: a */
    final /* synthetic */ C6307al f24008a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC6310am(C6307al alVar, Looper looper) {
        super(looper);
        this.f24008a = alVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C6307al.AbstractC6309b bVar = (C6307al.AbstractC6309b) message.obj;
        if (message.what == 0) {
            bVar.mo2284a();
        } else if (message.what == 1) {
            bVar.mo579c();
        }
        super.handleMessage(message);
    }
}
