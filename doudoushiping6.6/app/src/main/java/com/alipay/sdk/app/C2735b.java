package com.alipay.sdk.app;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.SystemClock;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2799o;

/* renamed from: com.alipay.sdk.app.b */
/* loaded from: classes2.dex */
public class C2735b extends WebViewClient {

    /* renamed from: a */
    private Activity f5528a;

    /* renamed from: b */
    private boolean f5529b;

    /* renamed from: c */
    private final C2773a f5530c;

    public C2735b(Activity activity, C2773a aVar) {
        this.f5528a = activity;
        this.f5530c = aVar;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f5529b = true;
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.f5528a;
        if (activity != null) {
            C2773a aVar = this.f5530c;
            C2728a.m66836a(aVar, C2734c.f5474a, C2734c.f5509r, "1" + sslError);
            activity.runOnUiThread(new RunnableC2736c(this, activity, sslErrorHandler));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return C2799o.m66528a(this.f5530c, webView, str, this.f5528a);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C2773a aVar = this.f5530c;
        C2728a.m66831b(aVar, C2734c.f5493b, "h5ld", SystemClock.elapsedRealtime() + "|" + C2799o.m66509e(str));
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C2773a aVar = this.f5530c;
        C2728a.m66831b(aVar, C2734c.f5493b, "h5ldd", SystemClock.elapsedRealtime() + "|" + C2799o.m66509e(str));
    }

    /* renamed from: a */
    public void m66798a() {
        this.f5528a = null;
    }

    /* renamed from: b */
    public boolean m66796b() {
        return this.f5529b;
    }
}
