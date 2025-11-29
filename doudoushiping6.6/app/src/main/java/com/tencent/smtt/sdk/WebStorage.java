package com.tencent.smtt.sdk;

import java.util.Map;

/* loaded from: classes5.dex */
public class WebStorage {

    /* renamed from: a */
    private static WebStorage f46065a;

    @Deprecated
    /* loaded from: classes5.dex */
    public interface QuotaUpdater {
        void updateQuota(long j);
    }

    /* renamed from: a */
    private static synchronized WebStorage m27118a() {
        WebStorage webStorage;
        synchronized (WebStorage.class) {
            if (f46065a == null) {
                f46065a = new WebStorage();
            }
            webStorage = f46065a;
        }
        return webStorage;
    }

    public static WebStorage getInstance() {
        return m27118a();
    }

    public void deleteAllData() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebStorage.getInstance().deleteAllData();
        } else {
            a.m26722c().m26668n();
        }
    }

    public void deleteOrigin(String str) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebStorage.getInstance().deleteOrigin(str);
        } else {
            a.m26722c().m26689e(str);
        }
    }

    public void getOrigins(ValueCallback<Map> valueCallback) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebStorage.getInstance().getOrigins(valueCallback);
        } else {
            a.m26722c().m26714a(valueCallback);
        }
    }

    public void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebStorage.getInstance().getQuotaForOrigin(str, valueCallback);
        } else {
            a.m26722c().m26700b(str, valueCallback);
        }
    }

    public void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebStorage.getInstance().getUsageForOrigin(str, valueCallback);
        } else {
            a.m26722c().m26711a(str, valueCallback);
        }
    }

    @Deprecated
    public void setQuotaForOrigin(String str, long j) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebStorage.getInstance().setQuotaForOrigin(str, j);
        } else {
            a.m26722c().m26712a(str, j);
        }
    }
}
