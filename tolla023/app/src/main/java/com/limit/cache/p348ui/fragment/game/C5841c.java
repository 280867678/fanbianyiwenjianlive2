package com.limit.cache.p348ui.fragment.game;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.just.agentweb.MiddlewareWebClientBase;
import p063c.p089d.p090a.p093l.C1474g;

/* renamed from: com.limit.cache.ui.fragment.game.c */
/* loaded from: classes.dex */
public class C5841c extends MiddlewareWebClientBase {

    /* renamed from: a */
    private static int f23972a = 1;

    @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        StringBuilder sb = new StringBuilder();
        sb.append("MiddlewareWebViewClient -- >  shouldOverrideUrlLoading:");
        sb.append(webResourceRequest.getUrl().toString());
        sb.append("  c:");
        int i = f23972a;
        f23972a = i + 1;
        sb.append(i);
        C1474g.m21705d("Info", sb.toString());
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("MiddlewareWebViewClient -- >  shouldOverrideUrlLoading:");
        sb.append(str);
        sb.append("  c:");
        int i = f23972a;
        f23972a = i + 1;
        sb.append(i);
        C1474g.m21705d("Info", sb.toString());
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
