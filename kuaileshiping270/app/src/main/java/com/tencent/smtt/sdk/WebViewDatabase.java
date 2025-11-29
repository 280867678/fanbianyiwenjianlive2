package com.tencent.smtt.sdk;

import android.content.Context;

/* loaded from: classes4.dex */
public class WebViewDatabase {

    /* renamed from: a */
    public static WebViewDatabase f1621a;

    /* renamed from: b */
    public Context f1622b;

    public WebViewDatabase(Context context) {
        this.f1622b = context;
    }

    /* renamed from: a */
    public static synchronized WebViewDatabase m726a(Context context) {
        WebViewDatabase webViewDatabase;
        synchronized (WebViewDatabase.class) {
            if (f1621a == null) {
                f1621a = new WebViewDatabase(context);
            }
            webViewDatabase = f1621a;
        }
        return webViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) {
        return m726a(context);
    }

    public void clearFormData() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebViewDatabase.getInstance(this.f1622b).clearFormData();
        } else {
            a.m349c().m311g(this.f1622b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebViewDatabase.getInstance(this.f1622b).clearHttpAuthUsernamePassword();
        } else {
            a.m349c().m317e(this.f1622b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebViewDatabase.getInstance(this.f1622b).clearUsernamePassword();
        } else {
            a.m349c().m324c(this.f1622b);
        }
    }

    public boolean hasFormData() {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.WebViewDatabase.getInstance(this.f1622b).hasFormData() : a.m349c().m314f(this.f1622b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.WebViewDatabase.getInstance(this.f1622b).hasHttpAuthUsernamePassword() : a.m349c().m320d(this.f1622b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.WebViewDatabase.getInstance(this.f1622b).hasUsernamePassword() : a.m349c().m330b(this.f1622b);
    }
}
