package com.alipay.sdk.app;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.SystemClock;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.n;

public class b extends WebViewClient {
    private Activity a;
    private boolean b;
    private final a c;

    public b(Activity activity, a aVar) {
        this.a = activity;
        this.c = aVar;
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.b = true;
        super.onReceivedError(webView, i, str, str2);
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        webView = this.a;
        if (webView != null) {
            a aVar = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("1");
            stringBuilder.append(sslError);
            com.alipay.sdk.app.statistic.a.a(aVar, c.a, c.r, stringBuilder.toString());
            webView.runOnUiThread(new c(this, webView, sslErrorHandler));
        }
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return n.a(this.c, webView, str, this.a);
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        a aVar = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(SystemClock.elapsedRealtime());
        stringBuilder.append("|");
        stringBuilder.append(n.e(str));
        com.alipay.sdk.app.statistic.a.b(aVar, c.b, "h5ld", stringBuilder.toString());
        super.onPageStarted(webView, str, bitmap);
    }

    public void onPageFinished(WebView webView, String str) {
        a aVar = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(SystemClock.elapsedRealtime());
        stringBuilder.append("|");
        stringBuilder.append(n.e(str));
        com.alipay.sdk.app.statistic.a.b(aVar, c.b, "h5ldd", stringBuilder.toString());
    }

    public void a() {
        this.a = null;
    }

    public boolean b() {
        return this.b;
    }
}
