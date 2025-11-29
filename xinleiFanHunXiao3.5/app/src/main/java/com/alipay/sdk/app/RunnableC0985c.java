package com.alipay.sdk.app;

import android.app.Activity;
import android.webkit.SslErrorHandler;
import com.alipay.sdk.widget.C1060e;

/* renamed from: com.alipay.sdk.app.c */
/* loaded from: classes.dex */
class RunnableC0985c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f295a;

    /* renamed from: b */
    final /* synthetic */ SslErrorHandler f296b;

    /* renamed from: c */
    final /* synthetic */ C0984b f297c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC0985c(C0984b bVar, Activity activity, SslErrorHandler sslErrorHandler) {
        this.f297c = bVar;
        this.f295a = activity;
        this.f296b = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1060e.m1937a(this.f295a, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", "确定", new DialogInterface$OnClickListenerC0986d(this), null, null);
    }
}
