package com.amap.api.p213a.p214a;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.amap.api.a.a.lc */
/* loaded from: classes.dex */
public final class Reflect {
    /* renamed from: a */
    public static Object m14127a(Class<?> cls, String str, Object[] objArr, Class<?>[] clsArr) throws Exception {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod.invoke(null, objArr);
    }

    /* renamed from: a */
    public static Object m14126a(Object obj, Class<?> cls, String str, Object... objArr) throws Exception {
        Class<?>[] clsArr = new Class[objArr.length];
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            clsArr[i] = objArr[i].getClass();
            if (clsArr[i] == Integer.class) {
                clsArr[i] = Integer.TYPE;
            }
            if (clsArr[i] == Boolean.class) {
                clsArr[i] = Boolean.TYPE;
            }
            if (clsArr[i] == Double.class) {
                clsArr[i] = Double.TYPE;
            }
        }
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        try {
            return declaredMethod.invoke(obj, objArr);
        } catch (Throwable th) {
            try {
                if (!(th instanceof InvocationTargetException)) {
                    return null;
                }
                Throwable targetException = ((InvocationTargetException) th).getTargetException();
                C2184lb.m14130a(targetException, "Reflect", "invokeMethod " + str);
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* renamed from: a */
    public static Object m14125a(Object obj, String str, Object... objArr) {
        try {
            return m14126a(obj, obj.getClass(), str, objArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Object m14124a(String str, String str2) throws Exception {
        Class<?> cls = Class.forName(str);
        Field field = cls.getField(str2);
        field.setAccessible(true);
        return field.get(cls);
    }

    /* renamed from: a */
    public static Object m14123a(String str, String str2, Object[] objArr, Class<?>[] clsArr) throws Exception {
        return m14127a(Class.forName(str), str2, objArr, clsArr);
    }

    /* renamed from: b */
    public static int m14122b(Object obj, String str, Object... objArr) throws Exception {
        return ((Integer) m14125a(obj, str, objArr)).intValue();
    }

    /* renamed from: b */
    public static int m14121b(String str, String str2) throws Exception {
        return ((Integer) m14124a(str, str2)).intValue();
    }
}
