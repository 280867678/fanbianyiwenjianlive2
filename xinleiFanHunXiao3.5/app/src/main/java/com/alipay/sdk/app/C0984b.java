package com.alipay.sdk.app;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.SystemClock;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1052n;

/* renamed from: com.alipay.sdk.app.b */
/* loaded from: classes.dex */
public class C0984b extends WebViewClient {

    /* renamed from: a */
    private Activity f292a;

    /* renamed from: b */
    private boolean f293b;

    /* renamed from: c */
    private final C1031a f294c;

    public C0984b(Activity activity, C1031a aVar) {
        this.f292a = activity;
        this.f294c = aVar;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f293b = true;
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.f292a;
        if (activity != null) {
            C1031a aVar = this.f294c;
            C0994a.m2247a(aVar, C1000c.f354a, C1000c.f389r, "1" + sslError);
            activity.runOnUiThread(new RunnableC0985c(this, activity, sslErrorHandler));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return C1052n.m1979a(this.f294c, webView, str, this.f292a);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C1031a aVar = this.f294c;
        C0994a.m2242b(aVar, C1000c.f373b, "h5ld", SystemClock.elapsedRealtime() + "|" + C1052n.m1960e(str));
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C1031a aVar = this.f294c;
        C0994a.m2242b(aVar, C1000c.f373b, "h5ldd", SystemClock.elapsedRealtime() + "|" + C1052n.m1960e(str));
    }

    /* renamed from: a */
    public void m2269a() {
        this.f292a = null;
    }

    /* renamed from: b */
    public boolean m2267b() {
        return this.f293b;
    }
}
