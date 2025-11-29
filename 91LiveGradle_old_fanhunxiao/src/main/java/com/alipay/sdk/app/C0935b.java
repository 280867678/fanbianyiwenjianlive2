package com.alipay.sdk.app;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.SystemClock;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.util.C0998n;

/* renamed from: com.alipay.sdk.app.b */
public class C0935b extends WebViewClient {

    /* renamed from: a */
    private Activity f930a;

    /* renamed from: b */
    private boolean f931b;

    /* renamed from: c */
    private final C0978a f932c;

    public C0935b(Activity activity, C0978a aVar) {
        this.f930a = activity;
        this.f932c = aVar;
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f931b = true;
        super.onReceivedError(webView, i, str, str2);
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.f930a;
        if (activity != null) {
            C0978a aVar = this.f932c;
            C0944a.m1107a(aVar, "net", "SSLError", "1" + sslError);
            activity.runOnUiThread(new RunnableC0936c(this, activity, sslErrorHandler));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return C0998n.m1371a(this.f932c, webView, str, this.f930a);
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C0978a aVar = this.f932c;
        C0944a.m1112b(aVar, "biz", "h5ld", SystemClock.elapsedRealtime() + "|" + C0998n.m1385e(str));
        super.onPageStarted(webView, str, bitmap);
    }

    public void onPageFinished(WebView webView, String str) {
        C0978a aVar = this.f932c;
        C0944a.m1112b(aVar, "biz", "h5ldd", SystemClock.elapsedRealtime() + "|" + C0998n.m1385e(str));
    }

    /* renamed from: a */
    public void mo12651a() {
        this.f930a = null;
    }

    /* renamed from: b */
    public boolean mo12652b() {
        return this.f931b;
    }
}
