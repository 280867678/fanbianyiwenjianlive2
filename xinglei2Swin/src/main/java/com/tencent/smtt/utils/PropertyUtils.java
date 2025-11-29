package com.tencent.smtt.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

public class PropertyUtils {
    private static Class a;
    private static Method b;

    static {
        try {
            a = Class.forName("android.os.SystemProperties");
            b = a.getDeclaredMethod("get", new Class[]{String.class, String.class});
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static String a(String str, String str2) {
        Class cls = a;
        if (cls != null) {
            Method method = b;
            if (method != null) {
                try {
                    str = (String) method.invoke(cls, new Object[]{str, str2});
                } catch (Throwable th) {
                    th.printStackTrace();
                    str = str2;
                }
                return str;
            }
        }
        return str2;
    }

    public static String getQuickly(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : a(str, str2);
    }
}
