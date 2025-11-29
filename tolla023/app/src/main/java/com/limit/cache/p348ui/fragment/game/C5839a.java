package com.limit.cache.p348ui.fragment.game;

import android.webkit.WebView;
import com.just.agentweb.WebChromeClient;
import p063c.p089d.p090a.p093l.C1474g;

/* renamed from: com.limit.cache.ui.fragment.game.a */
/* loaded from: classes.dex */
public class C5839a extends WebChromeClient {
    @Override // com.just.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        C1474g.m21705d("CommonWebChromeClient", "onProgressChanged:" + i + "  view:" + webView);
    }
}
