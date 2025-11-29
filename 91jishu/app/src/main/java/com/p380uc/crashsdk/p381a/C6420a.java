package com.p380uc.crashsdk.p381a;

import android.util.Log;
import com.p380uc.crashsdk.C6429b;
import com.p380uc.crashsdk.C6438g;
import com.p380uc.crashsdk.JNIBridge;

/* renamed from: com.uc.crashsdk.a.a */
/* loaded from: classes.dex */
public final class C6420a {
    /* renamed from: a */
    public static void m4542a(String str) {
        if (C6438g.m4140M()) {
            Log.d("crashsdk", str);
        }
    }

    /* renamed from: a */
    public static void m4541a(String str, String str2) {
        if (C6438g.m4140M()) {
            Log.i(str, str2);
        }
    }

    /* renamed from: a */
    public static void m4540a(String str, String str2, Throwable th) {
        if (C6438g.m4140M()) {
            if (th == null) {
                Log.e(str, str2);
            } else {
                Log.e(str, str2, th);
            }
        }
    }

    /* renamed from: b */
    public static void m4539b(String str) {
        if (C6438g.m4140M()) {
            Log.w("crashsdk", str);
        }
    }

    /* renamed from: b */
    public static void m4538b(String str, String str2) {
        if (C6429b.f25877d) {
            JNIBridge.nativeLog(4, str, str2);
        } else {
            Log.i(str, str2);
        }
    }

    /* renamed from: c */
    public static void m4537c(String str, String str2) {
        if (C6429b.f25877d) {
            JNIBridge.nativeLog(5, str, str2);
        } else {
            Log.w(str, str2);
        }
    }

    /* renamed from: d */
    public static void m4536d(String str, String str2) {
        if (C6429b.f25877d) {
            JNIBridge.nativeLog(6, str, str2);
        } else {
            Log.e(str, str2);
        }
    }
}
