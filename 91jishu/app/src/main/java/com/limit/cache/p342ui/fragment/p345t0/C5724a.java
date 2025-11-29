package com.limit.cache.p342ui.fragment.p345t0;

import android.webkit.JsResult;
import android.webkit.WebView;
import com.just.agentweb.MiddlewareWebChromeBase;
import p063c.p089d.p090a.p093l.C1459g;

/* renamed from: com.limit.cache.ui.fragment.t0.b */
/* loaded from: classes.dex */
public class C5725b extends MiddlewareWebChromeBase {
    @Override // com.just.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        C1459g.m20684d("Info", "onJsAlert:" + str);
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    @Override // com.just.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        C1459g.m20684d("Info", "onProgressChanged:");
    }
}
