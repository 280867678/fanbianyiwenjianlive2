package com.bytedance.sdk.openadsdk.core.widget.webview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.utils.s;
import java.lang.ref.WeakReference;

/* compiled from: SSWebSettings.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<Context> f2832a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f2833b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2834c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2835d = true;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2836e = true;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2837f = true;

    /* renamed from: g  reason: collision with root package name */
    private boolean f2838g = true;

    /* renamed from: h  reason: collision with root package name */
    private boolean f2839h = true;

    private a(Context context) {
        this.f2832a = new WeakReference<>(context);
    }

    public static a a(Context context) {
        return new a(context);
    }

    public a b(boolean z) {
        this.f2834c = z;
        return this;
    }

    private void b(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            s.b(th.toString());
        }
    }

    public a a(boolean z) {
        this.f2839h = z;
        return this;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void a(WebView webView) {
        if (webView != null && this.f2832a.get() != null) {
            b(webView);
            WebSettings settings = webView.getSettings();
            a(settings);
            if (settings != null) {
                try {
                    settings.setJavaScriptEnabled(true);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                try {
                    if (this.f2834c) {
                        settings.setSupportZoom(true);
                        settings.setBuiltInZoomControls(true);
                    } else {
                        settings.setSupportZoom(false);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                settings.setLoadWithOverviewMode(true);
                settings.setUseWideViewPort(this.f2835d);
                settings.setDomStorageEnabled(this.f2836e);
                settings.setAllowFileAccess(this.f2837f);
                settings.setBlockNetworkImage(true ^ this.f2838g);
                try {
                    if (Build.VERSION.SDK_INT >= 11 && !this.f2839h) {
                        webView.setLayerType(0, null);
                    } else if (Build.VERSION.SDK_INT >= 16 && this.f2839h) {
                        webView.setLayerType(2, null);
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }

    private void a(WebSettings webSettings) {
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                webSettings.setMediaPlaybackRequiresUserGesture(false);
            }
        } catch (Throwable th) {
            s.b(th.toString());
        }
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || "0".equals(str2) || !str.contains("{{ad_id}}")) {
            return null;
        }
        String replace = str.replace("{{ad_id}}", str2);
        return "javascript:(function () {    var JS_ACTLOG_URL = '" + replace + "';    var head = document.getElementsByTagName('head')[0];    var script = document.createElement('script');    script.type = 'text/javascript';    script.src = JS_ACTLOG_URL;    head.appendChild(script);})();";
    }
}
