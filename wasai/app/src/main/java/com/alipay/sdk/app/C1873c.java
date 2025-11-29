package com.alipay.sdk.app;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.app.p200a.C1869a;
import com.alipay.sdk.p210j.C1930k;
import com.alipay.sdk.p211k.C1934a;
import com.tencent.imsdk.BaseConstants;

/* renamed from: com.alipay.sdk.app.c */
/* loaded from: classes.dex */
public final class C1873c extends WebViewClient {

    /* renamed from: a */
    Activity f8203a;

    /* renamed from: b */
    Handler f8204b;

    /* renamed from: c */
    boolean f8205c;

    /* renamed from: d */
    private boolean f8206d;

    /* renamed from: e */
    private C1934a f8207e;

    /* renamed from: f */
    private Runnable f8208f = new RunnableC1877g(this);

    public C1873c(Activity activity) {
        this.f8203a = activity;
        this.f8204b = new Handler(this.f8203a.getMainLooper());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f8205c = true;
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        C1869a.m16487a("net", "SSLError", "证书错误");
        if (this.f8206d) {
            sslErrorHandler.proceed();
            this.f8206d = false;
            return;
        }
        this.f8203a.runOnUiThread(new RunnableC1874d(this, sslErrorHandler));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return C1930k.m16360a(webView, str, this.f8203a);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (this.f8204b != null) {
            if (this.f8207e == null) {
                this.f8207e = new C1934a(this.f8203a, "正在加载");
                this.f8207e.f8338b = true;
            }
            this.f8207e.m16337a();
            this.f8204b.postDelayed(this.f8208f, BaseConstants.DEFAULT_MSG_TIMEOUT);
        }
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (this.f8204b != null) {
            m16478a();
            this.f8204b.removeCallbacks(this.f8208f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16478a() {
        C1934a aVar = this.f8207e;
        if (aVar != null) {
            aVar.m16334b();
        }
        this.f8207e = null;
    }
}
