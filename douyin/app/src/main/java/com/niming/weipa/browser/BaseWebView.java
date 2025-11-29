package com.niming.weipa.browser;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import java.util.Map;

/* loaded from: classes2.dex */
public class BaseWebView extends WebView {
    private boolean o0;

    public BaseWebView(Context context) {
        super(context);
    }

    public boolean a() {
        return this.o0;
    }

    protected void b() {
        this.o0 = false;
    }

    @Override // android.webkit.WebView
    public final void loadData(String str, String str2, String str3) {
        super.loadData(str, str2, str3);
        a(getUrl());
    }

    @Override // android.webkit.WebView
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        a(getUrl());
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str, Map<String, String> map) {
        super.loadUrl(str, map);
        a(str);
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.o0 = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView
    public final void postUrl(String str, byte[] bArr) {
        super.postUrl(str, bArr);
        a(str);
    }

    @Override // android.webkit.WebView
    public void reload() {
        super.reload();
        a(getUrl());
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(new a(webViewClient));
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("javascript:")) {
            b();
        }
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        super.loadUrl(str);
        a(str);
    }

    /* loaded from: classes2.dex */
    class a extends WebViewClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WebViewClient f8384a;

        a(WebViewClient webViewClient) {
            this.f8384a = webViewClient;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            WebViewClient webViewClient = this.f8384a;
            if (webViewClient != null && webViewClient.shouldOverrideUrlLoading(webView, str)) {
                return true;
            }
            if (!BaseWebView.this.a()) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            BaseWebView.this.loadUrl(str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 24)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            WebViewClient webViewClient = this.f8384a;
            if (webViewClient != null && webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest)) {
                return true;
            }
            if (!BaseWebView.this.a()) {
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
            BaseWebView.this.loadUrl(webResourceRequest.getUrl().toString());
            return true;
        }
    }
}
