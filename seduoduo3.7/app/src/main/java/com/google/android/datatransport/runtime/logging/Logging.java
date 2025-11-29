package com.google.android.datatransport.runtime.logging;

import android.util.Log;

/* loaded from: classes.dex */
public final class Logging {
    /* renamed from: a */
    public static String m30999a(String str) {
        return "TransportRuntime." + str;
    }

    /* renamed from: b */
    public static void m30994b(String str, String str2, Object obj) {
        Log.w(m30999a(str), String.format(str2, obj));
    }

    /* renamed from: a */
    public static void m30997a(String str, String str2, Object obj) {
        Log.d(m30999a(str), String.format(str2, obj));
    }

    /* renamed from: a */
    public static void m30995a(String str, String str2, Object... objArr) {
        Log.d(m30999a(str), String.format(str2, objArr));
    }

    /* renamed from: a */
    public static void m30998a(String str, String str2) {
        Log.i(m30999a(str), str2);
    }

    /* renamed from: a */
    public static void m30996a(String str, String str2, Throwable th) {
        Log.e(m30999a(str), str2, th);
    }
}
