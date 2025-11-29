package com.tencent.smtt.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* loaded from: classes9.dex */
public class PropertyUtils {

    /* renamed from: a */
    private static Class f3976a;

    /* renamed from: b */
    private static Method f3977b;

    static {
        try {
            f3976a = Class.forName("android.os.SystemProperties");
            f3977b = f3976a.getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private static String m399a(String str, String str2) {
        Method method;
        Class cls = f3976a;
        if (cls == null || (method = f3977b) == null) {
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
        return TextUtils.isEmpty(str) ? str2 : m399a(str, str2);
    }
}
