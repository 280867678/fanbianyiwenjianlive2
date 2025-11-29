package com.tencent.smtt.sdk;

import java.util.Set;

/* loaded from: classes2.dex */
public class GeolocationPermissions {

    /* renamed from: a */
    public static GeolocationPermissions f10752a;

    /* renamed from: a */
    public static synchronized GeolocationPermissions m11996a() {
        GeolocationPermissions geolocationPermissions;
        synchronized (GeolocationPermissions.class) {
            if (f10752a == null) {
                f10752a = new GeolocationPermissions();
            }
            geolocationPermissions = f10752a;
        }
        return geolocationPermissions;
    }

    public static GeolocationPermissions getInstance() {
        return m11996a();
    }

    public void allow(String str) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.GeolocationPermissions.getInstance().allow(str);
        } else {
            a.m11461c().m11422g(str);
        }
    }

    public void clear(String str) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.GeolocationPermissions.getInstance().clear(str);
        } else {
            a.m11461c().m11425f(str);
        }
    }

    public void clearAll() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.GeolocationPermissions.getInstance().clearAll();
        } else {
            a.m11461c().m11405o();
        }
    }

    public void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.GeolocationPermissions.getInstance().getAllowed(str, valueCallback);
        } else {
            a.m11461c().m11434c(str, valueCallback);
        }
    }

    public void getOrigins(ValueCallback<Set<String>> valueCallback) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.GeolocationPermissions.getInstance().getOrigins(valueCallback);
        } else {
            a.m11461c().m11441b(valueCallback);
        }
    }
}
