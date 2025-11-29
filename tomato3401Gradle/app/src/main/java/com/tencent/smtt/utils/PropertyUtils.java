package com.tencent.smtt.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class PropertyUtils {

    /* renamed from: a  reason: collision with root package name */
    private static Class f1908a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f1909b;

    static {
        try {
            f1908a = Class.forName("android.os.SystemProperties");
            f1909b = f1908a.getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static String a(String str, String str2) {
        Method method;
        Class cls = f1908a;
        if (cls == null || (method = f1909b) == null) {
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
        return TextUtils.isEmpty(str) ? str2 : a(str, str2);
    }
}
