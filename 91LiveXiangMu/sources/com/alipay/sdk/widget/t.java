package com.alipay.sdk.widget;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.widget.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class t extends WebViewClient {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ p f415a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(p pVar) {
        this.f415a = pVar;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        p.b bVar;
        bVar = this.f415a.h;
        if (!bVar.b(this.f415a, str)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        p.b bVar;
        bVar = this.f415a.h;
        if (!bVar.c(this.f415a, str)) {
            super.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        p.b bVar;
        bVar = this.f415a.h;
        if (!bVar.a(this.f415a, i, str, str2)) {
            super.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        p.b bVar;
        bVar = this.f415a.h;
        if (!bVar.a(this.f415a, sslErrorHandler, sslError)) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }
}
