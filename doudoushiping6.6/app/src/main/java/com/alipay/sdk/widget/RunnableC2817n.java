package com.alipay.sdk.widget;

import android.webkit.SslErrorHandler;

/* renamed from: com.alipay.sdk.widget.n */
/* loaded from: classes2.dex */
class RunnableC2817n implements Runnable {

    /* renamed from: a */
    final /* synthetic */ SslErrorHandler f5839a;

    /* renamed from: b */
    final /* synthetic */ C2812j f5840b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2817n(C2812j jVar, SslErrorHandler sslErrorHandler) {
        this.f5840b = jVar;
        this.f5839a = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        C2807e.m66486a(this.f5840b.f5804a, "安全警告", "安全連接證書校驗無效，將無法保證訪問資料的安全性，請安裝支付寶 Alipay 後重試。", "確定", new DialogInterface$OnClickListenerC2818o(this), null, null);
    }
}
