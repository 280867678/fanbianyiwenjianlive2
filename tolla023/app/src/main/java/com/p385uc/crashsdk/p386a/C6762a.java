package com.p385uc.crashsdk.p386a;

import android.util.Log;
import com.p385uc.crashsdk.C6771b;
import com.p385uc.crashsdk.C6780g;
import com.p385uc.crashsdk.JNIBridge;

/* renamed from: com.uc.crashsdk.a.a */
/* loaded from: classes.dex */
public final class C6762a {
    /* renamed from: a */
    public static void m4671a(String str) {
        if (C6780g.m4269M()) {
            Log.d("crashsdk", str);
        }
    }

    /* renamed from: a */
    public static void m4670a(String str, String str2) {
        if (C6780g.m4269M()) {
            Log.i(str, str2);
        }
    }

    /* renamed from: a */
    public static void m4669a(String str, String str2, Throwable th) {
        if (C6780g.m4269M()) {
            if (th == null) {
                Log.e(str, str2);
            } else {
                Log.e(str, str2, th);
            }
        }
    }

    /* renamed from: b */
    public static void m4668b(String str) {
        if (C6780g.m4269M()) {
            Log.w("crashsdk", str);
        }
    }

    /* renamed from: b */
    public static void m4667b(String str, String str2) {
        if (C6771b.f26635d) {
            JNIBridge.nativeLog(4, str, str2);
        } else {
            Log.i(str, str2);
        }
    }

    /* renamed from: c */
    public static void m4666c(String str, String str2) {
        if (C6771b.f26635d) {
            JNIBridge.nativeLog(5, str, str2);
        } else {
            Log.w(str, str2);
        }
    }

    /* renamed from: d */
    public static void m4665d(String str, String str2) {
        if (C6771b.f26635d) {
            JNIBridge.nativeLog(6, str, str2);
        } else {
            Log.e(str, str2);
        }
    }
}
