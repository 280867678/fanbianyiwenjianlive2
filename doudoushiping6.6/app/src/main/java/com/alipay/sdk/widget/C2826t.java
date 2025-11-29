package com.alipay.sdk.widget;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.widget.C2819p;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.t */
/* loaded from: classes2.dex */
public class C2826t extends WebViewClient {

    /* renamed from: a */
    final /* synthetic */ C2819p f5858a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2826t(C2819p pVar) {
        this.f5858a = pVar;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C2819p.AbstractC2821b bVar;
        bVar = this.f5858a.f5849h;
        if (!bVar.mo66449b(this.f5858a, str)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C2819p.AbstractC2821b bVar;
        bVar = this.f5858a.f5849h;
        if (!bVar.mo66448c(this.f5858a, str)) {
            super.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        C2819p.AbstractC2821b bVar;
        bVar = this.f5858a.f5849h;
        if (!bVar.mo66451a(this.f5858a, i, str, str2)) {
            super.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        C2819p.AbstractC2821b bVar;
        bVar = this.f5858a.f5849h;
        if (!bVar.mo66450a(this.f5858a, sslErrorHandler, sslError)) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }
}
