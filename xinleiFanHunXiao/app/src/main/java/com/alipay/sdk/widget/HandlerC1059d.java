package com.alipay.sdk.widget;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.d */
/* loaded from: classes.dex */
public class HandlerC1059d extends Handler {

    /* renamed from: a */
    final /* synthetic */ C1055a f688a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1059d(C1055a aVar, Looper looper) {
        super(looper);
        this.f688a = aVar;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        this.f688a.m2073c();
    }
}
