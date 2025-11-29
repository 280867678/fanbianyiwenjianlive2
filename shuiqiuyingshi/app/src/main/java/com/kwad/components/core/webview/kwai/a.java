package com.kwad.components.core.webview.kwai;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.kwad.sdk.core.config.d;

/* loaded from: classes6.dex */
public class a extends WebViewClient {

    /* renamed from: b  reason: collision with root package name */
    private boolean f2969b = true;

    /* renamed from: a  reason: collision with root package name */
    protected String f2968a = "";

    public final void a(boolean z) {
        this.f2969b = z;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (!this.f2969b || !d.U()) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        String uri = webResourceRequest.getUrl().toString();
        com.kwad.sdk.core.d.b.a("HybridWebViewClient", "shouldInterceptRequestAPI 21: " + uri);
        WebResourceResponse a2 = com.kwad.components.a.a.a().a(uri, this.f2968a);
        return a2 == null ? super.shouldInterceptRequest(webView, webResourceRequest) : a2;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!this.f2969b || !d.U()) {
            return super.shouldInterceptRequest(webView, str);
        }
        com.kwad.sdk.core.d.b.a("HybridWebViewClient", "shouldInterceptRequest: " + str);
        WebResourceResponse a2 = com.kwad.components.a.a.a().a(str, this.f2968a);
        return a2 == null ? super.shouldInterceptRequest(webView, str) : a2;
    }
}
