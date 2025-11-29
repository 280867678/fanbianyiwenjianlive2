package com.tencent.smtt.sdk;

import java.util.Set;

/* loaded from: classes9.dex */
public class GeolocationPermissions {

    /* renamed from: a */
    private static GeolocationPermissions f3347a;

    /* renamed from: a */
    private static synchronized GeolocationPermissions m1056a() {
        GeolocationPermissions geolocationPermissions;
        synchronized (GeolocationPermissions.class) {
            if (f3347a == null) {
                f3347a = new GeolocationPermissions();
            }
            geolocationPermissions = f3347a;
        }
        return geolocationPermissions;
    }

    public static GeolocationPermissions getInstance() {
        return m1056a();
    }

    public void allow(String str) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.GeolocationPermissions.getInstance().allow(str);
        } else {
            a.m521c().m482g(str);
        }
    }

    public void clear(String str) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.GeolocationPermissions.getInstance().clear(str);
        } else {
            a.m521c().m485f(str);
        }
    }

    public void clearAll() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.GeolocationPermissions.getInstance().clearAll();
        } else {
            a.m521c().m465o();
        }
    }

    public void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.GeolocationPermissions.getInstance().getAllowed(str, valueCallback);
        } else {
            a.m521c().m494c(str, valueCallback);
        }
    }

    public void getOrigins(ValueCallback<Set<String>> valueCallback) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.GeolocationPermissions.getInstance().getOrigins(valueCallback);
        } else {
            a.m521c().m501b(valueCallback);
        }
    }
}
