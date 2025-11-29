package com.alipay.sdk.widget;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes2.dex */
public class d extends Handler {

    /* renamed from: a */
    final /* synthetic */ a f414a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, Looper looper) {
        super(looper);
        this.f414a = aVar;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        this.f414a.c();
    }
}
