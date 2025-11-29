package com.netease.nis.captcha;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.net.http.SslError;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class CaptchaWebView extends WebView {

    /* renamed from: a */
    private CaptchaListener f1644a;

    /* renamed from: b */
    private String[] f1645b = {"android.content.pm.PackageManager$NameNotFoundException", "java.lang.RuntimeException: Cannot load WebView", "android.webkit.WebViewFactory$MissingWebViewPackageException: Failed to load WebView provider: No WebView installed"};

    /* access modifiers changed from: private */
    /* renamed from: com.netease.nis.captcha.CaptchaWebView$a */
    public class C2330a extends WebViewClient {
        private C2330a() {
        }

        /* renamed from: a */
        private void m2012a(String str) {
            Log.d(Captcha.TAG, String.format("WebViewClient's [%s] method has callback", str));
        }

        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            m2012a("onReceivedError");
            C2342d.m2041a("error code is:%s error description is:%s", Integer.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription());
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (CaptchaWebView.this.f1644a != null) {
                CaptchaListener captchaListener = CaptchaWebView.this.f1644a;
                int errorCode = webResourceError.getErrorCode();
                captchaListener.onError(errorCode, "[onReceivedError]error code:" + webResourceError.getErrorCode() + "error desc:" + ((Object) webResourceError.getDescription()));
            }
        }

        @TargetApi(21)
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            if (webResourceRequest.isForMainFrame() && !webResourceRequest.getUrl().getPath().endsWith("/favicon.ico")) {
                m2012a("onReceivedHttpError");
                C2342d.m2041a("[onReceivedHttpError] status code is:%s error reason is:%s", Integer.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getReasonPhrase());
            }
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (CaptchaWebView.this.f1644a != null) {
                CaptchaListener captchaListener = CaptchaWebView.this.f1644a;
                int statusCode = webResourceResponse.getStatusCode();
                captchaListener.onError(statusCode, "[onReceivedHttpError]error code:" + webResourceResponse.getStatusCode() + "error desc:" + webResourceResponse.getReasonPhrase());
            }
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            m2012a("onReceivedSslError" + sslError.toString());
            if (C2342d.m2043a()) {
                sslErrorHandler.proceed();
            } else {
                sslErrorHandler.cancel();
            }
            if (CaptchaWebView.this.f1644a != null) {
                CaptchaWebView.this.f1644a.onError(sslError.getPrimaryError(), "[onReceivedSslError]");
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    public CaptchaWebView(Context context) {
        super(m2009a(context));
        m2011a();
    }

    public CaptchaWebView(Context context, AttributeSet attributeSet) {
        super(m2009a(context), attributeSet);
        m2011a();
    }

    public CaptchaWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m2011a();
    }

    /* renamed from: a */
    private static Context m2009a(Context context) {
        int i = Build.VERSION.SDK_INT;
        return (i < 21 || i >= 23) ? context : context.createConfigurationContext(new Configuration());
    }

    /* renamed from: a */
    private void m2011a() {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        try {
            setOverScrollMode(2);
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            boolean z = false;
            for (String str : this.f1645b) {
                if (stackTraceString.contains(str)) {
                    th.printStackTrace();
                    z = true;
                }
            }
            if (!z) {
                throw th;
            }
        }
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setWebChromeClient(new WebChromeClient());
        setWebViewClient(new C2330a());
        resumeTimers();
    }

    /* access modifiers changed from: protected */
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        scrollTo(0, 0);
    }

    public void setCaptchaListener(CaptchaListener captchaListener) {
        this.f1644a = captchaListener;
    }
}
