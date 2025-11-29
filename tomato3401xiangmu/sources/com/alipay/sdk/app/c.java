package com.alipay.sdk.app;

import android.app.Activity;
import android.webkit.SslErrorHandler;
import com.alipay.sdk.widget.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f358a;

    /* renamed from: b */
    final /* synthetic */ SslErrorHandler f359b;
    final /* synthetic */ b c;

    public c(b bVar, Activity activity, SslErrorHandler sslErrorHandler) {
        this.c = bVar;
        this.f358a = activity;
        this.f359b = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        e.a(this.f358a, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", "确定", new d(this), null, null);
    }
}
