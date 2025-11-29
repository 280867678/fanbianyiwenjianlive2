package com.tencent.smtt.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class PropertyUtils {

    /* renamed from: a  reason: collision with root package name */
    private static Class f943a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f944b;

    static {
        try {
            f943a = Class.forName("android.os.SystemProperties");
            f944b = f943a.getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static String a(String str, String str2) {
        Method method;
        Class cls = f943a;
        if (cls == null || (method = f944b) == null) {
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
