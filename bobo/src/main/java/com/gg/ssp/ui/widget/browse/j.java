package com.gg.ssp.ui.widget.browse;

import android.net.http.SslError;
import android.support.annotation.NonNull;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import java.util.Map;

/* compiled from: CustomWebViewClient */
public abstract class j extends g {
    public abstract String a(String str);

    @NonNull
    public abstract Map<String, String> b(String str);

    @Override // com.gg.ssp.ui.widget.browse.g, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (b(str) != null) {
            webView.loadUrl(str, b(str));
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // com.gg.ssp.ui.widget.browse.g
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
    }

    @Override // com.gg.ssp.ui.widget.browse.g
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        webView.loadUrl(a(str2));
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.proceed();
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }
}
