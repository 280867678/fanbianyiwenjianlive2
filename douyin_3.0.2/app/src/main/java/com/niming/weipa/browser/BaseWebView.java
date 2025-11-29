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

    /* renamed from: a */
    private boolean f26897a;

    public BaseWebView(Context context) {
        super(context);
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str, Map<String, String> map) {
        super.loadUrl(str, map);
        m9113a(str);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        super.loadUrl(str);
        m9113a(str);
    }

    @Override // android.webkit.WebView
    public final void postUrl(String str, byte[] bArr) {
        super.postUrl(str, bArr);
        m9113a(str);
    }

    @Override // android.webkit.WebView
    public final void loadData(String str, String str2, String str3) {
        super.loadData(str, str2, str3);
        m9113a(getUrl());
    }

    @Override // android.webkit.WebView
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        m9113a(getUrl());
    }

    @Override // android.webkit.WebView
    public void reload() {
        super.reload();
        m9113a(getUrl());
    }

    /* renamed from: a */
    public boolean m9114a() {
        return this.f26897a;
    }

    /* renamed from: a */
    private void m9113a(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("javascript:")) {
            m9112b();
        }
    }

    /* renamed from: b */
    protected void m9112b() {
        this.f26897a = false;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f26897a = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(final WebViewClient webViewClient) {
        super.setWebViewClient(new WebViewClient() { // from class: com.niming.weipa.browser.BaseWebView.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                WebViewClient webViewClient2 = webViewClient;
                if (webViewClient2 != null && webViewClient2.shouldOverrideUrlLoading(webView, str)) {
                    return true;
                }
                if (!BaseWebView.this.m9114a()) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                BaseWebView.this.loadUrl(str);
                return true;
            }

            @Override // android.webkit.WebViewClient
            @RequiresApi(api = 24)
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                WebViewClient webViewClient2 = webViewClient;
                if (webViewClient2 != null && webViewClient2.shouldOverrideUrlLoading(webView, webResourceRequest)) {
                    return true;
                }
                if (!BaseWebView.this.m9114a()) {
                    return super.shouldOverrideUrlLoading(webView, webResourceRequest);
                }
                BaseWebView.this.loadUrl(webResourceRequest.getUrl().toString());
                return true;
            }
        });
    }
}
