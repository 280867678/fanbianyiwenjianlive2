package com.alipay.sdk.app;

import android.app.Activity;
import android.webkit.SslErrorHandler;
import com.alipay.sdk.widget.C1006e;

/* renamed from: com.alipay.sdk.app.c */
class RunnableC0936c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f933a;

    /* renamed from: b */
    final /* synthetic */ SslErrorHandler f934b;

    /* renamed from: c */
    final /* synthetic */ C0935b f935c;

    RunnableC0936c(C0935b bVar, Activity activity, SslErrorHandler sslErrorHandler) {
        this.f935c = bVar;
        this.f933a = activity;
        this.f934b = sslErrorHandler;
    }

    public void run() {
        C1006e.m1404a(this.f933a, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", "确定", new DialogInterface$OnClickListenerC0937d(this), null, null);
    }
}
