package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.alipay.sdk.app.C0935b;
import com.alipay.sdk.app.C0942j;
import com.alipay.sdk.app.EnumC0943k;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.util.C0998n;
import java.lang.reflect.Method;

/* renamed from: com.alipay.sdk.widget.h */
public class C1009h extends AbstractC1008g {

    /* renamed from: b */
    private C0935b f1097b;

    /* renamed from: c */
    private WebView f1098c;

    public C1009h(Activity activity, C0978a aVar) {
        super(activity);
        this.f1098c = new WebView(activity);
        m1409a(activity);
        addView(this.f1098c);
        this.f1097b = new C0935b(activity, aVar);
        this.f1098c.setWebViewClient(this.f1097b);
    }

    @Override // com.alipay.sdk.widget.AbstractC1008g
    /* renamed from: b */
    public boolean mo12754b() {
        if (!this.f1098c.canGoBack()) {
            C0942j.m1094a(C0942j.m1097c());
            this.f1096a.finish();
            return true;
        } else if (!this.f1097b.mo12652b()) {
            return true;
        } else {
            EnumC0943k b = EnumC0943k.m1100b(EnumC0943k.NETWORK_ERROR.mo12662a());
            C0942j.m1094a(C0942j.m1093a(b.mo12662a(), b.mo12665b(), ""));
            this.f1096a.finish();
            return true;
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC1008g
    /* renamed from: a */
    public void mo12751a() {
        this.f1097b.mo12651a();
        removeAllViews();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(2:6|8)(1:10)) */
    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0077 */
    /* JADX WARNING: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x0088 A[Catch:{ all -> 0x00a3 }] */
    /* renamed from: a */
    private void m1409a(Context context) {
        WebSettings settings = this.f1098c.getSettings();
        settings.setUserAgentString(settings.getUserAgentString() + C0998n.m1379c(context));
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
        this.f1098c.resumeTimers();
        this.f1098c.setVerticalScrollbarOverlay(true);
        this.f1098c.setDownloadListener(new C1010i(this));
        this.f1098c.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f1098c.removeJavascriptInterface("accessibility");
        this.f1098c.removeJavascriptInterface("accessibilityTraversal");
        Method method = this.f1098c.getClass().getMethod("removeJavascriptInterface", new Class[0]);
        if (method == null) {
            method.invoke(this.f1098c, "searchBoxJavaBridge_");
            method.invoke(this.f1098c, "accessibility");
            method.invoke(this.f1098c, "accessibilityTraversal");
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC1008g
    /* renamed from: a */
    public void mo12752a(String str) {
        this.f1098c.loadUrl(str);
    }
}
