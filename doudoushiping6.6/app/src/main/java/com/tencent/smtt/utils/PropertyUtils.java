package com.tencent.smtt.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class PropertyUtils {

    /* renamed from: a */
    private static Class f46433a;

    /* renamed from: b */
    private static Method f46434b;

    static {
        try {
            f46433a = Class.forName("android.os.SystemProperties");
            f46434b = f46433a.getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private static String m26600a(String str, String str2) {
        Method method;
        Class cls = f46433a;
        if (cls == null || (method = f46434b) == null) {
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
        return TextUtils.isEmpty(str) ? str2 : m26600a(str, str2);
    }
}
