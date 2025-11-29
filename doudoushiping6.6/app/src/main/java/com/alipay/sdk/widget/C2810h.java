package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.alipay.sdk.app.C2735b;
import com.alipay.sdk.app.C2743j;
import com.alipay.sdk.app.EnumC2744k;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2799o;
import java.lang.reflect.Method;

/* renamed from: com.alipay.sdk.widget.h */
/* loaded from: classes2.dex */
public class C2810h extends AbstractC2809g {

    /* renamed from: b */
    private C2735b f5805b;

    /* renamed from: c */
    private WebView f5806c;

    public C2810h(Activity activity, C2773a aVar) {
        super(activity);
        this.f5806c = new WebView(activity);
        m66484a(activity);
        addView(this.f5806c);
        this.f5805b = new C2735b(activity, aVar);
        this.f5806c.setWebViewClient(this.f5805b);
    }

    @Override // com.alipay.sdk.widget.AbstractC2809g
    /* renamed from: b */
    public boolean mo66476b() {
        if (!this.f5806c.canGoBack()) {
            C2743j.m66790a(C2743j.m66787c());
            this.f5804a.finish();
            return true;
        } else if (!this.f5805b.m66796b()) {
            return true;
        } else {
            EnumC2744k b = EnumC2744k.m66780b(EnumC2744k.NETWORK_ERROR.m66784a());
            C2743j.m66790a(C2743j.m66791a(b.m66784a(), b.m66781b(), ""));
            this.f5804a.finish();
            return true;
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC2809g
    /* renamed from: a */
    public void mo66483a() {
        this.f5805b.m66798a();
        removeAllViews();
    }

    /* renamed from: a */
    private void m66484a(Context context) {
        WebSettings settings = this.f5806c.getSettings();
        settings.setUserAgentString(settings.getUserAgentString() + C2799o.m66515c(context));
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
        this.f5806c.resumeTimers();
        this.f5806c.setVerticalScrollbarOverlay(true);
        this.f5806c.setDownloadListener(new C2811i(this));
        try {
            try {
                this.f5806c.removeJavascriptInterface("searchBoxJavaBridge_");
                this.f5806c.removeJavascriptInterface("accessibility");
                this.f5806c.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            Method method = this.f5806c.getClass().getMethod("removeJavascriptInterface", new Class[0]);
            if (method != null) {
                method.invoke(this.f5806c, "searchBoxJavaBridge_");
                method.invoke(this.f5806c, "accessibility");
                method.invoke(this.f5806c, "accessibilityTraversal");
            }
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC2809g
    /* renamed from: a */
    public void mo66480a(String str) {
        this.f5806c.loadUrl(str);
    }
}
