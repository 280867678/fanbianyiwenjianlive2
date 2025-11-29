package cn.jpush.android.webview.bridge;

import android.os.Build;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import cn.jpush.android.helper.Logger;

/* renamed from: cn.jpush.android.webview.bridge.b */
/* loaded from: classes.dex */
public class C1519b extends WebChromeClient {

    /* renamed from: a */
    private final String f7299a = "InjectedChromeClient";

    /* renamed from: b */
    private C1520c f7300b;

    /* renamed from: c */
    private boolean f7301c;

    public C1519b(String str, Class cls) {
        this.f7300b = new C1520c(str, cls);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        jsResult.confirm();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (Build.VERSION.SDK_INT >= 17) {
            return true;
        }
        jsPromptResult.confirm(this.f7300b.m17638a(webView, str2));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        webView.getSettings().setSavePassword(false);
        if (Build.VERSION.SDK_INT < 17) {
            if (i <= 25) {
                this.f7301c = false;
            } else if (!this.f7301c) {
                Logger.m18397dd("InjectedChromeClient", "Android sdk version lesser than 17, Java—Js interact by injection!");
                webView.loadUrl(this.f7300b.m17639a());
                this.f7301c = true;
                Logger.m18398d("InjectedChromeClient", " inject js interface completely on progress " + i);
            }
        }
        super.onProgressChanged(webView, i);
    }
}
