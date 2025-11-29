package com.alipay.sdk.widget;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* renamed from: com.alipay.sdk.widget.c */
/* loaded from: classes.dex */
public abstract class AbstractC1508c extends FrameLayout {

    /* renamed from: b */
    public static final String f10046b = "v1";

    /* renamed from: c */
    public static final String f10047c = "v2";

    /* renamed from: a */
    protected Activity f10048a;

    /* renamed from: d */
    private final String f10049d;

    /* renamed from: a */
    public abstract void mo28586a();

    /* renamed from: a */
    public abstract void mo28583a(String str);

    /* renamed from: b */
    public abstract boolean mo28579b();

    public AbstractC1508c(Activity activity, String str) {
        super(activity);
        this.f10048a = activity;
        this.f10049d = str;
    }

    /* renamed from: a */
    public void m28588a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(this.f10048a.getApplicationContext()).sync();
            CookieManager.getInstance().setCookie(str, str2);
            CookieSyncManager.getInstance().sync();
        }
    }

    /* renamed from: c */
    public boolean m28587c() {
        return f10046b.equals(this.f10049d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m28589a(WebView webView) {
        if (webView != null) {
            try {
                webView.resumeTimers();
            } catch (Throwable unused) {
            }
        }
    }
}
