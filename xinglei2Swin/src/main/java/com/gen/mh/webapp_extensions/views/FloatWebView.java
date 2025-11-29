package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Color;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodCallback;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodHandler;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.gen.mh.webapps.webEngine.WebEngine;
import com.gen.mh.webapps.webEngine.WebEngineManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FloatWebView extends NativeView {
    NativeViewPlugin$NativeView$MethodHandler postMessage = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            WebEngine webEngine = FloatWebView.this.webView;
            String str = "success";
            if (webEngine != null) {
                webEngine.provideView().post(new FloatWebView$1$1(this, list));
                list = new HashMap();
                list.put(str, Boolean.valueOf(true));
                nativeViewPlugin$NativeView$MethodCallback.run(list);
                return;
            }
            list = new HashMap();
            list.put(str, Boolean.valueOf(false));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    WebEngine webView;

    public FloatWebView(Context context) {
        super(context);
        registerMethod("postMessage", this.postMessage);
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        this.webView = WebEngineManager.getInstance().initWebEngine().init(getContext());
        this.webView.addJavascriptInterface(new FloatWebView$JavascriptObject(this), "opener");
        this.webView.setBackgroundColor(Color.parseColor("#00000000"));
        addView(this.webView.provideView());
        setFixed(true);
        if (obj != null) {
            Map map = (Map) obj;
            String str = "src";
            if (map.get(str) != null) {
                this.webView.loadUrl(String.valueOf(map.get(str)));
            }
            str = "scroll";
            if (map.get(str) != null) {
                this.webView.setScroll(Boolean.valueOf(map.get(str).toString()).booleanValue());
            }
        }
    }
}
