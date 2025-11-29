package com.alipay.sdk.auth;

import android.webkit.WebView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.auth.c */
/* loaded from: classes.dex */
public final class RunnableC1886c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f8241a;

    /* renamed from: b */
    final /* synthetic */ AuthActivity f8242b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1886c(AuthActivity authActivity, String str) {
        this.f8242b = authActivity;
        this.f8241a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        try {
            webView = this.f8242b.f8230a;
            webView.loadUrl("javascript:" + this.f8241a);
        } catch (Exception unused) {
        }
    }
}
