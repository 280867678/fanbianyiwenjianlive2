package com.tencent.smtt.sdk;

import java.util.Set;

/* loaded from: classes2.dex */
public class GeolocationPermissions {

    /* renamed from: a */
    public static GeolocationPermissions f33167a;

    /* renamed from: a */
    public static synchronized GeolocationPermissions m8216a() {
        GeolocationPermissions geolocationPermissions;
        synchronized (GeolocationPermissions.class) {
            if (f33167a == null) {
                f33167a = new GeolocationPermissions();
            }
            geolocationPermissions = f33167a;
        }
        return geolocationPermissions;
    }

    public static GeolocationPermissions getInstance() {
        return m8216a();
    }

    public void allow(String str) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.GeolocationPermissions.getInstance().allow(str);
        } else {
            a.m7798c().m7700g(str);
        }
    }

    public void clear(String str) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.GeolocationPermissions.getInstance().clear(str);
        } else {
            a.m7798c().m7703f(str);
        }
    }

    public void clearAll() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.GeolocationPermissions.getInstance().clearAll();
        } else {
            a.m7798c().m7683o();
        }
    }

    public void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.GeolocationPermissions.getInstance().getAllowed(str, valueCallback);
        } else {
            a.m7798c().m7712c(str, valueCallback);
        }
    }

    public void getOrigins(ValueCallback<Set<String>> valueCallback) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.GeolocationPermissions.getInstance().getOrigins(valueCallback);
        } else {
            a.m7798c().m7719b(valueCallback);
        }
    }
}
