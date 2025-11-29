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

/* loaded from: classes.dex */
public class b extends WebViewClient {
    private Activity a;
    private boolean b;
    private final a c;

    public b(Activity activity, a aVar) {
        this.a = activity;
        this.c = aVar;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.b = true;
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.a;
        if (activity != null) {
            a aVar = this.c;
            com.alipay.sdk.app.statistic.a.a(aVar, c.a, c.r, "1" + sslError);
            activity.runOnUiThread(new c(this, activity, sslErrorHandler));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return n.a(this.c, webView, str, this.a);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        a aVar = this.c;
        com.alipay.sdk.app.statistic.a.b(aVar, c.b, "h5ld", SystemClock.elapsedRealtime() + "|" + n.e(str));
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        a aVar = this.c;
        com.alipay.sdk.app.statistic.a.b(aVar, c.b, "h5ldd", SystemClock.elapsedRealtime() + "|" + n.e(str));
    }

    public void a() {
        this.a = null;
    }

    public boolean b() {
        return this.b;
    }
}
