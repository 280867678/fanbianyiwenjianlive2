package com.tencent.bugly.crashreport;

import android.util.Log;
import com.tencent.bugly.C3874b;
import com.tencent.bugly.proguard.C3972y;

/* compiled from: BUGLY */
/* loaded from: classes.dex */
public class BuglyLog {
    /* renamed from: v */
    public static void m6312v(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "null";
        }
        if (C3874b.f18001c) {
            Log.v(str, str2);
        }
        C3972y.m5860a("V", str, str2);
    }

    /* renamed from: d */
    public static void m6316d(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "null";
        }
        if (C3874b.f18001c) {
            Log.d(str, str2);
        }
        C3972y.m5860a("D", str, str2);
    }

    /* renamed from: i */
    public static void m6313i(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "null";
        }
        if (C3874b.f18001c) {
            Log.i(str, str2);
        }
        C3972y.m5860a("I", str, str2);
    }

    /* renamed from: w */
    public static void m6311w(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "null";
        }
        if (C3874b.f18001c) {
            Log.w(str, str2);
        }
        C3972y.m5860a("W", str, str2);
    }

    /* renamed from: e */
    public static void m6315e(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "null";
        }
        if (C3874b.f18001c) {
            Log.e(str, str2);
        }
        C3972y.m5860a("E", str, str2);
    }

    /* renamed from: e */
    public static void m6314e(String str, String str2, Throwable th) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "null";
        }
        if (C3874b.f18001c) {
            Log.e(str, str2, th);
        }
        C3972y.m5858a("E", str, th);
    }

    public static void setCache(int i) {
        C3972y.m5862a(i);
    }
}
