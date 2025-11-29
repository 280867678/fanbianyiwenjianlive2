package com.alipay.sdk.widget;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.d */
/* loaded from: classes2.dex */
public class HandlerC2806d extends Handler {

    /* renamed from: a */
    final /* synthetic */ C2802a f5803a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2806d(C2802a aVar, Looper looper) {
        super(looper);
        this.f5803a = aVar;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        this.f5803a.m66495c();
    }
}
