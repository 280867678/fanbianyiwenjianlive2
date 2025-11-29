package com.alipay.sdk.app;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.SystemClock;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.n;

/* loaded from: classes2.dex */
public class b extends WebViewClient {

    /* renamed from: a  reason: collision with root package name */
    private Activity f356a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f357b;
    private final a c;

    public b(Activity activity, a aVar) {
        this.f356a = activity;
        this.c = aVar;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f357b = true;
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.f356a;
        if (activity != null) {
            a aVar = this.c;
            com.alipay.sdk.app.statistic.a.a(aVar, "net", "SSLError", "1" + sslError);
            activity.runOnUiThread(new c(this, activity, sslErrorHandler));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return n.a(this.c, webView, str, this.f356a);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        a aVar = this.c;
        com.alipay.sdk.app.statistic.a.b(aVar, "biz", "h5ld", SystemClock.elapsedRealtime() + "|" + n.e(str));
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        a aVar = this.c;
        com.alipay.sdk.app.statistic.a.b(aVar, "biz", "h5ldd", SystemClock.elapsedRealtime() + "|" + n.e(str));
    }

    public void a() {
        this.f356a = null;
    }

    public boolean b() {
        return this.f357b;
    }
}
