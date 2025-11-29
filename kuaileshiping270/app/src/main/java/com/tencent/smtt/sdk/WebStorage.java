package com.tencent.smtt.sdk;

import java.util.Map;

/* loaded from: classes4.dex */
public class WebStorage {

    /* renamed from: a */
    public static WebStorage f1578a;

    @Deprecated
    /* loaded from: classes4.dex */
    public interface QuotaUpdater {
        void updateQuota(long j);
    }

    /* renamed from: a */
    public static synchronized WebStorage m768a() {
        WebStorage webStorage;
        synchronized (WebStorage.class) {
            if (f1578a == null) {
                f1578a = new WebStorage();
            }
            webStorage = f1578a;
        }
        return webStorage;
    }

    public static WebStorage getInstance() {
        return m768a();
    }

    public void deleteAllData() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebStorage.getInstance().deleteAllData();
        } else {
            a.m349c().m295n();
        }
    }

    public void deleteOrigin(String str) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebStorage.getInstance().deleteOrigin(str);
        } else {
            a.m349c().m316e(str);
        }
    }

    public void getOrigins(ValueCallback<Map> valueCallback) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebStorage.getInstance().getOrigins(valueCallback);
        } else {
            a.m349c().m341a(valueCallback);
        }
    }

    public void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebStorage.getInstance().getQuotaForOrigin(str, valueCallback);
        } else {
            a.m349c().m327b(str, valueCallback);
        }
    }

    public void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebStorage.getInstance().getUsageForOrigin(str, valueCallback);
        } else {
            a.m349c().m338a(str, valueCallback);
        }
    }

    @Deprecated
    public void setQuotaForOrigin(String str, long j) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebStorage.getInstance().setQuotaForOrigin(str, j);
        } else {
            a.m349c().m339a(str, j);
        }
    }
}
