package com.hex.wanshiwu.module.webview;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.widget.ProgressBar;
import com.hex.wanshiwu.base.BaseActivityWithNavBar;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes2.dex */
public class BDWebChromeClient extends WebChromeClient {

    /* renamed from: a */
    public static ValueCallback<Uri> f28682a;

    /* renamed from: b */
    public static ValueCallback<Uri[]> f28683b;

    /* renamed from: c */
    public WebViewFragment f28684c;

    /* renamed from: d */
    public ProgressBar f28685d;

    /* renamed from: e */
    public Context f28686e;

    public BDWebChromeClient(WebViewFragment webViewFragment, ProgressBar progressBar, Context context) {
        this.f28684c = webViewFragment;
        this.f28685d = progressBar;
        this.f28686e = context;
    }

    /* renamed from: a */
    public final void m14780a() {
        BaseActivityWithNavBar Pa = this.f28684c.m14774Pa();
        if (Pa != null) {
            Pa.takePhoto();
        }
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        if (i == 100) {
            this.f28685d.setVisibility(8);
        } else {
            this.f28685d.setProgress(i);
        }
        super.onProgressChanged(webView, i);
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        this.f28684c.m14764c(str);
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        f28683b = valueCallback;
        Log.e("take===", "openFileChooser11");
        m14780a();
        return true;
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient
    public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        f28682a = valueCallback;
        m14780a();
    }
}
