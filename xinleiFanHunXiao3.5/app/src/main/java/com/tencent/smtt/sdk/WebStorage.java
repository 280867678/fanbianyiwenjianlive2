package com.tencent.smtt.sdk;

import java.util.Map;

/* loaded from: classes9.dex */
public class WebStorage {

    /* renamed from: a */
    private static WebStorage f3608a;

    @Deprecated
    /* loaded from: classes9.dex */
    public interface QuotaUpdater {
        void updateQuota(long j);
    }

    /* renamed from: a */
    private static synchronized WebStorage m917a() {
        WebStorage webStorage;
        synchronized (WebStorage.class) {
            if (f3608a == null) {
                f3608a = new WebStorage();
            }
            webStorage = f3608a;
        }
        return webStorage;
    }

    public static WebStorage getInstance() {
        return m917a();
    }

    public void deleteAllData() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebStorage.getInstance().deleteAllData();
        } else {
            a.m521c().m467n();
        }
    }

    public void deleteOrigin(String str) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebStorage.getInstance().deleteOrigin(str);
        } else {
            a.m521c().m488e(str);
        }
    }

    public void getOrigins(ValueCallback<Map> valueCallback) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebStorage.getInstance().getOrigins(valueCallback);
        } else {
            a.m521c().m513a(valueCallback);
        }
    }

    public void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebStorage.getInstance().getQuotaForOrigin(str, valueCallback);
        } else {
            a.m521c().m499b(str, valueCallback);
        }
    }

    public void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebStorage.getInstance().getUsageForOrigin(str, valueCallback);
        } else {
            a.m521c().m510a(str, valueCallback);
        }
    }

    @Deprecated
    public void setQuotaForOrigin(String str, long j) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebStorage.getInstance().setQuotaForOrigin(str, j);
        } else {
            a.m521c().m511a(str, j);
        }
    }
}
