package com.tencent.smtt.sdk;

import java.util.Map;

/* loaded from: classes2.dex */
public class WebStorage {

    /* renamed from: a */
    public static WebStorage f11013a;

    @Deprecated
    /* loaded from: classes2.dex */
    public interface QuotaUpdater {
        void updateQuota(long j);
    }

    /* renamed from: a */
    public static synchronized WebStorage m11857a() {
        WebStorage webStorage;
        synchronized (WebStorage.class) {
            if (f11013a == null) {
                f11013a = new WebStorage();
            }
            webStorage = f11013a;
        }
        return webStorage;
    }

    public static WebStorage getInstance() {
        return m11857a();
    }

    public void deleteAllData() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebStorage.getInstance().deleteAllData();
        } else {
            a.m11461c().m11407n();
        }
    }

    public void deleteOrigin(String str) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebStorage.getInstance().deleteOrigin(str);
        } else {
            a.m11461c().m11428e(str);
        }
    }

    public void getOrigins(ValueCallback<Map> valueCallback) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebStorage.getInstance().getOrigins(valueCallback);
        } else {
            a.m11461c().m11453a(valueCallback);
        }
    }

    public void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebStorage.getInstance().getQuotaForOrigin(str, valueCallback);
        } else {
            a.m11461c().m11439b(str, valueCallback);
        }
    }

    public void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebStorage.getInstance().getUsageForOrigin(str, valueCallback);
        } else {
            a.m11461c().m11450a(str, valueCallback);
        }
    }

    @Deprecated
    public void setQuotaForOrigin(String str, long j) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebStorage.getInstance().setQuotaForOrigin(str, j);
        } else {
            a.m11461c().m11451a(str, j);
        }
    }
}
