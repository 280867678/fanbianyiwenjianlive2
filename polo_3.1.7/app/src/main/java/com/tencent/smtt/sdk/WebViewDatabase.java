package com.tencent.smtt.sdk;

import android.content.Context;

/* loaded from: classes2.dex */
public class WebViewDatabase {

    /* renamed from: a  reason: collision with root package name */
    public static WebViewDatabase f6979a;

    /* renamed from: b  reason: collision with root package name */
    public Context f6980b;

    public WebViewDatabase(Context context) {
        this.f6980b = context;
    }

    public static synchronized WebViewDatabase a(Context context) {
        WebViewDatabase webViewDatabase;
        synchronized (WebViewDatabase.class) {
            if (f6979a == null) {
                f6979a = new WebViewDatabase(context);
            }
            webViewDatabase = f6979a;
        }
        return webViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) {
        return a(context);
    }

    public void clearFormData() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f6980b).clearFormData();
        } else {
            a2.c().g(this.f6980b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f6980b).clearHttpAuthUsernamePassword();
        } else {
            a2.c().e(this.f6980b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f6980b).clearUsernamePassword();
        } else {
            a2.c().c(this.f6980b);
        }
    }

    public boolean hasFormData() {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? android.webkit.WebViewDatabase.getInstance(this.f6980b).hasFormData() : a2.c().f(this.f6980b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? android.webkit.WebViewDatabase.getInstance(this.f6980b).hasHttpAuthUsernamePassword() : a2.c().d(this.f6980b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? android.webkit.WebViewDatabase.getInstance(this.f6980b).hasUsernamePassword() : a2.c().b(this.f6980b);
    }
}
