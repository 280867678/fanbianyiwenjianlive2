package com.alipay.sdk.widget;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

class d extends Handler {
    final /* synthetic */ a a;

    d(a aVar, Looper looper) {
        this.a = aVar;
        super(looper);
    }

    public void dispatchMessage(Message message) {
        this.a.c();
    }
}
