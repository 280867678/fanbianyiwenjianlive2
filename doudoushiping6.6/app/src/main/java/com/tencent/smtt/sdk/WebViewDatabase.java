package com.tencent.smtt.sdk;

import android.content.Context;

/* loaded from: classes5.dex */
public class WebViewDatabase {

    /* renamed from: a */
    private static WebViewDatabase f46108a;

    /* renamed from: b */
    private Context f46109b;

    protected WebViewDatabase(Context context) {
        this.f46109b = context;
    }

    /* renamed from: a */
    private static synchronized WebViewDatabase m27088a(Context context) {
        WebViewDatabase webViewDatabase;
        synchronized (WebViewDatabase.class) {
            if (f46108a == null) {
                f46108a = new WebViewDatabase(context);
            }
            webViewDatabase = f46108a;
        }
        return webViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) {
        return m27088a(context);
    }

    public void clearFormData() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebViewDatabase.getInstance(this.f46109b).clearFormData();
        } else {
            a.m26722c().m26684g(this.f46109b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebViewDatabase.getInstance(this.f46109b).clearHttpAuthUsernamePassword();
        } else {
            a.m26722c().m26690e(this.f46109b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebViewDatabase.getInstance(this.f46109b).clearUsernamePassword();
        } else {
            a.m26722c().m26697c(this.f46109b);
        }
    }

    public boolean hasFormData() {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.WebViewDatabase.getInstance(this.f46109b).hasFormData() : a.m26722c().m26687f(this.f46109b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.WebViewDatabase.getInstance(this.f46109b).hasHttpAuthUsernamePassword() : a.m26722c().m26693d(this.f46109b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.WebViewDatabase.getInstance(this.f46109b).hasUsernamePassword() : a.m26722c().m26703b(this.f46109b);
    }
}
