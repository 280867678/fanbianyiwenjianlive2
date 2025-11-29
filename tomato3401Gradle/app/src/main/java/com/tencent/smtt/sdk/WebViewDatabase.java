package com.tencent.smtt.sdk;

import android.content.Context;

/* loaded from: classes3.dex */
public class WebViewDatabase {

    /* renamed from: a  reason: collision with root package name */
    private static WebViewDatabase f1778a;

    /* renamed from: b  reason: collision with root package name */
    private Context f1779b;

    protected WebViewDatabase(Context context) {
        this.f1779b = context;
    }

    private static synchronized WebViewDatabase a(Context context) {
        WebViewDatabase webViewDatabase;
        synchronized (WebViewDatabase.class) {
            if (f1778a == null) {
                f1778a = new WebViewDatabase(context);
            }
            webViewDatabase = f1778a;
        }
        return webViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) {
        return a(context);
    }

    public void clearFormData() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f1779b).clearFormData();
        } else {
            a2.c().g(this.f1779b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f1779b).clearHttpAuthUsernamePassword();
        } else {
            a2.c().e(this.f1779b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f1779b).clearUsernamePassword();
        } else {
            a2.c().c(this.f1779b);
        }
    }

    public boolean hasFormData() {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? android.webkit.WebViewDatabase.getInstance(this.f1779b).hasFormData() : a2.c().f(this.f1779b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? android.webkit.WebViewDatabase.getInstance(this.f1779b).hasHttpAuthUsernamePassword() : a2.c().d(this.f1779b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? android.webkit.WebViewDatabase.getInstance(this.f1779b).hasUsernamePassword() : a2.c().b(this.f1779b);
    }
}
