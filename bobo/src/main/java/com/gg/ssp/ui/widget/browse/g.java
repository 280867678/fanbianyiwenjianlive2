package com.gg.ssp.ui.widget.browse;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.gg.ssp.ui.widget.SspWebView;

/* compiled from: BridgeWebViewClient */
public class g extends WebViewClient {
    private BridgeWebView a;

    public g(BridgeWebView bridgeWebView) {
        this.a = bridgeWebView;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str.startsWith("yy://return/")) {
            this.a.a(str);
            return true;
        } else if (str.startsWith("yy://")) {
            this.a.b();
            return true;
        } else {
            if (webView != null) {
                try {
                    WebView.HitTestResult hitTestResult = webView.getHitTestResult();
                    if (hitTestResult != null) {
                        int type = hitTestResult.getType();
                        if (!(hitTestResult == null || type == 0 || !this.a.c())) {
                            SspWebView.a(webView.getContext(), str, null);
                            return true;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
    }

    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (this.a.getStartupMessage() != null) {
            for (l lVar : this.a.getStartupMessage()) {
                this.a.a(lVar);
            }
            this.a.setStartupMessage(null);
        }
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
    }
}
