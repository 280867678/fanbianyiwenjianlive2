package com.efs.sdk.base.core.util;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* loaded from: classes.dex */
public class Log {
    /* renamed from: d */
    public static void m12580d(String str) {
        m12578d("efs.base", str, null);
    }

    /* renamed from: d */
    public static void m12579d(String str, String str2) {
        m12578d(str, str2, null);
    }

    /* renamed from: d */
    public static void m12578d(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.d(str, str2);
            } else {
                android.util.Log.d(str, str2, th);
            }
        }
    }

    /* renamed from: d */
    public static void m12577d(String str, Throwable th) {
        m12578d("efs.base", str, th);
    }

    /* renamed from: e */
    public static void m12576e(String str) {
        m12574e("efs.base", str, null);
    }

    /* renamed from: e */
    public static void m12575e(String str, String str2) {
        m12574e(str, str2, null);
    }

    /* renamed from: e */
    public static void m12574e(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.e(str, str2);
            } else {
                android.util.Log.e(str, str2, th);
            }
        }
    }

    /* renamed from: e */
    public static void m12573e(String str, Throwable th) {
        m12574e("efs.base", str, th);
    }

    /* renamed from: i */
    public static void m12572i(String str) {
        m12570i("efs.base", str, null);
    }

    /* renamed from: i */
    public static void m12571i(String str, String str2) {
        m12570i(str, str2, null);
    }

    /* renamed from: i */
    public static void m12570i(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.i(str, str2);
            } else {
                android.util.Log.i(str, str2, th);
            }
        }
    }

    /* renamed from: i */
    public static void m12569i(String str, Throwable th) {
        m12570i("efs.base", str, th);
    }

    /* renamed from: v */
    public static void m12568v(String str) {
        m12566v("efs.base", str, null);
    }

    /* renamed from: v */
    public static void m12567v(String str, String str2) {
        m12566v(str, str2, null);
    }

    /* renamed from: v */
    public static void m12566v(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.v(str, str2);
            } else {
                android.util.Log.v(str, str2, th);
            }
        }
    }

    /* renamed from: v */
    public static void m12565v(String str, Throwable th) {
        m12566v("efs.base", str, th);
    }

    /* renamed from: w */
    public static void m12564w(String str) {
        m12562w("efs.base", str, null);
    }

    /* renamed from: w */
    public static void m12563w(String str, String str2) {
        m12562w(str, str2, null);
    }

    /* renamed from: w */
    public static void m12562w(String str, String str2, Throwable th) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th == null) {
                android.util.Log.w(str, str2);
            } else {
                android.util.Log.w(str, str2, th);
            }
        }
    }

    /* renamed from: w */
    public static void m12561w(String str, Throwable th) {
        m12562w("efs.base", str, th);
    }
}
