package com.alipay.sdk.widget;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.alipay.sdk.widget.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class s extends WebChromeClient {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ p f414a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(p pVar) {
        this.f414a = pVar;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        ProgressBar progressBar;
        ProgressBar progressBar2;
        ProgressBar progressBar3;
        ProgressBar progressBar4;
        if (i == 100) {
            progressBar4 = this.f414a.d;
            progressBar4.setVisibility(4);
            return;
        }
        progressBar = this.f414a.d;
        if (4 == progressBar.getVisibility()) {
            progressBar3 = this.f414a.d;
            progressBar3.setVisibility(0);
        }
        progressBar2 = this.f414a.d;
        progressBar2.setProgress(i);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        p.a aVar;
        aVar = this.f414a.g;
        return aVar.a(this.f414a, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        p.a aVar;
        aVar = this.f414a.g;
        aVar.a(this.f414a, str);
    }
}
