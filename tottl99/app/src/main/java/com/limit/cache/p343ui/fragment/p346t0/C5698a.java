package com.limit.cache.p343ui.fragment.p346t0;

import android.webkit.WebView;
import com.just.agentweb.WebChromeClient;
import p063c.p089d.p090a.p093l.C1441g;

/* renamed from: com.limit.cache.ui.fragment.t0.a */
/* loaded from: classes.dex */
public class C5698a extends WebChromeClient {
    @Override // com.just.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        C1441g.m7356d("CommonWebChromeClient", "onProgressChanged:" + i + "  view:" + webView);
    }
}
