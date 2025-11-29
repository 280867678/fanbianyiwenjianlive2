package cn.jpush.android.webview.bridge;

import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.TextView;

/* renamed from: cn.jpush.android.webview.bridge.a */
/* loaded from: classes.dex */
public class C1518a extends C1519b {

    /* renamed from: a */
    private ProgressBar f7297a;

    /* renamed from: b */
    private TextView f7298b;

    public C1518a(String str, Class cls, ProgressBar progressBar, TextView textView) {
        super(str, cls);
        this.f7297a = progressBar;
        this.f7298b = textView;
        ProgressBar progressBar2 = this.f7297a;
        if (progressBar2 != null) {
            progressBar2.setMax(100);
        }
        TextView textView2 = this.f7298b;
        if (textView2 != null) {
            textView2.setSingleLine(true);
            this.f7298b.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    @Override // cn.jpush.android.webview.bridge.C1519b, android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    @Override // cn.jpush.android.webview.bridge.C1519b, android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // cn.jpush.android.webview.bridge.C1519b, android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        ProgressBar progressBar = this.f7297a;
        boolean z = false;
        if (progressBar != null) {
            if (100 == i) {
                progressBar.setVisibility(8);
            } else {
                progressBar.setVisibility(0);
                this.f7297a.setProgress(i);
            }
        }
        if (this.f7298b != null && webView.getTitle() != null && !webView.getTitle().equals(this.f7298b.getText())) {
            String title = webView.getTitle();
            if (title.startsWith("http") || title.startsWith("android-app://") || title.startsWith("file://")) {
                z = true;
            }
            if (!z) {
                this.f7298b.setText(webView.getTitle());
            }
        }
    }
}
