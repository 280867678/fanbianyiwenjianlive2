package com.tencent.smtt.sdk;

import java.util.Set;

/* loaded from: classes5.dex */
public class GeolocationPermissions {

    /* renamed from: a */
    private static GeolocationPermissions f45804a;

    /* renamed from: a */
    private static synchronized GeolocationPermissions m27257a() {
        GeolocationPermissions geolocationPermissions;
        synchronized (GeolocationPermissions.class) {
            if (f45804a == null) {
                f45804a = new GeolocationPermissions();
            }
            geolocationPermissions = f45804a;
        }
        return geolocationPermissions;
    }

    public static GeolocationPermissions getInstance() {
        return m27257a();
    }

    public void allow(String str) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.GeolocationPermissions.getInstance().allow(str);
        } else {
            a.m26722c().m26683g(str);
        }
    }

    public void clear(String str) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.GeolocationPermissions.getInstance().clear(str);
        } else {
            a.m26722c().m26686f(str);
        }
    }

    public void clearAll() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.GeolocationPermissions.getInstance().clearAll();
        } else {
            a.m26722c().m26666o();
        }
    }

    public void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.GeolocationPermissions.getInstance().getAllowed(str, valueCallback);
        } else {
            a.m26722c().m26695c(str, valueCallback);
        }
    }

    public void getOrigins(ValueCallback<Set<String>> valueCallback) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.GeolocationPermissions.getInstance().getOrigins(valueCallback);
        } else {
            a.m26722c().m26702b(valueCallback);
        }
    }
}
