package com.tencent.smtt.utils;

import android.text.TextUtils;
import com.gyf.immersionbar.NotchUtils;
import java.lang.reflect.Method;

/* loaded from: classes4.dex */
public class PropertyUtils {

    /* renamed from: a */
    public static Class f1959a;

    /* renamed from: b */
    public static Method f1960b;

    static {
        try {
            Class<?> cls = Class.forName(NotchUtils.SYSTEM_PROPERTIES);
            f1959a = cls;
            f1960b = cls.getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m222a(String str, String str2) {
        Method method;
        Class cls = f1959a;
        if (cls == null || (method = f1960b) == null) {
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
        return TextUtils.isEmpty(str) ? str2 : m222a(str, str2);
    }
}
