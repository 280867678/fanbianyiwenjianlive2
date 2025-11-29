package com.tencent.smtt.sdk;

import android.content.Context;

public class WebViewDatabase {

    /* renamed from: a */
    private static WebViewDatabase f2401a;

    /* renamed from: b */
    private Context f2402b;

    protected WebViewDatabase(Context context) {
        this.f2402b = context;
    }

    /* renamed from: a */
    private static synchronized WebViewDatabase m2477a(Context context) {
        WebViewDatabase webViewDatabase;
        synchronized (WebViewDatabase.class) {
            if (f2401a == null) {
                f2401a = new WebViewDatabase(context);
            }
            webViewDatabase = f2401a;
        }
        return webViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) {
        return m2477a(context);
    }

    public void clearFormData() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebViewDatabase.getInstance(this.f2402b).clearFormData();
        } else {
            a.mo52501c().mo52539g(this.f2402b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebViewDatabase.getInstance(this.f2402b).clearHttpAuthUsernamePassword();
        } else {
            a.mo52501c().mo52533e(this.f2402b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebViewDatabase.getInstance(this.f2402b).clearUsernamePassword();
        } else {
            a.mo52501c().mo52526c(this.f2402b);
        }
    }

    public boolean hasFormData() {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.WebViewDatabase.getInstance(this.f2402b).hasFormData() : a.mo52501c().mo52537f(this.f2402b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.WebViewDatabase.getInstance(this.f2402b).hasHttpAuthUsernamePassword() : a.mo52501c().mo52531d(this.f2402b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.WebViewDatabase.getInstance(this.f2402b).hasUsernamePassword() : a.mo52501c().mo52524b(this.f2402b);
    }
}
