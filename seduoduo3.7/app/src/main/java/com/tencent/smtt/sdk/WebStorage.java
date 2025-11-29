package com.tencent.smtt.sdk;

import java.util.Map;

/* loaded from: classes2.dex */
public class WebStorage {

    /* renamed from: a */
    public static WebStorage f33428a;

    @Deprecated
    /* loaded from: classes2.dex */
    public interface QuotaUpdater {
        void updateQuota(long j);
    }

    /* renamed from: a */
    public static synchronized WebStorage m8078a() {
        WebStorage webStorage;
        synchronized (WebStorage.class) {
            if (f33428a == null) {
                f33428a = new WebStorage();
            }
            webStorage = f33428a;
        }
        return webStorage;
    }

    public static WebStorage getInstance() {
        return m8078a();
    }

    public void deleteAllData() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebStorage.getInstance().deleteAllData();
        } else {
            a.m7798c().m7685n();
        }
    }

    public void deleteOrigin(String str) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebStorage.getInstance().deleteOrigin(str);
        } else {
            a.m7798c().m7706e(str);
        }
    }

    public void getOrigins(ValueCallback<Map> valueCallback) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebStorage.getInstance().getOrigins(valueCallback);
        } else {
            a.m7798c().m7731a(valueCallback);
        }
    }

    public void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebStorage.getInstance().getQuotaForOrigin(str, valueCallback);
        } else {
            a.m7798c().m7717b(str, valueCallback);
        }
    }

    public void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebStorage.getInstance().getUsageForOrigin(str, valueCallback);
        } else {
            a.m7798c().m7728a(str, valueCallback);
        }
    }

    @Deprecated
    public void setQuotaForOrigin(String str, long j) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebStorage.getInstance().setQuotaForOrigin(str, j);
        } else {
            a.m7798c().m7729a(str, j);
        }
    }
}
