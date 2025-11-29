package com.xiaomi.push.service;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

/* renamed from: com.xiaomi.push.service.bv */
/* loaded from: classes2.dex */
class HandlerC6708bv extends Handler {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26016a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HandlerC6708bv(XMPushService xMPushService) {
        this.f26016a = xMPushService;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        String str;
        super.handleMessage(message);
        if (message != null) {
            try {
                switch (message.what) {
                    case 17:
                        if (message.obj != null) {
                            this.f26016a.onStart((Intent) message.obj, 1);
                            break;
                        }
                        break;
                    case 18:
                        Message obtain = Message.obtain((Handler) null, 0);
                        obtain.what = 18;
                        Bundle bundle = new Bundle();
                        str = this.f26016a.f25786a;
                        bundle.putString("xmsf_region", str);
                        obtain.setData(bundle);
                        message.replyTo.send(obtain);
                        break;
                }
            } catch (Throwable unused) {
            }
        }
    }
}
