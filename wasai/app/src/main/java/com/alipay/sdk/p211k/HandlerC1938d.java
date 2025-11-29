package com.alipay.sdk.p211k;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.alipay.sdk.k.d */
/* loaded from: classes.dex */
final class HandlerC1938d extends Handler {

    /* renamed from: a */
    final /* synthetic */ C1934a f8349a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1938d(C1934a aVar, Looper looper) {
        super(looper);
        this.f8349a = aVar;
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        this.f8349a.m16334b();
    }
}
