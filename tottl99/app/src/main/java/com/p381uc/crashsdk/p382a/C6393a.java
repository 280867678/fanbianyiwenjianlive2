package com.p381uc.crashsdk.p382a;

import android.util.Log;
import com.p381uc.crashsdk.C6402b;
import com.p381uc.crashsdk.C6411g;
import com.p381uc.crashsdk.JNIBridge;

/* renamed from: com.uc.crashsdk.a.a */
/* loaded from: classes.dex */
public final class C6393a {
    /* renamed from: a */
    public static void m27562a(String str) {
        if (C6411g.m27964M()) {
            Log.d("crashsdk", str);
        }
    }

    /* renamed from: a */
    public static void m27563a(String str, String str2) {
        if (C6411g.m27964M()) {
            Log.i(str, str2);
        }
    }

    /* renamed from: a */
    public static void m27564a(String str, String str2, Throwable th) {
        if (C6411g.m27964M()) {
            if (th == null) {
                Log.e(str, str2);
            } else {
                Log.e(str, str2, th);
            }
        }
    }

    /* renamed from: b */
    public static void m27565b(String str) {
        if (C6411g.m27964M()) {
            Log.w("crashsdk", str);
        }
    }

    /* renamed from: b */
    public static void m27566b(String str, String str2) {
        if (C6402b.f23720d) {
            JNIBridge.nativeLog(4, str, str2);
        } else {
            Log.i(str, str2);
        }
    }

    /* renamed from: c */
    public static void m27567c(String str, String str2) {
        if (C6402b.f23720d) {
            JNIBridge.nativeLog(5, str, str2);
        } else {
            Log.w(str, str2);
        }
    }

    /* renamed from: d */
    public static void m27568d(String str, String str2) {
        if (C6402b.f23720d) {
            JNIBridge.nativeLog(6, str, str2);
        } else {
            Log.e(str, str2);
        }
    }
}
