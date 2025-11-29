package com.alipay.sdk.widget;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.s */
public class C1024s extends WebChromeClient {

    /* renamed from: a */
    final /* synthetic */ C1018p f1129a;

    C1024s(C1018p pVar) {
        this.f1129a = pVar;
    }

    public void onProgressChanged(WebView webView, int i) {
        if (i == 100) {
            this.f1129a.f1119d.setVisibility(4);
            return;
        }
        if (4 == this.f1129a.f1119d.getVisibility()) {
            this.f1129a.f1119d.setVisibility(0);
        }
        this.f1129a.f1119d.setProgress(i);
    }

    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return this.f1129a.f1121g.mo12761a(this.f1129a, str, str2, str3, jsPromptResult);
    }

    public void onReceivedTitle(WebView webView, String str) {
        this.f1129a.f1121g.mo12757a(this.f1129a, str);
    }
}
