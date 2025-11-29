package com.alipay.sdk.widget;

import android.webkit.SslErrorHandler;

/* renamed from: com.alipay.sdk.widget.n */
class RunnableC1016n implements Runnable {

    /* renamed from: a */
    final /* synthetic */ SslErrorHandler f1112a;

    /* renamed from: b */
    final /* synthetic */ C1011j f1113b;

    RunnableC1016n(C1011j jVar, SslErrorHandler sslErrorHandler) {
        this.f1113b = jVar;
        this.f1112a = sslErrorHandler;
    }

    public void run() {
        C1006e.m1404a(this.f1113b.f1096a, "安全警告", "安全連接證書校驗無效，將無法保證訪問資料的安全性，請安裝支付寶 Alipay 後重試。", "確定", new DialogInterface$OnClickListenerC1017o(this), null, null);
    }
}
