package com.kwad.sdk.utils;

import java.io.IOException;

/* loaded from: classes6.dex */
public final class au {

    /* renamed from: a  reason: collision with root package name */
    private static Class<?> f3729a;

    private static Object a(String str, Object... objArr) {
        try {
            if (f3729a == null) {
                f3729a = Class.forName("android.os.SystemProperties");
            }
            return q.b(f3729a, str, objArr);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.a(th);
            return null;
        }
    }

    public static String a(String str) {
        Object a2 = a("get", str);
        return a2 instanceof String ? (String) a2 : b(str);
    }

    private static String b(String str) {
        try {
            Runtime runtime = Runtime.getRuntime();
            return com.kwad.sdk.crash.utils.g.a(runtime.exec("getprop " + str).getInputStream());
        } catch (IOException e) {
            com.kwad.sdk.core.d.b.a(e);
            return null;
        }
    }
}
