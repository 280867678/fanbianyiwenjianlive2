package com.tencent.smtt.sdk;

import android.content.Context;

/* loaded from: classes2.dex */
public class WebViewDatabase {

    /* renamed from: a */
    public static WebViewDatabase f11056a;

    /* renamed from: b */
    public Context f11057b;

    public WebViewDatabase(Context context) {
        this.f11057b = context;
    }

    /* renamed from: a */
    public static synchronized WebViewDatabase m11827a(Context context) {
        WebViewDatabase webViewDatabase;
        synchronized (WebViewDatabase.class) {
            if (f11056a == null) {
                f11056a = new WebViewDatabase(context);
            }
            webViewDatabase = f11056a;
        }
        return webViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) {
        return m11827a(context);
    }

    public void clearFormData() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebViewDatabase.getInstance(this.f11057b).clearFormData();
        } else {
            a.m11461c().m11423g(this.f11057b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebViewDatabase.getInstance(this.f11057b).clearHttpAuthUsernamePassword();
        } else {
            a.m11461c().m11429e(this.f11057b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebViewDatabase.getInstance(this.f11057b).clearUsernamePassword();
        } else {
            a.m11461c().m11436c(this.f11057b);
        }
    }

    public boolean hasFormData() {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.WebViewDatabase.getInstance(this.f11057b).hasFormData() : a.m11461c().m11426f(this.f11057b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.WebViewDatabase.getInstance(this.f11057b).hasHttpAuthUsernamePassword() : a.m11461c().m11432d(this.f11057b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.WebViewDatabase.getInstance(this.f11057b).hasUsernamePassword() : a.m11461c().m11442b(this.f11057b);
    }
}
