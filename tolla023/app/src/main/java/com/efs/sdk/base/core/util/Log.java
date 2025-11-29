package com.efs.sdk.base.core.util;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* loaded from: classes.dex */
public class Log {
    /* renamed from: d */
    public static void m13491d(String str) {
        m13489d("efs.base", str, null);
    }

    /* renamed from: d */
    public static void m13490d(String str, String str2) {
        m13489d(str, str2, null);
    }

    /* renamed from: d */
    public static void m13489d(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.d(str, str2);
            } else {
                android.util.Log.d(str, str2, th);
            }
        }
    }

    /* renamed from: d */
    public static void m13488d(String str, Throwable th) {
        m13489d("efs.base", str, th);
    }

    /* renamed from: e */
    public static void m13487e(String str) {
        m13485e("efs.base", str, null);
    }

    /* renamed from: e */
    public static void m13486e(String str, String str2) {
        m13485e(str, str2, null);
    }

    /* renamed from: e */
    public static void m13485e(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.e(str, str2);
            } else {
                android.util.Log.e(str, str2, th);
            }
        }
    }

    /* renamed from: e */
    public static void m13484e(String str, Throwable th) {
        m13485e("efs.base", str, th);
    }

    /* renamed from: i */
    public static void m13483i(String str) {
        m13481i("efs.base", str, null);
    }

    /* renamed from: i */
    public static void m13482i(String str, String str2) {
        m13481i(str, str2, null);
    }

    /* renamed from: i */
    public static void m13481i(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.i(str, str2);
            } else {
                android.util.Log.i(str, str2, th);
            }
        }
    }

    /* renamed from: i */
    public static void m13480i(String str, Throwable th) {
        m13481i("efs.base", str, th);
    }

    /* renamed from: v */
    public static void m13479v(String str) {
        m13477v("efs.base", str, null);
    }

    /* renamed from: v */
    public static void m13478v(String str, String str2) {
        m13477v(str, str2, null);
    }

    /* renamed from: v */
    public static void m13477v(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.v(str, str2);
            } else {
                android.util.Log.v(str, str2, th);
            }
        }
    }

    /* renamed from: v */
    public static void m13476v(String str, Throwable th) {
        m13477v("efs.base", str, th);
    }

    /* renamed from: w */
    public static void m13475w(String str) {
        m13473w("efs.base", str, null);
    }

    /* renamed from: w */
    public static void m13474w(String str, String str2) {
        m13473w(str, str2, null);
    }

    /* renamed from: w */
    public static void m13473w(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.w(str, str2);
            } else {
                android.util.Log.w(str, str2, th);
            }
        }
    }

    /* renamed from: w */
    public static void m13472w(String str, Throwable th) {
        m13473w("efs.base", str, th);
    }
}
