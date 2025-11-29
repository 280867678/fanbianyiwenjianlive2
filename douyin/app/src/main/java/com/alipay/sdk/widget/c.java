package com.alipay.sdk.widget;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public abstract class c extends FrameLayout {
    public static final String q0 = "v1";
    public static final String r0 = "v2";
    protected Activity o0;
    private final String p0;

    public c(Activity activity, String str) {
        super(activity);
        this.o0 = activity;
        this.p0 = str;
    }

    public abstract void a();

    public abstract void a(String str);

    public void a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(this.o0.getApplicationContext()).sync();
            CookieManager.getInstance().setCookie(str, str2);
            CookieSyncManager.getInstance().sync();
        }
    }

    public abstract boolean b();

    public boolean c() {
        return q0.equals(this.p0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(WebView webView) {
        if (webView != null) {
            try {
                webView.resumeTimers();
            } catch (Throwable unused) {
            }
        }
    }
}
