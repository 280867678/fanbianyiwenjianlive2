package com.alipay.sdk.widget;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.t */
public class C1025t extends WebViewClient {

    /* renamed from: a */
    final /* synthetic */ C1018p f1130a;

    C1025t(C1018p pVar) {
        this.f1130a = pVar;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!this.f1130a.f1122h.mo12763b(this.f1130a, str)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        return true;
    }

    public void onPageFinished(WebView webView, String str) {
        if (!this.f1130a.f1122h.mo12764c(this.f1130a, str)) {
            super.onPageFinished(webView, str);
        }
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        if (!this.f1130a.f1122h.mo12759a(this.f1130a, i, str, str2)) {
            super.onReceivedError(webView, i, str, str2);
        }
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (!this.f1130a.f1122h.mo12760a(this.f1130a, sslErrorHandler, sslError)) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }
}
