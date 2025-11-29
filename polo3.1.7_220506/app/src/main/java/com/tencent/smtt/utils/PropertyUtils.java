package com.tencent.smtt.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class PropertyUtils {

    /* renamed from: a */
    public static Class f11381a;

    /* renamed from: b */
    public static Method f11382b;

    static {
        try {
            f11381a = Class.forName("android.os.SystemProperties");
            f11382b = f11381a.getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m11339a(String str, String str2) {
        Method method;
        Class cls = f11381a;
        if (cls == null || (method = f11382b) == null) {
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
        return TextUtils.isEmpty(str) ? str2 : m11339a(str, str2);
    }
}
