package com.alipay.sdk.widget;

import android.webkit.SslErrorHandler;

class n implements Runnable {
    final /* synthetic */ SslErrorHandler a;
    final /* synthetic */ j b;

    n(j jVar, SslErrorHandler sslErrorHandler) {
        this.b = jVar;
        this.a = sslErrorHandler;
    }

    public void run() {
        e.a(this.b.a, "安全警告", "安全連接證書校驗無效，將無法保證訪問資料的安全性，請安裝支付寶 Alipay 後重試。", "確定", new o(this), null, null);
    }
}
