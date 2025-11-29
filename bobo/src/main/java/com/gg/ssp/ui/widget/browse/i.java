package com.gg.ssp.ui.widget.browse;

import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* compiled from: CustomWebChromeClient */
public class i extends WebChromeClient {
    private NumberProgressBar a;
    private r b;

    public i(NumberProgressBar numberProgressBar) {
        this.a = numberProgressBar;
    }

    public void onProgressChanged(WebView webView, int i) {
        if (i >= 95) {
            this.a.setVisibility(8);
            r rVar = this.b;
            if (rVar != null) {
                rVar.a();
            }
        } else {
            if (this.a.getVisibility() == 8) {
                this.a.setVisibility(0);
            }
            this.a.setProgress(i);
        }
        super.onProgressChanged(webView, i);
    }

    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        r rVar = this.b;
        if (rVar != null) {
            rVar.a(str);
        }
    }

    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    public void setWebViewTitleListener(r rVar) {
        this.b = rVar;
    }
}
