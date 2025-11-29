package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.alipay.sdk.app.C0984b;
import com.alipay.sdk.app.C0992j;
import com.alipay.sdk.app.EnumC0993k;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1052n;
import java.lang.reflect.Method;

/* renamed from: com.alipay.sdk.widget.h */
/* loaded from: classes.dex */
public class C1063h extends AbstractC1062g {

    /* renamed from: b */
    private C0984b f690b;

    /* renamed from: c */
    private WebView f691c;

    public C1063h(Activity activity, C1031a aVar) {
        super(activity);
        this.f691c = new WebView(activity);
        m1935a(activity);
        addView(this.f691c);
        this.f690b = new C0984b(activity, aVar);
        this.f691c.setWebViewClient(this.f690b);
    }

    @Override // com.alipay.sdk.widget.AbstractC1062g
    /* renamed from: b */
    public boolean mo1927b() {
        if (!this.f691c.canGoBack()) {
            C0992j.m2261a(C0992j.m2258c());
            this.f689a.finish();
            return true;
        } else if (!this.f690b.m2267b()) {
            return true;
        } else {
            EnumC0993k b = EnumC0993k.m2251b(EnumC0993k.NETWORK_ERROR.m2255a());
            C0992j.m2261a(C0992j.m2262a(b.m2255a(), b.m2252b(), ""));
            this.f689a.finish();
            return true;
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC1062g
    /* renamed from: a */
    public void mo1934a() {
        this.f690b.m2269a();
        removeAllViews();
    }

    /* renamed from: a */
    private void m1935a(Context context) {
        WebSettings settings = this.f691c.getSettings();
        settings.setUserAgentString(settings.getUserAgentString() + C1052n.m1966c(context));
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
        this.f691c.resumeTimers();
        this.f691c.setVerticalScrollbarOverlay(true);
        this.f691c.setDownloadListener(new C1064i(this));
        try {
            try {
                this.f691c.removeJavascriptInterface("searchBoxJavaBridge_");
                this.f691c.removeJavascriptInterface("accessibility");
                this.f691c.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable unused) {
                Method method = this.f691c.getClass().getMethod("removeJavascriptInterface", new Class[0]);
                if (method != null) {
                    method.invoke(this.f691c, "searchBoxJavaBridge_");
                    method.invoke(this.f691c, "accessibility");
                    method.invoke(this.f691c, "accessibilityTraversal");
                }
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC1062g
    /* renamed from: a */
    public void mo1931a(String str) {
        this.f691c.loadUrl(str);
    }
}
