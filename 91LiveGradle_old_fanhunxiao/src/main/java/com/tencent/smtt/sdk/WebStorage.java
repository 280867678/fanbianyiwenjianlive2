package com.tencent.smtt.sdk;

import java.util.Map;

public class WebStorage {

    /* renamed from: a */
    private static WebStorage f2358a;

    @Deprecated
    public interface QuotaUpdater {
        void updateQuota(long j);
    }

    /* renamed from: a */
    private static synchronized WebStorage m2447a() {
        WebStorage webStorage;
        synchronized (WebStorage.class) {
            if (f2358a == null) {
                f2358a = new WebStorage();
            }
            webStorage = f2358a;
        }
        return webStorage;
    }

    public static WebStorage getInstance() {
        return m2447a();
    }

    public void deleteAllData() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebStorage.getInstance().deleteAllData();
        } else {
            a.mo52501c().mo52555n();
        }
    }

    public void deleteOrigin(String str) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebStorage.getInstance().deleteOrigin(str);
        } else {
            a.mo52501c().mo52534e(str);
        }
    }

    public void getOrigins(ValueCallback<Map> valueCallback) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebStorage.getInstance().getOrigins(valueCallback);
        } else {
            a.mo52501c().mo52509a(valueCallback);
        }
    }

    public void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebStorage.getInstance().getQuotaForOrigin(str, valueCallback);
        } else {
            a.mo52501c().mo52523b(str, valueCallback);
        }
    }

    public void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebStorage.getInstance().getUsageForOrigin(str, valueCallback);
        } else {
            a.mo52501c().mo52511a(str, valueCallback);
        }
    }

    @Deprecated
    public void setQuotaForOrigin(String str, long j) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebStorage.getInstance().setQuotaForOrigin(str, j);
        } else {
            a.mo52501c().mo52510a(str, j);
        }
    }
}
