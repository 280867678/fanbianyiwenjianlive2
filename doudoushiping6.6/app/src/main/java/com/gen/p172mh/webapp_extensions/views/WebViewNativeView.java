package com.gen.p172mh.webapp_extensions.views;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Utils;
import com.googlecode.mp4parser.p235b.p237b.C7343ax;
import com.p262mh.webappStart.util.C8260l;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.views.WebViewNativeView */
/* loaded from: classes4.dex */
public class WebViewNativeView extends NativeViewPlugin.NativeView {

    /* renamed from: a */
    private static final String f16051a = "WebViewNativeView";

    /* renamed from: b */
    private final Map<String, Object> f16052b = new HashMap();

    public WebViewNativeView(Context context) {
        super(context);
        Logger.m51441i("start load webNativeView");
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        View inflate = LayoutInflater.from(getContext()).inflate(C5201R.C5205layout.web_sdk_wx_webview, (ViewGroup) this, true);
        Logger.m51440i(f16051a, "onInitialize: " + obj);
        WebView webView = (WebView) inflate.findViewById(C5201R.C5204id.webview);
        m52007a(webView);
        m52003a((Map) obj, webView);
    }

    /* renamed from: a */
    private void m52003a(Map map, WebView webView) {
        String str = (String) map.get("src");
        if (str == null) {
            return;
        }
        if (str.startsWith("http") || str.startsWith("https")) {
            webView.loadUrl(str);
            return;
        }
        String realPath = Utils.getRealPath(getWebViewFragment().getOriginalUrl(), str);
        boolean exists = new File(realPath).exists();
        Logger.m51440i(f16051a, "onInitialize: realPath:" + realPath + ",fileExsit:" + exists);
        webView.loadUrl(realPath);
    }

    /* renamed from: a */
    private void m52007a(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setUseWideViewPort(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setDisplayZoomControls(false);
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient() { // from class: com.gen.mh.webapp_extensions.views.WebViewNativeView.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
                Logger.m51440i(WebViewNativeView.f16051a, "onPageFinished: " + str);
                HashMap hashMap = new HashMap();
                WebViewNativeView.this.f16052b.put("type", C7343ax.f24458a);
                hashMap.put("src", str);
                WebViewNativeView.this.sendEvent(hashMap, null);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView2, webResourceRequest, webResourceError);
                Logger.m51440i(WebViewNativeView.f16051a, "onReceivedError: " + webResourceError);
                HashMap hashMap = new HashMap();
                WebViewNativeView.this.f16052b.put("type", "error");
                hashMap.put("src", webResourceRequest.getUrl());
                WebViewNativeView.this.sendEvent(hashMap, null);
            }
        });
        webView.setWebChromeClient(new WebChromeClient());
        webView.addJavascriptInterface(new C5509a(), "messageHandlers");
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void sendEvent(Object obj, JSResponseListener jSResponseListener) {
        super.sendEvent(obj, jSResponseListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gen.mh.webapp_extensions.views.WebViewNativeView$a */
    /* loaded from: classes4.dex */
    public final class C5509a {
        private C5509a() {
        }

        @JavascriptInterface
        public void jsCall(String str, String str2) {
            Logger.m51440i("methodName", str);
            try {
                C8260l.m43323a(C5509a.class, this, str, new Class[]{String.class}, new Object[]{str2});
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m52004a(String str, String str2) {
        this.f16052b.clear();
        this.f16052b.put("type", str);
        this.f16052b.put("value", str2);
        Logger.m51441i("start request resolution");
        sendEvent(this.f16052b, new JSResponseListener() { // from class: com.gen.mh.webapp_extensions.views.WebViewNativeView.2
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                Logger.m51441i("response request resolution" + obj.toString());
            }
        });
    }
}
