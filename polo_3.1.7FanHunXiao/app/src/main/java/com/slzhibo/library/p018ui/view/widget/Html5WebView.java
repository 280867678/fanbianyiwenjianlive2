package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Message;
import android.support.p004v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.export.external.interfaces.GeolocationPermissionsCallback;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
import java.io.File;

/* renamed from: com.slzhibo.library.ui.view.widget.Html5WebView */
/* loaded from: classes2.dex */
public class Html5WebView extends WebView {

    /* renamed from: A */
    public boolean f8106A = false;

    /* renamed from: B */
    public boolean f8107B = true;

    /* renamed from: z */
    public Context f8108z;

    /* renamed from: com.slzhibo.library.ui.view.widget.Html5WebView$a */
    /* loaded from: classes2.dex */
    public static class C2839a extends WebChromeClient {
        @Override // com.tencent.smtt.sdk.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            ((WebView.WebViewTransport) message.obj).setWebView(webView);
            message.sendToTarget();
            return true;
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onGeolocationPermissionsHidePrompt() {
            super.onGeolocationPermissionsHidePrompt();
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissionsCallback geolocationPermissionsCallback) {
            geolocationPermissionsCallback.invoke(str, true, false);
            super.onGeolocationPermissionsShowPrompt(str, geolocationPermissionsCallback);
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onReceivedIcon(WebView webView, Bitmap bitmap) {
            super.onReceivedIcon(webView, bitmap);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.Html5WebView$b */
    /* loaded from: classes2.dex */
    public static class C2840b extends WebViewClient {
        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.proceed();
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    public Html5WebView(Context context) {
        super(m14370h(context));
        m14371g(context);
    }

    /* renamed from: h */
    public static Context m14370h(Context context) {
        int i = Build.VERSION.SDK_INT;
        return (i < 21 || i >= 23) ? context : context.createConfigurationContext(new Configuration());
    }

    /* renamed from: a */
    public void m14372a(String str) {
        super.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
    }

    /* renamed from: g */
    public final void m14371g(Context context) {
        this.f8108z = context;
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setGeolocationEnabled(true);
        settings.setAppCacheMaxSize(RecyclerView.FOREVER_NS);
        settings.setPluginState(WebSettings.PluginState.ON_DEMAND);
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setDefaultTextEncodingName(EncryptUtil.CHARSET);
        settings.setLoadsImagesAutomatically(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        m14373a(settings);
        setWebChromeClient(new C2839a());
        setWebViewClient(new C2840b());
    }

    /* renamed from: i */
    public boolean m14369i() {
        return this.f8106A;
    }

    /* renamed from: j */
    public void m14368j() {
        m14372a("");
        super.clearHistory();
        super.destroy();
    }

    @Override // com.tencent.smtt.sdk.WebView
    public void loadUrl(String str) {
        super.loadUrl(str);
        this.f8106A = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f8107B) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setTouchEnable(boolean z) {
        this.f8107B = z;
    }

    /* renamed from: a */
    public final void m14373a(WebSettings webSettings) {
        webSettings.setCacheMode(-1);
        File cacheDir = this.f8108z.getCacheDir();
        if (cacheDir != null) {
            String absolutePath = cacheDir.getAbsolutePath();
            webSettings.setDomStorageEnabled(true);
            webSettings.setDatabaseEnabled(true);
            webSettings.setAppCacheEnabled(true);
            webSettings.setAppCachePath(absolutePath);
        }
    }

    public Html5WebView(Context context, AttributeSet attributeSet) {
        super(m14370h(context), attributeSet);
        m14371g(context);
    }

    public Html5WebView(Context context, AttributeSet attributeSet, int i) {
        super(m14370h(context), attributeSet, i);
        m14371g(context);
    }
}
