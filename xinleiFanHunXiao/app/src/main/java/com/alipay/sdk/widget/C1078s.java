package com.alipay.sdk.widget;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.alipay.sdk.widget.C1072p;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.s */
/* loaded from: classes.dex */
public class C1078s extends WebChromeClient {

    /* renamed from: a */
    final /* synthetic */ C1072p f742a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1078s(C1072p pVar) {
        this.f742a = pVar;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        ProgressBar progressBar;
        ProgressBar progressBar2;
        ProgressBar progressBar3;
        ProgressBar progressBar4;
        if (i == 100) {
            progressBar4 = this.f742a.f731d;
            progressBar4.setVisibility(4);
            return;
        }
        progressBar = this.f742a.f731d;
        if (4 == progressBar.getVisibility()) {
            progressBar3 = this.f742a.f731d;
            progressBar3.setVisibility(0);
        }
        progressBar2 = this.f742a.f731d;
        progressBar2.setProgress(i);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        C1072p.AbstractC1073a aVar;
        aVar = this.f742a.f733g;
        return aVar.mo2030a(this.f742a, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        C1072p.AbstractC1073a aVar;
        aVar = this.f742a.f733g;
        aVar.mo2031a(this.f742a, str);
    }
}
