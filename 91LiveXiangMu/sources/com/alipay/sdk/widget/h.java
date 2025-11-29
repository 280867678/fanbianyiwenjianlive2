package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.alipay.sdk.app.b;
import com.alipay.sdk.app.j;
import com.alipay.sdk.app.k;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.n;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class h extends g {

    /* renamed from: b  reason: collision with root package name */
    private b f400b;
    private WebView c;

    public h(Activity activity, a aVar) {
        super(activity);
        this.c = new WebView(activity);
        a(activity);
        addView(this.c);
        this.f400b = new b(activity, aVar);
        this.c.setWebViewClient(this.f400b);
    }

    @Override // com.alipay.sdk.widget.g
    public boolean b() {
        if (!this.c.canGoBack()) {
            j.a(j.c());
            this.f399a.finish();
            return true;
        } else if (!this.f400b.b()) {
            return true;
        } else {
            k b2 = k.b(k.NETWORK_ERROR.a());
            j.a(j.a(b2.a(), b2.b(), ""));
            this.f399a.finish();
            return true;
        }
    }

    @Override // com.alipay.sdk.widget.g
    public void a() {
        this.f400b.a();
        removeAllViews();
    }

    private void a(Context context) {
        WebSettings settings = this.c.getSettings();
        settings.setUserAgentString(settings.getUserAgentString() + n.c(context));
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setMinimumFontSize(settings.getMinimumFontSize() + 8);
        settings.setAllowFileAccess(false);
        settings.setTextSize(WebSettings.TextSize.NORMAL);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(1);
        this.c.resumeTimers();
        this.c.setVerticalScrollbarOverlay(true);
        this.c.setDownloadListener(new i(this));
        try {
            try {
                this.c.removeJavascriptInterface("searchBoxJavaBridge_");
                this.c.removeJavascriptInterface("accessibility");
                this.c.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            Method method = this.c.getClass().getMethod("removeJavascriptInterface", new Class[0]);
            if (method != null) {
                method.invoke(this.c, "searchBoxJavaBridge_");
                method.invoke(this.c, "accessibility");
                method.invoke(this.c, "accessibilityTraversal");
            }
        }
    }

    @Override // com.alipay.sdk.widget.g
    public void a(String str) {
        this.c.loadUrl(str);
    }
}
