package com.tencent.smtt.utils;

import android.os.Build;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;

/* renamed from: com.tencent.smtt.utils.i */
/* loaded from: classes4.dex */
public class C2705i {
    /* renamed from: a */
    public static Object m114a(Class<?> cls, String str, Class<?>[] clsArr, Object... objArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            method.setAccessible(true);
            return method.invoke(null, objArr);
        } catch (Throwable th) {
            TbsLog.m218e("997", String.valueOf(th));
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static Object m113a(Object obj, String str) {
        return m111a(obj, str, (Class<?>[]) null, new Object[0]);
    }

    /* renamed from: a */
    public static Object m111a(Object obj, String str, Class<?>[] clsArr, Object... objArr) {
        StringWriter stringWriter;
        if (obj == null) {
            return null;
        }
        try {
            Class<?> cls = obj.getClass();
            Method method = Build.VERSION.SDK_INT > 10 ? cls.getMethod(str, clsArr) : cls.getDeclaredMethod(str, clsArr);
            method.setAccessible(true);
            if (objArr.length == 0) {
                objArr = null;
            }
            return method.invoke(obj, objArr);
        } catch (Throwable th) {
            TbsLog.m218e("997", String.valueOf(th));
            if (th.getCause() != null && th.getCause().toString().contains("AuthenticationFail")) {
                return new String("AuthenticationFail");
            }
            if (str != null && (str.equalsIgnoreCase("canLoadX5Core") || str.equalsIgnoreCase("initTesRuntimeEnvironment"))) {
                return null;
            }
            th.printStackTrace(new PrintWriter(new StringWriter()));
            TbsLog.m215i("ReflectionUtils", "invokeInstance -- exceptions:" + stringWriter.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static Object m110a(String str, String str2) {
        try {
            return Class.forName(str).getMethod(str2, new Class[0]).invoke(null, new Object[0]);
        } catch (Throwable th) {
            TbsLog.m218e("997", String.valueOf(th));
            return null;
        }
    }

    /* renamed from: a */
    public static Method m112a(Object obj, String str, Class<?>... clsArr) {
        for (Class<?> cls = obj.getClass(); cls != Object.class && cls != null; cls = cls.getSuperclass()) {
            try {
                return cls.getDeclaredMethod(str, clsArr);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
