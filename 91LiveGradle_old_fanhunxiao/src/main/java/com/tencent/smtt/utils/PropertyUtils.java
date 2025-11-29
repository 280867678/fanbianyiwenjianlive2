package com.tencent.smtt.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

public class PropertyUtils {

    /* renamed from: a */
    private static Class f2726a;

    /* renamed from: b */
    private static Method f2727b;

    static {
        try {
            f2726a = Class.forName("android.os.SystemProperties");
            f2727b = f2726a.getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private static String m2970a(String str, String str2) {
        Method method;
        Class cls = f2726a;
        if (cls == null || (method = f2727b) == null) {
            return str2;
        }
        try {
            return (String) method.invoke(cls, str, str2);
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }

    public static String getQuickly(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : m2970a(str, str2);
    }
}
