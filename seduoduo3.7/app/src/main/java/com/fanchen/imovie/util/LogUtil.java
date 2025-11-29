package com.fanchen.imovie.util;

import android.util.Log;

/* loaded from: classes.dex */
public class LogUtil {
    /* renamed from: a */
    public static void m31514a(String str, String str2) {
        Log.e(str, str2);
    }

    /* renamed from: a */
    public static void m31515a(Class<?> cls, String str) {
        m31514a(cls.getSimpleName(), str);
    }
}
