package com.danikula.videocache;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes.dex */
public class HttpProxyCacheDebuger {

    /* renamed from: a */
    public static boolean f12556a = true;

    /* renamed from: a */
    public static void m31775a(String str) {
        if (f12556a && !TextUtils.isEmpty(str)) {
            Log.e("HttpProxyCacheDebuger", str);
        }
    }

    /* renamed from: b */
    public static void m31771b(String str, String str2) {
        if (f12556a && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.i(str, str2);
        }
    }

    /* renamed from: c */
    public static void m31769c(String str, String str2) {
        if (f12556a && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.w(str, str2);
        }
    }

    /* renamed from: a */
    public static void m31773a(String str, String str2) {
        if (f12556a && !TextUtils.isEmpty(str2)) {
            Log.e(str, str2);
        }
    }

    /* renamed from: b */
    public static void m31772b(String str) {
        m31771b("HttpProxyCacheDebuger", str);
    }

    /* renamed from: c */
    public static void m31770c(String str) {
        m31769c("HttpProxyCacheDebuger", str);
    }

    /* renamed from: a */
    public static void m31774a(String str, Exception exc) {
        if (f12556a) {
            if (!TextUtils.isEmpty(str)) {
                Log.e("HttpProxyCacheDebuger", str);
            }
            exc.printStackTrace();
        }
    }
}
