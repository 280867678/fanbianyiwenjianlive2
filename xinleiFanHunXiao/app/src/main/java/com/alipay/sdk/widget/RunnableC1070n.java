package com.alipay.sdk.widget;

import android.webkit.SslErrorHandler;

/* renamed from: com.alipay.sdk.widget.n */
/* loaded from: classes.dex */
class RunnableC1070n implements Runnable {

    /* renamed from: a */
    final /* synthetic */ SslErrorHandler f724a;

    /* renamed from: b */
    final /* synthetic */ C1065j f725b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1070n(C1065j jVar, SslErrorHandler sslErrorHandler) {
        this.f725b = jVar;
        this.f724a = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1060e.m2064a(this.f725b.f689a, "安全警告", "安全連接證書校驗無效，將無法保證訪問資料的安全性，請安裝支付寶 Alipay 後重試。", "確定", new DialogInterface$OnClickListenerC1071o(this), null, null);
    }
}
