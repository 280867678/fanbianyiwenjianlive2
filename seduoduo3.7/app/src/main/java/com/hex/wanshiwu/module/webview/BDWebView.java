package com.hex.wanshiwu.module.webview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes2.dex */
public class BDWebView extends WebView {

    /* renamed from: A */
    public ProgressBar f28687A;

    /* renamed from: B */
    public BDWebChromeClient f28688B;

    /* renamed from: z */
    public WebViewFragment f28689z;

    public BDWebView(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m14779a(WebViewFragment webViewFragment, ProgressBar progressBar) {
        this.f28689z = webViewFragment;
        this.f28687A = progressBar;
        m14778i();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: i */
    public final void m14778i() {
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(true);
        setWebViewClient(new BDWebViewClient(this.f28689z));
        this.f28688B = new BDWebChromeClient(this.f28689z, this.f28687A, getContext());
        setWebChromeClient(this.f28688B);
        settings.setJavaScriptEnabled(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setLoadWithOverviewMode(true);
        settings.setDomStorageEnabled(true);
        settings.setBlockNetworkImage(false);
        settings.setAllowUniversalAccessFromFileURLs(true);
        setLayerType(2, null);
    }

    public BDWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
