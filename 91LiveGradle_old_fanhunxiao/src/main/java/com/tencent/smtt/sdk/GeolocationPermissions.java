package com.tencent.smtt.sdk;

import java.util.Set;

public class GeolocationPermissions {

    /* renamed from: a */
    private static GeolocationPermissions f2097a;

    /* renamed from: a */
    private static synchronized GeolocationPermissions m2304a() {
        GeolocationPermissions geolocationPermissions;
        synchronized (GeolocationPermissions.class) {
            if (f2097a == null) {
                f2097a = new GeolocationPermissions();
            }
            geolocationPermissions = f2097a;
        }
        return geolocationPermissions;
    }

    public static GeolocationPermissions getInstance() {
        return m2304a();
    }

    public void allow(String str) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.GeolocationPermissions.getInstance().allow(str);
        } else {
            a.mo52501c().mo52540g(str);
        }
    }

    public void clear(String str) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.GeolocationPermissions.getInstance().clear(str);
        } else {
            a.mo52501c().mo52536f(str);
        }
    }

    public void clearAll() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.GeolocationPermissions.getInstance().clearAll();
        } else {
            a.mo52501c().mo52557o();
        }
    }

    public void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.GeolocationPermissions.getInstance().getAllowed(str, valueCallback);
        } else {
            a.mo52501c().mo52528c(str, valueCallback);
        }
    }

    public void getOrigins(ValueCallback<Set<String>> valueCallback) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.GeolocationPermissions.getInstance().getOrigins(valueCallback);
        } else {
            a.mo52501c().mo52521b(valueCallback);
        }
    }
}
