package com.alipay.sdk.auth;

import android.webkit.SslErrorHandler;
import com.alipay.sdk.auth.AuthActivity;
import com.alipay.sdk.p211k.C1939e;

/* renamed from: com.alipay.sdk.auth.e */
/* loaded from: classes.dex */
final class RunnableC1888e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ SslErrorHandler f8244a;

    /* renamed from: b */
    final /* synthetic */ AuthActivity.C1883b f8245b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1888e(AuthActivity.C1883b bVar, SslErrorHandler sslErrorHandler) {
        this.f8245b = bVar;
        this.f8244a = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1939e.m16327a(AuthActivity.this, "安全警告", "由于您的设备缺少根证书，将无法校验该访问站点的安全性，可能存在风险，请选择是否继续？", "继续", new DialogInterface$OnClickListenerC1889f(this), "退出", new DialogInterface$OnClickListenerC1890g(this));
    }
}
