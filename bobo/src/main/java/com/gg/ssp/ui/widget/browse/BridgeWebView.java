package com.gg.ssp.ui.widget.browse;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BridgeWebView extends WebView {
    Map<String, h> a = new HashMap();
    Map<String, a> b = new HashMap();
    a c = new k();
    private final String d = "BridgeWebView";
    private List<l> e = new ArrayList();
    private long f = 0;
    private boolean g;
    private q h;

    public List<l> getStartupMessage() {
        return this.e;
    }

    public void setStartupMessage(List<l> list) {
        this.e = list;
    }

    public BridgeWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d();
    }

    public BridgeWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        d();
    }

    public BridgeWebView(Context context) {
        super(context);
        d();
    }

    public void setDefaultHandler(a aVar) {
        this.c = aVar;
    }

    private void d() {
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setDomStorageEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        settings.setDatabaseEnabled(true);
        settings.setDatabasePath(getContext().getApplicationContext().getDir("cache", 0).getPath());
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(-1);
        settings.setAppCacheEnabled(true);
        settings.setAllowFileAccess(true);
        setWebViewClient(a());
        setDownloadListener(new c(this));
    }

    public g a() {
        return new g(this);
    }

    public void a(String str) {
        String c2 = b.c(str);
        h hVar = this.a.get(c2);
        String b2 = b.b(str);
        if (hVar != null) {
            hVar.a(b2);
            this.a.remove(c2);
        }
    }

    /* access modifiers changed from: public */
    private void b(l lVar) {
        List<l> list = this.e;
        if (list != null) {
            list.add(lVar);
        } else {
            a(lVar);
        }
    }

    public void a(l lVar) {
        String format = String.format("javascript:WebViewJavascriptBridge._handleMessageFromNative('%s');", lVar.f().replaceAll("(\\\\)([^utrn])", "\\\\\\\\$1$2").replaceAll("(?<=[^\\\\])(\")", "\\\\\""));
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            loadUrl(format);
        }
    }

    public void b() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            a("javascript:WebViewJavascriptBridge._fetchQueue();", new d(this));
        }
    }

    public void a(String str, Map<String, String> map, h hVar) {
        if ((TextUtils.isEmpty(str) || !str.startsWith("file:")) && map != null) {
            loadUrl(str, map);
        } else {
            loadUrl(str);
        }
        if (hVar != null) {
            this.a.put(b.a(str), hVar);
        }
    }

    public void a(String str, h hVar) {
        a(str, null, hVar);
    }

    public void setInterceptUrl(boolean z) {
        this.g = z;
    }

    public boolean c() {
        return this.g;
    }

    public void setWebViewListener(q qVar) {
        this.h = qVar;
    }

    public q getWebViewListener() {
        return this.h;
    }
}
