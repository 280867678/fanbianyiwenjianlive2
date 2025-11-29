package com.alipay.sdk.app;

import android.app.Activity;
import android.webkit.SslErrorHandler;
import com.alipay.sdk.widget.C2807e;

/* renamed from: com.alipay.sdk.app.c */
/* loaded from: classes2.dex */
class RunnableC2736c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f5531a;

    /* renamed from: b */
    final /* synthetic */ SslErrorHandler f5532b;

    /* renamed from: c */
    final /* synthetic */ C2735b f5533c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2736c(C2735b bVar, Activity activity, SslErrorHandler sslErrorHandler) {
        this.f5533c = bVar;
        this.f5531a = activity;
        this.f5532b = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        C2807e.m66486a(this.f5531a, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", "确定", new DialogInterface$OnClickListenerC2737d(this), null, null);
    }
}
