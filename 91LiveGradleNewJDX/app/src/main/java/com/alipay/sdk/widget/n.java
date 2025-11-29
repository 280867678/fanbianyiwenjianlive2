package com.alipay.sdk.widget;

import android.webkit.SslErrorHandler;

/* loaded from: classes2.dex */
class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ SslErrorHandler f407a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ j f408b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(j jVar, SslErrorHandler sslErrorHandler) {
        this.f408b = jVar;
        this.f407a = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        e.a(this.f408b.f399a, "安全警告", "安全連接證書校驗無效，將無法保證訪問資料的安全性，請安裝支付寶 Alipay 後重試。", "確定", new o(this), null, null);
    }
}
