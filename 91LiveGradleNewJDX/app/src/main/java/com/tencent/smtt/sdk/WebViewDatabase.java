package com.tencent.smtt.sdk;

import android.content.Context;

/* loaded from: classes3.dex */
public class WebViewDatabase {

    /* renamed from: a  reason: collision with root package name */
    private static WebViewDatabase f813a;

    /* renamed from: b  reason: collision with root package name */
    private Context f814b;

    protected WebViewDatabase(Context context) {
        this.f814b = context;
    }

    private static synchronized WebViewDatabase a(Context context) {
        WebViewDatabase webViewDatabase;
        synchronized (WebViewDatabase.class) {
            if (f813a == null) {
                f813a = new WebViewDatabase(context);
            }
            webViewDatabase = f813a;
        }
        return webViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) {
        return a(context);
    }

    public void clearFormData() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f814b).clearFormData();
        } else {
            a2.c().g(this.f814b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f814b).clearHttpAuthUsernamePassword();
        } else {
            a2.c().e(this.f814b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            android.webkit.WebViewDatabase.getInstance(this.f814b).clearUsernamePassword();
        } else {
            a2.c().c(this.f814b);
        }
    }

    public boolean hasFormData() {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? android.webkit.WebViewDatabase.getInstance(this.f814b).hasFormData() : a2.c().f(this.f814b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? android.webkit.WebViewDatabase.getInstance(this.f814b).hasHttpAuthUsernamePassword() : a2.c().d(this.f814b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? android.webkit.WebViewDatabase.getInstance(this.f814b).hasUsernamePassword() : a2.c().b(this.f814b);
    }
}
