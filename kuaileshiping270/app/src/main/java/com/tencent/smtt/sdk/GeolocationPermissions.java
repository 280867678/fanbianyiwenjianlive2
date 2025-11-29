package com.tencent.smtt.sdk;

import java.util.Set;

/* loaded from: classes4.dex */
public class GeolocationPermissions {

    /* renamed from: a */
    public static GeolocationPermissions f1302a;

    /* renamed from: a */
    public static synchronized GeolocationPermissions m910a() {
        GeolocationPermissions geolocationPermissions;
        synchronized (GeolocationPermissions.class) {
            if (f1302a == null) {
                f1302a = new GeolocationPermissions();
            }
            geolocationPermissions = f1302a;
        }
        return geolocationPermissions;
    }

    public static GeolocationPermissions getInstance() {
        return m910a();
    }

    public void allow(String str) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.GeolocationPermissions.getInstance().allow(str);
        } else {
            a.m349c().m310g(str);
        }
    }

    public void clear(String str) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.GeolocationPermissions.getInstance().clear(str);
        } else {
            a.m349c().m313f(str);
        }
    }

    public void clearAll() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.GeolocationPermissions.getInstance().clearAll();
        } else {
            a.m349c().m293o();
        }
    }

    public void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.GeolocationPermissions.getInstance().getAllowed(str, valueCallback);
        } else {
            a.m349c().m322c(str, valueCallback);
        }
    }

    public void getOrigins(ValueCallback<Set<String>> valueCallback) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.GeolocationPermissions.getInstance().getOrigins(valueCallback);
        } else {
            a.m349c().m329b(valueCallback);
        }
    }
}
