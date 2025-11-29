package com.tencent.smtt.sdk;

import android.content.Context;

/* loaded from: classes9.dex */
public class WebViewDatabase {

    /* renamed from: a */
    private static WebViewDatabase f3651a;

    /* renamed from: b */
    private Context f3652b;

    protected WebViewDatabase(Context context) {
        this.f3652b = context;
    }

    /* renamed from: a */
    private static synchronized WebViewDatabase m887a(Context context) {
        WebViewDatabase webViewDatabase;
        synchronized (WebViewDatabase.class) {
            if (f3651a == null) {
                f3651a = new WebViewDatabase(context);
            }
            webViewDatabase = f3651a;
        }
        return webViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) {
        return m887a(context);
    }

    public void clearFormData() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebViewDatabase.getInstance(this.f3652b).clearFormData();
        } else {
            a.m521c().m483g(this.f3652b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebViewDatabase.getInstance(this.f3652b).clearHttpAuthUsernamePassword();
        } else {
            a.m521c().m489e(this.f3652b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebViewDatabase.getInstance(this.f3652b).clearUsernamePassword();
        } else {
            a.m521c().m496c(this.f3652b);
        }
    }

    public boolean hasFormData() {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.WebViewDatabase.getInstance(this.f3652b).hasFormData() : a.m521c().m486f(this.f3652b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.WebViewDatabase.getInstance(this.f3652b).hasHttpAuthUsernamePassword() : a.m521c().m492d(this.f3652b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.WebViewDatabase.getInstance(this.f3652b).hasUsernamePassword() : a.m521c().m502b(this.f3652b);
    }
}
