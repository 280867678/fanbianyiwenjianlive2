package com.alipay.sdk.app;

import android.app.Activity;
import android.webkit.SslErrorHandler;
import com.alipay.sdk.p211k.C1939e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.app.d */
/* loaded from: classes.dex */
public final class RunnableC1874d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ SslErrorHandler f8209a;

    /* renamed from: b */
    final /* synthetic */ C1873c f8210b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1874d(C1873c cVar, SslErrorHandler sslErrorHandler) {
        this.f8210b = cVar;
        this.f8209a = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        activity = this.f8210b.f8203a;
        C1939e.m16327a(activity, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，可能存在风险，请选择是否继续？", "继续", new DialogInterface$OnClickListenerC1875e(this), "退出", new DialogInterface$OnClickListenerC1876f(this));
    }
}
