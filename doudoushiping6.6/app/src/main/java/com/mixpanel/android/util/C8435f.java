package com.mixpanel.android.util;

import android.util.Log;

/* renamed from: com.mixpanel.android.util.f */
/* loaded from: classes3.dex */
public class C8435f {

    /* renamed from: a */
    public static final int f27251a = 2;

    /* renamed from: b */
    public static final int f27252b = 3;

    /* renamed from: c */
    public static final int f27253c = 4;

    /* renamed from: d */
    public static final int f27254d = 5;

    /* renamed from: e */
    public static final int f27255e = 6;

    /* renamed from: f */
    public static final int f27256f = Integer.MAX_VALUE;

    /* renamed from: g */
    private static int f27257g = 5;

    /* renamed from: a */
    public static void m42395a(int i) {
        f27257g = i;
    }

    /* renamed from: a */
    public static void m42394a(String str, String str2) {
        if (m42392b(2)) {
            Log.v(str, str2);
        }
    }

    /* renamed from: a */
    public static void m42393a(String str, String str2, Throwable th) {
        if (m42392b(2)) {
            Log.v(str, str2, th);
        }
    }

    /* renamed from: b */
    public static void m42391b(String str, String str2) {
        if (m42392b(3)) {
            Log.d(str, str2);
        }
    }

    /* renamed from: b */
    public static void m42390b(String str, String str2, Throwable th) {
        if (m42392b(3)) {
            Log.d(str, str2, th);
        }
    }

    /* renamed from: c */
    public static void m42389c(String str, String str2) {
        if (m42392b(4)) {
            Log.i(str, str2);
        }
    }

    /* renamed from: c */
    public static void m42388c(String str, String str2, Throwable th) {
        if (m42392b(4)) {
            Log.i(str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m42387d(String str, String str2) {
        if (m42392b(5)) {
            Log.w(str, str2);
        }
    }

    /* renamed from: d */
    public static void m42386d(String str, String str2, Throwable th) {
        if (m42392b(5)) {
            Log.w(str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m42385e(String str, String str2) {
        if (m42392b(6)) {
            Log.e(str, str2);
        }
    }

    /* renamed from: e */
    public static void m42384e(String str, String str2, Throwable th) {
        if (m42392b(6)) {
            Log.e(str, str2, th);
        }
    }

    /* renamed from: f */
    public static void m42383f(String str, String str2) {
        if (m42392b(6)) {
            Log.wtf(str, str2);
        }
    }

    /* renamed from: f */
    public static void m42382f(String str, String str2, Throwable th) {
        if (m42392b(6)) {
            Log.wtf(str, str2, th);
        }
    }

    /* renamed from: b */
    private static boolean m42392b(int i) {
        return f27257g <= i;
    }
}
