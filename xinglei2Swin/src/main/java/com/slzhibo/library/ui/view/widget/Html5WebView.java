package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build.VERSION;
import android.os.Message;
import android.util.AttributeSet;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.export.external.interfaces.GeolocationPermissionsCallback;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm;
import com.tencent.smtt.sdk.WebSettings.PluginState;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebView.WebViewTransport;
import com.tencent.smtt.sdk.WebViewClient;
import java.io.File;

public class Html5WebView extends WebView {
    private boolean isLoad = false;
    private Context mContext;

    public static class BaseWebViewClient extends WebViewClient {
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.proceed();
        }
    }

    public static class BaseWebChromeClient extends WebChromeClient {
        public void onReceivedIcon(WebView webView, Bitmap bitmap) {
            super.onReceivedIcon(webView, bitmap);
        }

        public void onGeolocationPermissionsHidePrompt() {
            super.onGeolocationPermissionsHidePrompt();
        }

        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissionsCallback geolocationPermissionsCallback) {
            geolocationPermissionsCallback.invoke(str, true, false);
            super.onGeolocationPermissionsShowPrompt(str, geolocationPermissionsCallback);
        }

        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            ((WebViewTransport) message.obj).setWebView(webView);
            message.sendToTarget();
            return true;
        }
    }

    public Html5WebView(Context context) {
        super(getFixedContext(context));
        init(context);
    }

    public Html5WebView(Context context, AttributeSet attributeSet) {
        super(getFixedContext(context), attributeSet);
        init(context);
    }

    public Html5WebView(Context context, AttributeSet attributeSet, int i) {
        super(getFixedContext(context), attributeSet, i);
        init(context);
    }

    public static Context getFixedContext(Context context) {
        int i = VERSION.SDK_INT;
        return (i < 21 || i >= 23) ? context : context.createConfigurationContext(new Configuration());
    }

    private void init(Context context) {
        this.mContext = context;
        context = getSettings();
        context.setAllowFileAccess(true);
        context.setLayoutAlgorithm(LayoutAlgorithm.NARROW_COLUMNS);
        context.setGeolocationEnabled(true);
        context.setAppCacheMaxSize(Long.MAX_VALUE);
        context.setPluginState(PluginState.ON_DEMAND);
        context.setJavaScriptEnabled(true);
        context.setUseWideViewPort(true);
        context.setLoadWithOverviewMode(true);
        context.setSupportZoom(true);
        context.setBuiltInZoomControls(true);
        context.setDisplayZoomControls(false);
        context.setDefaultTextEncodingName(EncryptUtil.CHARSET);
        context.setLoadsImagesAutomatically(true);
        context.setAllowUniversalAccessFromFileURLs(true);
        context.setSupportMultipleWindows(false);
        context.setJavaScriptCanOpenWindowsAutomatically(true);
        saveData(context);
        setWebChromeClient(new BaseWebChromeClient());
        setWebViewClient(new BaseWebViewClient());
    }

    public void loadUrl(String str) {
        super.loadUrl(str);
        this.isLoad = true;
    }

    public void loadDataWithUrl(String str) {
        super.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
    }

    public void onWebViewDestroy() {
        loadDataWithUrl("");
        super.clearHistory();
        super.destroy();
    }

    public boolean isLoadBoolean() {
        return this.isLoad;
    }

    private void saveData(WebSettings webSettings) {
        webSettings.setCacheMode(-1);
        File cacheDir = this.mContext.getCacheDir();
        if (cacheDir != null) {
            String absolutePath = cacheDir.getAbsolutePath();
            webSettings.setDomStorageEnabled(true);
            webSettings.setDatabaseEnabled(true);
            webSettings.setAppCacheEnabled(true);
            webSettings.setAppCachePath(absolutePath);
        }
    }
}
