package com.transitionseverywhere.utils;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: com.transitionseverywhere.utils.j */
/* loaded from: classes2.dex */
public class ReflectionUtils {

    /* renamed from: a */
    private static final String f34766a = "j";

    /* renamed from: b */
    private static final Object[] f34767b = new Object[0];

    /* renamed from: c */
    private static final Object[] f34768c = new Object[1];

    /* renamed from: d */
    private static final Object[] f34769d = new Object[2];

    /* renamed from: e */
    private static final Object[] f34770e = new Object[3];

    /* renamed from: f */
    private static final Object[] f34771f = new Object[4];

    private ReflectionUtils() {
    }

    /* renamed from: a */
    public static Class<?> m4437a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Method m4446a(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException | SecurityException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Method m4436b(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException | SecurityException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Object m4439a(Object obj, Object obj2, Method method, Object... objArr) {
        if (method == null) {
            return obj2;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (Exception e) {
            Log.e(f34766a, "Exception in invoke", e);
            return obj2;
        }
    }

    /* renamed from: a */
    public static Field m4447a(Class<?> cls, String str) {
        if (cls == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        } catch (SecurityException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static void m4438a(Object obj, Field field, Object obj2) {
        if (field != null) {
            try {
                field.set(obj, obj2);
            } catch (Exception e) {
                Log.e(f34766a, "Exception in setFieldValue", e);
            }
        }
    }

    /* renamed from: a */
    public static Object m4445a(Object obj, Object obj2, Field field) {
        if (field == null) {
            return obj2;
        }
        try {
            return field.get(obj);
        } catch (Exception e) {
            Log.e(f34766a, "Exception in getFieldValue", e);
            return obj2;
        }
    }

    /* renamed from: a */
    public static Object m4444a(Object obj, Object obj2, Method method) {
        return m4439a(obj, obj2, method, f34767b);
    }

    /* renamed from: a */
    public static Object m4443a(Object obj, Object obj2, Method method, Object obj3) {
        Object[] objArr = f34768c;
        objArr[0] = obj3;
        Object a = m4439a(obj, obj2, method, objArr);
        f34768c[0] = null;
        return a;
    }

    /* renamed from: a */
    public static Object m4442a(Object obj, Object obj2, Method method, Object obj3, Object obj4) {
        Object[] objArr = f34769d;
        objArr[0] = obj3;
        objArr[1] = obj4;
        Object a = m4439a(obj, obj2, method, objArr);
        Object[] objArr2 = f34769d;
        objArr2[0] = null;
        objArr2[1] = null;
        return a;
    }

    /* renamed from: a */
    public static Object m4441a(Object obj, Object obj2, Method method, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = f34770e;
        objArr[0] = obj3;
        objArr[1] = obj4;
        objArr[2] = obj5;
        Object a = m4439a(obj, obj2, method, objArr);
        Object[] objArr2 = f34770e;
        objArr2[0] = null;
        objArr2[1] = null;
        objArr2[2] = null;
        return a;
    }

    /* renamed from: a */
    public static Object m4440a(Object obj, Object obj2, Method method, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = f34771f;
        objArr[0] = obj3;
        objArr[1] = obj4;
        objArr[2] = obj5;
        objArr[3] = obj6;
        Object a = m4439a(obj, obj2, method, objArr);
        Object[] objArr2 = f34771f;
        objArr2[0] = null;
        objArr2[1] = null;
        objArr2[2] = null;
        objArr2[3] = null;
        return a;
    }
}
