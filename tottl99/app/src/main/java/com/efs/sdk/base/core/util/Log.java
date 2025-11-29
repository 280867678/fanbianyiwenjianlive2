package com.efs.sdk.base.core.util;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* loaded from: classes.dex */
public class Log {
    /* renamed from: d */
    public static void m17855d(String str) {
        m17857d("efs.base", str, null);
    }

    /* renamed from: d */
    public static void m17856d(String str, String str2) {
        m17857d(str, str2, null);
    }

    /* renamed from: d */
    public static void m17857d(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.d(str, str2);
            } else {
                android.util.Log.d(str, str2, th);
            }
        }
    }

    /* renamed from: d */
    public static void m17858d(String str, Throwable th) {
        m17857d("efs.base", str, th);
    }

    /* renamed from: e */
    public static void m17859e(String str) {
        m17861e("efs.base", str, null);
    }

    /* renamed from: e */
    public static void m17860e(String str, String str2) {
        m17861e(str, str2, null);
    }

    /* renamed from: e */
    public static void m17861e(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.e(str, str2);
            } else {
                android.util.Log.e(str, str2, th);
            }
        }
    }

    /* renamed from: e */
    public static void m17862e(String str, Throwable th) {
        m17861e("efs.base", str, th);
    }

    /* renamed from: i */
    public static void m17863i(String str) {
        m17865i("efs.base", str, null);
    }

    /* renamed from: i */
    public static void m17864i(String str, String str2) {
        m17865i(str, str2, null);
    }

    /* renamed from: i */
    public static void m17865i(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.i(str, str2);
            } else {
                android.util.Log.i(str, str2, th);
            }
        }
    }

    /* renamed from: i */
    public static void m17866i(String str, Throwable th) {
        m17865i("efs.base", str, th);
    }

    /* renamed from: v */
    public static void m17867v(String str) {
        m17869v("efs.base", str, null);
    }

    /* renamed from: v */
    public static void m17868v(String str, String str2) {
        m17869v(str, str2, null);
    }

    /* renamed from: v */
    public static void m17869v(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.v(str, str2);
            } else {
                android.util.Log.v(str, str2, th);
            }
        }
    }

    /* renamed from: v */
    public static void m17870v(String str, Throwable th) {
        m17869v("efs.base", str, th);
    }

    /* renamed from: w */
    public static void m17871w(String str) {
        m17873w("efs.base", str, null);
    }

    /* renamed from: w */
    public static void m17872w(String str, String str2) {
        m17873w(str, str2, null);
    }

    /* renamed from: w */
    public static void m17873w(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.w(str, str2);
            } else {
                android.util.Log.w(str, str2, th);
            }
        }
    }

    /* renamed from: w */
    public static void m17874w(String str, Throwable th) {
        m17873w("efs.base", str, th);
    }
}
