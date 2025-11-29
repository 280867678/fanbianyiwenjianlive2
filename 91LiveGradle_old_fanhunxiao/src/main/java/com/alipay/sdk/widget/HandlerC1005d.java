package com.alipay.sdk.widget;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.d */
public class HandlerC1005d extends Handler {

    /* renamed from: a */
    final /* synthetic */ C1001a f1095a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HandlerC1005d(C1001a aVar, Looper looper) {
        super(looper);
        this.f1095a = aVar;
    }

    public void dispatchMessage(Message message) {
        this.f1095a.mo12745c();
    }
}
