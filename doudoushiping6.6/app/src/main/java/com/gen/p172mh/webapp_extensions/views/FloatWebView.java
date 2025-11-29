package com.gen.p172mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Color;
import android.webkit.JavascriptInterface;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.webEngine.WebEngine;
import com.gen.p172mh.webapps.webEngine.WebEngineManager;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import io.fabric.sdk.android.services.settings.C17720u;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.views.FloatWebView */
/* loaded from: classes4.dex */
public class FloatWebView extends NativeViewPlugin.NativeView {

    /* renamed from: a */
    WebEngine f15962a;

    /* renamed from: b */
    NativeViewPlugin.NativeView.MethodHandler f15963b = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.FloatWebView.1
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (FloatWebView.this.f15962a != null) {
                FloatWebView.this.f15962a.provideView().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.FloatWebView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String json = new Gson().toJson(list.get(0));
                        String originalUrl = FloatWebView.this.f15962a.getOriginalUrl();
                        WebEngine webEngine = FloatWebView.this.f15962a;
                        webEngine.loadUrl("javascript:window.postMessage(" + json + ",'" + originalUrl + "')");
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                methodCallback.run(hashMap);
                return;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put(C16398a.f51290X, false);
            methodCallback.run(hashMap2);
        }
    };

    public FloatWebView(Context context) {
        super(context);
        registerMethod("postMessage", this.f15963b);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        this.f15962a = WebEngineManager.getInstance().initWebEngine().init(getContext());
        this.f15962a.addJavascriptInterface(new C5483a(), "opener");
        this.f15962a.setBackgroundColor(Color.parseColor("#00000000"));
        addView(this.f15962a.provideView());
        setFixed(true);
        if (obj != null) {
            Map map = (Map) obj;
            if (map.get("src") != null) {
                this.f15962a.loadUrl(String.valueOf(map.get("src")));
            }
            if (map.get("scroll") != null) {
                this.f15962a.setScroll(Boolean.valueOf(map.get("scroll").toString()).booleanValue());
            }
        }
    }

    /* renamed from: com.gen.mh.webapp_extensions.views.FloatWebView$a */
    /* loaded from: classes4.dex */
    class C5483a {
        C5483a() {
        }

        @JavascriptInterface
        public void postMessage(final String str) {
            FloatWebView.this.f15962a.provideView().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.FloatWebView.a.1
                @Override // java.lang.Runnable
                public void run() {
                    Logger.m51441i(str);
                    HashMap hashMap = new HashMap();
                    hashMap.put("type", C17720u.f56325aw);
                    hashMap.put("value", str);
                    FloatWebView.this.sendEvent(hashMap, null);
                }
            });
        }
    }
}
