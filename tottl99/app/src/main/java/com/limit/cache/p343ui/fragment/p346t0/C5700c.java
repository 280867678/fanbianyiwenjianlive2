package com.limit.cache.p343ui.fragment.p346t0;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.just.agentweb.MiddlewareWebClientBase;
import p063c.p089d.p090a.p093l.C1441g;

/* renamed from: com.limit.cache.ui.fragment.t0.c */
/* loaded from: classes.dex */
public class C5700c extends MiddlewareWebClientBase {

    /* renamed from: a */
    private static int f21533a = 1;

    @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        StringBuilder sb = new StringBuilder();
        sb.append("MiddlewareWebViewClient -- >  shouldOverrideUrlLoading:");
        sb.append(webResourceRequest.getUrl().toString());
        sb.append("  c:");
        int i = f21533a;
        f21533a = i + 1;
        sb.append(i);
        C1441g.m7356d("Info", sb.toString());
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("MiddlewareWebViewClient -- >  shouldOverrideUrlLoading:");
        sb.append(str);
        sb.append("  c:");
        int i = f21533a;
        f21533a = i + 1;
        sb.append(i);
        C1441g.m7356d("Info", sb.toString());
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
