package com.alipay.sdk.widget;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.alipay.sdk.widget.C2819p;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.s */
/* loaded from: classes2.dex */
public class C2825s extends WebChromeClient {

    /* renamed from: a */
    final /* synthetic */ C2819p f5857a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2825s(C2819p pVar) {
        this.f5857a = pVar;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        ProgressBar progressBar;
        ProgressBar progressBar2;
        ProgressBar progressBar3;
        ProgressBar progressBar4;
        if (i == 100) {
            progressBar4 = this.f5857a.f5846d;
            progressBar4.setVisibility(4);
            return;
        }
        progressBar = this.f5857a.f5846d;
        if (4 == progressBar.getVisibility()) {
            progressBar3 = this.f5857a.f5846d;
            progressBar3.setVisibility(0);
        }
        progressBar2 = this.f5857a.f5846d;
        progressBar2.setProgress(i);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        C2819p.AbstractC2820a aVar;
        aVar = this.f5857a.f5848g;
        return aVar.mo66452a(this.f5857a, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        C2819p.AbstractC2820a aVar;
        aVar = this.f5857a.f5848g;
        aVar.mo66453a(this.f5857a, str);
    }
}
