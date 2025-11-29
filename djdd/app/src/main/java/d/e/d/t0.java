package d.e.d;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.e;

/* compiled from: WebViewFragment.java */
/* loaded from: classes.dex */
public class t0 extends e implements View.OnClickListener {
    private static ValueCallback<Uri> D0;
    private static t0 E0;
    private WebView B0;
    private String C0;

    /* compiled from: WebViewFragment.java */
    /* loaded from: classes.dex */
    class a extends WebChromeClient {
        a() {
        }
    }

    /* compiled from: WebViewFragment.java */
    /* loaded from: classes.dex */
    class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f2, float f3) {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return false;
        }
    }

    public t0() {
        this.f0 = k0.b((int) R.string.ui_about_us);
    }

    public static t0 E0() {
        return E0;
    }

    public static void b(int i2, int i3, Intent intent) {
        if (i2 == 5 && D0 != null) {
            D0.onReceiveValue((intent == null || i3 != -1) ? null : intent.getData());
            D0 = null;
        }
    }

    public void a0() {
        t0.super.a0();
        E0 = null;
    }

    public final void c(Bundle bundle) {
        t0.super.c(bundle);
        E0 = this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        this.B0 = (WebView) view.findViewById(R.id.webview_window);
        WebSettings settings = this.B0.getSettings();
        settings.setBuiltInZoomControls(false);
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(false);
        settings.setLoadWithOverviewMode(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        settings.setSavePassword(false);
        settings.setAllowFileAccess(false);
        this.B0.setBackgroundColor(0);
        this.B0.requestFocus(130);
        this.B0.setWebChromeClient(new a());
        this.B0.removeJavascriptInterface("accessibility");
        this.B0.removeJavascriptInterface("accessibilityTraversal");
        this.B0.setWebViewClient(new b());
        this.B0.loadUrl(this.C0);
        RootActivity.a(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_web_view;
    }

    @SuppressLint({"ValidFragment"})
    public t0(String str, String str2) {
        this.f0 = str;
        this.C0 = str2;
    }
}
