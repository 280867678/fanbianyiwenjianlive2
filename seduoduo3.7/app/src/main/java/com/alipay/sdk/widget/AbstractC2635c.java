package com.alipay.sdk.widget;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* renamed from: com.alipay.sdk.widget.c */
/* loaded from: classes.dex */
public abstract class AbstractC2635c extends FrameLayout {

    /* renamed from: a */
    public Activity f8989a;

    /* renamed from: b */
    public final String f8990b;

    public AbstractC2635c(Activity activity, String str) {
        super(activity);
        this.f8989a = activity;
        this.f8990b = str;
    }

    /* renamed from: a */
    public abstract void mo35369a();

    /* renamed from: a */
    public void m35371a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(this.f8989a.getApplicationContext()).sync();
            CookieManager.getInstance().setCookie(str, str2);
            CookieSyncManager.getInstance().sync();
        }
    }

    /* renamed from: b */
    public abstract boolean mo35362b();

    /* renamed from: c */
    public boolean m35370c() {
        return "v1".equals(this.f8990b);
    }

    /* renamed from: a */
    public static void m35372a(WebView webView) {
        if (webView != null) {
            try {
                webView.resumeTimers();
            } catch (Throwable unused) {
            }
        }
    }
}
