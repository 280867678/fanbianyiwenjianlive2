package com.alipay.sdk.widget;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.widget.C1072p;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.t */
/* loaded from: classes.dex */
public class C1079t extends WebViewClient {

    /* renamed from: a */
    final /* synthetic */ C1072p f743a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1079t(C1072p pVar) {
        this.f743a = pVar;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C1072p.AbstractC1074b bVar;
        bVar = this.f743a.f734h;
        if (!bVar.mo2027b(this.f743a, str)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C1072p.AbstractC1074b bVar;
        bVar = this.f743a.f734h;
        if (!bVar.mo2026c(this.f743a, str)) {
            super.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        C1072p.AbstractC1074b bVar;
        bVar = this.f743a.f734h;
        if (!bVar.mo2029a(this.f743a, i, str, str2)) {
            super.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        C1072p.AbstractC1074b bVar;
        bVar = this.f743a.f734h;
        if (!bVar.mo2028a(this.f743a, sslErrorHandler, sslError)) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }
}
