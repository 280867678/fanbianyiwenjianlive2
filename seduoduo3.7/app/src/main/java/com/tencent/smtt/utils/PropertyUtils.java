package com.tencent.smtt.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class PropertyUtils {

    /* renamed from: a */
    public static Class f33743a;

    /* renamed from: b */
    public static Method f33744b;

    static {
        try {
            f33743a = Class.forName("android.os.SystemProperties");
            f33744b = f33743a.getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m7617a(String str, String str2) {
        Method method;
        Class cls = f33743a;
        if (cls == null || (method = f33744b) == null) {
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
        return TextUtils.isEmpty(str) ? str2 : m7617a(str, str2);
    }
}
