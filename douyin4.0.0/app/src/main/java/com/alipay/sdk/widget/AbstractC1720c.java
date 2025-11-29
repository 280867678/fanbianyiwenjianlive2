package com.alipay.sdk.widget;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* renamed from: com.alipay.sdk.widget.c */
/* loaded from: classes.dex */
public abstract class AbstractC1720c extends FrameLayout {

    /* renamed from: b */
    public static final String f11576b = "v1";

    /* renamed from: c */
    public static final String f11577c = "v2";

    /* renamed from: a */
    protected Activity f11578a;

    /* renamed from: d */
    private final String f11579d;

    /* renamed from: a */
    public abstract void mo32430a();

    /* renamed from: a */
    public abstract void mo32427a(String str);

    /* renamed from: b */
    public abstract boolean mo32423b();

    public AbstractC1720c(Activity activity, String str) {
        super(activity);
        this.f11578a = activity;
        this.f11579d = str;
    }

    /* renamed from: a */
    public void m32432a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(this.f11578a.getApplicationContext()).sync();
            CookieManager.getInstance().setCookie(str, str2);
            CookieSyncManager.getInstance().sync();
        }
    }

    /* renamed from: c */
    public boolean m32431c() {
        return f11576b.equals(this.f11579d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m32433a(WebView webView) {
        if (webView != null) {
            try {
                webView.resumeTimers();
            } catch (Throwable unused) {
            }
        }
    }
}
