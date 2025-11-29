package com.tencent.smtt.sdk;

import android.content.Context;

public class WebViewDatabase {
    private static WebViewDatabase a;
    private Context b;

    protected WebViewDatabase(Context context) {
        this.b = context;
    }

    private static synchronized WebViewDatabase a(Context context) {
        WebViewDatabase webViewDatabase;
        synchronized (WebViewDatabase.class) {
            if (a == null) {
                a = new WebViewDatabase(context);
            }
            webViewDatabase = a;
        }
        return webViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) {
        return a(context);
    }

    public void clearFormData() {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.WebViewDatabase.getInstance(this.b).clearFormData();
        } else {
            a.c().g(this.b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.WebViewDatabase.getInstance(this.b).clearHttpAuthUsernamePassword();
        } else {
            a.c().e(this.b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.WebViewDatabase.getInstance(this.b).clearUsernamePassword();
        } else {
            a.c().c(this.b);
        }
    }

    public boolean hasFormData() {
        w a = w.a();
        return (a == null || !a.b()) ? android.webkit.WebViewDatabase.getInstance(this.b).hasFormData() : a.c().f(this.b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        w a = w.a();
        return (a == null || !a.b()) ? android.webkit.WebViewDatabase.getInstance(this.b).hasHttpAuthUsernamePassword() : a.c().d(this.b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        w a = w.a();
        return (a == null || !a.b()) ? android.webkit.WebViewDatabase.getInstance(this.b).hasUsernamePassword() : a.c().b(this.b);
    }
}
