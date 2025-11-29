package com.tencent.smtt.sdk;

import android.content.Context;

/* loaded from: classes2.dex */
public class WebViewDatabase {

    /* renamed from: a */
    public static WebViewDatabase f33471a;

    /* renamed from: b */
    public Context f33472b;

    public WebViewDatabase(Context context) {
        this.f33472b = context;
    }

    /* renamed from: a */
    public static synchronized WebViewDatabase m8048a(Context context) {
        WebViewDatabase webViewDatabase;
        synchronized (WebViewDatabase.class) {
            if (f33471a == null) {
                f33471a = new WebViewDatabase(context);
            }
            webViewDatabase = f33471a;
        }
        return webViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) {
        return m8048a(context);
    }

    public void clearFormData() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebViewDatabase.getInstance(this.f33472b).clearFormData();
        } else {
            a.m7798c().m7701g(this.f33472b);
        }
    }

    public void clearHttpAuthUsernamePassword() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebViewDatabase.getInstance(this.f33472b).clearHttpAuthUsernamePassword();
        } else {
            a.m7798c().m7707e(this.f33472b);
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebViewDatabase.getInstance(this.f33472b).clearUsernamePassword();
        } else {
            a.m7798c().m7714c(this.f33472b);
        }
    }

    public boolean hasFormData() {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.WebViewDatabase.getInstance(this.f33472b).hasFormData() : a.m7798c().m7704f(this.f33472b);
    }

    public boolean hasHttpAuthUsernamePassword() {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.WebViewDatabase.getInstance(this.f33472b).hasHttpAuthUsernamePassword() : a.m7798c().m7710d(this.f33472b);
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.WebViewDatabase.getInstance(this.f33472b).hasUsernamePassword() : a.m7798c().m7720b(this.f33472b);
    }
}
