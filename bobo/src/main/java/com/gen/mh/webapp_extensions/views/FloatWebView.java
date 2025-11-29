package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Color;
import android.webkit.JavascriptInterface;
import com.facebook.react.uimanager.ViewProps;
import com.gen.mh.webapps.pugins.NativeViewPlugin;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.webEngine.WebEngine;
import com.gen.mh.webapps.webEngine.WebEngineManager;
import com.google.gson.Gson;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FloatWebView extends NativeViewPlugin.NativeView {
    NativeViewPlugin.NativeView.MethodHandler postMessage = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.mh.webapp_extensions.views.FloatWebView.AnonymousClass1 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (FloatWebView.this.webView != null) {
                FloatWebView.this.webView.provideView().post(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.views.FloatWebView.AnonymousClass1.AnonymousClass1 */

                    public void run() {
                        String json = new Gson().toJson(list.get(0));
                        String originalUrl = FloatWebView.this.webView.getOriginalUrl();
                        WebEngine webEngine = FloatWebView.this.webView;
                        webEngine.loadUrl("javascript:window.postMessage(" + json + ",'" + originalUrl + "')");
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                methodCallback.run(hashMap);
                return;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("success", false);
            methodCallback.run(hashMap2);
        }
    };
    WebEngine webView;

    public FloatWebView(Context context) {
        super(context);
        registerMethod("postMessage", this.postMessage);
    }

    @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        this.webView = WebEngineManager.getInstance().initWebEngine().init(getContext());
        this.webView.addJavascriptInterface(new JavascriptObject(), "opener");
        this.webView.setBackgroundColor(Color.parseColor("#00000000"));
        addView(this.webView.provideView());
        setFixed(true);
        if (obj != null) {
            Map map = (Map) obj;
            if (map.get("src") != null) {
                this.webView.loadUrl(String.valueOf(map.get("src")));
            }
            if (map.get(ViewProps.SCROLL) != null) {
                this.webView.setScroll(Boolean.valueOf(map.get(ViewProps.SCROLL).toString()).booleanValue());
            }
        }
    }

    class JavascriptObject {
        JavascriptObject() {
        }

        @JavascriptInterface
        public void postMessage(final String str) {
            FloatWebView.this.webView.provideView().post(new Runnable() {
                /* class com.gen.mh.webapp_extensions.views.FloatWebView.JavascriptObject.AnonymousClass1 */

                public void run() {
                    Logger.i(str);
                    HashMap hashMap = new HashMap();
                    hashMap.put("type", "message");
                    hashMap.put(CommonProperties.VALUE, str);
                    FloatWebView.this.sendEvent(hashMap, null);
                }
            });
        }
    }
}
