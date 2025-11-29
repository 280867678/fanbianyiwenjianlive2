package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebSettings.LayoutAlgorithm;
import android.webkit.WebSettings.PluginState;
import android.webkit.WebView;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Utils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class WebViewNativeView extends NativeView {
    private static final String TAG = "WebViewNativeView";
    private final Map<String, Object> map = new HashMap();

    public WebViewNativeView(Context context) {
        super(context);
        Logger.i("start load webNativeView");
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.web_sdk_wx_webview, this, true);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onInitialize: ");
        stringBuilder.append(obj);
        Logger.i(TAG, stringBuilder.toString());
        Map map = (Map) obj;
        WebView webView = (WebView) inflate.findViewById(R.id.webview);
        initWebView(webView);
        setUrl(map, webView);
    }

    private void setUrl(Map map, WebView webView) {
        String str = (String) map.get("src");
        if (str != null) {
            if (!str.startsWith("http")) {
                if (!str.startsWith("https")) {
                    map = Utils.getRealPath(getWebViewFragment().getOriginalUrl(), str);
                    boolean exists = new File(map).exists();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onInitialize: realPath:");
                    stringBuilder.append(map);
                    stringBuilder.append(",fileExsit:");
                    stringBuilder.append(exists);
                    Logger.i(TAG, stringBuilder.toString());
                    webView.loadUrl(map);
                    return;
                }
            }
            webView.loadUrl(str);
        }
    }

    private void initWebView(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setUseWideViewPort(true);
        settings.setLayoutAlgorithm(LayoutAlgorithm.SINGLE_COLUMN);
        settings.setDisplayZoomControls(false);
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setPluginState(PluginState.ON);
        settings.setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewNativeView$1(this));
        webView.setWebChromeClient(new WebChromeClient());
        webView.addJavascriptInterface(new WebViewNativeView$JSInterface(this, null), "messageHandlers");
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void sendEvent(Object obj, JSResponseListener jSResponseListener) {
        super.sendEvent(obj, jSResponseListener);
    }

    private void sendEvent(String str, String str2) {
        this.map.clear();
        this.map.put("type", str);
        this.map.put("value", str2);
        Logger.i("start request resolution");
        sendEvent(this.map, new JSResponseListener() {
            public void onResponse(Object obj) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("response request resolution");
                stringBuilder.append(obj.toString());
                Logger.i(stringBuilder.toString());
            }
        });
    }
}
